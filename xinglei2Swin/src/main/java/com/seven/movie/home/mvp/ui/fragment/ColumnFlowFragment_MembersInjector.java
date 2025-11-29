package com.seven.movie.home.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.mvp.presenter.ColumnFlowPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ColumnFlowFragment_MembersInjector implements MembersInjector<ColumnFlowFragment> {
    private final Provider<ColumnFlowPresenter> mPresenterProvider;

    public ColumnFlowFragment_MembersInjector(Provider<ColumnFlowPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ColumnFlowFragment> create(Provider<ColumnFlowPresenter> provider) {
        return new ColumnFlowFragment_MembersInjector(provider);
    }

    public void injectMembers(ColumnFlowFragment columnFlowFragment) {
        BaseFragment_MembersInjector.injectMPresenter(columnFlowFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
