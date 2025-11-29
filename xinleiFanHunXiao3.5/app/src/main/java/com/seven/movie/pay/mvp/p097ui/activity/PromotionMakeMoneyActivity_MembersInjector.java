package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.PromotionMakeMoneyPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.PromotionMakeMoneyActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class PromotionMakeMoneyActivity_MembersInjector implements MembersInjector<PromotionMakeMoneyActivity> {
    private final Provider<PromotionMakeMoneyPresenter> mPresenterProvider;

    public PromotionMakeMoneyActivity_MembersInjector(Provider<PromotionMakeMoneyPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromotionMakeMoneyActivity> create(Provider<PromotionMakeMoneyPresenter> provider) {
        return new PromotionMakeMoneyActivity_MembersInjector(provider);
    }

    public void injectMembers(PromotionMakeMoneyActivity promotionMakeMoneyActivity) {
        BaseActivity_MembersInjector.injectMPresenter(promotionMakeMoneyActivity, this.mPresenterProvider.get());
    }
}
