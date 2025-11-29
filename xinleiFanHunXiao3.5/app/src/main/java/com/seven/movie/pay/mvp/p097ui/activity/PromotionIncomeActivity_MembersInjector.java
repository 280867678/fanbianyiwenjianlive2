package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.PromotionIncomePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.PromotionIncomeActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class PromotionIncomeActivity_MembersInjector implements MembersInjector<PromotionIncomeActivity> {
    private final Provider<PromotionIncomePresenter> mPresenterProvider;

    public PromotionIncomeActivity_MembersInjector(Provider<PromotionIncomePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromotionIncomeActivity> create(Provider<PromotionIncomePresenter> provider) {
        return new PromotionIncomeActivity_MembersInjector(provider);
    }

    public void injectMembers(PromotionIncomeActivity promotionIncomeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(promotionIncomeActivity, this.mPresenterProvider.get());
    }
}
