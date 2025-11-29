package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.PayPasswordView;
import com.seven.movie.commonservice.cache.entity.SessionUser;

/* loaded from: classes10.dex */
public class PasswordKeyboardDialog extends Dialog implements View.OnClickListener {
    private ImageView ivRemove;
    private PasswordKeyBoardListener passwordKeyBoard;
    private PayPasswordView payPasswordView;
    private TextView tvForget;
    private Button tvNum0;
    private Button tvNum1;
    private Button tvNum2;
    private Button tvNum3;
    private Button tvNum4;
    private Button tvNum5;
    private Button tvNum6;
    private Button tvNum7;
    private Button tvNum8;
    private Button tvNum9;

    /* loaded from: classes10.dex */
    public interface PasswordKeyBoardListener {
        void forgetPassword();

        void inputFinish();
    }

    public PasswordKeyboardDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_password_keyboard);
        initWindow();
        initView();
    }

    public void initWindow() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
    }

    public void initView() {
        this.payPasswordView = (PayPasswordView) findViewById(C4053R.C4058id.ppv_password);
        this.tvNum1 = (Button) findViewById(C4053R.C4058id.tv_num_1);
        this.tvNum2 = (Button) findViewById(C4053R.C4058id.tv_num_2);
        this.tvNum3 = (Button) findViewById(C4053R.C4058id.tv_num_3);
        this.tvNum4 = (Button) findViewById(C4053R.C4058id.tv_num_4);
        this.tvNum5 = (Button) findViewById(C4053R.C4058id.tv_num_5);
        this.tvNum6 = (Button) findViewById(C4053R.C4058id.tv_num_6);
        this.tvNum7 = (Button) findViewById(C4053R.C4058id.tv_num_7);
        this.tvNum8 = (Button) findViewById(C4053R.C4058id.tv_num_8);
        this.tvNum9 = (Button) findViewById(C4053R.C4058id.tv_num_9);
        this.tvNum0 = (Button) findViewById(C4053R.C4058id.tv_num_0);
        this.ivRemove = (ImageView) findViewById(C4053R.C4058id.iv_remove);
        this.tvForget = (TextView) findViewById(C4053R.C4058id.tv_forget);
        this.tvNum1.setOnClickListener(this);
        this.tvNum2.setOnClickListener(this);
        this.tvNum3.setOnClickListener(this);
        this.tvNum4.setOnClickListener(this);
        this.tvNum5.setOnClickListener(this);
        this.tvNum6.setOnClickListener(this);
        this.tvNum7.setOnClickListener(this);
        this.tvNum8.setOnClickListener(this);
        this.tvNum9.setOnClickListener(this);
        this.tvNum0.setOnClickListener(this);
        this.ivRemove.setOnClickListener(this);
        this.tvForget.setOnClickListener(this);
        this.payPasswordView.setEditTextInputType();
        if (this.passwordKeyBoard != null) {
            this.payPasswordView.setInputCompleteListener(new PayPasswordView.InputCompleteListener() { // from class: com.seven.movie.commonres.widget.dialog.PasswordKeyboardDialog.1
                @Override // com.seven.movie.commonres.widget.PayPasswordView.InputCompleteListener
                public void invalidContent() {
                }

                @Override // com.seven.movie.commonres.widget.PayPasswordView.InputCompleteListener
                public void inputComplete() {
                    PasswordKeyboardDialog.this.passwordKeyBoard.inputFinish();
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PasswordKeyBoardListener passwordKeyBoardListener;
        int id = view.getId();
        if (id == C4053R.C4058id.tv_num_1) {
            this.payPasswordView.setPassword("1");
        } else if (id == C4053R.C4058id.tv_num_2) {
            this.payPasswordView.setPassword("2");
        } else if (id == C4053R.C4058id.tv_num_3) {
            this.payPasswordView.setPassword("3");
        } else if (id == C4053R.C4058id.tv_num_4) {
            this.payPasswordView.setPassword("4");
        } else if (id == C4053R.C4058id.tv_num_5) {
            this.payPasswordView.setPassword("5");
        } else if (id == C4053R.C4058id.tv_num_6) {
            this.payPasswordView.setPassword("6");
        } else if (id == C4053R.C4058id.tv_num_7) {
            this.payPasswordView.setPassword("7");
        } else if (id == C4053R.C4058id.tv_num_8) {
            this.payPasswordView.setPassword("8");
        } else if (id == C4053R.C4058id.tv_num_9) {
            this.payPasswordView.setPassword(SessionUser.AUTH_COMMENT);
        } else if (id == C4053R.C4058id.tv_num_0) {
            this.payPasswordView.setPassword("0");
        } else if (id == C4053R.C4058id.iv_remove) {
            this.payPasswordView.removePass();
        } else if (id == C4053R.C4058id.tv_forget && (passwordKeyBoardListener = this.passwordKeyBoard) != null) {
            passwordKeyBoardListener.forgetPassword();
        }
    }

    public void setPasswordKeyBoardListener(final PasswordKeyBoardListener passwordKeyBoardListener) {
        this.passwordKeyBoard = passwordKeyBoardListener;
        PayPasswordView payPasswordView = this.payPasswordView;
        if (payPasswordView != null) {
            payPasswordView.setInputCompleteListener(new PayPasswordView.InputCompleteListener() { // from class: com.seven.movie.commonres.widget.dialog.PasswordKeyboardDialog.2
                @Override // com.seven.movie.commonres.widget.PayPasswordView.InputCompleteListener
                public void invalidContent() {
                }

                @Override // com.seven.movie.commonres.widget.PayPasswordView.InputCompleteListener
                public void inputComplete() {
                    passwordKeyBoardListener.inputFinish();
                }
            });
        }
    }

    public String getPassword() {
        PayPasswordView payPasswordView = this.payPasswordView;
        return payPasswordView != null ? payPasswordView.getEditContent() : "";
    }

    public void clearPassword() {
        this.payPasswordView.ClearAllInput();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        clearPassword();
    }
}
