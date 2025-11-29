package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.ShareQRPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ShareQRActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class ShareQRActivity_MembersInjector implements MembersInjector<ShareQRActivity> {
    private final Provider<ShareQRPresenter> mPresenterProvider;

    public ShareQRActivity_MembersInjector(Provider<ShareQRPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ShareQRActivity> create(Provider<ShareQRPresenter> provider) {
        return new ShareQRActivity_MembersInjector(provider);
    }

    public void injectMembers(ShareQRActivity shareQRActivity) {
        BaseActivity_MembersInjector.injectMPresenter(shareQRActivity, this.mPresenterProvider.get());
    }
}
