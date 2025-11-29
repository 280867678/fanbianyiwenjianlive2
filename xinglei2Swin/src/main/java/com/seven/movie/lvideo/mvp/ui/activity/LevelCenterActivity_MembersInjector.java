package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LevelCenterActivity_MembersInjector implements MembersInjector<LevelCenterActivity> {
    private final Provider<LevelCenterPresenter> mPresenterProvider;

    public LevelCenterActivity_MembersInjector(Provider<LevelCenterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LevelCenterActivity> create(Provider<LevelCenterPresenter> provider) {
        return new LevelCenterActivity_MembersInjector(provider);
    }

    public void injectMembers(LevelCenterActivity levelCenterActivity) {
        BaseActivity_MembersInjector.injectMPresenter(levelCenterActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
