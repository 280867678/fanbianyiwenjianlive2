package com.one.tomato.mvp.p080ui.agent.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.p083ui.income.IncomeActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$4 */
/* compiled from: AgentPerformanceActivity.kt */
final class AgentPerformanceActivity$initView$4 implements View.OnClickListener {
    final /* synthetic */ AgentPerformanceActivity this$0;

    AgentPerformanceActivity$initView$4(AgentPerformanceActivity agentPerformanceActivity) {
        this.this$0 = agentPerformanceActivity;
    }

    public final void onClick(View view) {
        IncomeActivity.Companion companion = IncomeActivity.Companion;
        Context access$getMContext$p = AgentPerformanceActivity.access$getMContext$p(this.this$0);
        if (access$getMContext$p != null) {
            companion.startActivity(access$getMContext$p, 5);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
