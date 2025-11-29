package com.one.tomato.mvp.p080ui.peripheral.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.dialog.PeriReportDialog;
import com.one.tomato.entity.PeriDetailBean;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ToastUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initView$1 */
/* compiled from: PeripheralDetailActivity.kt */
final class PeripheralDetailActivity$initView$1 implements View.OnClickListener {
    final /* synthetic */ PeripheralDetailActivity this$0;

    PeripheralDetailActivity$initView$1(PeripheralDetailActivity peripheralDetailActivity) {
        this.this$0 = peripheralDetailActivity;
    }

    public final void onClick(View view) {
        String str;
        int i = DBUtil.getSystemParam().buildingGirlThreshold;
        if (i == 5) {
            ToastUtil.showCenterToast("楼凤功能已暂时关闭");
        } else if (this.this$0.transferVip() >= i) {
            Context context = this.this$0.getMContext();
            PeriDetailBean periDetailBean = this.this$0.periDetailBean;
            if (periDetailBean == null || (str = periDetailBean.getUid()) == null) {
                str = "";
            }
            PostAndMemberReportActivity.startActivity(context, "peri", str);
        } else {
            Context context2 = this.this$0.getMContext();
            if (context2 != null) {
                new PeriReportDialog(context2);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
    }
}
