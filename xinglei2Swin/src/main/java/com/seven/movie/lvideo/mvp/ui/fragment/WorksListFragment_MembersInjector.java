package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.WorksListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WorksListFragment_MembersInjector implements MembersInjector<WorksListFragment> {
    private final Provider<WorksListPresenter> mPresenterProvider;

    public WorksListFragment_MembersInjector(Provider<WorksListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WorksListFragment> create(Provider<WorksListPresenter> provider) {
        return new WorksListFragment_MembersInjector(provider);
    }

    public void injectMembers(WorksListFragment worksListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(worksListFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
