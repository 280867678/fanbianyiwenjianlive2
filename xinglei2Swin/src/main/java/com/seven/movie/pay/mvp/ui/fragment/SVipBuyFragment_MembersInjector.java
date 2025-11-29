package com.seven.movie.pay.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SVipBuyFragment_MembersInjector implements MembersInjector<SVipBuyFragment> {
    private final Provider<SVipBuyPresenter> mPresenterProvider;

    public SVipBuyFragment_MembersInjector(Provider<SVipBuyPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SVipBuyFragment> create(Provider<SVipBuyPresenter> provider) {
        return new SVipBuyFragment_MembersInjector(provider);
    }

    public void injectMembers(SVipBuyFragment sVipBuyFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVipBuyFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
