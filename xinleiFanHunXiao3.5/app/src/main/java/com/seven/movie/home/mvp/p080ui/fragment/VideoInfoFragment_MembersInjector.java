package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.VideoInfoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.VideoInfoFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class VideoInfoFragment_MembersInjector implements MembersInjector<VideoInfoFragment> {
    private final Provider<VideoInfoPresenter> mPresenterProvider;

    public VideoInfoFragment_MembersInjector(Provider<VideoInfoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VideoInfoFragment> create(Provider<VideoInfoPresenter> provider) {
        return new VideoInfoFragment_MembersInjector(provider);
    }

    public void injectMembers(VideoInfoFragment videoInfoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(videoInfoFragment, this.mPresenterProvider.get());
    }
}
