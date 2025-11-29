package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class UploadLVideoActivity_MembersInjector implements MembersInjector<UploadLVideoActivity> {
    private final Provider<UploadLVideoPresenter> mPresenterProvider;

    public UploadLVideoActivity_MembersInjector(Provider<UploadLVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadLVideoActivity> create(Provider<UploadLVideoPresenter> provider) {
        return new UploadLVideoActivity_MembersInjector(provider);
    }

    public void injectMembers(UploadLVideoActivity uploadLVideoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadLVideoActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
