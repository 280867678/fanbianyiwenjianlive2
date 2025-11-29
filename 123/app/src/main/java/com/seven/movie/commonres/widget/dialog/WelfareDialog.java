package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.R;

/* loaded from: classes10.dex */
public class WelfareDialog extends Dialog {
    ImageView ivClose;
    ImageView ivReceive;
    private View.OnClickListener onClickListener;
    private View.OnClickListener onCloseListener;
    RelativeLayout rlReceive;

    public WelfareDialog(@NonNull Context context) {
        super(context, R.style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_welfare);
        getWindow().setWindowAnimations(R.style.dialogWindowAnim);
        initId();
    }

    public void initId() {
        this.rlReceive = (RelativeLayout) findViewById(R.id.rl_receive);
        this.ivReceive = (ImageView) findViewById(R.id.iv_receive);
        this.ivClose = (ImageView) findViewById(R.id.iv_close);
        this.rlReceive.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$WelfareDialog$jyIxUCiWWVUZfzhNx-QwK6_BSvc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WelfareDialog.this.lambda$initId$0$WelfareDialog(view);
            }
        });
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.WelfareDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WelfareDialog.this.onCloseListener != null) {
                    WelfareDialog.this.onCloseListener.onClick(view);
                }
                WelfareDialog.this.dismiss();
            }
        });
    }

    public /* synthetic */ void lambda$initId$0$WelfareDialog(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        hiddenDialog();
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.onCloseListener = onClickListener;
    }

    public void setHClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void showDialog() {
        show();
    }

    public void hiddenDialog() {
        if (isShowing()) {
            dismiss();
        }
    }
}
