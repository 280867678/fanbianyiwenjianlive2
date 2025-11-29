package com.tencent.qcloud.logutils;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;

/* loaded from: classes2.dex */
public class LogDialog extends Dialog {
    public View.OnClickListener onClickListener;

    public LogDialog(Context context) {
        super(context);
    }

    private void initUI() {
        View inflate = LayoutInflater.from(getContext()).inflate(C3474R.C3477layout.dialog_log, (ViewGroup) null);
        setContentView(inflate);
        ((TextView) inflate.findViewById(C3474R.C3476id.titleId)).getPaint().setFakeBoldText(true);
        Button button = (Button) inflate.findViewById(C3474R.C3476id.noId);
        button.getPaint().setFakeBoldText(true);
        button.setOnClickListener(this.onClickListener);
        Button button2 = (Button) inflate.findViewById(C3474R.C3476id.yesId);
        button2.getPaint().setFakeBoldText(true);
        button2.setOnClickListener(this.onClickListener);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setGravity(80);
        double d = getContext().getResources().getDisplayMetrics().widthPixels;
        Double.isNaN(d);
        attributes.width = (int) (d * 0.8d);
        attributes.y = 20;
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initUI();
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }
}
