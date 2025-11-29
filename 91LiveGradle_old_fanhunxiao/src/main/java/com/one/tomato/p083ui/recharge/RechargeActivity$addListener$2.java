package com.one.tomato.p083ui.recharge;

import android.content.Context;
import android.view.View;
import com.one.tomato.p083ui.income.IncomeActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeActivity$addListener$2 */
/* compiled from: RechargeActivity.kt */
public final class RechargeActivity$addListener$2 implements View.OnClickListener {
    final /* synthetic */ RechargeActivity this$0;

    RechargeActivity$addListener$2(RechargeActivity rechargeActivity) {
        this.this$0 = rechargeActivity;
    }

    public final void onClick(View view) {
        IncomeActivity.Companion companion = IncomeActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startActivity(context, 4);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
