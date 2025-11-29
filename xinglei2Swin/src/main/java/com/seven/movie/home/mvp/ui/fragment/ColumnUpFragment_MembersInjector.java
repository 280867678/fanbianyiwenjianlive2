package com.seven.movie.home.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.mvp.presenter.ColumnUpPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ColumnUpFragment_MembersInjector implements MembersInjector<ColumnUpFragment> {
    private final Provider<ColumnUpPresenter> mPresenterProvider;

    public ColumnUpFragment_MembersInjector(Provider<ColumnUpPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ColumnUpFragment> create(Provider<ColumnUpPresenter> provider) {
        return new ColumnUpFragment_MembersInjector(provider);
    }

    public void injectMembers(ColumnUpFragment columnUpFragment) {
        BaseFragment_MembersInjector.injectMPresenter(columnUpFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
