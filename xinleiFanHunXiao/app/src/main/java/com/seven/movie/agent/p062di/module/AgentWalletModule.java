package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.AgentWalletContract;
import com.seven.movie.agent.mvp.model.AgentWalletModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.AgentWalletModule */
/* loaded from: classes8.dex */
public abstract class AgentWalletModule {
    @Binds
    abstract AgentWalletContract.Model bindAgentWalletModel(AgentWalletModel agentWalletModel);
}
