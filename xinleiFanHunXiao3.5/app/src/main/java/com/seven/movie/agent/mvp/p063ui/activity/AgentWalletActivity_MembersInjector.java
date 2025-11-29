package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.AgentWalletPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class AgentWalletActivity_MembersInjector implements MembersInjector<AgentWalletActivity> {
    private final Provider<AgentWalletPresenter> mPresenterProvider;

    public AgentWalletActivity_MembersInjector(Provider<AgentWalletPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AgentWalletActivity> create(Provider<AgentWalletPresenter> provider) {
        return new AgentWalletActivity_MembersInjector(provider);
    }

    public void injectMembers(AgentWalletActivity agentWalletActivity) {
        BaseActivity_MembersInjector.injectMPresenter(agentWalletActivity, this.mPresenterProvider.get());
    }
}
