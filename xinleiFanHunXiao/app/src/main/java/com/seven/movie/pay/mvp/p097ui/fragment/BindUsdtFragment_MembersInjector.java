package com.seven.movie.pay.mvp.p097ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.pay.mvp.presenter.BindUsdtPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindUsdtFragment_MembersInjector */
/* loaded from: classes2.dex */
public final class BindUsdtFragment_MembersInjector implements MembersInjector<BindUsdtFragment> {
    private final Provider<BindUsdtPresenter> mPresenterProvider;

    public BindUsdtFragment_MembersInjector(Provider<BindUsdtPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<BindUsdtFragment> create(Provider<BindUsdtPresenter> provider) {
        return new BindUsdtFragment_MembersInjector(provider);
    }

    public void injectMembers(BindUsdtFragment bindUsdtFragment) {
        BaseFragment_MembersInjector.injectMPresenter(bindUsdtFragment, this.mPresenterProvider.get());
    }
}
