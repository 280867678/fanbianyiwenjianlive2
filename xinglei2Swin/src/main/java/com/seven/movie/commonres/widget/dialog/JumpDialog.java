package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnDismissListener;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import io.reactivex.annotations.NonNull;

public class JumpDialog extends Dialog {
    private boolean cancelTouch = false;
    private int color;
    private String content;
    private boolean isCancel = true;
    private boolean isLeft;
    private String leftText;
    private int leftTextBg;
    private int leftTextColor;
    private RelativeLayout mLlTwoBtn;
    private OnClickListener onCancelListener;
    private OnClickListener onClickListener;
    private OnClickListener onConfirmListener;
    private OnClickListener onTipClickListener;
    private String oneText;
    private String rightText;
    private int rightTextColor;
    private boolean show = false;
    private boolean showTitle = true;
    private int size;
    private SpannableString spannableString;
    private int status = 2;
    private TextView textTip;
    private String tipText = "";
    private String title;
    private TextView tvCancel;
    private TextView tvConfirm;
    private TextView tvContent;
    private TextView tvOneBtn;
    private TextView tvTitle;

    public JumpDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    public JumpDialog(@NonNull Context context, boolean z) {
        super(context, R$style.Dialog_base);
        this.isCancel = z;
    }

    public JumpDialog(@NonNull Context context, boolean z, boolean z2) {
        super(context, R$style.Dialog_base);
        this.isCancel = z;
        this.showTitle = z2;
    }

    public JumpDialog(@NonNull Context context, int i) {
        super(context, R$style.Dialog_base);
    }

    public void onCancelClickListener(OnClickListener onClickListener) {
        this.onCancelListener = onClickListener;
    }

    public void onConfirmClickListener(OnClickListener onClickListener) {
        this.onConfirmListener = onClickListener;
    }

    public void onOneCliclistener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void onTipCliclistener(String str, boolean z, OnClickListener onClickListener) {
        this.show = z;
        this.tipText = str;
        this.onTipClickListener = onClickListener;
        if (this.textTip != null) {
            setTipText();
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_jump);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        noCancel(this.isCancel);
        initView();
    }

    public void initView() {
        this.tvTitle = (TextView) findViewById(R$id.tv_title);
        this.tvContent = (TextView) findViewById(R$id.tv_content);
        this.tvCancel = (TextView) findViewById(R$id.tv_cancel);
        this.tvConfirm = (TextView) findViewById(R$id.tv_confirm);
        this.tvOneBtn = (TextView) findViewById(R$id.tv_one_btn);
        this.textTip = (TextView) findViewById(R$id.text_tip);
        this.mLlTwoBtn = (RelativeLayout) findViewById(R$id.ll_two_btn);
        if (!(this.tvTitle == null || TextUtils.isEmpty(this.title))) {
            this.tvTitle.setText(this.title);
        }
        showTitle(this.showTitle);
        if (!(this.tvContent == null || TextUtils.isEmpty(this.content))) {
            this.tvContent.setText(this.content);
        }
        if (!(this.tvContent == null || TextUtils.isEmpty(this.spannableString))) {
            this.tvContent.setText(this.spannableString);
        }
        TextView textView = this.tvContent;
        if (textView != null) {
            int i = this.size;
            if (i != 0) {
                textView.setTextSize((float) i);
            }
        }
        textView = this.tvContent;
        if (!(textView == null || this.color == 0)) {
            textView.setTextColor(ContextCompat.getColor(getContext(), this.color));
        }
        if (!(this.tvCancel == null || TextUtils.isEmpty(this.leftText))) {
            this.tvCancel.setText(this.leftText);
        }
        if (!(this.tvConfirm == null || TextUtils.isEmpty(this.rightText))) {
            this.tvConfirm.setText(this.rightText);
        }
        if (!(this.tvOneBtn == null || TextUtils.isEmpty(this.oneText))) {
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
        this.tvCancel.setOnClickListener(new -$$Lambda$JumpDialog$egYpFNuPUdVYuXBAve5FyQ4w_QY());
        this.tvConfirm.setOnClickListener(new -$$Lambda$JumpDialog$BLdZm8Trjslmbp6AWyKEz2IR5Iw());
        this.tvOneBtn.setOnClickListener(new -$$Lambda$JumpDialog$oamRavDZlAkgPJvi_aEpTOvQcOQ());
        boolean z = true;
        if (this.status != 1) {
            z = false;
        }
        showOneBtn(z);
        noCancel(this.isCancel);
        setGravLeft(this.isLeft);
    }

    public /* synthetic */ void lambda$initView$0$JumpDialog(View view) {
        OnClickListener onClickListener = this.onCancelListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$JumpDialog(View view) {
        OnClickListener onClickListener = this.onConfirmListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        this.cancelTouch = null;
        dismiss();
    }

    public /* synthetic */ void lambda$initView$2$JumpDialog(View view) {
        OnClickListener onClickListener = this.onClickListener;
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
            textView.setGravity(true);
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
            textView.setVisibility(z ? false : true);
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
        setOnDismissListener(new OnDismissListener() {
            public void onDismiss(DialogInterface dialogInterface) {
                if (JumpDialog.this.cancelTouch != null && JumpDialog.this.onCancelListener != null) {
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
        this.textTip.setOnClickListener(new -$$Lambda$JumpDialog$QizUVYJ6ltF4C0eoFr79OzKFVps());
    }

    public /* synthetic */ void lambda$setTipText$3$JumpDialog(View view) {
        OnClickListener onClickListener = this.onTipClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public void showRightView(boolean z) {
        TextView textView = this.tvConfirm;
        if (textView != null) {
            textView.setVisibility(z ? false : true);
        }
    }

    public void setOnlyContent(String str) {
        setContent(str);
        str = this.tvTitle;
        if (str != null) {
            str.setVisibility(8);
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
            textView.setVisibility(z ? false : true);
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
            textView.setTextSize((float) i);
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
