package com.tomatolive.library.p400ui.view.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.dialog.LoadingDialog */
/* loaded from: classes5.dex */
public class LoadingDialog extends Dialog {
    private boolean cancelFlag;
    private Context mContext;
    private String tips;

    public LoadingDialog(@AbstractC0208af Context context) {
        this(context, (String) null);
    }

    public LoadingDialog(@AbstractC0208af Context context, boolean z) {
        this(context, null, z);
    }

    public LoadingDialog(@AbstractC0208af Context context, String str) {
        this(context, str, true);
    }

    public LoadingDialog(@AbstractC0208af Context context, String str, boolean z) {
        super(context, C14375R.style.fq_GeneralDialogStyle);
        this.cancelFlag = true;
        this.tips = str;
        this.mContext = context;
        this.cancelFlag = z;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        Activity ownerActivity;
        super.onCreate(bundle);
        View inflate = View.inflate(this.mContext, C14375R.C14379layout.fq_dialog_loading, null);
        TextView textView = (TextView) inflate.findViewById(C14375R.C14378id.tv_tips);
        if (!TextUtils.isEmpty(this.tips)) {
            textView.setText(this.tips);
        }
        Window window = getWindow();
        if (!(window == null || (ownerActivity = getOwnerActivity()) == null)) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ownerActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            double d = displayMetrics.widthPixels;
            Double.isNaN(d);
            window.setLayout((int) (d * 0.7d), -2);
            window.setGravity(17);
            window.setDimAmount(0.7f);
        }
        setCancelable(this.cancelFlag);
        setCanceledOnTouchOutside(this.cancelFlag);
        setContentView(inflate);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
