package com.seven.movie.pay.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.VipPayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VipPayFragment_MembersInjector implements MembersInjector<VipPayFragment> {
    private final Provider<VipPayPresenter> mPresenterProvider;

    public VipPayFragment_MembersInjector(Provider<VipPayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VipPayFragment> create(Provider<VipPayPresenter> provider) {
        return new VipPayFragment_MembersInjector(provider);
    }

    public void injectMembers(VipPayFragment vipPayFragment) {
        BaseFragment_MembersInjector.injectMPresenter(vipPayFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
