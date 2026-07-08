package cn.bugstack.domain.strategy.service.rule.chain;

/**
 * @author yiersan218
 * @description 责任链装配
 * @create 2024-01-20 11:53
 */
public interface ILogicChainArmory {

    ILogicChain next();

    ILogicChain appendNext(ILogicChain next);

}
