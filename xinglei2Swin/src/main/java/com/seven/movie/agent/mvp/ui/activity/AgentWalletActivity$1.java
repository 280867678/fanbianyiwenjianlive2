package com.seven.movie.agent.mvp.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;

class AgentWalletActivity$1 implements OnClickListener {
    final /* synthetic */ AgentWalletActivity this$0;

    AgentWalletActivity$1(AgentWalletActivity agentWalletActivity) {
        this.this$0 = agentWalletActivity;
    }

    public void onClick(View view) {
        StartActivityUtils.promotionInvatationBuy();
    }
}
