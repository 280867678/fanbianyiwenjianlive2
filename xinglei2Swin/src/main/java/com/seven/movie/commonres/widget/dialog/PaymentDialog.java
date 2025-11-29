package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import io.reactivex.annotations.NonNull;

public class PaymentDialog extends Dialog {
    private CharSequence content;
    private OnClickListener onLeftLisentener;
    private OnClickListener onRightLisentener;
    private boolean show = true;
    private CharSequence subTitle;
    private String title;
    private TextView tvContent;
    private TextView tvLeft;
    private TextView tvRight;
    private TextView tvSubTitle;
    private TextView tvTitle;

    public PaymentDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_payment);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        this.tvTitle = (TextView) findViewById(R$id.tv_title);
        this.tvContent = (TextView) findViewById(R$id.tv_content);
        this.tvLeft = (TextView) findViewById(R$id.tv_cancel);
        this.tvRight = (TextView) findViewById(R$id.tv_confirm);
        this.tvSubTitle = (TextView) findViewById(R$id.tv_sub_title);
        if (!TextUtils.isEmpty(this.title)) {
            this.tvTitle.setText(this.title);
        }
        if (!TextUtils.isEmpty(this.content)) {
            this.tvContent.setText(this.content);
        }
        if (!TextUtils.isEmpty(this.subTitle)) {
            this.tvSubTitle.setText(this.subTitle);
        }
        showContent(this.show);
        this.tvLeft.setOnClickListener(new -$$Lambda$PaymentDialog$1hE3y5yPmZem8LeGvAyr5Op6rRA());
        this.tvRight.setOnClickListener(new -$$Lambda$PaymentDialog$Ei5yQD4X1VTNTpak-0a4lKsiZPg());
    }

    public /* synthetic */ void lambda$initView$0$PaymentDialog(View view) {
        OnClickListener onClickListener = this.onLeftLisentener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$PaymentDialog(View view) {
        OnClickListener onClickListener = this.onRightLisentener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public void setOnLeftLisentener(OnClickListener onClickListener) {
        this.onLeftLisentener = onClickListener;
    }

    public void setOnRightLisentener(OnClickListener onClickListener) {
        this.onRightLisentener = onClickListener;
    }

    public void setTitle(String str) {
        this.title = str;
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(StringUtils.emptyString(str));
        }
    }

    public void setContent(CharSequence charSequence) {
        this.content = charSequence;
        TextView textView = this.tvContent;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setSubTitle(CharSequence charSequence) {
        this.subTitle = charSequence;
        TextView textView = this.tvSubTitle;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void showContent(boolean z) {
        this.show = z;
        TextView textView = this.tvContent;
        if (textView != null) {
            textView.setVisibility(z ? false : true);
        }
    }
}
