package com.seven.movie.pay.mvp.ui.activity;

import com.seven.movie.pay.mvp.presenter.WalletNewPresenter;

class WalletNewActivity$2 implements Runnable {
    final /* synthetic */ WalletNewActivity this$0;

    WalletNewActivity$2(WalletNewActivity walletNewActivity) {
        this.this$0 = walletNewActivity;
    }

    public void run() {
        ((WalletNewPresenter) WalletNewActivity.access$000(this.this$0)).getBalanceInfo(false);
    }
}
