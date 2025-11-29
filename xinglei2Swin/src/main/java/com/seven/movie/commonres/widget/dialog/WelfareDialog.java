package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;

public class WelfareDialog extends Dialog {
    ImageView ivClose;
    ImageView ivReceive;
    private OnClickListener onClickListener;
    private OnClickListener onCloseListener;
    RelativeLayout rlReceive;

    public WelfareDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_welfare);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        initId();
    }

    public void initId() {
        this.rlReceive = (RelativeLayout) findViewById(R$id.rl_receive);
        this.ivReceive = (ImageView) findViewById(R$id.iv_receive);
        this.ivClose = (ImageView) findViewById(R$id.iv_close);
        this.rlReceive.setOnClickListener(new -$$Lambda$WelfareDialog$jyIxUCiWWVUZfzhNx-QwK6_BSvc());
        this.ivClose.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (WelfareDialog.this.onCloseListener != null) {
                    WelfareDialog.this.onCloseListener.onClick(view);
                }
                WelfareDialog.this.dismiss();
            }
        });
    }

    public /* synthetic */ void lambda$initId$0$WelfareDialog(View view) {
        OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        hiddenDialog();
    }

    public void setOnCloseListener(OnClickListener onClickListener) {
        this.onCloseListener = onClickListener;
    }

    public void setHClickListener(OnClickListener onClickListener) {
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
