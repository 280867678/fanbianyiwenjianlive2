package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.WalletNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WalletNewActivity_MembersInjector implements MembersInjector<WalletNewActivity> {
    private final Provider<WalletNewPresenter> mPresenterProvider;

    public WalletNewActivity_MembersInjector(Provider<WalletNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WalletNewActivity> create(Provider<WalletNewPresenter> provider) {
        return new WalletNewActivity_MembersInjector(provider);
    }

    public void injectMembers(WalletNewActivity walletNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(walletNewActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
