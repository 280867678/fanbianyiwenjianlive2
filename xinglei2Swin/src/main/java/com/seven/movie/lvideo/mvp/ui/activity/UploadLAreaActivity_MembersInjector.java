package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.UploadLAreaPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class UploadLAreaActivity_MembersInjector implements MembersInjector<UploadLAreaActivity> {
    private final Provider<UploadLAreaPresenter> mPresenterProvider;

    public UploadLAreaActivity_MembersInjector(Provider<UploadLAreaPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadLAreaActivity> create(Provider<UploadLAreaPresenter> provider) {
        return new UploadLAreaActivity_MembersInjector(provider);
    }

    public void injectMembers(UploadLAreaActivity uploadLAreaActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadLAreaActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
