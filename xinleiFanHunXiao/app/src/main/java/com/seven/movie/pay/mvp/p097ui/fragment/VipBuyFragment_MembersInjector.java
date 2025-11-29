package com.seven.movie.pay.mvp.p097ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.pay.mvp.presenter.VipBuyPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.VipBuyFragment_MembersInjector */
/* loaded from: classes2.dex */
public final class VipBuyFragment_MembersInjector implements MembersInjector<VipBuyFragment> {
    private final Provider<VipBuyPresenter> mPresenterProvider;

    public VipBuyFragment_MembersInjector(Provider<VipBuyPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VipBuyFragment> create(Provider<VipBuyPresenter> provider) {
        return new VipBuyFragment_MembersInjector(provider);
    }

    public void injectMembers(VipBuyFragment vipBuyFragment) {
        BaseFragment_MembersInjector.injectMPresenter(vipBuyFragment, this.mPresenterProvider.get());
    }
}
