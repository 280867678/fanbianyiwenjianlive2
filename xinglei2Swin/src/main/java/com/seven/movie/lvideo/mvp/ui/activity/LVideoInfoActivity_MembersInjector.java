package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVideoInfoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LVideoInfoActivity_MembersInjector implements MembersInjector<LVideoInfoActivity> {
    private final Provider<LVideoInfoPresenter> mPresenterProvider;

    public LVideoInfoActivity_MembersInjector(Provider<LVideoInfoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVideoInfoActivity> create(Provider<LVideoInfoPresenter> provider) {
        return new LVideoInfoActivity_MembersInjector(provider);
    }

    public void injectMembers(LVideoInfoActivity lVideoInfoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(lVideoInfoActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
