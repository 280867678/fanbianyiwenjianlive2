package com.seven.movie.content.mvp.p075ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.content.mvp.presenter.VideoCollectPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.content.mvp.ui.fragment.VideoCollectFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class VideoCollectFragment_MembersInjector implements MembersInjector<VideoCollectFragment> {
    private final Provider<VideoCollectPresenter> mPresenterProvider;

    public VideoCollectFragment_MembersInjector(Provider<VideoCollectPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VideoCollectFragment> create(Provider<VideoCollectPresenter> provider) {
        return new VideoCollectFragment_MembersInjector(provider);
    }

    public void injectMembers(VideoCollectFragment videoCollectFragment) {
        BaseFragment_MembersInjector.injectMPresenter(videoCollectFragment, this.mPresenterProvider.get());
    }
}
