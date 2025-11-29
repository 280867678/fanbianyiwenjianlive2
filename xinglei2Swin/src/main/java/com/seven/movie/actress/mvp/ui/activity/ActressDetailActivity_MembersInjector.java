package com.seven.movie.actress.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.actress.mvp.presenter.ActressDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ActressDetailActivity_MembersInjector implements MembersInjector<ActressDetailActivity> {
    private final Provider<ActressDetailPresenter> mPresenterProvider;

    public ActressDetailActivity_MembersInjector(Provider<ActressDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ActressDetailActivity> create(Provider<ActressDetailPresenter> provider) {
        return new ActressDetailActivity_MembersInjector(provider);
    }

    public void injectMembers(ActressDetailActivity actressDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(actressDetailActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
