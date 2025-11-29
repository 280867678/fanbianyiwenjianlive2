package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.PromotionMakeMoneyPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PromotionMakeMoneyActivity_MembersInjector implements MembersInjector<PromotionMakeMoneyActivity> {
    private final Provider<PromotionMakeMoneyPresenter> mPresenterProvider;

    public PromotionMakeMoneyActivity_MembersInjector(Provider<PromotionMakeMoneyPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromotionMakeMoneyActivity> create(Provider<PromotionMakeMoneyPresenter> provider) {
        return new PromotionMakeMoneyActivity_MembersInjector(provider);
    }

    public void injectMembers(PromotionMakeMoneyActivity promotionMakeMoneyActivity) {
        BaseActivity_MembersInjector.injectMPresenter(promotionMakeMoneyActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
