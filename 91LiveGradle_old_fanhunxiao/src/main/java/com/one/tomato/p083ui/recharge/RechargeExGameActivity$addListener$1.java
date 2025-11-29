package com.one.tomato.p083ui.recharge;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeExGameActivity$addListener$1 */
/* compiled from: RechargeExGameActivity.kt */
public final class RechargeExGameActivity$addListener$1 implements View.OnClickListener {
    final /* synthetic */ RechargeExGameActivity this$0;

    RechargeExGameActivity$addListener$1(RechargeExGameActivity rechargeExGameActivity) {
        this.this$0 = rechargeExGameActivity;
    }

    public final void onClick(View view) {
        Context context = this.this$0.getMContext();
        if (context != null) {
            RechargeRecordActivity.startActivity(context, 1);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
