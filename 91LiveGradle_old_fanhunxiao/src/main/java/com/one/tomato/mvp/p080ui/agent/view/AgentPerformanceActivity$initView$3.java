package com.one.tomato.mvp.p080ui.agent.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.dialog.AgentRankDialog;
import com.one.tomato.entity.AgentPerformanceBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$3 */
/* compiled from: AgentPerformanceActivity.kt */
final class AgentPerformanceActivity$initView$3 implements View.OnClickListener {
    final /* synthetic */ AgentPerformanceActivity this$0;

    AgentPerformanceActivity$initView$3(AgentPerformanceActivity agentPerformanceActivity) {
        this.this$0 = agentPerformanceActivity;
    }

    public final void onClick(View view) {
        AgentPerformanceBean.AgentLevelCfgBean agentLevelCfg;
        AgentPerformanceBean.AgentLevelCfgBean agentLevelCfg2;
        if (AgentPerformanceActivity.access$getBean$p(this.this$0) != null) {
            AgentPerformanceBean access$getBean$p = AgentPerformanceActivity.access$getBean$p(this.this$0);
            if ((access$getBean$p != null ? access$getBean$p.getCurrentLevel() : 0) < 5) {
                Context access$getMContext$p = AgentPerformanceActivity.access$getMContext$p(this.this$0);
                Integer num = null;
                if (access$getMContext$p != null) {
                    AgentRankDialog agentRankDialog = new AgentRankDialog(access$getMContext$p);
                    agentRankDialog.setTitle("升级提示");
                    StringBuilder sb = new StringBuilder();
                    sb.append("当前为");
                    sb.append(this.this$0.getLecel());
                    sb.append("，");
                    sb.append(this.this$0.getNextLevel());
                    sb.append("还需");
                    AgentPerformanceBean access$getBean$p2 = AgentPerformanceActivity.access$getBean$p(this.this$0);
                    sb.append((access$getBean$p2 == null || (agentLevelCfg2 = access$getBean$p2.getAgentLevelCfg()) == null) ? null : Integer.valueOf(agentLevelCfg2.getNextMemberAmount()));
                    sb.append("直推付费会员+");
                    AgentPerformanceBean access$getBean$p3 = AgentPerformanceActivity.access$getBean$p(this.this$0);
                    if (!(access$getBean$p3 == null || (agentLevelCfg = access$getBean$p3.getAgentLevelCfg()) == null)) {
                        num = Integer.valueOf(agentLevelCfg.getNextAgentAmount());
                    }
                    sb.append(num);
                    sb.append("直属");
                    sb.append(this.this$0.getLecel());
                    sb.append("以上");
                    agentRankDialog.setMessage(sb.toString());
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            }
        }
    }
}
