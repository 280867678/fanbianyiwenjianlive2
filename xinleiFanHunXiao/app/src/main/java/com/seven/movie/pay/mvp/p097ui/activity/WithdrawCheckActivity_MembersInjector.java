package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.WithdrawCheckPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.WithdrawCheckActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class WithdrawCheckActivity_MembersInjector implements MembersInjector<WithdrawCheckActivity> {
    private final Provider<WithdrawCheckPresenter> mPresenterProvider;

    public WithdrawCheckActivity_MembersInjector(Provider<WithdrawCheckPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WithdrawCheckActivity> create(Provider<WithdrawCheckPresenter> provider) {
        return new WithdrawCheckActivity_MembersInjector(provider);
    }

    public void injectMembers(WithdrawCheckActivity withdrawCheckActivity) {
        BaseActivity_MembersInjector.injectMPresenter(withdrawCheckActivity, this.mPresenterProvider.get());
    }
}
