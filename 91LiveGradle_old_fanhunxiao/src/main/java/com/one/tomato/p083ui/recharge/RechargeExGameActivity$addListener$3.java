package com.one.tomato.p083ui.recharge;

import android.content.Context;
import android.view.View;
import com.one.tomato.p083ui.recharge.RechargeActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeExGameActivity$addListener$3 */
/* compiled from: RechargeExGameActivity.kt */
public final class RechargeExGameActivity$addListener$3 implements View.OnClickListener {
    final /* synthetic */ RechargeExGameActivity this$0;

    RechargeExGameActivity$addListener$3(RechargeExGameActivity rechargeExGameActivity) {
        this.this$0 = rechargeExGameActivity;
    }

    public final void onClick(View view) {
        RechargeActivity.Companion companion = RechargeActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startActivity(context);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
