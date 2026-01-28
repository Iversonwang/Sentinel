package com.alibaba.csp.sentinel.dashboard.repository.nacos;

/**
 * Nacos常量类
 *
 * @author Wang Zelong
 * @date 2026/1/26
 **/
public class NacosConstants {

    private NacosConstants() {
    }

    /**
     * 读取超时时间（毫秒）
     */
    public static final long READ_TIMEOUT_MS = 3000L;

    /**
     * 流量控制规则后缀
     */
    public static final String FLOW_RULES_SUFFIX = "-flow-rules";

    /**
     * 熔断降级规则后缀
     */
    public static final String DEGRADE_RULES_SUFFIX = "-degrade-rules";

    /**
     * 系统保护规则后缀
     */
    public static final String SYSTEM_RULES_SUFFIX = "-system-rules";

    /**
     * 来源访问控制规则后缀
     */
    public static final String AUTHORITY_RULES_SUFFIX = "-authority-rules";

    /**
     * 热点参数流控规则后缀
     */
    public static final String PARAM_FLOW_RULES_SUFFIX = "-param-flow-rules";

    /**
     * 网关流控规则后缀
     */
    public static final String GATEWAY_FLOW_RULES_SUFFIX = "-gateway-flow-rules";

}
