package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.ScanIdentifyCardPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ScanIdentifyCardActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class ScanIdentifyCardActivity_MembersInjector implements MembersInjector<ScanIdentifyCardActivity> {
    private final Provider<ScanIdentifyCardPresenter> mPresenterProvider;

    public ScanIdentifyCardActivity_MembersInjector(Provider<ScanIdentifyCardPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ScanIdentifyCardActivity> create(Provider<ScanIdentifyCardPresenter> provider) {
        return new ScanIdentifyCardActivity_MembersInjector(provider);
    }

    public void injectMembers(ScanIdentifyCardActivity scanIdentifyCardActivity) {
        BaseActivity_MembersInjector.injectMPresenter(scanIdentifyCardActivity, this.mPresenterProvider.get());
    }
}
