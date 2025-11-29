package com.seven.movie.agent.mvp.adapter.provider;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonres.widget.SwitchButton;

class QuotaConversionBalanceProvider$1 implements OnClickListener {
    final /* synthetic */ QuotaConversionBalanceProvider this$0;
    final /* synthetic */ SwitchButton val$switchButton;

    QuotaConversionBalanceProvider$1(QuotaConversionBalanceProvider quotaConversionBalanceProvider, SwitchButton switchButton) {
        this.this$0 = quotaConversionBalanceProvider;
        this.val$switchButton = switchButton;
    }

    public void onClick(View view) {
        this.this$0.mOnClickListener.onSwitchData(this.val$switchButton.isChecked());
    }
}
