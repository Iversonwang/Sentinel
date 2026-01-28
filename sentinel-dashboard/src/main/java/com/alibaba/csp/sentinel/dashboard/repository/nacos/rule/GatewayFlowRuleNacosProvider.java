package com.alibaba.csp.sentinel.dashboard.repository.nacos.rule;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.gateway.GatewayFlowRuleEntity;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosConstants;
import com.alibaba.csp.sentinel.dashboard.repository.nacos.NacosProps;
import com.alibaba.csp.sentinel.datasource.Converter;
import com.alibaba.nacos.api.config.ConfigService;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Nacos网关流控规则提供者
 *
 * @author Wang Zelong
 * @date 2026/1/27
 **/
@Component("gatewayFlowRuleNacosProvider")
public class GatewayFlowRuleNacosProvider extends AbstractNacosProvider<GatewayFlowRuleEntity> {

    public GatewayFlowRuleNacosProvider(ConfigService configService, NacosProps nacosProps,
                                        Converter<String, List<GatewayFlowRuleEntity>> converter) {
        super(configService, nacosProps, converter);
    }

    @Override
    protected String getDataIdPostfix() {
        return NacosConstants.GATEWAY_FLOW_RULES_SUFFIX;
    }

}
