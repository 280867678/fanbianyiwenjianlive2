package com.seven.movie.cachemovie.mvp.p065ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.cachemovie.mvp.ui.fragment.DownloadedFragment_MembersInjector */
/* loaded from: classes9.dex */
public final class DownloadedFragment_MembersInjector implements MembersInjector<DownloadedFragment> {
    private final Provider<DownloadedPresenter> mPresenterProvider;

    public DownloadedFragment_MembersInjector(Provider<DownloadedPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<DownloadedFragment> create(Provider<DownloadedPresenter> provider) {
        return new DownloadedFragment_MembersInjector(provider);
    }

    public void injectMembers(DownloadedFragment downloadedFragment) {
        BaseFragment_MembersInjector.injectMPresenter(downloadedFragment, this.mPresenterProvider.get());
    }
}
