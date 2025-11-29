package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.VipRightsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VipRightsActivity_MembersInjector implements MembersInjector<VipRightsActivity> {
    private final Provider<VipRightsPresenter> mPresenterProvider;

    public VipRightsActivity_MembersInjector(Provider<VipRightsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VipRightsActivity> create(Provider<VipRightsPresenter> provider) {
        return new VipRightsActivity_MembersInjector(provider);
    }

    public void injectMembers(VipRightsActivity vipRightsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(vipRightsActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
