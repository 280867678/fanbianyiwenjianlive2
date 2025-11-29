package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.AgentWalletContract$Model;
import com.seven.movie.agent.mvp.model.AgentWalletModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class AgentWalletModule {
    @Binds
    abstract AgentWalletContract$Model bindAgentWalletModel(AgentWalletModel agentWalletModel);
}
