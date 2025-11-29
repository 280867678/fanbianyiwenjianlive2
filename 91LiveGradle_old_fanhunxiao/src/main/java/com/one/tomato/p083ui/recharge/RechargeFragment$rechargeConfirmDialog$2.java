package com.one.tomato.p083ui.recharge;

import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$rechargeConfirmDialog$2 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$rechargeConfirmDialog$2 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $dialog;
    final /* synthetic */ RechargeFragment this$0;

    RechargeFragment$rechargeConfirmDialog$2(RechargeFragment rechargeFragment, CustomAlertDialog customAlertDialog) {
        this.this$0 = rechargeFragment;
        this.$dialog = customAlertDialog;
    }

    public final void onClick(View view) {
        this.$dialog.dismiss();
        this.this$0.startRecharge();
    }
}
