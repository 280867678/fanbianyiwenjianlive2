package com.seven.movie.pay.mvp.ui.activity;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;

class WalletNewActivity$1 extends HOnClickListener {
    final /* synthetic */ WalletNewActivity this$0;

    WalletNewActivity$1(WalletNewActivity walletNewActivity) {
        this.this$0 = walletNewActivity;
    }

    public void onMultiClick(View view) {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_WITHDRAW_CHECK);
    }
}
