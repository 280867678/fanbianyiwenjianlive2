package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract$Model;
import com.seven.movie.agent.mvp.model.AgentMakeMoneyIntroModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class AgentMakeMoneyIntroModule {
    @Binds
    abstract AgentMakeMoneyIntroContract$Model bindAgentMakeMoneyIntroModel(AgentMakeMoneyIntroModel agentMakeMoneyIntroModel);
}
