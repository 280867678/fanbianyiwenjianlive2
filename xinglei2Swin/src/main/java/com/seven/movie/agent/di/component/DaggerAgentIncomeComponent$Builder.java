package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.agent.di.module.AgentIncomeModule;
import dagger.internal.Preconditions;

public final class DaggerAgentIncomeComponent$Builder {
    private AgentIncomeModule agentIncomeModule;
    private AppComponent appComponent;

    private DaggerAgentIncomeComponent$Builder() {
    }

    public AgentIncomeComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.agentIncomeModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AgentIncomeModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerAgentIncomeComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerAgentIncomeComponent$Builder agentIncomeModule(AgentIncomeModule agentIncomeModule) {
        this.agentIncomeModule = (AgentIncomeModule) Preconditions.checkNotNull(agentIncomeModule);
        return this;
    }

    public DaggerAgentIncomeComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
