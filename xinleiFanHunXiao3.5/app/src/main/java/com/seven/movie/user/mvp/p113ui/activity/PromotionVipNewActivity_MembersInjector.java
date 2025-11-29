package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.PromotionVipNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.PromotionVipNewActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class PromotionVipNewActivity_MembersInjector implements MembersInjector<PromotionVipNewActivity> {
    private final Provider<PromotionVipNewPresenter> mPresenterProvider;

    public PromotionVipNewActivity_MembersInjector(Provider<PromotionVipNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromotionVipNewActivity> create(Provider<PromotionVipNewPresenter> provider) {
        return new PromotionVipNewActivity_MembersInjector(provider);
    }

    public void injectMembers(PromotionVipNewActivity promotionVipNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(promotionVipNewActivity, this.mPresenterProvider.get());
    }
}
