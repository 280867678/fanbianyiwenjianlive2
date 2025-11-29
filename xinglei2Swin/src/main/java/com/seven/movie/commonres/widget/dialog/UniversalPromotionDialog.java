package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;

public class UniversalPromotionDialog extends Dialog {
    private ImageView ivClose;
    private OnClickListener mOnClickListener;
    private RelativeLayout rlReceive;

    public UniversalPromotionDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_universal_promotion);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        initId();
    }

    public void initId() {
        this.ivClose = (ImageView) findViewById(R$id.iv_close);
        this.rlReceive = (RelativeLayout) findViewById(R$id.rl_receive);
        this.ivClose.setOnClickListener(new -$$Lambda$UniversalPromotionDialog$StFN2e1Zwdy08tHr7ffUTCczKLU());
        this.rlReceive.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (UniversalPromotionDialog.this.mOnClickListener != null) {
                    UniversalPromotionDialog.this.mOnClickListener.onClick(view);
                    UniversalPromotionDialog.this.dismiss();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initId$0$UniversalPromotionDialog(View view) {
        dismiss();
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }
}
