package com.seven.movie.pay.mvp.p097ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.pay.mvp.presenter.BindBankNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindBankNewFragment_MembersInjector */
/* loaded from: classes2.dex */
public final class BindBankNewFragment_MembersInjector implements MembersInjector<BindBankNewFragment> {
    private final Provider<BindBankNewPresenter> mPresenterProvider;

    public BindBankNewFragment_MembersInjector(Provider<BindBankNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<BindBankNewFragment> create(Provider<BindBankNewPresenter> provider) {
        return new BindBankNewFragment_MembersInjector(provider);
    }

    public void injectMembers(BindBankNewFragment bindBankNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(bindBankNewFragment, this.mPresenterProvider.get());
    }
}
