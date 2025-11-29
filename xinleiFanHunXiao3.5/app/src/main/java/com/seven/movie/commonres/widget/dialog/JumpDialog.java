package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.C4053R;
import io.reactivex.annotations.NonNull;

/* loaded from: classes10.dex */
public class JumpDialog extends Dialog {
    private boolean cancelTouch;
    private int color;
    private String content;
    private boolean isCancel;
    private boolean isCenter;
    private boolean isLeft;
    private String leftText;
    private int leftTextBg;
    private int leftTextColor;
    private RelativeLayout mLlTwoBtn;
    private View.OnClickListener onCancelListener;
    private View.OnClickListener onClickListener;
    private View.OnClickListener onConfirmListener;
    private View.OnClickListener onTipClickListener;
    private String oneText;
    private String rightText;
    private int rightTextColor;
    private boolean show;
    private boolean showTitle;
    private int size;
    private SpannableString spannableString;
    private int status;
    private TextView textTip;
    private String tipText;
    private String title;
    private TextView tvCancel;
    private TextView tvConfirm;
    private TextView tvContent;
    private TextView tvOneBtn;
    private TextView tvTitle;

    public JumpDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
        this.status = 2;
        this.isCancel = true;
        this.cancelTouch = false;
        this.showTitle = true;
        this.tipText = "";
        this.show = false;
    }

    public JumpDialog(@NonNull Context context, boolean z) {
        super(context, C4053R.C4061style.Dialog_base);
        this.status = 2;
        this.isCancel = true;
        this.cancelTouch = false;
        this.showTitle = true;
        this.tipText = "";
        this.show = false;
        this.isCancel = z;
    }

    public JumpDialog(@NonNull Context context, boolean z, boolean z2) {
        super(context, C4053R.C4061style.Dialog_base);
        this.status = 2;
        this.isCancel = true;
        this.cancelTouch = false;
        this.showTitle = true;
        this.tipText = "";
        this.show = false;
        this.isCancel = z;
        this.showTitle = z2;
    }

    public JumpDialog(@NonNull Context context, int i) {
        super(context, C4053R.C4061style.Dialog_base);
        this.status = 2;
        this.isCancel = true;
        this.cancelTouch = false;
        this.showTitle = true;
        this.tipText = "";
        this.show = false;
    }

    public void onCancelClickListener(View.OnClickListener onClickListener) {
        this.onCancelListener = onClickListener;
    }

    public void onConfirmClickListener(View.OnClickListener onClickListener) {
        this.onConfirmListener = onClickListener;
    }

    public void onOneCliclistener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void onTipCliclistener(String str, boolean z, View.OnClickListener onClickListener) {
        this.show = z;
        this.tipText = str;
        this.onTipClickListener = onClickListener;
        if (this.textTip != null) {
            setTipText();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_jump);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        noCancel(this.isCancel);
        initView();
    }

    public void initView() {
        int i;
        this.tvTitle = (TextView) findViewById(C4053R.C4058id.tv_title);
        this.tvContent = (TextView) findViewById(C4053R.C4058id.tv_content);
        this.tvCancel = (TextView) findViewById(C4053R.C4058id.tv_cancel);
        this.tvConfirm = (TextView) findViewById(C4053R.C4058id.tv_confirm);
        this.tvOneBtn = (TextView) findViewById(C4053R.C4058id.tv_one_btn);
        this.textTip = (TextView) findViewById(C4053R.C4058id.text_tip);
        this.mLlTwoBtn = (RelativeLayout) findViewById(C4053R.C4058id.ll_two_btn);
        if (this.tvTitle != null && !TextUtils.isEmpty(this.title)) {
            this.tvTitle.setText(this.title);
        }
        showTitle(this.showTitle);
        if (this.tvContent != null && !TextUtils.isEmpty(this.content)) {
            this.tvContent.setText(this.content);
        }
        if (this.tvContent != null && !TextUtils.isEmpty(this.spannableString)) {
            this.tvContent.setText(this.spannableString);
        }
        TextView textView = this.tvContent;
        if (!(textView == null || (i = this.size) == 0)) {
            textView.setTextSize(i);
        }
        TextView textView2 = this.tvContent;
        if (!(textView2 == null || this.color == 0)) {
            textView2.setTextColor(ContextCompat.getColor(getContext(), this.color));
        }
        if (this.tvCancel != null && !TextUtils.isEmpty(this.leftText)) {
            this.tvCancel.setText(this.leftText);
        }
        if (this.tvConfirm != null && !TextUtils.isEmpty(this.rightText)) {
            this.tvConfirm.setText(this.rightText);
        }
        if (this.tvOneBtn != null && !TextUtils.isEmpty(this.oneText)) {
            this.tvOneBtn.setText(this.oneText);
        }
        if (this.leftTextColor != 0) {
            this.tvCancel.setTextColor(ContextCompat.getColor(getContext(), this.leftTextColor));
        }
        int i2 = this.leftTextBg;
        if (i2 != 0) {
            this.tvCancel.setBackgroundResource(i2);
        }
        if (this.rightTextColor != 0) {
            this.tvConfirm.setTextColor(ContextCompat.getColor(getContext(), this.rightTextColor));
        }
        setTipText();
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$JumpDialog$egYpFNuPUdVYuXBAve5FyQ4w_QY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JumpDialog.this.lambda$initView$0$JumpDialog(view);
            }
        });
        this.tvConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$JumpDialog$BLdZm8Trjslmbp6AWyKEz2IR5Iw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JumpDialog.this.lambda$initView$1$JumpDialog(view);
            }
        });
        this.tvOneBtn.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$JumpDialog$oamRavDZlAkgPJvi_aEpTOvQcOQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JumpDialog.this.lambda$initView$2$JumpDialog(view);
            }
        });
        boolean z = true;
        if (this.status != 1) {
            z = false;
        }
        showOneBtn(z);
        noCancel(this.isCancel);
        boolean z2 = this.isLeft;
        if (z2) {
            setGravLeft(z2);
            return;
        }
        boolean z3 = this.isCenter;
        if (z3) {
            setGravCenter(z3);
        }
    }

    public /* synthetic */ void lambda$initView$0$JumpDialog(View view) {
        View.OnClickListener onClickListener = this.onCancelListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$JumpDialog(View view) {
        View.OnClickListener onClickListener = this.onConfirmListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        this.cancelTouch = false;
        dismiss();
    }

    public /* synthetic */ void lambda$initView$2$JumpDialog(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        } else {
            dismiss();
        }
    }

    public void setGravLeft(boolean z) {
        this.isLeft = z;
        TextView textView = this.tvContent;
        if (textView != null && z) {
            textView.setGravity(19);
        }
    }

    public void setGravCenter(boolean z) {
        this.isCenter = z;
        TextView textView = this.tvContent;
        if (textView != null && z) {
            textView.setGravity(17);
        }
    }

    public void showOneBtn(boolean z) {
        TextView textView = this.tvOneBtn;
        if (textView != null && this.mLlTwoBtn != null) {
            int i = 0;
            textView.setVisibility(z ? 0 : 8);
            RelativeLayout relativeLayout = this.mLlTwoBtn;
            if (z) {
                i = 8;
            }
            relativeLayout.setVisibility(i);
        }
    }

    public void setStatus(int i) {
        this.status = i;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        showOneBtn(z);
    }

    public void showLeftView(boolean z) {
        TextView textView = this.tvCancel;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    public void noCancel(boolean z) {
        setCanceledOnTouchOutside(z);
        setCancelable(z);
    }

    public void setCanTouchOutSide() {
        setCancelable(false);
        setCanceledOnTouchOutside(true);
        this.cancelTouch = true;
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.seven.movie.commonres.widget.dialog.JumpDialog.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (JumpDialog.this.cancelTouch && JumpDialog.this.onCancelListener != null) {
                    JumpDialog.this.onCancelListener.onClick(JumpDialog.this.tvOneBtn);
                }
            }
        });
    }

    private void setTipText() {
        this.textTip.setVisibility(this.show ? 0 : 8);
        if (StringUtils.isNotEmpty(this.tipText)) {
            this.textTip.setText(this.tipText);
        }
        this.textTip.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$JumpDialog$QizUVYJ6ltF4C0eoFr79OzKFVps
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JumpDialog.this.lambda$setTipText$3$JumpDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$setTipText$3$JumpDialog(View view) {
        View.OnClickListener onClickListener = this.onTipClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public void showRightView(boolean z) {
        TextView textView = this.tvConfirm;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    public void setOnlyContent(String str) {
        setContent(str);
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void setTtitle(String str) {
        this.title = str;
        if (this.tvTitle != null && !TextUtils.isEmpty(str)) {
            this.tvTitle.setText(str);
        }
    }

    public void showTitle(boolean z) {
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    public void setContent(String str) {
        this.content = str;
        if (this.tvContent != null && !TextUtils.isEmpty(str)) {
            this.tvContent.setText(str);
        }
    }

    public void setContentSpannable(SpannableString spannableString) {
        this.spannableString = spannableString;
        if (this.tvContent != null && !TextUtils.isEmpty(spannableString)) {
            this.tvContent.setText(spannableString);
        }
    }

    public void setContentSize(int i) {
        this.size = i;
        TextView textView = this.tvContent;
        if (textView != null && i != 0) {
            textView.setTextSize(i);
        }
    }

    public void setContentColor(int i) {
        this.color = i;
        TextView textView = this.tvContent;
        if (textView != null && i != 0) {
            textView.setTextColor(ContextCompat.getColor(getContext(), i));
        }
    }

    public void setLeftText(String str) {
        this.leftText = str;
        if (this.tvCancel != null && !TextUtils.isEmpty(str)) {
            this.tvCancel.setText(str);
        }
    }

    public void setRightText(String str) {
        this.rightText = str;
        if (this.tvConfirm != null && !TextUtils.isEmpty(str)) {
            this.tvConfirm.setText(str);
        }
    }

    public void setRightTextColor(int i) {
        this.rightTextColor = i;
        TextView textView = this.tvConfirm;
        if (textView != null && i != 0) {
            textView.setTextColor(ContextCompat.getColor(getContext(), i));
        }
    }

    public void setLeftTextBg(int i) {
        this.leftTextBg = i;
        TextView textView = this.tvCancel;
        if (textView != null && i != 0) {
            textView.setBackgroundResource(this.leftTextBg);
        }
    }

    public void setLeftTextColor(int i) {
        this.leftTextColor = i;
        TextView textView = this.tvCancel;
        if (textView != null && i != 0) {
            textView.setTextColor(ContextCompat.getColor(getContext(), i));
        }
    }

    public void setOneBtnText(String str) {
        this.oneText = str;
        if (this.tvOneBtn != null && !TextUtils.isEmpty(str)) {
            this.tvOneBtn.setText(str);
        }
    }
}
