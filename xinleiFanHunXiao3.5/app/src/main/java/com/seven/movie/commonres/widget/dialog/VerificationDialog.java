package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.C4053R;
import java.io.IOException;
import pl.droidsonroids.gif.GifDrawable;

/* loaded from: classes10.dex */
public class VerificationDialog extends Dialog {
    private EditText edtVerification;
    private ImageView imgVerification;
    private LinearLayout llTwoBtn;
    private View.OnClickListener onBtnClickListener;
    private View.OnClickListener onClickListener;
    private RelativeLayout rlRefresh;
    private TextView tvConfirm;
    private TextView tvOneBtn;
    private TextView tvTitle;

    public VerificationDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_verification);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        Window window = getWindow();
        window.setLayout(-1, -2);
        window.setGravity(17);
        noCancel(false);
        initView();
    }

    public void initView() {
        this.tvTitle = (TextView) findViewById(C4053R.C4058id.tv_title);
        this.imgVerification = (ImageView) findViewById(C4053R.C4058id.img_verification);
        this.tvConfirm = (TextView) findViewById(C4053R.C4058id.tv_confirm);
        this.llTwoBtn = (LinearLayout) findViewById(C4053R.C4058id.ll_two_btn);
        this.tvOneBtn = (TextView) findViewById(C4053R.C4058id.tv_one_btn);
        this.edtVerification = (EditText) findViewById(C4053R.C4058id.edt_verification);
        this.rlRefresh = (RelativeLayout) findViewById(C4053R.C4058id.rl_refresh);
        this.rlRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$VerificationDialog$OkG68LJHrEgxYToU-Ie4v5FNhZY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerificationDialog.this.lambda$initView$0$VerificationDialog(view);
            }
        });
        this.tvConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$VerificationDialog$4e3k3fJ1NbCx-lKlbcMcz3DLV8g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerificationDialog.this.lambda$initView$1$VerificationDialog(view);
            }
        });
        this.edtVerification.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.commonres.widget.dialog.VerificationDialog.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                VerificationDialog.this.setSelectBtn(editable.toString().length() > 0);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$VerificationDialog(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$VerificationDialog(View view) {
        View.OnClickListener onClickListener = this.onBtnClickListener;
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
            this.tvConfirm.setBackgroundResource(C4053R.C4057drawable.btn_white_nomal);
            return;
        }
        this.tvConfirm.setEnabled(false);
        this.tvConfirm.setBackgroundResource(C4053R.C4057drawable.btn_white_enable_nomal);
    }

    public void setImageView(Bitmap bitmap, byte[] bArr, int i) {
        if (i == 1) {
            this.imgVerification.setImageBitmap(bitmap);
        } else if (i == 2) {
            try {
                this.imgVerification.setImageDrawable(new GifDrawable(bArr));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public String getText() {
        return this.edtVerification.getText().toString().trim();
    }

    public void setRefreshListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setBtnOnClickListener(View.OnClickListener onClickListener) {
        this.onBtnClickListener = onClickListener;
    }
}
