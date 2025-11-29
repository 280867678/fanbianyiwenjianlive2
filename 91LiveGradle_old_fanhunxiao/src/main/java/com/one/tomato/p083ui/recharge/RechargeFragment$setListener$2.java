package com.one.tomato.p083ui.recharge;

import android.view.View;
import com.one.tomato.thirdpart.p082jc.JCRechargeUtil;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$setListener$2 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$setListener$2 implements View.OnClickListener {
    final /* synthetic */ RechargeFragment this$0;

    RechargeFragment$setListener$2(RechargeFragment rechargeFragment) {
        this.this$0 = rechargeFragment;
    }

    public final void onClick(View view) {
        JCRechargeUtil.startOrderList(this.this$0.getMContext());
    }
}
