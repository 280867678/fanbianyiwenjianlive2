package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.PaymentDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.PaymentDetailActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class PaymentDetailActivity_MembersInjector implements MembersInjector<PaymentDetailActivity> {
    private final Provider<PaymentDetailPresenter> mPresenterProvider;

    public PaymentDetailActivity_MembersInjector(Provider<PaymentDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PaymentDetailActivity> create(Provider<PaymentDetailPresenter> provider) {
        return new PaymentDetailActivity_MembersInjector(provider);
    }

    public void injectMembers(PaymentDetailActivity paymentDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(paymentDetailActivity, this.mPresenterProvider.get());
    }
}
