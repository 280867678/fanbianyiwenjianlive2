package com.seven.movie.pay.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.BindBankNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class BindBankNewFragment_MembersInjector implements MembersInjector<BindBankNewFragment> {
    private final Provider<BindBankNewPresenter> mPresenterProvider;

    public BindBankNewFragment_MembersInjector(Provider<BindBankNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<BindBankNewFragment> create(Provider<BindBankNewPresenter> provider) {
        return new BindBankNewFragment_MembersInjector(provider);
    }

    public void injectMembers(BindBankNewFragment bindBankNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(bindBankNewFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
