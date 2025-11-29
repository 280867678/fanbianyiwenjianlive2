package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class LotteryLuckyValueTipsDialog extends BaseDialogFragment {
    public double getHeightScale() {
        return 0.2d;
    }

    public double getWidthScale() {
        return 0.7d;
    }

    public static LotteryLuckyValueTipsDialog newInstance() {
        Bundle bundle = new Bundle();
        Fragment lotteryLuckyValueTipsDialog = new LotteryLuckyValueTipsDialog();
        lotteryLuckyValueTipsDialog.setArguments(bundle);
        return lotteryLuckyValueTipsDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_lottery_lucky_value_tips;
    }

    public void initView(View view) {
        view.findViewById(R.id.iv_close).setOnClickListener(new -$$Lambda$LotteryLuckyValueTipsDialog$XmdQIWfP2_QSH5Fu9MagJYZ4pGg());
    }

    public /* synthetic */ void lambda$initView$0$LotteryLuckyValueTipsDialog(View view) {
        dismiss();
    }
}
