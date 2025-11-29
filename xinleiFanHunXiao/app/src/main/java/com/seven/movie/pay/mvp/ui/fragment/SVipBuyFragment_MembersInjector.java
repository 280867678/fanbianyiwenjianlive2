package com.seven.movie.pay.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class SVipBuyFragment_MembersInjector implements MembersInjector<SVipBuyFragment> {
    private final Provider<SVipBuyPresenter> mPresenterProvider;

    public SVipBuyFragment_MembersInjector(Provider<SVipBuyPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SVipBuyFragment> create(Provider<SVipBuyPresenter> provider) {
        return new SVipBuyFragment_MembersInjector(provider);
    }

    public void injectMembers(SVipBuyFragment sVipBuyFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVipBuyFragment, this.mPresenterProvider.get());
    }
}
