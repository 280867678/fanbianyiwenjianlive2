package com.one.tomato.dialog;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.view.View;
import com.one.tomato.mvp.ui.vip.ui.VipActivity;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PeriReportDialog.kt */
/* loaded from: classes3.dex */
public final class PeriReportDialog extends CustomAlertDialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriReportDialog(final Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        setBottomHorizontalLineVisible(false);
        setBottomVerticalLineVisible(false);
        setCanceledOnTouchOutside(true);
        setMessage("解锁资源才可以举报");
        setTitle(AppUtil.getString(R.string.common_notify));
        setCancleButtonBackgroundDrable(ContextCompat.getDrawable(context, R.drawable.common_shape_solid_corner5_disable));
        setCancelButton(AppUtil.getString(R.string.post_need_pay_cancle), new View.OnClickListener() { // from class: com.one.tomato.dialog.PeriReportDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PeriReportDialog.this.dismiss();
            }
        });
        setConfirmButton(AppUtil.getString(R.string.peri_location_open), new View.OnClickListener() { // from class: com.one.tomato.dialog.PeriReportDialog.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipActivity.Companion.startActivity(context);
                PeriReportDialog.this.dismiss();
            }
        });
        show();
    }
}
