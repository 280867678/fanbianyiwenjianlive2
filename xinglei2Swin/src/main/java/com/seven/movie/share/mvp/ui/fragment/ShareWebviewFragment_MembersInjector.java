package com.seven.movie.share.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.share.mvp.presenter.ShareWebviewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ShareWebviewFragment_MembersInjector implements MembersInjector<ShareWebviewFragment> {
    private final Provider<ShareWebviewPresenter> mPresenterProvider;

    public ShareWebviewFragment_MembersInjector(Provider<ShareWebviewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ShareWebviewFragment> create(Provider<ShareWebviewPresenter> provider) {
        return new ShareWebviewFragment_MembersInjector(provider);
    }

    public void injectMembers(ShareWebviewFragment shareWebviewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(shareWebviewFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
