package com.lingrui.app.view;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.shuiqiuyingshi.pvod.R;

/* loaded from: classes6.dex */
public class DownLoadDialog extends AlertDialog {
    private int index = 0;
    private onConfirmClickListener onConfirmClickListener;

    /* loaded from: classes6.dex */
    public interface onConfirmClickListener {
        void onClickListener();
    }

    public DownLoadDialog(Context context) {
        super(context);
    }

    public onConfirmClickListener getOnConfirmClickListener() {
        return this.onConfirmClickListener;
    }

    public void setOnConfirmClickListener(onConfirmClickListener onconfirmclicklistener) {
        this.onConfirmClickListener = onconfirmclicklistener;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.push_update_dialog);
        getWindow().setBackgroundDrawableResource(17170445);
        ((TextView) findViewById(R.id.tv_push_update)).setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.view.-$$Lambda$DownLoadDialog$g80JsRzXG3OxGF9olniA3ns_FJ8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownLoadDialog.this.lambda$onCreate$0$DownLoadDialog(view);
            }
        });
        ((TextView) findViewById(R.id.tv_again)).setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.view.-$$Lambda$DownLoadDialog$7poNGQp1ZO_o4weebk6lR59edZM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownLoadDialog.this.lambda$onCreate$1$DownLoadDialog(view);
            }
        });
        ((ImageView) findViewById(R.id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.view.-$$Lambda$DownLoadDialog$1d9hH4hdz5UCAEixX5krgXJf8rU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownLoadDialog.this.lambda$onCreate$2$DownLoadDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$onCreate$0$DownLoadDialog(View view) {
        this.onConfirmClickListener.onClickListener();
    }

    public /* synthetic */ void lambda$onCreate$1$DownLoadDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$onCreate$2$DownLoadDialog(View view) {
        dismiss();
    }
}
