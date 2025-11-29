package com.one.tomato.p083ui.recharge;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeActivity$addListener$3 */
/* compiled from: RechargeActivity.kt */
public final class RechargeActivity$addListener$3 implements View.OnClickListener {
    final /* synthetic */ RechargeActivity this$0;

    RechargeActivity$addListener$3(RechargeActivity rechargeActivity) {
        this.this$0 = rechargeActivity;
    }

    public final void onClick(View view) {
        Context context = this.this$0.getMContext();
        if (context != null) {
            RechargeRecordActivity.startActivity(context, 0);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
