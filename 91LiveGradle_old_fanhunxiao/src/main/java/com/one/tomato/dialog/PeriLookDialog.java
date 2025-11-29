package com.one.tomato.dialog;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import android.view.View;
import com.one.tomato.mvp.p080ui.vip.p081ui.VipActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PeriLookDialog.kt */
public final class PeriLookDialog extends CustomAlertDialog {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        if (r1 != 4) goto L_0x007b;
     */
    public PeriLookDialog(final Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        setBottomHorizontalLineVisible(false);
        setBottomVerticalLineVisible(false);
        setCanceledOnTouchOutside(true);
        int i = DBUtil.getSystemParam().buildingGirlThreshold;
        if (i != 0) {
            if (i == 1) {
                setTitle(AppUtil.getString(R.string.peri_moth_vip_title));
                setMessage(AppUtil.getString(R.string.peri_moth_vip_content));
            } else if (i == 2) {
                setTitle(AppUtil.getString(R.string.peri_quarterly_vip_title));
                setMessage(AppUtil.getString(R.string.peri_quarterly_vip_content));
            } else if (i == 3) {
                setTitle(AppUtil.getString(R.string.peri_half_vip_title));
                setMessage(AppUtil.getString(R.string.peri_half_vip_content));
            }
            setCancleButtonBackgroundDrable(ContextCompat.getDrawable(context, R.drawable.common_shape_solid_corner5_disable));
            setCancelButton(AppUtil.getString(R.string.post_need_pay_cancle), new View.OnClickListener(this) {
                /* class com.one.tomato.dialog.PeriLookDialog.View$OnClickListenerC23751 */
                final /* synthetic */ PeriLookDialog this$0;

                {
                    this.this$0 = r1;
                }

                public final void onClick(View view) {
                    this.this$0.dismiss();
                }
            });
            setConfirmButton(AppUtil.getString(R.string.up_subscribe_pay_now), new View.OnClickListener(this) {
                /* class com.one.tomato.dialog.PeriLookDialog.View$OnClickListenerC23762 */
                final /* synthetic */ PeriLookDialog this$0;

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
        setTitle(AppUtil.getString(R.string.peri_year_vip_title));
        setMessage(AppUtil.getString(R.string.peri_year_vip_content));
        setCancleButtonBackgroundDrable(ContextCompat.getDrawable(context, R.drawable.common_shape_solid_corner5_disable));
        setCancelButton(AppUtil.getString(R.string.post_need_pay_cancle), new View.OnClickListener(this) {
            /* class com.one.tomato.dialog.PeriLookDialog.View$OnClickListenerC23751 */
            final /* synthetic */ PeriLookDialog this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                this.this$0.dismiss();
            }
        });
        setConfirmButton(AppUtil.getString(R.string.up_subscribe_pay_now), new View.OnClickListener(this) {
            /* class com.one.tomato.dialog.PeriLookDialog.View$OnClickListenerC23762 */
            final /* synthetic */ PeriLookDialog this$0;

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
