package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class LotteryNoticeCenterDialog extends BaseDialogFragment {
    public double getHeightScale() {
        return 0.48d;
    }

    public double getWidthScale() {
        return 0.65d;
    }

    public static LotteryNoticeCenterDialog newInstance() {
        Bundle bundle = new Bundle();
        Fragment lotteryNoticeCenterDialog = new LotteryNoticeCenterDialog();
        lotteryNoticeCenterDialog.setArguments(bundle);
        return lotteryNoticeCenterDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_lottery_notice;
    }

    protected void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_desc);
        textView.setText(R.string.fq_turntable_revision_tips);
        textView2.setText(R.string.fq_turntable_guide_notice_tips);
    }

    protected void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.iv_close).setOnClickListener(new -$$Lambda$LotteryNoticeCenterDialog$aN9IpOQwlc5C6-vHcnAu-4Je-Dk());
    }

    public /* synthetic */ void lambda$initListener$0$LotteryNoticeCenterDialog(View view) {
        dismiss();
    }
}
