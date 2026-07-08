package cn.bugstack.domain.rebate.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author yiersan218
 * @description 行为类型枚举值对象
 * @create 2024-04-30 14:36
 */
@Getter
@AllArgsConstructor
public enum BehaviorTypeVO {

    SIGN("SIGN", "签到（日历）"),
    OPENAI_PAY("OPENAI_PAY", "openai 外部支付完成"),
    ;

    private final String code;
    private final String info;

}
