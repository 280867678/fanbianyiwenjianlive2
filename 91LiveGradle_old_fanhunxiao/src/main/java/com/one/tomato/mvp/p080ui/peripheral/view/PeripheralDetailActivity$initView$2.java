package com.one.tomato.mvp.p080ui.peripheral.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.dialog.PeriLookDialog;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ToastUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initView$2 */
/* compiled from: PeripheralDetailActivity.kt */
final class PeripheralDetailActivity$initView$2 implements View.OnClickListener {
    final /* synthetic */ PeripheralDetailActivity this$0;

    PeripheralDetailActivity$initView$2(PeripheralDetailActivity peripheralDetailActivity) {
        this.this$0 = peripheralDetailActivity;
    }

    public final void onClick(View view) {
        if (DBUtil.getSystemParam().buildingGirlThreshold == 5) {
            ToastUtil.showCenterToast("楼凤功能已暂时关闭");
            return;
        }
        Context context = this.this$0.getMContext();
        if (context != null) {
            new PeriLookDialog(context);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
