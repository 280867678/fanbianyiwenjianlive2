package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.VideoCutPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class VideoCutActivity_MembersInjector implements MembersInjector<VideoCutActivity> {
    private final Provider<VideoCutPresenter> mPresenterProvider;

    public VideoCutActivity_MembersInjector(Provider<VideoCutPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VideoCutActivity> create(Provider<VideoCutPresenter> provider) {
        return new VideoCutActivity_MembersInjector(provider);
    }

    public void injectMembers(VideoCutActivity videoCutActivity) {
        BaseActivity_MembersInjector.injectMPresenter(videoCutActivity, this.mPresenterProvider.get());
    }
}
