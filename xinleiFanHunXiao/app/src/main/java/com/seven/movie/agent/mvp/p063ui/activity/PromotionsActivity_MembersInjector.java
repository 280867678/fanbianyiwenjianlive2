package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.PromotionsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.PromotionsActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class PromotionsActivity_MembersInjector implements MembersInjector<PromotionsActivity> {
    private final Provider<PromotionsPresenter> mPresenterProvider;

    public PromotionsActivity_MembersInjector(Provider<PromotionsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromotionsActivity> create(Provider<PromotionsPresenter> provider) {
        return new PromotionsActivity_MembersInjector(provider);
    }

    public void injectMembers(PromotionsActivity promotionsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(promotionsActivity, this.mPresenterProvider.get());
    }
}
