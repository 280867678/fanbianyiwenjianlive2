package com.one.tomato.dialog;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import android.view.View;
import com.one.tomato.mvp.p080ui.vip.p081ui.VipActivity;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PeriReportDialog.kt */
public final class PeriReportDialog extends CustomAlertDialog {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PeriReportDialog(final Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        setBottomHorizontalLineVisible(false);
        setBottomVerticalLineVisible(false);
        setCanceledOnTouchOutside(true);
        setMessage("解锁资源才可以举报");
        setTitle(AppUtil.getString(R.string.common_notify));
        setCancleButtonBackgroundDrable(ContextCompat.getDrawable(context, R.drawable.common_shape_solid_corner5_disable));
        setCancelButton(AppUtil.getString(R.string.post_need_pay_cancle), new View.OnClickListener(this) {
            /* class com.one.tomato.dialog.PeriReportDialog.View$OnClickListenerC23771 */
            final /* synthetic */ PeriReportDialog this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                this.this$0.dismiss();
            }
        });
        setConfirmButton(AppUtil.getString(R.string.peri_location_open), new View.OnClickListener(this) {
            /* class com.one.tomato.dialog.PeriReportDialog.View$OnClickListenerC23782 */
            final /* synthetic */ PeriReportDialog this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                VipActivity.Companion.startActivity(context);
                this.this$0.dismiss();
            }
        });
        show();
    }
}
