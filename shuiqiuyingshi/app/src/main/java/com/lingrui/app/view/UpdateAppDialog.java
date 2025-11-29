package com.lingrui.app.view;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.shuiqiuyingshi.pvod.R;

/* loaded from: classes6.dex */
public class UpdateAppDialog extends AlertDialog {
    private String content;
    private Context context;
    private int force;
    private onConfirmClickListener onConfirmClickListener;
    private DialogInterface.OnKeyListener onKeyListener = $$Lambda$UpdateAppDialog$MD2yFhQrVnp1tUKH45iiumUfiGU.INSTANCE;
    private String title;

    /* loaded from: classes6.dex */
    public interface onConfirmClickListener {
        void onClickListener();
    }

    public UpdateAppDialog(Context context, String str, String str2, int i) {
        super(context);
        this.context = context;
        this.title = str;
        this.content = str2;
        this.force = i;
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
        setContentView(R.layout.update_app_dialog);
        getWindow().setBackgroundDrawableResource(17170445);
        TextView textView = (TextView) findViewById(R.id.tv_temporarily_update);
        ((TextView) findViewById(R.id.tv_content)).setText(this.content);
        ((TextView) findViewById(R.id.tv_title)).setText(this.title);
        ((TextView) findViewById(R.id.tv_update_now)).setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.view.-$$Lambda$UpdateAppDialog$LPyjgbC93of2fz8qj8NQtgfZsmw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateAppDialog.this.lambda$onCreate$0$UpdateAppDialog(view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.view.-$$Lambda$UpdateAppDialog$jQj__euDMUpXk4EMW1UnPhGR5_g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateAppDialog.this.lambda$onCreate$1$UpdateAppDialog(view);
            }
        });
        int i = this.force;
        if (i == 1) {
            setCanceledOnTouchOutside(false);
            setOnKeyListener(this.onKeyListener);
            textView.setVisibility(8);
        } else if (i != 2) {
        } else {
            setCanceledOnTouchOutside(true);
            textView.setVisibility(0);
        }
    }

    public /* synthetic */ void lambda$onCreate$0$UpdateAppDialog(View view) {
        if (this.force == 2) {
            dismiss();
        }
        this.onConfirmClickListener.onClickListener();
    }

    public /* synthetic */ void lambda$onCreate$1$UpdateAppDialog(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$new$2(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4 && keyEvent.getRepeatCount() == 0;
    }
}
