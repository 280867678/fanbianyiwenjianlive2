package com.one.tomato.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.entity.VipPackage;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ViewUtil;
import com.totfq.liverr.R;

/* loaded from: classes3.dex */
public class VipFixDialog extends CustomAlertDialog {
    public VipFixDialogListener listener;

    /* loaded from: classes3.dex */
    public interface VipFixDialogListener {
        void change();

        void confirm();
    }

    public VipFixDialog(Context context, VipPackage vipPackage, VipPackage.PayType payType) {
        super(context);
        setMiddleNeedPadding(false);
        bottomLayoutGone();
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_vip_fix, (ViewGroup) null);
        setContentView(inflate);
        ((TextView) inflate.findViewById(R.id.tv_money)).setText(AppUtil.getString(R.string.vip_money_cur, Integer.valueOf((vipPackage.actualPrice + payType.walletAmount) / 100)));
        ViewUtil.initTextViewWithSpannableString((TextView) inflate.findViewById(R.id.tv_content), new String[]{AppUtil.getString(R.string.vip_recharge_fix_content1), payType.vipPackageName, AppUtil.getString(R.string.vip_recharge_fix_content2), (vipPackage.actualPrice / 100) + "", AppUtil.getString(R.string.common_renmingbi), AppUtil.getString(R.string.vip_recharge_fix_content3), payType.desc}, new String[]{String.valueOf(context.getResources().getColor(R.color.text_dark)), String.valueOf(context.getResources().getColor(R.color.colorAccent)), String.valueOf(context.getResources().getColor(R.color.text_dark)), String.valueOf(context.getResources().getColor(R.color.colorAccent)), String.valueOf(context.getResources().getColor(R.color.colorAccent)), String.valueOf(context.getResources().getColor(R.color.text_dark)), String.valueOf(context.getResources().getColor(R.color.colorAccent))}, new String[]{"14", "14", "14", "14", "14", "14", "14"});
        ((ImageView) inflate.findViewById(R.id.iv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.dialog.-$$Lambda$VipFixDialog$wK67qScFo2rQ-b0ERESnveJUp5I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipFixDialog.this.lambda$new$0$VipFixDialog(view);
            }
        });
        ((TextView) inflate.findViewById(R.id.tv_change)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.dialog.VipFixDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipFixDialog.this.dismiss();
                VipFixDialogListener vipFixDialogListener = VipFixDialog.this.listener;
                if (vipFixDialogListener != null) {
                    vipFixDialogListener.change();
                }
            }
        });
        ((TextView) inflate.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.dialog.VipFixDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipFixDialog.this.dismiss();
                VipFixDialogListener vipFixDialogListener = VipFixDialog.this.listener;
                if (vipFixDialogListener != null) {
                    vipFixDialogListener.confirm();
                }
            }
        });
    }

    public /* synthetic */ void lambda$new$0$VipFixDialog(View view) {
        dismiss();
    }

    public void setVipFixDialogListener(VipFixDialogListener vipFixDialogListener) {
        this.listener = vipFixDialogListener;
    }
}
