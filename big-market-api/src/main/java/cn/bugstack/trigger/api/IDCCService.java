package cn.bugstack.trigger.api;

import cn.bugstack.trigger.api.response.Response;

/**
 * @author yiersan218
 * @description DCC 动态配置中心
 * @create 2024-07-13 08:58
 */
public interface IDCCService {

    Response<Boolean> updateConfig(String key, String value);

}
