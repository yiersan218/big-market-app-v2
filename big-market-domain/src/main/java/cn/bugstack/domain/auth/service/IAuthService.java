package cn.bugstack.domain.auth.service;

/**
 * @author yiersan218
 * @description 认证
 * @create 2024-10-07 17:54
 */
public interface IAuthService {

    boolean checkToken(String token);

    String openid(String token);

}
