package com.alibaba.csp.sentinel.dashboard.repository.nacos.rule;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.gateway.GatewayFlowRuleEntity;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosConstants;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosProps;
import com.alibaba.csp.sentinel.datasource.Converter;
import com.alibaba.nacos.api.config.ConfigService;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Nacos网关流控规则发布者
 *
 * @author Wang Zelong
 * @date 2026/1/27
 **/
@Component("gatewayFlowRuleNacosPublisher")
public class GatewayFlowRuleNacosPublisher extends AbstractNacosPublisher<GatewayFlowRuleEntity> {

    public GatewayFlowRuleNacosPublisher(ConfigService configService, NacosProps nacosProps,
                                         Converter<List<GatewayFlowRuleEntity>, String> converter) {
        super(configService, nacosProps, converter);
    }

    @Override
    protected String getDataIdPostfix() {
        return NacosConstants.GATEWAY_FLOW_RULES_SUFFIX;
    }

}
