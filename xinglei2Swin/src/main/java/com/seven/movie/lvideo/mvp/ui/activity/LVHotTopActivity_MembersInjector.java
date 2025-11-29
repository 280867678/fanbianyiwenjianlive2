package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVHotTopPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LVHotTopActivity_MembersInjector implements MembersInjector<LVHotTopActivity> {
    private final Provider<LVHotTopPresenter> mPresenterProvider;

    public LVHotTopActivity_MembersInjector(Provider<LVHotTopPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVHotTopActivity> create(Provider<LVHotTopPresenter> provider) {
        return new LVHotTopActivity_MembersInjector(provider);
    }

    public void injectMembers(LVHotTopActivity lVHotTopActivity) {
        BaseActivity_MembersInjector.injectMPresenter(lVHotTopActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
