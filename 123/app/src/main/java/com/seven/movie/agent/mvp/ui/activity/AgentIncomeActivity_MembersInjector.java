package com.seven.movie.agent.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.AgentIncomePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class AgentIncomeActivity_MembersInjector implements MembersInjector<AgentIncomeActivity> {
    private final Provider<AgentIncomePresenter> mPresenterProvider;

    public AgentIncomeActivity_MembersInjector(Provider<AgentIncomePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AgentIncomeActivity> create(Provider<AgentIncomePresenter> provider) {
        return new AgentIncomeActivity_MembersInjector(provider);
    }

    public void injectMembers(AgentIncomeActivity agentIncomeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(agentIncomeActivity, this.mPresenterProvider.get());
    }
}
