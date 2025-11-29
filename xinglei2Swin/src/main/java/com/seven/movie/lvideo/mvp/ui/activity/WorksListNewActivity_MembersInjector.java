package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.WorksListNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WorksListNewActivity_MembersInjector implements MembersInjector<WorksListNewActivity> {
    private final Provider<WorksListNewPresenter> mPresenterProvider;

    public WorksListNewActivity_MembersInjector(Provider<WorksListNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WorksListNewActivity> create(Provider<WorksListNewPresenter> provider) {
        return new WorksListNewActivity_MembersInjector(provider);
    }

    public void injectMembers(WorksListNewActivity worksListNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(worksListNewActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
