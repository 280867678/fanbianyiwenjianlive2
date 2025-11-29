package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import pl.droidsonroids.gif.GifDrawable;

public class VerificationDialog extends Dialog {
    private EditText edtVerification;
    private ImageView imgVerification;
    private LinearLayout llTwoBtn;
    private OnClickListener onBtnClickListener;
    private OnClickListener onClickListener;
    private RelativeLayout rlRefresh;
    private TextView tvConfirm;
    private TextView tvOneBtn;
    private TextView tvTitle;

    public VerificationDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_verification);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        bundle = getWindow();
        bundle.setLayout(-1, -2);
        bundle.setGravity(17);
        noCancel(null);
        initView();
    }

    public void initView() {
        this.tvTitle = (TextView) findViewById(R$id.tv_title);
        this.imgVerification = (ImageView) findViewById(R$id.img_verification);
        this.tvConfirm = (TextView) findViewById(R$id.tv_confirm);
        this.llTwoBtn = (LinearLayout) findViewById(R$id.ll_two_btn);
        this.tvOneBtn = (TextView) findViewById(R$id.tv_one_btn);
        this.edtVerification = (EditText) findViewById(R$id.edt_verification);
        this.rlRefresh = (RelativeLayout) findViewById(R$id.rl_refresh);
        this.rlRefresh.setOnClickListener(new -$$Lambda$VerificationDialog$OkG68LJHrEgxYToU-Ie4v5FNhZY());
        this.tvConfirm.setOnClickListener(new -$$Lambda$VerificationDialog$4e3k3fJ1NbCx-lKlbcMcz3DLV8g());
        this.edtVerification.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void afterTextChanged(Editable editable) {
                VerificationDialog.this.setSelectBtn(editable.toString().length() > null ? true : null);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$VerificationDialog(View view) {
        OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$VerificationDialog(View view) {
        OnClickListener onClickListener = this.onBtnClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void noCancel(boolean z) {
        setCanceledOnTouchOutside(z);
        setCancelable(z);
    }

    public void setSelectBtn(boolean z) {
        if (z) {
            this.tvConfirm.setEnabled(true);
            this.tvConfirm.setBackgroundResource(R$drawable.btn_white_nomal);
            return;
        }
        this.tvConfirm.setEnabled(false);
        this.tvConfirm.setBackgroundResource(R$drawable.btn_white_enable_nomal);
    }

    public void setImageView(Bitmap bitmap, byte[] bArr, int i) {
        if (i == 1) {
            this.imgVerification.setImageBitmap(bitmap);
        } else if (i == 2) {
            try {
                this.imgVerification.setImageDrawable(new GifDrawable(bArr));
            } catch (Bitmap bitmap2) {
                bitmap2.printStackTrace();
            }
        }
    }

    public String getText() {
        return this.edtVerification.getText().toString().trim();
    }

    public void setRefreshListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setBtnOnClickListener(OnClickListener onClickListener) {
        this.onBtnClickListener = onClickListener;
    }
}
