package com.slzhibo.library.p095ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment;

/* renamed from: com.slzhibo.library.ui.view.dialog.LotteryLuckyValueTipsDialog */
public class LotteryLuckyValueTipsDialog extends BaseDialogFragment {
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 0.2d;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.7d;
    }

    public static LotteryLuckyValueTipsDialog newInstance() {
        Bundle bundle = new Bundle();
        LotteryLuckyValueTipsDialog lotteryLuckyValueTipsDialog = new LotteryLuckyValueTipsDialog();
        lotteryLuckyValueTipsDialog.setArguments(bundle);
        return lotteryLuckyValueTipsDialog;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_lottery_lucky_value_tips;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.View$OnClickListenerC3624xf329666 */

            public final void onClick(View view) {
                LotteryLuckyValueTipsDialog.this.lambda$initView$0$LotteryLuckyValueTipsDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$LotteryLuckyValueTipsDialog(View view) {
        dismiss();
    }
}
