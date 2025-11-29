package com.one.tomato.mvp.p080ui.peripheral.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralActivity$initView$1 */
/* compiled from: PeripheralActivity.kt */
final class PeripheralActivity$initView$1 implements View.OnClickListener {
    final /* synthetic */ PeripheralActivity this$0;

    PeripheralActivity$initView$1(PeripheralActivity peripheralActivity) {
        this.this$0 = peripheralActivity;
    }

    public final void onClick(View view) {
        Intent intent = new Intent(this.this$0.getMContext(), PeriCollectActivity.class);
        Context context = this.this$0.getMContext();
        if (context != null) {
            context.startActivity(intent);
        }
    }
}
