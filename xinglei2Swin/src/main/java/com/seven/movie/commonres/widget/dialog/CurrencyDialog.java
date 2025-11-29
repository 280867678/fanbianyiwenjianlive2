package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;

public class CurrencyDialog extends Dialog {
    private String cancelText;
    private String confirmText;
    private String content;
    private String content2;
    private TextView mTvDialogCancel;
    private TextView mTvDialogMessage;
    private TextView mTvDialogMessage2;
    private TextView mTvDialogOk;
    private TextView mTvDialogTitle;
    private DialogCallBack onDialogCallBack;
    private String title;

    public interface DialogCallBack {
        void onCancel();

        void onSure();
    }

    public CurrencyDialog(Context context) {
        super(context, R$style.Dialog_base);
    }

    public void setOnDialogCallBack(DialogCallBack dialogCallBack) {
        this.onDialogCallBack = dialogCallBack;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_currency);
        initView();
    }

    private void initView() {
        this.mTvDialogTitle = (TextView) findViewById(R$id.tv_dialog_title);
        this.mTvDialogMessage = (TextView) findViewById(R$id.tv_dialog_message);
        this.mTvDialogOk = (TextView) findViewById(R$id.tv_dialog_ok);
        this.mTvDialogCancel = (TextView) findViewById(R$id.tv_dialog_cancel);
        this.mTvDialogMessage2 = (TextView) findViewById(R$id.tv_dialog_message2);
        if (StringUtils.isNotEmpty(this.title)) {
            this.mTvDialogTitle.setText(this.title);
        }
        if (StringUtils.isNotEmpty(this.content)) {
            this.mTvDialogMessage.setText(this.content);
        }
        this.mTvDialogOk.setText(StringUtils.isEmpty(this.confirmText) ? "确认" : this.confirmText);
        this.mTvDialogCancel.setText(StringUtils.isEmpty(this.cancelText) ? "取消" : this.cancelText);
        this.mTvDialogOk.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (CurrencyDialog.this.onDialogCallBack != null) {
                    CurrencyDialog.this.onDialogCallBack.onSure();
                    CurrencyDialog.this.dismiss();
                }
            }
        });
        this.mTvDialogCancel.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (CurrencyDialog.this.onDialogCallBack != null) {
                    CurrencyDialog.this.onDialogCallBack.onCancel();
                    CurrencyDialog.this.dismiss();
                }
            }
        });
        TextView textView = this.mTvDialogMessage2;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void setTitle(String str) {
        this.title = str;
        str = this.mTvDialogTitle;
        if (str != null) {
            str.setText(this.title);
        }
    }

    public void setContent(String str) {
        this.content = str;
        TextView textView = this.mTvDialogMessage;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setContent2(String str) {
        this.content2 = str;
        TextView textView = this.mTvDialogMessage2;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setOkText(String str) {
        this.confirmText = str;
        str = this.mTvDialogOk;
        if (str != null) {
            str.setText(this.confirmText);
        }
    }

    public void setCancelText(String str) {
        this.cancelText = str;
        str = this.mTvDialogCancel;
        if (str != null) {
            str.setText(this.cancelText);
        }
    }
}
