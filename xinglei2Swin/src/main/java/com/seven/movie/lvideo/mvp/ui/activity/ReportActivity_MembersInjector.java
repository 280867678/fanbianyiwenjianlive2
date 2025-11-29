package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.ReportPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ReportActivity_MembersInjector implements MembersInjector<ReportActivity> {
    private final Provider<ReportPresenter> mPresenterProvider;

    public ReportActivity_MembersInjector(Provider<ReportPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ReportActivity> create(Provider<ReportPresenter> provider) {
        return new ReportActivity_MembersInjector(provider);
    }

    public void injectMembers(ReportActivity reportActivity) {
        BaseActivity_MembersInjector.injectMPresenter(reportActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
