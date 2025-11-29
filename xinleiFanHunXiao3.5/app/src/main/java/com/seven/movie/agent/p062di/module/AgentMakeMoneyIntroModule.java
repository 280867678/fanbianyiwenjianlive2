package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract;
import com.seven.movie.agent.mvp.model.AgentMakeMoneyIntroModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.AgentMakeMoneyIntroModule */
/* loaded from: classes9.dex */
public abstract class AgentMakeMoneyIntroModule {
    @Binds
    abstract AgentMakeMoneyIntroContract.Model bindAgentMakeMoneyIntroModel(AgentMakeMoneyIntroModel agentMakeMoneyIntroModel);
}
