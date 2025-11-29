package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.UploadVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class UploadVideoFragment_MembersInjector implements MembersInjector<UploadVideoFragment> {
    private final Provider<UploadVideoPresenter> mPresenterProvider;

    public UploadVideoFragment_MembersInjector(Provider<UploadVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadVideoFragment> create(Provider<UploadVideoPresenter> provider) {
        return new UploadVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(UploadVideoFragment uploadVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(uploadVideoFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
