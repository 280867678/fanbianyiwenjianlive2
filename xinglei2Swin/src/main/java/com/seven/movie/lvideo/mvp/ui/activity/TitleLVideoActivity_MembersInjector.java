package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.TitleLVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class TitleLVideoActivity_MembersInjector implements MembersInjector<TitleLVideoActivity> {
    private final Provider<TitleLVideoPresenter> mPresenterProvider;

    public TitleLVideoActivity_MembersInjector(Provider<TitleLVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<TitleLVideoActivity> create(Provider<TitleLVideoPresenter> provider) {
        return new TitleLVideoActivity_MembersInjector(provider);
    }

    public void injectMembers(TitleLVideoActivity titleLVideoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(titleLVideoActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
