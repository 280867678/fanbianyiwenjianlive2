package com.one.tomato.mvp.p080ui.agent.view;

import android.view.View;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$1 */
/* compiled from: AgentPerformanceActivity.kt */
final class AgentPerformanceActivity$initView$1 implements View.OnClickListener {
    final /* synthetic */ AgentPerformanceActivity this$0;

    AgentPerformanceActivity$initView$1(AgentPerformanceActivity agentPerformanceActivity) {
        this.this$0 = agentPerformanceActivity;
    }

    public final void onClick(View view) {
        AgentRecordActivity.Companion.startAct(AgentPerformanceActivity.access$getMContext$p(this.this$0), 1);
    }
}
