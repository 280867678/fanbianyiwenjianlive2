package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LevelCenterActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class LevelCenterActivity_MembersInjector implements MembersInjector<LevelCenterActivity> {
    private final Provider<LevelCenterPresenter> mPresenterProvider;

    public LevelCenterActivity_MembersInjector(Provider<LevelCenterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LevelCenterActivity> create(Provider<LevelCenterPresenter> provider) {
        return new LevelCenterActivity_MembersInjector(provider);
    }

    public void injectMembers(LevelCenterActivity levelCenterActivity) {
        BaseActivity_MembersInjector.injectMPresenter(levelCenterActivity, this.mPresenterProvider.get());
    }
}
