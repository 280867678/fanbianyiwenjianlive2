package com.one.tomato.p083ui.recharge;

import android.content.Context;
import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$rechargeConfirmDialog$1 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$rechargeConfirmDialog$1 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $dialog;
    final /* synthetic */ RechargeFragment this$0;

    RechargeFragment$rechargeConfirmDialog$1(RechargeFragment rechargeFragment, CustomAlertDialog customAlertDialog) {
        this.this$0 = rechargeFragment;
        this.$dialog = customAlertDialog;
    }

    public final void onClick(View view) {
        this.$dialog.dismiss();
        LoginActivity.Companion companion = LoginActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startActivity(context);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
