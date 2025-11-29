package com.seven.movie.home.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.mvp.presenter.ColumnPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ColumnFragment_MembersInjector implements MembersInjector<ColumnFragment> {
    private final Provider<ColumnPresenter> mPresenterProvider;

    public ColumnFragment_MembersInjector(Provider<ColumnPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ColumnFragment> create(Provider<ColumnPresenter> provider) {
        return new ColumnFragment_MembersInjector(provider);
    }

    public void injectMembers(ColumnFragment columnFragment) {
        BaseFragment_MembersInjector.injectMPresenter(columnFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
