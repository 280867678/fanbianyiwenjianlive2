package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.WorksListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.WorksListFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class WorksListFragment_MembersInjector implements MembersInjector<WorksListFragment> {
    private final Provider<WorksListPresenter> mPresenterProvider;

    public WorksListFragment_MembersInjector(Provider<WorksListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WorksListFragment> create(Provider<WorksListPresenter> provider) {
        return new WorksListFragment_MembersInjector(provider);
    }

    public void injectMembers(WorksListFragment worksListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(worksListFragment, this.mPresenterProvider.get());
    }
}
