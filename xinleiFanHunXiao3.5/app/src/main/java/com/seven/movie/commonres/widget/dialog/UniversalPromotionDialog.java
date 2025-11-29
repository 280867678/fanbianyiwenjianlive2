package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class UniversalPromotionDialog extends Dialog {
    private ImageView ivClose;
    private View.OnClickListener mOnClickListener;
    private RelativeLayout rlReceive;

    public UniversalPromotionDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_universal_promotion);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        initId();
    }

    public void initId() {
        this.ivClose = (ImageView) findViewById(C4053R.C4058id.iv_close);
        this.rlReceive = (RelativeLayout) findViewById(C4053R.C4058id.rl_receive);
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$UniversalPromotionDialog$StFN2e1Zwdy08tHr7ffUTCczKLU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UniversalPromotionDialog.this.lambda$initId$0$UniversalPromotionDialog(view);
            }
        });
        this.rlReceive.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.UniversalPromotionDialog.1
            @Override // com.common.use.delayclick.HOnClickListener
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

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }
}
