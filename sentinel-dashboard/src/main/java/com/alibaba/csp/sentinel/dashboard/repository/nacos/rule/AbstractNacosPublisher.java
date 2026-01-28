package com.alibaba.csp.sentinel.dashboard.repository.nacos.rule;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.rule.RuleEntity;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosProps;
import com.alibaba.csp.sentinel.dashboard.rule.DynamicRulePublisher;
import com.alibaba.csp.sentinel.datasource.Converter;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.config.ConfigType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Nacos规则发布者抽象类
 *
 * @author Wang Zelong
 * @date 2026/1/27
 **/
@Slf4j
@Component
@RequiredArgsConstructor
public abstract class AbstractNacosPublisher<T extends RuleEntity> implements DynamicRulePublisher<List<T>> {

    private final ConfigService configService;

    private final NacosProps nacosProps;

    private final Converter<List<T>, String> converter;

    @Override
    public void publish(String appName, List<T> rules) throws Exception {
        if (StringUtil.isBlank(appName) || rules == null) {
            return;
        }

        String dataId = appName + getDataIdPostfix();
        String groupId = nacosProps.getGroupId();
        configService.publishConfig(dataId, groupId, converter.convert(rules), ConfigType.JSON.getType());

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("appName", appName);
        jsonObject.put("dataId", dataId);
        jsonObject.put("groupId", groupId);
        jsonObject.put("rules", rules);
        log.info("publish rules - {}", jsonObject);
    }

    /**
     * 获取数据ID后缀
     */
    protected abstract String getDataIdPostfix();

}
