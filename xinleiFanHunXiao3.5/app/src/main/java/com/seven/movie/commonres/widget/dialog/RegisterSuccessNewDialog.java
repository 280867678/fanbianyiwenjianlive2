package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.RegisterUtils;

/* loaded from: classes10.dex */
public class RegisterSuccessNewDialog extends Dialog {
    ImageView ivClose;
    ImageView ivPrivilege;
    ImageView ivShare;
    private int num;
    private View.OnClickListener onCloseClickListener;
    private View.OnClickListener onPrivilegeListener;
    private View.OnClickListener onShareListener;
    TextView tvRegisterInfo;
    private int type;

    public RegisterSuccessNewDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_new_register_success);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        initId();
    }

    public void initId() {
        this.ivShare = (ImageView) findViewById(C4053R.C4058id.iv_share);
        this.ivPrivilege = (ImageView) findViewById(C4053R.C4058id.iv_privilege);
        this.ivClose = (ImageView) findViewById(C4053R.C4058id.iv_close);
        this.tvRegisterInfo = (TextView) findViewById(C4053R.C4058id.tv_vip);
        setRegisterText(this.type, this.num);
        this.ivShare.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$RegisterSuccessNewDialog$k6l88AHBj8quLf91BE6O9E2PBjE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterSuccessNewDialog.this.lambda$initId$0$RegisterSuccessNewDialog(view);
            }
        });
        this.ivPrivilege.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$RegisterSuccessNewDialog$GAeC8F88NZGCLU0sEaWhPMMvKpw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterSuccessNewDialog.this.lambda$initId$1$RegisterSuccessNewDialog(view);
            }
        });
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$RegisterSuccessNewDialog$DOdPFKKiawayzVVfwXg_rdqDAiI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterSuccessNewDialog.this.lambda$initId$2$RegisterSuccessNewDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initId$0$RegisterSuccessNewDialog(View view) {
        hiddenDialog();
        View.OnClickListener onClickListener = this.onShareListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initId$1$RegisterSuccessNewDialog(View view) {
        hiddenDialog();
        View.OnClickListener onClickListener = this.onPrivilegeListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initId$2$RegisterSuccessNewDialog(View view) {
        hiddenDialog();
        View.OnClickListener onClickListener = this.onCloseClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setShareClickListener(View.OnClickListener onClickListener) {
        this.onShareListener = onClickListener;
    }

    public void setPrivilegeClickListener(View.OnClickListener onClickListener) {
        this.onPrivilegeListener = onClickListener;
    }

    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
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
