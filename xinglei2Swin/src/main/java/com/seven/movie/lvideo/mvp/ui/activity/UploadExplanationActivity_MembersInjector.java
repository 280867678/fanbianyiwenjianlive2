package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.UploadExplanationPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class UploadExplanationActivity_MembersInjector implements MembersInjector<UploadExplanationActivity> {
    private final Provider<UploadExplanationPresenter> mPresenterProvider;

    public UploadExplanationActivity_MembersInjector(Provider<UploadExplanationPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadExplanationActivity> create(Provider<UploadExplanationPresenter> provider) {
        return new UploadExplanationActivity_MembersInjector(provider);
    }

    public void injectMembers(UploadExplanationActivity uploadExplanationActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadExplanationActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
