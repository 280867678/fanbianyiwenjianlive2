package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class NetworkPromptDialog extends BaseDialogFragment {
    private static final String CANCEL_STR = "cancelStr";
    private static final String SURE_STR = "sureStr";
    private static final String TIPS = "tips";
    private OnClickListener cancelListener;
    private OnClickListener sureListener;

    public static NetworkPromptDialog newInstance(String str, String str2, String str3, OnClickListener onClickListener, OnClickListener onClickListener2) {
        Bundle bundle = new Bundle();
        Fragment networkPromptDialog = new NetworkPromptDialog();
        networkPromptDialog.setArguments(bundle);
        bundle.putString(TIPS, str);
        bundle.putString(SURE_STR, str2);
        bundle.putString(CANCEL_STR, str3);
        networkPromptDialog.setCancelListener(onClickListener2);
        networkPromptDialog.setSureListener(onClickListener);
        return networkPromptDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_cancel);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_sure);
        textView.setText(getArgumentsString(TIPS));
        textView2.setText(getArgumentsString(CANCEL_STR));
        textView3.setText(getArgumentsString(SURE_STR));
        textView2.setOnClickListener(new -$$Lambda$NetworkPromptDialog$VUibBWb7yKd9B4f-Rq11A-zHKoE());
        textView3.setOnClickListener(new -$$Lambda$NetworkPromptDialog$0M9Yf_iXf9W4K7pAnC2x05NzqJg());
    }

    public /* synthetic */ void lambda$initView$0$NetworkPromptDialog(View view) {
        if (this.cancelListener != null) {
            dismiss();
            this.cancelListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$NetworkPromptDialog(View view) {
        if (this.sureListener != null) {
            dismiss();
            this.sureListener.onClick(view);
        }
    }

    public OnClickListener getSureListener() {
        return this.sureListener;
    }

    private void setSureListener(OnClickListener onClickListener) {
        this.sureListener = onClickListener;
    }

    public OnClickListener getCancelListener() {
        return this.cancelListener;
    }

    private void setCancelListener(OnClickListener onClickListener) {
        this.cancelListener = onClickListener;
    }
}
