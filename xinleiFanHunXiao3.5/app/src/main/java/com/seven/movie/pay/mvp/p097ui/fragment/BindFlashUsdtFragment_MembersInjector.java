package com.seven.movie.pay.mvp.p097ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.pay.mvp.presenter.BindFlashUsdtPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindFlashUsdtFragment_MembersInjector */
/* loaded from: classes2.dex */
public final class BindFlashUsdtFragment_MembersInjector implements MembersInjector<BindFlashUsdtFragment> {
    private final Provider<BindFlashUsdtPresenter> mPresenterProvider;

    public BindFlashUsdtFragment_MembersInjector(Provider<BindFlashUsdtPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<BindFlashUsdtFragment> create(Provider<BindFlashUsdtPresenter> provider) {
        return new BindFlashUsdtFragment_MembersInjector(provider);
    }

    public void injectMembers(BindFlashUsdtFragment bindFlashUsdtFragment) {
        BaseFragment_MembersInjector.injectMPresenter(bindFlashUsdtFragment, this.mPresenterProvider.get());
    }
}
