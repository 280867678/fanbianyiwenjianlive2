package com.one.tomato.p083ui.income;

import android.content.Context;
import android.view.View;
import com.one.tomato.p083ui.income.IncomeActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.IncomeCenterActivity$setListener$5 */
/* compiled from: IncomeCenterActivity.kt */
public final class IncomeCenterActivity$setListener$5 implements View.OnClickListener {
    final /* synthetic */ IncomeCenterActivity this$0;

    IncomeCenterActivity$setListener$5(IncomeCenterActivity incomeCenterActivity) {
        this.this$0 = incomeCenterActivity;
    }

    public final void onClick(View view) {
        IncomeActivity.Companion companion = IncomeActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startActivity(context, 2);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
