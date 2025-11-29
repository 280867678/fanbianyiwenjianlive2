package com.seven.movie.uploadfilm.mvp.p111ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPcPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.uploadfilm.mvp.ui.activity.UploadTipsPcActivity_MembersInjector */
/* loaded from: classes5.dex */
public final class UploadTipsPcActivity_MembersInjector implements MembersInjector<UploadTipsPcActivity> {
    private final Provider<UploadTipsPcPresenter> mPresenterProvider;

    public UploadTipsPcActivity_MembersInjector(Provider<UploadTipsPcPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadTipsPcActivity> create(Provider<UploadTipsPcPresenter> provider) {
        return new UploadTipsPcActivity_MembersInjector(provider);
    }

    public void injectMembers(UploadTipsPcActivity uploadTipsPcActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadTipsPcActivity, this.mPresenterProvider.get());
    }
}
