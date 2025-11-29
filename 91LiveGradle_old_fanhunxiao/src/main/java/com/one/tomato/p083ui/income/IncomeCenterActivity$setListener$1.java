package com.one.tomato.p083ui.income;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.IncomeCenterActivity$setListener$1 */
/* compiled from: IncomeCenterActivity.kt */
public final class IncomeCenterActivity$setListener$1 implements View.OnClickListener {
    final /* synthetic */ IncomeCenterActivity this$0;

    IncomeCenterActivity$setListener$1(IncomeCenterActivity incomeCenterActivity) {
        this.this$0 = incomeCenterActivity;
    }

    public final void onClick(View view) {
        Context context = this.this$0.getMContext();
        if (context != null) {
            CashListActivity.startActivity(context, 0);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
