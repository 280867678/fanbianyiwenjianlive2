package com.one.tomato.p083ui.recharge;

import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$showRechargeFailDialog$1 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$showRechargeFailDialog$1 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $tipDialog;

    RechargeFragment$showRechargeFailDialog$1(CustomAlertDialog customAlertDialog) {
        this.$tipDialog = customAlertDialog;
    }

    public final void onClick(View view) {
        this.$tipDialog.dismiss();
    }
}
