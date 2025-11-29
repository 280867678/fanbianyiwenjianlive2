package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class ExchangeSuccessDialog extends Dialog {
    private String content;
    private View.OnClickListener onClickListener;
    private String title;
    private TextView tvExchangeBtn;
    private TextView tvExchangeContent;
    private TextView tvExchangeTitle;

    public ExchangeSuccessDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    public ExchangeSuccessDialog(@NonNull Context context, int i) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_exchange);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        this.tvExchangeTitle = (TextView) findViewById(C4053R.C4058id.tv_exchange_title);
        this.tvExchangeContent = (TextView) findViewById(C4053R.C4058id.tv_exchange_content);
        this.tvExchangeBtn = (TextView) findViewById(C4053R.C4058id.tv_exchange_btn);
        if (this.tvExchangeTitle != null && !TextUtils.isEmpty(this.title)) {
            this.tvExchangeTitle.setText(this.title);
        }
        if (this.tvExchangeContent != null && !TextUtils.isEmpty(this.content)) {
            this.tvExchangeContent.setText(this.content);
        }
        this.tvExchangeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$ExchangeSuccessDialog$ni7UEAUpnNUbbauzSxCcPeUpjJ0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExchangeSuccessDialog.this.lambda$initView$0$ExchangeSuccessDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$ExchangeSuccessDialog(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public void setTitle(String str) {
        this.title = str;
        if (this.tvExchangeTitle != null && !TextUtils.isEmpty(str)) {
            this.tvExchangeTitle.setText(str);
        }
    }

    public void setContent(String str) {
        this.content = str;
        if (this.tvExchangeContent != null && !TextUtils.isEmpty(str)) {
            this.tvExchangeContent.setText(str);
        }
    }
}
