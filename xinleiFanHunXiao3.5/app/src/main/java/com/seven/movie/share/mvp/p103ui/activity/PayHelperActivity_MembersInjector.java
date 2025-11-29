package com.seven.movie.share.mvp.p103ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.share.mvp.presenter.PayHelperPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.share.mvp.ui.activity.PayHelperActivity_MembersInjector */
/* loaded from: classes3.dex */
public final class PayHelperActivity_MembersInjector implements MembersInjector<PayHelperActivity> {
    private final Provider<PayHelperPresenter> mPresenterProvider;

    public PayHelperActivity_MembersInjector(Provider<PayHelperPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PayHelperActivity> create(Provider<PayHelperPresenter> provider) {
        return new PayHelperActivity_MembersInjector(provider);
    }

    public void injectMembers(PayHelperActivity payHelperActivity) {
        BaseActivity_MembersInjector.injectMPresenter(payHelperActivity, this.mPresenterProvider.get());
    }
}
