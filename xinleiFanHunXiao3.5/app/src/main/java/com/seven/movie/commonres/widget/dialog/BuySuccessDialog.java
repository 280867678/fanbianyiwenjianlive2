package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class BuySuccessDialog extends Dialog {
    private String content;
    private String info;
    private ImageView ivClose;
    private ImageView ivIcon;
    private int resId;
    private String title;
    private TextView tvContent;
    private TextView tvInfo;
    private TextView tvTitle;

    public BuySuccessDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_buy_success);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        int i;
        this.ivIcon = (ImageView) findViewById(C4053R.C4058id.iv_user_vip);
        this.tvTitle = (TextView) findViewById(C4053R.C4058id.tv_user_time);
        this.tvContent = (TextView) findViewById(C4053R.C4058id.tv_user_time_info);
        this.tvInfo = (TextView) findViewById(C4053R.C4058id.tv_user_info);
        this.ivClose = (ImageView) findViewById(C4053R.C4058id.iv_close);
        this.tvContent.setText("小撸怡情～");
        ImageView imageView = this.ivIcon;
        if (!(imageView == null || (i = this.resId) == 0)) {
            imageView.setImageResource(i);
        }
        if (this.tvTitle != null && !TextUtils.isEmpty(this.title)) {
            this.tvTitle.setText(this.title);
        }
        if (this.tvContent != null && !TextUtils.isEmpty(this.content)) {
            this.tvContent.setText(this.content);
        }
        if (this.tvInfo != null && !TextUtils.isEmpty(this.info)) {
            this.tvInfo.setText(this.info);
        }
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$BuySuccessDialog$GamJMfv113BZr3ViL3GMVAJOM2I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BuySuccessDialog.this.lambda$initView$0$BuySuccessDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$BuySuccessDialog(View view) {
        dismiss();
    }

    public void setIvIcon(int i) {
        this.resId = i;
        ImageView imageView = this.ivIcon;
        if (imageView != null && i != 0) {
            imageView.setImageResource(i);
        }
    }

    public void setTitle(String str) {
        this.title = str;
        if (this.tvTitle != null && !TextUtils.isEmpty(str)) {
            this.tvTitle.setText(str);
        }
    }

    public void setContent(String str) {
        this.content = str;
        if (this.tvContent != null && !TextUtils.isEmpty(str)) {
            this.tvTitle.setText(str);
        }
    }

    public void setInfo(String str) {
        this.info = str;
        if (this.tvInfo != null && !TextUtils.isEmpty(str)) {
            this.tvInfo.setText(str);
        }
    }
}
