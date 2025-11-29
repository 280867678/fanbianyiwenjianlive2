package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;

public class ExchangeSuccessDialog extends Dialog {
    private String content;
    private OnClickListener onClickListener;
    private String title;
    private TextView tvExchangeBtn;
    private TextView tvExchangeContent;
    private TextView tvExchangeTitle;

    public ExchangeSuccessDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    public ExchangeSuccessDialog(@NonNull Context context, int i) {
        super(context, R$style.Dialog_base);
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_exchange);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        this.tvExchangeTitle = (TextView) findViewById(R$id.tv_exchange_title);
        this.tvExchangeContent = (TextView) findViewById(R$id.tv_exchange_content);
        this.tvExchangeBtn = (TextView) findViewById(R$id.tv_exchange_btn);
        if (!(this.tvExchangeTitle == null || TextUtils.isEmpty(this.title))) {
            this.tvExchangeTitle.setText(this.title);
        }
        if (!(this.tvExchangeContent == null || TextUtils.isEmpty(this.content))) {
            this.tvExchangeContent.setText(this.content);
        }
        this.tvExchangeBtn.setOnClickListener(new -$$Lambda$ExchangeSuccessDialog$ni7UEAUpnNUbbauzSxCcPeUpjJ0());
    }

    public /* synthetic */ void lambda$initView$0$ExchangeSuccessDialog(View view) {
        OnClickListener onClickListener = this.onClickListener;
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
