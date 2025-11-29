package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.fragment.app.FragmentManager;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class WarnDialog extends BaseDialogFragment {
    public static final String BAN_TIP = "BAN_TIP";
    private static final String CONTENT_KEY = "CONTENT_KEY";
    public static final String FROZEN_TIP = "FROZEN_TIP";
    public static final String OPERATION_AUTHORITY = "OPERATION_AUTHORITY";
    public static final String REPORT_ML_TIP = "REPORT_ML_TIP";
    public static final String REPORT_TIP = "REPORT_TIP";
    public static final String STOP_WARN_TIP = "STOP_WARN_TIP";
    private static final String TIP_KEY = "TIP_KEY";
    public static final String TRANSLATION_TIP = "TRANSLATION_TIP";
    public static final String WARN_TIP = "WARN_TIP";
    public static final String YY_LINK_APPLY = "YY_LINK_APPLY";
    private OnClickListener listener;

    public static WarnDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(TIP_KEY, str);
        str = new WarnDialog();
        str.setArguments(bundle);
        return str;
    }

    public static WarnDialog newInstance(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(TIP_KEY, str);
        bundle.putString(CONTENT_KEY, str2);
        str = new WarnDialog();
        str.setArguments(bundle);
        return str;
    }

    public static WarnDialog newInstance(String str, OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        bundle.putString(TIP_KEY, str);
        str = new WarnDialog();
        str.setListener(onClickListener);
        str.setArguments(bundle);
        return str;
    }

    public int getLayoutRes() {
        return R.layout.fq_chat_tip_dialog;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initView(android.view.View r7) {
        /*
        r6 = this;
        r0 = com.slzhibo.library.R.id.tv_title;
        r0 = r7.findViewById(r0);
        r0 = (android.widget.TextView) r0;
        r1 = com.slzhibo.library.R.id.tv_tips;
        r1 = r7.findViewById(r1);
        r1 = (android.widget.TextView) r1;
        r2 = com.slzhibo.library.R.id.tv_sure;
        r7 = r7.findViewById(r2);
        r7 = (android.widget.TextView) r7;
        r2 = "TIP_KEY";
        r2 = r6.getArgumentsString(r2);
        r3 = r6.mContext;
        r4 = com.slzhibo.library.R.color.fq_text_gray;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r1.setTextColor(r3);
        r3 = r2.hashCode();
        r4 = 3;
        switch(r3) {
            case -1877212432: goto L_0x0083;
            case -460174899: goto L_0x0079;
            case 381543467: goto L_0x006f;
            case 536495942: goto L_0x0064;
            case 928205355: goto L_0x005a;
            case 1281379138: goto L_0x0050;
            case 1805920860: goto L_0x0046;
            case 1919174984: goto L_0x003c;
            case 1980849887: goto L_0x0032;
            default: goto L_0x0031;
        };
    L_0x0031:
        goto L_0x008d;
    L_0x0032:
        r3 = "STOP_WARN_TIP";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x003a:
        r2 = 2;
        goto L_0x008e;
    L_0x003c:
        r3 = "YY_LINK_APPLY";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x0044:
        r2 = 7;
        goto L_0x008e;
    L_0x0046:
        r3 = "FROZEN_TIP";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x004e:
        r2 = 3;
        goto L_0x008e;
    L_0x0050:
        r3 = "WARN_TIP";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x0058:
        r2 = 1;
        goto L_0x008e;
    L_0x005a:
        r3 = "OPERATION_AUTHORITY";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x0062:
        r2 = 6;
        goto L_0x008e;
    L_0x0064:
        r3 = "REPORT_ML_TIP";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x006c:
        r2 = 8;
        goto L_0x008e;
    L_0x006f:
        r3 = "BAN_TIP";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x0077:
        r2 = 0;
        goto L_0x008e;
    L_0x0079:
        r3 = "TRANSLATION_TIP";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x0081:
        r2 = 4;
        goto L_0x008e;
    L_0x0083:
        r3 = "REPORT_TIP";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x008d;
    L_0x008b:
        r2 = 5;
        goto L_0x008e;
    L_0x008d:
        r2 = -1;
    L_0x008e:
        r3 = "CONTENT_KEY";
        switch(r2) {
            case 0: goto L_0x0138;
            case 1: goto L_0x0125;
            case 2: goto L_0x0112;
            case 3: goto L_0x00ff;
            case 4: goto L_0x00ee;
            case 5: goto L_0x00db;
            case 6: goto L_0x00c8;
            case 7: goto L_0x00a8;
            case 8: goto L_0x0094;
            default: goto L_0x0093;
        };
    L_0x0093:
        return;
    L_0x0094:
        r2 = com.slzhibo.library.R.string.fq_ml_report_success_tips;
        r2 = r6.getString(r2);
        r3 = com.slzhibo.library.R.string.fq_report_live_success_tips;
        r3 = r6.getString(r3);
        r4 = com.slzhibo.library.R.string.fq_btn_sure;
        r4 = r6.getString(r4);
        goto L_0x014a;
    L_0x00a8:
        r2 = r6.mContext;
        r5 = com.slzhibo.library.R.color.fq_text_black;
        r2 = androidx.core.content.ContextCompat.getColor(r2, r5);
        r1.setTextColor(r2);
        r1.setGravity(r4);
        r2 = com.slzhibo.library.R.string.fq_yy_call_link_condition_tips;
        r2 = r6.getString(r2);
        r3 = r6.getArgumentsString(r3);
        r4 = com.slzhibo.library.R.string.fq_know;
        r4 = r6.getString(r4);
        goto L_0x014a;
    L_0x00c8:
        r2 = com.slzhibo.library.R.string.fq_no_operation_authority;
        r2 = r6.getString(r2);
        r3 = com.slzhibo.library.R.string.fq_no_operation_authority_tips;
        r3 = r6.getString(r3);
        r4 = com.slzhibo.library.R.string.fq_know;
        r4 = r6.getString(r4);
        goto L_0x014a;
    L_0x00db:
        r2 = com.slzhibo.library.R.string.fq_report_live_success_title;
        r2 = r6.getString(r2);
        r3 = com.slzhibo.library.R.string.fq_report_live_success_tips;
        r3 = r6.getString(r3);
        r4 = com.slzhibo.library.R.string.fq_btn_sure;
        r4 = r6.getString(r4);
        goto L_0x014a;
    L_0x00ee:
        r2 = com.slzhibo.library.R.string.fq_tip;
        r2 = r6.getString(r2);
        r3 = r6.getArgumentsString(r3);
        r4 = com.slzhibo.library.R.string.fq_know;
        r4 = r6.getString(r4);
        goto L_0x014a;
    L_0x00ff:
        r2 = com.slzhibo.library.R.string.fq_frozen_tip;
        r2 = r6.getString(r2);
        r3 = com.slzhibo.library.R.string.fq_frozen_content;
        r3 = r6.getString(r3);
        r4 = com.slzhibo.library.R.string.fq_btn_sure;
        r4 = r6.getString(r4);
        goto L_0x014a;
    L_0x0112:
        r2 = com.slzhibo.library.R.string.fq_back_out_warn;
        r2 = r6.getString(r2);
        r3 = com.slzhibo.library.R.string.fq_back_out_warn_content;
        r3 = r6.getString(r3);
        r4 = com.slzhibo.library.R.string.fq_know;
        r4 = r6.getString(r4);
        goto L_0x014a;
    L_0x0125:
        r2 = com.slzhibo.library.R.string.fq_warn_tip;
        r2 = r6.getString(r2);
        r3 = com.slzhibo.library.R.string.fq_warn_content;
        r3 = r6.getString(r3);
        r4 = com.slzhibo.library.R.string.fq_know;
        r4 = r6.getString(r4);
        goto L_0x014a;
    L_0x0138:
        r2 = com.slzhibo.library.R.string.fq_tip;
        r2 = r6.getString(r2);
        r3 = com.slzhibo.library.R.string.fq_anchor_ban_content;
        r3 = r6.getString(r3);
        r4 = com.slzhibo.library.R.string.fq_know;
        r4 = r6.getString(r4);
    L_0x014a:
        r0.setText(r2);
        r1.setText(r3);
        r7.setText(r4);
        r0 = new com.slzhibo.library.ui.view.dialog.alert.-$$Lambda$WarnDialog$vKWxn2sqseoOPiJBbkJO2jjkbUQ;
        r0.<init>(r6);
        r7.setOnClickListener(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.alert.WarnDialog.initView(android.view.View):void");
    }

    public /* synthetic */ void lambda$initView$0$WarnDialog(View view) {
        dismiss();
        OnClickListener onClickListener = this.listener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public boolean getCancelOutside() {
        return TextUtils.equals(getArgumentsString(TIP_KEY), REPORT_TIP) ^ 1;
    }

    public void setListener(OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public void show(FragmentManager fragmentManager) {
        super.show(fragmentManager, getArgumentsString(TIP_KEY));
    }
}
