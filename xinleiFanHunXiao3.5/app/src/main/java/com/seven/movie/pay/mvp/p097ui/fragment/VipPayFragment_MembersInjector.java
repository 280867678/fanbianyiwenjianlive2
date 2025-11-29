package com.seven.movie.pay.mvp.p097ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.pay.mvp.presenter.VipPayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.VipPayFragment_MembersInjector */
/* loaded from: classes2.dex */
public final class VipPayFragment_MembersInjector implements MembersInjector<VipPayFragment> {
    private final Provider<VipPayPresenter> mPresenterProvider;

    public VipPayFragment_MembersInjector(Provider<VipPayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VipPayFragment> create(Provider<VipPayPresenter> provider) {
        return new VipPayFragment_MembersInjector(provider);
    }

    public void injectMembers(VipPayFragment vipPayFragment) {
        BaseFragment_MembersInjector.injectMPresenter(vipPayFragment, this.mPresenterProvider.get());
    }
}
