package com.seven.movie.player.mvp.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.R;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import java.util.List;

/* loaded from: classes2.dex */
public class JoinVipDialog extends Dialog {
    List<ResourceEntity> mList;
    CallBack onCallBack;
    private int selectId;
    private String title;
    private TextView tvCancel;
    private TextView tvConfirm;
    private TextView tvTitle;

    /* loaded from: classes2.dex */
    public interface CallBack {
        void onGoUser();
    }

    public void setOnCallBack(CallBack callBack) {
        this.onCallBack = callBack;
    }

    public JoinVipDialog(@NonNull Context context) {
        super(context, R.style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.seven.movie.player.R.layout.dialog_join_vip);
        initView();
        setupView();
        getWindow().setWindowAnimations(R.style.dialogWindowAnim);
    }

    private void initView() {
        this.tvTitle = (TextView) findViewById(com.seven.movie.player.R.id.tv_title);
        this.tvCancel = (TextView) findViewById(com.seven.movie.player.R.id.tv_cancel);
        this.tvConfirm = (TextView) findViewById(com.seven.movie.player.R.id.tv_confirm);
    }

    public void setTitle(String str) {
        this.title = str;
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(str);
        }
    }

    private void setupView() {
        if (!this.title.equals("")) {
            this.tvTitle.setText(this.title);
        }
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.-$$Lambda$JoinVipDialog$6di8WloI1C8-cCUhhajhVR9eE0U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JoinVipDialog.this.lambda$setupView$0$JoinVipDialog(view);
            }
        });
        this.tvConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.-$$Lambda$JoinVipDialog$HPHfa9rSQuH10PcUGis224A7Xh8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JoinVipDialog.this.lambda$setupView$1$JoinVipDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$setupView$0$JoinVipDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$setupView$1$JoinVipDialog(View view) {
        dismiss();
        CallBack callBack = this.onCallBack;
        if (callBack != null) {
            callBack.onGoUser();
        }
    }
}
