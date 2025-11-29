package com.seven.movie.uploadfilm.mvp.p111ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.uploadfilm.mvp.ui.activity.UploadTipsActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class UploadTipsActivity_MembersInjector implements MembersInjector<UploadTipsActivity> {
    private final Provider<UploadTipsPresenter> mPresenterProvider;

    public UploadTipsActivity_MembersInjector(Provider<UploadTipsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadTipsActivity> create(Provider<UploadTipsPresenter> provider) {
        return new UploadTipsActivity_MembersInjector(provider);
    }

    public void injectMembers(UploadTipsActivity uploadTipsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadTipsActivity, this.mPresenterProvider.get());
    }
}
