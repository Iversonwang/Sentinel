package com.alibaba.csp.sentinel.dashboard.repository.nacos.rule;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.rule.FlowRuleEntity;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosConstants;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosProps;
import com.alibaba.csp.sentinel.datasource.Converter;
import com.alibaba.nacos.api.config.ConfigService;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Nacos流控规则发布者
 *
 * @author Wang Zelong
 * @date 2026/1/26
 **/
@Component("flowRuleNacosPublisher")
public class FlowRuleNacosPublisher extends AbstractNacosPublisher<FlowRuleEntity> {


    public FlowRuleNacosPublisher(ConfigService configService, NacosProps nacosProps,
                                  Converter<List<FlowRuleEntity>, String> converter) {
        super(configService, nacosProps, converter);
    }

    @Override
    protected String getDataIdPostfix() {
        return NacosConstants.FLOW_RULES_SUFFIX;
    }


}
