package com.alibaba.csp.sentinel.dashboard.repository.nacos.rule;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.rule.FlowRuleEntity;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosConstants;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosProps;
import com.alibaba.csp.sentinel.datasource.Converter;
import com.alibaba.nacos.api.config.ConfigService;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Nacos流控规则提供者
 *
 * @author Wang Zelong
 * @date 2026/1/26
 **/
@Component("flowRuleNacosProvider")
public class FlowRuleNacosProvider extends AbstractNacosProvider<FlowRuleEntity> {

    public FlowRuleNacosProvider(ConfigService configService, NacosProps nacosProps,
                                 Converter<String, List<FlowRuleEntity>> converter) {
        super(configService, nacosProps, converter);
    }

    @Override
    protected String getDataIdPostfix() {
        return NacosConstants.FLOW_RULES_SUFFIX;
    }

}
