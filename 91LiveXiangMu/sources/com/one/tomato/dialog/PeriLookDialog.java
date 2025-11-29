package com.one.tomato.dialog;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.view.View;
import com.one.tomato.mvp.ui.vip.ui.VipActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PeriLookDialog.kt */
/* loaded from: classes3.dex */
public final class PeriLookDialog extends CustomAlertDialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        if (r1 != 4) goto L_0x007b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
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
            setCancelButton(AppUtil.getString(R.string.post_need_pay_cancle), new View.OnClickListener() { // from class: com.one.tomato.dialog.PeriLookDialog.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PeriLookDialog.this.dismiss();
                }
            });
            setConfirmButton(AppUtil.getString(R.string.up_subscribe_pay_now), new View.OnClickListener() { // from class: com.one.tomato.dialog.PeriLookDialog.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VipActivity.Companion.startActivity(context);
                    PeriLookDialog.this.dismiss();
                }
            });
            show();
        }
        setTitle(AppUtil.getString(R.string.peri_year_vip_title));
        setMessage(AppUtil.getString(R.string.peri_year_vip_content));
        setCancleButtonBackgroundDrable(ContextCompat.getDrawable(context, R.drawable.common_shape_solid_corner5_disable));
        setCancelButton(AppUtil.getString(R.string.post_need_pay_cancle), new View.OnClickListener() { // from class: com.one.tomato.dialog.PeriLookDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PeriLookDialog.this.dismiss();
            }
        });
        setConfirmButton(AppUtil.getString(R.string.up_subscribe_pay_now), new View.OnClickListener() { // from class: com.one.tomato.dialog.PeriLookDialog.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipActivity.Companion.startActivity(context);
                PeriLookDialog.this.dismiss();
            }
        });
        show();
    }
}
