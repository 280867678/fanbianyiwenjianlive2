package com.seven.movie.cachemovie.mvp.p065ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.cachemovie.mvp.ui.fragment.DownloadingFragment_MembersInjector */
/* loaded from: classes9.dex */
public final class DownloadingFragment_MembersInjector implements MembersInjector<DownloadingFragment> {
    private final Provider<DownloadingPresenter> mPresenterProvider;

    public DownloadingFragment_MembersInjector(Provider<DownloadingPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<DownloadingFragment> create(Provider<DownloadingPresenter> provider) {
        return new DownloadingFragment_MembersInjector(provider);
    }

    public void injectMembers(DownloadingFragment downloadingFragment) {
        BaseFragment_MembersInjector.injectMPresenter(downloadingFragment, this.mPresenterProvider.get());
    }
}
