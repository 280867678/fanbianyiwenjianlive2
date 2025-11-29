package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$showRechargeFailDialog$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$showRechargeFailDialog$1 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $tipDialog;

    VipActivity$showRechargeFailDialog$1(CustomAlertDialog customAlertDialog) {
        this.$tipDialog = customAlertDialog;
    }

    public final void onClick(View view) {
        this.$tipDialog.dismiss();
    }
}
