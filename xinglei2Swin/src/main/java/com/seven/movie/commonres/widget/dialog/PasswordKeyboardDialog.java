package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.widget.PayPasswordView;
import com.seven.movie.commonres.widget.PayPasswordView.InputCompleteListener;
import com.seven.movie.commonservice.cache.entity.SessionUser;

public class PasswordKeyboardDialog extends Dialog implements OnClickListener {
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

    public interface PasswordKeyBoardListener {
        void forgetPassword();

        void inputFinish();
    }

    public PasswordKeyboardDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_password_keyboard);
        initWindow();
        initView();
    }

    public void initWindow() {
        Window window = getWindow();
        LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
    }

    public void initView() {
        this.payPasswordView = (PayPasswordView) findViewById(R$id.ppv_password);
        this.tvNum1 = (Button) findViewById(R$id.tv_num_1);
        this.tvNum2 = (Button) findViewById(R$id.tv_num_2);
        this.tvNum3 = (Button) findViewById(R$id.tv_num_3);
        this.tvNum4 = (Button) findViewById(R$id.tv_num_4);
        this.tvNum5 = (Button) findViewById(R$id.tv_num_5);
        this.tvNum6 = (Button) findViewById(R$id.tv_num_6);
        this.tvNum7 = (Button) findViewById(R$id.tv_num_7);
        this.tvNum8 = (Button) findViewById(R$id.tv_num_8);
        this.tvNum9 = (Button) findViewById(R$id.tv_num_9);
        this.tvNum0 = (Button) findViewById(R$id.tv_num_0);
        this.ivRemove = (ImageView) findViewById(R$id.iv_remove);
        this.tvForget = (TextView) findViewById(R$id.tv_forget);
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
            this.payPasswordView.setInputCompleteListener(new InputCompleteListener() {
                public void invalidContent() {
                }

                public void inputComplete() {
                    PasswordKeyboardDialog.this.passwordKeyBoard.inputFinish();
                }
            });
        }
    }

    public void onClick(View view) {
        view = view.getId();
        if (view == R$id.tv_num_1) {
            this.payPasswordView.setPassword("1");
        } else if (view == R$id.tv_num_2) {
            this.payPasswordView.setPassword("2");
        } else if (view == R$id.tv_num_3) {
            this.payPasswordView.setPassword("3");
        } else if (view == R$id.tv_num_4) {
            this.payPasswordView.setPassword("4");
        } else if (view == R$id.tv_num_5) {
            this.payPasswordView.setPassword("5");
        } else if (view == R$id.tv_num_6) {
            this.payPasswordView.setPassword("6");
        } else if (view == R$id.tv_num_7) {
            this.payPasswordView.setPassword("7");
        } else if (view == R$id.tv_num_8) {
            this.payPasswordView.setPassword("8");
        } else if (view == R$id.tv_num_9) {
            this.payPasswordView.setPassword(SessionUser.AUTH_COMMENT);
        } else if (view == R$id.tv_num_0) {
            this.payPasswordView.setPassword("0");
        } else if (view == R$id.iv_remove) {
            this.payPasswordView.removePass();
        } else if (view == R$id.tv_forget) {
            view = this.passwordKeyBoard;
            if (view != null) {
                view.forgetPassword();
            }
        }
    }

    public void setPasswordKeyBoardListener(final PasswordKeyBoardListener passwordKeyBoardListener) {
        this.passwordKeyBoard = passwordKeyBoardListener;
        PayPasswordView payPasswordView = this.payPasswordView;
        if (payPasswordView != null) {
            payPasswordView.setInputCompleteListener(new InputCompleteListener() {
                public void invalidContent() {
                }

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

    public void dismiss() {
        super.dismiss();
        clearPassword();
    }
}
