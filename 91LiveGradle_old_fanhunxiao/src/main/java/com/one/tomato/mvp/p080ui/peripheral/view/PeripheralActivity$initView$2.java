package com.one.tomato.mvp.p080ui.peripheral.view;

import android.view.View;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralActivity$initView$2 */
/* compiled from: PeripheralActivity.kt */
final class PeripheralActivity$initView$2 implements View.OnClickListener {
    final /* synthetic */ PeripheralActivity this$0;

    PeripheralActivity$initView$2(PeripheralActivity peripheralActivity) {
        this.this$0 = peripheralActivity;
    }

    public final void onClick(View view) {
        CityChooseActivity.Companion.startActivity(this.this$0, 111);
    }
}
