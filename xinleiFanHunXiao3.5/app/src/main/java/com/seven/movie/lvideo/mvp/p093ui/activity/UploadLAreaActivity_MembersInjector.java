package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.UploadLAreaPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UploadLAreaActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class UploadLAreaActivity_MembersInjector implements MembersInjector<UploadLAreaActivity> {
    private final Provider<UploadLAreaPresenter> mPresenterProvider;

    public UploadLAreaActivity_MembersInjector(Provider<UploadLAreaPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadLAreaActivity> create(Provider<UploadLAreaPresenter> provider) {
        return new UploadLAreaActivity_MembersInjector(provider);
    }

    public void injectMembers(UploadLAreaActivity uploadLAreaActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadLAreaActivity, this.mPresenterProvider.get());
    }
}
