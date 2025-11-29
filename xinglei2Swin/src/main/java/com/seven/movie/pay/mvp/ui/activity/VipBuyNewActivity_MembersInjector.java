package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.VipBuyNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VipBuyNewActivity_MembersInjector implements MembersInjector<VipBuyNewActivity> {
    private final Provider<VipBuyNewPresenter> mPresenterProvider;

    public VipBuyNewActivity_MembersInjector(Provider<VipBuyNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VipBuyNewActivity> create(Provider<VipBuyNewPresenter> provider) {
        return new VipBuyNewActivity_MembersInjector(provider);
    }

    public void injectMembers(VipBuyNewActivity vipBuyNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(vipBuyNewActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
