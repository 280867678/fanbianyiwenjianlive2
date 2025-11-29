package com.seven.movie.pay.mvp.p097ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.pay.mvp.presenter.OnlineRechargePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.OnlineRechargeFragment_MembersInjector */
/* loaded from: classes2.dex */
public final class OnlineRechargeFragment_MembersInjector implements MembersInjector<OnlineRechargeFragment> {
    private final Provider<OnlineRechargePresenter> mPresenterProvider;

    public OnlineRechargeFragment_MembersInjector(Provider<OnlineRechargePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<OnlineRechargeFragment> create(Provider<OnlineRechargePresenter> provider) {
        return new OnlineRechargeFragment_MembersInjector(provider);
    }

    public void injectMembers(OnlineRechargeFragment onlineRechargeFragment) {
        BaseFragment_MembersInjector.injectMPresenter(onlineRechargeFragment, this.mPresenterProvider.get());
    }
}
