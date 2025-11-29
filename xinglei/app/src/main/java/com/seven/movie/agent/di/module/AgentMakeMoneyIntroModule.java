package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract;
import com.seven.movie.agent.mvp.model.AgentMakeMoneyIntroModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes8.dex */
public abstract class AgentMakeMoneyIntroModule {
    @Binds
    abstract AgentMakeMoneyIntroContract.Model bindAgentMakeMoneyIntroModel(AgentMakeMoneyIntroModel agentMakeMoneyIntroModel);
}
