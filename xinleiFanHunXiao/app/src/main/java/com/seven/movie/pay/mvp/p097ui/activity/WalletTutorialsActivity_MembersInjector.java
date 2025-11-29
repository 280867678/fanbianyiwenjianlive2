package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.WalletTutorialsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.WalletTutorialsActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class WalletTutorialsActivity_MembersInjector implements MembersInjector<WalletTutorialsActivity> {
    private final Provider<WalletTutorialsPresenter> mPresenterProvider;

    public WalletTutorialsActivity_MembersInjector(Provider<WalletTutorialsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WalletTutorialsActivity> create(Provider<WalletTutorialsPresenter> provider) {
        return new WalletTutorialsActivity_MembersInjector(provider);
    }

    public void injectMembers(WalletTutorialsActivity walletTutorialsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(walletTutorialsActivity, this.mPresenterProvider.get());
    }
}
