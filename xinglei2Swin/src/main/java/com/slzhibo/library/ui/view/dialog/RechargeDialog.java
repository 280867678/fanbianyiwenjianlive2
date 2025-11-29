package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class RechargeDialog extends BaseDialogFragment {
    private static final String TIPS = "tips";
    private OnClickListener rechargeListener;

    public static RechargeDialog newInstance(OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        bundle.putString(TIPS, "");
        Fragment rechargeDialog = new RechargeDialog();
        rechargeDialog.setRechargeListener(onClickListener);
        rechargeDialog.setArguments(bundle);
        return rechargeDialog;
    }

    public static RechargeDialog newInstance(String str, OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        bundle.putString(TIPS, str);
        str = new RechargeDialog();
        str.setRechargeListener(onClickListener);
        str.setArguments(bundle);
        return str;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        CharSequence argumentsString = getArgumentsString(TIPS);
        if (TextUtils.isEmpty(argumentsString)) {
            textView.setText(R.string.fq_money_not_enough);
        } else {
            textView.setText(argumentsString);
        }
        view.findViewById(R.id.tv_sure).setOnClickListener(new -$$Lambda$RechargeDialog$esw7yt8eo9dIAWrRg-8PrPINKoA());
        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$RechargeDialog$qoOGSEdvTaqobNyMwsXGS-uta8M());
    }

    public /* synthetic */ void lambda$initView$0$RechargeDialog(View view) {
        dismiss();
        OnClickListener onClickListener = this.rechargeListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$RechargeDialog(View view) {
        dismiss();
    }

    public OnClickListener getAuthListener() {
        return this.rechargeListener;
    }

    private void setRechargeListener(OnClickListener onClickListener) {
        this.rechargeListener = onClickListener;
    }
}
