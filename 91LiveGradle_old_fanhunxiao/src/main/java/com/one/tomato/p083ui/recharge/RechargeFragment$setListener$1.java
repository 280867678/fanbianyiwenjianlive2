package com.one.tomato.p083ui.recharge;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$setListener$1 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$setListener$1 implements View.OnClickListener {
    final /* synthetic */ RechargeFragment this$0;

    RechargeFragment$setListener$1(RechargeFragment rechargeFragment) {
        this.this$0 = rechargeFragment;
    }

    public final void onClick(View view) {
        this.this$0.requestRechargeTypeAndMoneyList();
    }
}
