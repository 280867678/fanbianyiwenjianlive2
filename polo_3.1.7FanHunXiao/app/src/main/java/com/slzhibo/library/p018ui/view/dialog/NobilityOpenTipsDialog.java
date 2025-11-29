package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.UserInfoManager;

/* renamed from: com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog */
/* loaded from: classes2.dex */
public class NobilityOpenTipsDialog extends BaseDialogFragment {

    /* renamed from: b */
    public View.OnClickListener f7096b;

    /* renamed from: a */
    public static NobilityOpenTipsDialog m15296a(int i, View.OnClickListener onClickListener) {
        NobilityOpenTipsDialog nobilityOpenTipsDialog = new NobilityOpenTipsDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("TIP_KEY", i);
        nobilityOpenTipsDialog.setArguments(bundle);
        nobilityOpenTipsDialog.setOpenClickListener(onClickListener);
        return nobilityOpenTipsDialog;
    }

    private void setOpenClickListener(View.OnClickListener onClickListener) {
        this.f7096b = onClickListener;
    }

    /* renamed from: b */
    public /* synthetic */ void m15294b(View view) {
        dismiss();
        this.f7096b.onClick(view);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_open_nobility_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.7d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_tips);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_open_room);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_bg);
        View findViewById = view.findViewById(R$id.ib_close);
        switch (getArgumentsInt("TIP_KEY")) {
            case 11:
                imageView.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_nobility_dialog_bg_ktgz));
                textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorPrimary));
                textView.setText(R$string.fq_nobility_danmu_tip);
                textView2.setText(Html.fromHtml(this.mContext.getString(R$string.fq_nobility_danmu_open_tip)));
                textView3.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_red_shape_nobility_open));
                textView3.setText(m15297a(4));
                break;
            case 12:
                imageView.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_nobility_dialog_bg_ktgz_trumpet));
                textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorYellow));
                textView.setText(R$string.fq_nobility_trumpet_tip);
                textView2.setText(Html.fromHtml(this.mContext.getString(R$string.fq_nobility_trumpet_open_tip)));
                textView3.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_yellow_shape_nobility_open));
                textView3.setText(m15297a(4));
                break;
            case 13:
                imageView.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_nobility_dialog_bg_ktgz_smr));
                textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorPurple));
                textView.setText(R$string.fq_nobility_smr_tip);
                textView2.setText(R$string.fq_nobility_hide_tip);
                textView3.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_purple_shape_nobility_open));
                textView3.setText(m15297a(6));
                break;
        }
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.e2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NobilityOpenTipsDialog.this.m15295a(view2);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.f2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NobilityOpenTipsDialog.this.m15294b(view2);
            }
        });
    }

    /* renamed from: a */
    public /* synthetic */ void m15295a(View view) {
        dismiss();
    }

    /* renamed from: a */
    public final String m15297a(int i) {
        if (UserInfoManager.getInstance().getNobilityType() >= i) {
            return getString(R$string.fq_nobility_renewal_fee);
        }
        if (AppUtils.isNobilityUser()) {
            return getString(R$string.fq__nobility_upgrade);
        }
        return getString(R$string.fq_open_nobility);
    }
}
