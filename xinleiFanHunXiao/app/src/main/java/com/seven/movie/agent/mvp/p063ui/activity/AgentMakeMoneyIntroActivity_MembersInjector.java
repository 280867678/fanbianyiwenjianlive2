package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.AgentMakeMoneyIntroPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.AgentMakeMoneyIntroActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class AgentMakeMoneyIntroActivity_MembersInjector implements MembersInjector<AgentMakeMoneyIntroActivity> {
    private final Provider<AgentMakeMoneyIntroPresenter> mPresenterProvider;

    public AgentMakeMoneyIntroActivity_MembersInjector(Provider<AgentMakeMoneyIntroPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AgentMakeMoneyIntroActivity> create(Provider<AgentMakeMoneyIntroPresenter> provider) {
        return new AgentMakeMoneyIntroActivity_MembersInjector(provider);
    }

    public void injectMembers(AgentMakeMoneyIntroActivity agentMakeMoneyIntroActivity) {
        BaseActivity_MembersInjector.injectMPresenter(agentMakeMoneyIntroActivity, this.mPresenterProvider.get());
    }
}
