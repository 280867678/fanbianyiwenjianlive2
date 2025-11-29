package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.VideoCutPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VideoCutActivity_MembersInjector implements MembersInjector<VideoCutActivity> {
    private final Provider<VideoCutPresenter> mPresenterProvider;

    public VideoCutActivity_MembersInjector(Provider<VideoCutPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VideoCutActivity> create(Provider<VideoCutPresenter> provider) {
        return new VideoCutActivity_MembersInjector(provider);
    }

    public void injectMembers(VideoCutActivity videoCutActivity) {
        BaseActivity_MembersInjector.injectMPresenter(videoCutActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
