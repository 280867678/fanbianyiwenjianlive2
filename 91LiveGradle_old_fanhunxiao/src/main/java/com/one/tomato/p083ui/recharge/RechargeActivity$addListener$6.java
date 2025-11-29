package com.one.tomato.p083ui.recharge;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeActivity$addListener$6 */
/* compiled from: RechargeActivity.kt */
public final class RechargeActivity$addListener$6 implements View.OnClickListener {
    final /* synthetic */ RechargeActivity this$0;

    RechargeActivity$addListener$6(RechargeActivity rechargeActivity) {
        this.this$0 = rechargeActivity;
    }

    public final void onClick(View view) {
        RechargeFragment rechargeFragment = this.this$0.getRechargeFragment();
        if (rechargeFragment != null) {
            rechargeFragment.rechargeConfirmDialog();
        }
    }
}
