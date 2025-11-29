package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.ScanLoginPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ScanLoginActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class ScanLoginActivity_MembersInjector implements MembersInjector<ScanLoginActivity> {
    private final Provider<ScanLoginPresenter> mPresenterProvider;

    public ScanLoginActivity_MembersInjector(Provider<ScanLoginPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ScanLoginActivity> create(Provider<ScanLoginPresenter> provider) {
        return new ScanLoginActivity_MembersInjector(provider);
    }

    public void injectMembers(ScanLoginActivity scanLoginActivity) {
        BaseActivity_MembersInjector.injectMPresenter(scanLoginActivity, this.mPresenterProvider.get());
    }
}
