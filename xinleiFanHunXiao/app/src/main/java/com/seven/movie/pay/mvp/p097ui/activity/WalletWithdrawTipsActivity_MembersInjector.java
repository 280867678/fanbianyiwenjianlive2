package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.WalletWithdrawTipsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.WalletWithdrawTipsActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class WalletWithdrawTipsActivity_MembersInjector implements MembersInjector<WalletWithdrawTipsActivity> {
    private final Provider<WalletWithdrawTipsPresenter> mPresenterProvider;

    public WalletWithdrawTipsActivity_MembersInjector(Provider<WalletWithdrawTipsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WalletWithdrawTipsActivity> create(Provider<WalletWithdrawTipsPresenter> provider) {
        return new WalletWithdrawTipsActivity_MembersInjector(provider);
    }

    public void injectMembers(WalletWithdrawTipsActivity walletWithdrawTipsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(walletWithdrawTipsActivity, this.mPresenterProvider.get());
    }
}
