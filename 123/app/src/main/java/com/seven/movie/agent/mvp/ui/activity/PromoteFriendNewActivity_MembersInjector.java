package com.seven.movie.agent.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.PromoteFriendNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class PromoteFriendNewActivity_MembersInjector implements MembersInjector<PromoteFriendNewActivity> {
    private final Provider<PromoteFriendNewPresenter> mPresenterProvider;

    public PromoteFriendNewActivity_MembersInjector(Provider<PromoteFriendNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromoteFriendNewActivity> create(Provider<PromoteFriendNewPresenter> provider) {
        return new PromoteFriendNewActivity_MembersInjector(provider);
    }

    public void injectMembers(PromoteFriendNewActivity promoteFriendNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(promoteFriendNewActivity, this.mPresenterProvider.get());
    }
}
