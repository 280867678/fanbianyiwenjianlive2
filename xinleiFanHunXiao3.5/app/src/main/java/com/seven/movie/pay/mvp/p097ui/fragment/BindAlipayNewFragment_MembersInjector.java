package com.seven.movie.pay.mvp.p097ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.pay.mvp.presenter.BindAlipayNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindAlipayNewFragment_MembersInjector */
/* loaded from: classes2.dex */
public final class BindAlipayNewFragment_MembersInjector implements MembersInjector<BindAlipayNewFragment> {
    private final Provider<BindAlipayNewPresenter> mPresenterProvider;

    public BindAlipayNewFragment_MembersInjector(Provider<BindAlipayNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<BindAlipayNewFragment> create(Provider<BindAlipayNewPresenter> provider) {
        return new BindAlipayNewFragment_MembersInjector(provider);
    }

    public void injectMembers(BindAlipayNewFragment bindAlipayNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(bindAlipayNewFragment, this.mPresenterProvider.get());
    }
}
