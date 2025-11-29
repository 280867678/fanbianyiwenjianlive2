package com.one.tomato.p083ui.recharge;

import com.one.tomato.adapter.RechargeTypeAdapter;
import com.one.tomato.entity.RechargeTypeAndMoney;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$initRechargeTypeAdapter$1 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$initRechargeTypeAdapter$1 implements RechargeTypeAdapter.RechargeTypeListener {
    final /* synthetic */ RechargeFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RechargeFragment$initRechargeTypeAdapter$1(RechargeFragment rechargeFragment) {
        this.this$0 = rechargeFragment;
    }

    @Override // com.one.tomato.adapter.RechargeTypeAdapter.RechargeTypeListener
    public void onItemClick(RechargeTypeAndMoney rechargeTypeAndMoney) {
        Intrinsics.checkParameterIsNotNull(rechargeTypeAndMoney, "itemData");
        this.this$0.notifyRechargeMoneyAdapter(rechargeTypeAndMoney);
    }
}
