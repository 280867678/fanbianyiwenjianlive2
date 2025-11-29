package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.UploadVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.UploadVideoFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class UploadVideoFragment_MembersInjector implements MembersInjector<UploadVideoFragment> {
    private final Provider<UploadVideoPresenter> mPresenterProvider;

    public UploadVideoFragment_MembersInjector(Provider<UploadVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadVideoFragment> create(Provider<UploadVideoPresenter> provider) {
        return new UploadVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(UploadVideoFragment uploadVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(uploadVideoFragment, this.mPresenterProvider.get());
    }
}
