package com.alibaba.csp.sentinel.dashboard.repository.nacos.rule;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.rule.RuleEntity;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosConstants;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosProps;
import com.alibaba.csp.sentinel.dashboard.rule.DynamicRuleProvider;
import com.alibaba.csp.sentinel.datasource.Converter;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.nacos.api.config.ConfigService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Nacos规则提供者抽象类
 *
 * @author Wang Zelong
 * @date 2026/1/27
 **/
@Slf4j
@Component
@RequiredArgsConstructor
public abstract class AbstractNacosProvider<T extends RuleEntity> implements DynamicRuleProvider<List<T>> {

    private final ConfigService configService;

    private final NacosProps nacosProps;

    private final Converter<String, List<T>> converter;

    @Override
    public List<T> getRules(String appName) throws Exception {
        if (StringUtil.isBlank(appName)) {
            return new ArrayList<>();
        }

        String dataId = appName + getDataIdPostfix();
        String groupId = nacosProps.getGroupId();
        String rules = configService.getConfig(dataId, groupId, NacosConstants.READ_TIMEOUT_MS);
        if (StringUtil.isBlank(rules)) {
            return new ArrayList<>();
        }

        List<T> ruleList = converter.convert(rules);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("appName", appName);
        jsonObject.put("dataId", dataId);
        jsonObject.put("groupId", groupId);
        jsonObject.put("rules", ruleList);
        log.info("get rules - {}", jsonObject);
        return ruleList;
    }

    /**
     * 获取数据ID后缀
     */
    protected abstract String getDataIdPostfix();

}
