package com.one.tomato.p083ui.recharge;

import com.one.tomato.adapter.RechargeExGameAdapter;
import com.one.tomato.entity.RechargeExGame;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeExGameActivity$addListener$4 */
/* compiled from: RechargeExGameActivity.kt */
public final class RechargeExGameActivity$addListener$4 implements RechargeExGameAdapter.OnRechargeExTypeListener {
    final /* synthetic */ RechargeExGameActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RechargeExGameActivity$addListener$4(RechargeExGameActivity rechargeExGameActivity) {
        this.this$0 = rechargeExGameActivity;
    }

    @Override // com.one.tomato.adapter.RechargeExGameAdapter.OnRechargeExTypeListener
    public void onClickItem(RechargeExGame rechargeExGame, int i) {
        Intrinsics.checkParameterIsNotNull(rechargeExGame, "itemData");
        this.this$0.showRechargeExGameDialog(rechargeExGame, i);
    }
}
