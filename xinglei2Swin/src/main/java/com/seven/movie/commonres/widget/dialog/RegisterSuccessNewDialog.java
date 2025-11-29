package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.utils.RegisterUtils;

public class RegisterSuccessNewDialog extends Dialog {
    ImageView ivClose;
    ImageView ivPrivilege;
    ImageView ivShare;
    private int num;
    private OnClickListener onCloseClickListener;
    private OnClickListener onPrivilegeListener;
    private OnClickListener onShareListener;
    TextView tvRegisterInfo;
    private int type;

    public RegisterSuccessNewDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_new_register_success);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        initId();
    }

    public void initId() {
        this.ivShare = (ImageView) findViewById(R$id.iv_share);
        this.ivPrivilege = (ImageView) findViewById(R$id.iv_privilege);
        this.ivClose = (ImageView) findViewById(R$id.iv_close);
        this.tvRegisterInfo = (TextView) findViewById(R$id.tv_vip);
        setRegisterText(this.type, this.num);
        this.ivShare.setOnClickListener(new -$$Lambda$RegisterSuccessNewDialog$k6l88AHBj8quLf91BE6O9E2PBjE());
        this.ivPrivilege.setOnClickListener(new -$$Lambda$RegisterSuccessNewDialog$GAeC8F88NZGCLU0sEaWhPMMvKpw());
        this.ivClose.setOnClickListener(new -$$Lambda$RegisterSuccessNewDialog$DOdPFKKiawayzVVfwXg_rdqDAiI());
    }

    public /* synthetic */ void lambda$initId$0$RegisterSuccessNewDialog(View view) {
        hiddenDialog();
        OnClickListener onClickListener = this.onShareListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initId$1$RegisterSuccessNewDialog(View view) {
        hiddenDialog();
        OnClickListener onClickListener = this.onPrivilegeListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initId$2$RegisterSuccessNewDialog(View view) {
        hiddenDialog();
        OnClickListener onClickListener = this.onCloseClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setShareClickListener(OnClickListener onClickListener) {
        this.onShareListener = onClickListener;
    }

    public void setPrivilegeClickListener(OnClickListener onClickListener) {
        this.onPrivilegeListener = onClickListener;
    }

    public void setOnCloseClickListener(OnClickListener onClickListener) {
        this.onCloseClickListener = onClickListener;
    }

    public void showDialog() {
        if (!isShowing()) {
            show();
        }
    }

    public void hiddenDialog() {
        if (isShowing()) {
            dismiss();
        }
    }

    public void setText(int i, int i2) {
        if (this.tvRegisterInfo != null) {
            setRegisterText(i, i2);
        }
    }

    public void setRegisterText(int i, int i2) {
        this.tvRegisterInfo.setText(RegisterUtils.getRegisterInfo(i, i2));
    }
}
