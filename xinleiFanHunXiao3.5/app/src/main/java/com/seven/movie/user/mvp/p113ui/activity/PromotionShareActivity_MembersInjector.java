package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.PromotionSharePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.PromotionShareActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class PromotionShareActivity_MembersInjector implements MembersInjector<PromotionShareActivity> {
    private final Provider<PromotionSharePresenter> mPresenterProvider;

    public PromotionShareActivity_MembersInjector(Provider<PromotionSharePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromotionShareActivity> create(Provider<PromotionSharePresenter> provider) {
        return new PromotionShareActivity_MembersInjector(provider);
    }

    public void injectMembers(PromotionShareActivity promotionShareActivity) {
        BaseActivity_MembersInjector.injectMPresenter(promotionShareActivity, this.mPresenterProvider.get());
    }
}
