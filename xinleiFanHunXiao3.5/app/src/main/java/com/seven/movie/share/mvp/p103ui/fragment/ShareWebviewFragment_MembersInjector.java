package com.seven.movie.share.mvp.p103ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.share.mvp.presenter.ShareWebviewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment_MembersInjector */
/* loaded from: classes3.dex */
public final class ShareWebviewFragment_MembersInjector implements MembersInjector<ShareWebviewFragment> {
    private final Provider<ShareWebviewPresenter> mPresenterProvider;

    public ShareWebviewFragment_MembersInjector(Provider<ShareWebviewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ShareWebviewFragment> create(Provider<ShareWebviewPresenter> provider) {
        return new ShareWebviewFragment_MembersInjector(provider);
    }

    public void injectMembers(ShareWebviewFragment shareWebviewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(shareWebviewFragment, this.mPresenterProvider.get());
    }
}
