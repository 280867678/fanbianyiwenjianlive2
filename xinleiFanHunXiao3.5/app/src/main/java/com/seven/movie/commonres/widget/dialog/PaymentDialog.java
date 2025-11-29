package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.C4053R;
import io.reactivex.annotations.NonNull;

/* loaded from: classes10.dex */
public class PaymentDialog extends Dialog {
    private CharSequence content;
    private View.OnClickListener onLeftLisentener;
    private View.OnClickListener onRightLisentener;
    private boolean show = true;
    private CharSequence subTitle;
    private String title;
    private TextView tvContent;
    private TextView tvLeft;
    private TextView tvRight;
    private TextView tvSubTitle;
    private TextView tvTitle;

    public PaymentDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_payment);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        this.tvTitle = (TextView) findViewById(C4053R.C4058id.tv_title);
        this.tvContent = (TextView) findViewById(C4053R.C4058id.tv_content);
        this.tvLeft = (TextView) findViewById(C4053R.C4058id.tv_cancel);
        this.tvRight = (TextView) findViewById(C4053R.C4058id.tv_confirm);
        this.tvSubTitle = (TextView) findViewById(C4053R.C4058id.tv_sub_title);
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
        this.tvLeft.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$PaymentDialog$1hE3y5yPmZem8LeGvAyr5Op6rRA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentDialog.this.lambda$initView$0$PaymentDialog(view);
            }
        });
        this.tvRight.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$PaymentDialog$Ei5yQD4X1VTNTpak-0a4lKsiZPg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentDialog.this.lambda$initView$1$PaymentDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$PaymentDialog(View view) {
        View.OnClickListener onClickListener = this.onLeftLisentener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$PaymentDialog(View view) {
        View.OnClickListener onClickListener = this.onRightLisentener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public void setOnLeftLisentener(View.OnClickListener onClickListener) {
        this.onLeftLisentener = onClickListener;
    }

    public void setOnRightLisentener(View.OnClickListener onClickListener) {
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
            textView.setVisibility(z ? 0 : 8);
        }
    }
}
