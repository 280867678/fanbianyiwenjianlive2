package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.WalletNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.WalletNewActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class WalletNewActivity_MembersInjector implements MembersInjector<WalletNewActivity> {
    private final Provider<WalletNewPresenter> mPresenterProvider;

    public WalletNewActivity_MembersInjector(Provider<WalletNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WalletNewActivity> create(Provider<WalletNewPresenter> provider) {
        return new WalletNewActivity_MembersInjector(provider);
    }

    public void injectMembers(WalletNewActivity walletNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(walletNewActivity, this.mPresenterProvider.get());
    }
}
