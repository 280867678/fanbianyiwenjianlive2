package com.seven.movie.player.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.player.mvp.presenter.LongVideoDetailPlayerPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LongVideoDetailPlayerActivity_MembersInjector implements MembersInjector<LongVideoDetailPlayerActivity> {
    private final Provider<LongVideoDetailPlayerPresenter> mPresenterProvider;

    public LongVideoDetailPlayerActivity_MembersInjector(Provider<LongVideoDetailPlayerPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LongVideoDetailPlayerActivity> create(Provider<LongVideoDetailPlayerPresenter> provider) {
        return new LongVideoDetailPlayerActivity_MembersInjector(provider);
    }

    public void injectMembers(LongVideoDetailPlayerActivity longVideoDetailPlayerActivity) {
        BaseActivity_MembersInjector.injectMPresenter(longVideoDetailPlayerActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
