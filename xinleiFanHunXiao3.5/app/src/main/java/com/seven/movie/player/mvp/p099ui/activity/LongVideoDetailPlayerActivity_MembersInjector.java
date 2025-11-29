package com.seven.movie.player.mvp.p099ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.player.mvp.presenter.LongVideoDetailPlayerPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.player.mvp.ui.activity.LongVideoDetailPlayerActivity_MembersInjector */
/* loaded from: classes3.dex */
public final class LongVideoDetailPlayerActivity_MembersInjector implements MembersInjector<LongVideoDetailPlayerActivity> {
    private final Provider<LongVideoDetailPlayerPresenter> mPresenterProvider;

    public LongVideoDetailPlayerActivity_MembersInjector(Provider<LongVideoDetailPlayerPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LongVideoDetailPlayerActivity> create(Provider<LongVideoDetailPlayerPresenter> provider) {
        return new LongVideoDetailPlayerActivity_MembersInjector(provider);
    }

    public void injectMembers(LongVideoDetailPlayerActivity longVideoDetailPlayerActivity) {
        BaseActivity_MembersInjector.injectMPresenter(longVideoDetailPlayerActivity, this.mPresenterProvider.get());
    }
}
