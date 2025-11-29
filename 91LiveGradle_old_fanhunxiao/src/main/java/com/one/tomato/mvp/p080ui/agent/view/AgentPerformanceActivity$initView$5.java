package com.one.tomato.mvp.p080ui.agent.view;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.one.tomato.dialog.AgentIncomeToPackageDialog;
import com.one.tomato.dialog.AgentRankDialog;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$5 */
/* compiled from: AgentPerformanceActivity.kt */
final class AgentPerformanceActivity$initView$5 implements View.OnClickListener {
    final /* synthetic */ AgentPerformanceActivity this$0;

    AgentPerformanceActivity$initView$5(AgentPerformanceActivity agentPerformanceActivity) {
        this.this$0 = agentPerformanceActivity;
    }

    public final void onClick(View view) {
        Context access$getMContext$p = AgentPerformanceActivity.access$getMContext$p(this.this$0);
        if (access$getMContext$p != null) {
            final AgentRankDialog agentRankDialog = new AgentRankDialog(access$getMContext$p);
            agentRankDialog.setTitle("特别提示");
            SpannableString spannableString = new SpannableString("请留意，" + "代理收益至钱包余额后操作不可逆，且不可转回。钱包余额" + "可在社区、直播、游戏消费");
            Context access$getMContext$p2 = AgentPerformanceActivity.access$getMContext$p(this.this$0);
            if (access$getMContext$p2 != null) {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(access$getMContext$p2, R.color.color_FC4C7B)), 4, 30, 18);
                agentRankDialog.setMessage(spannableString);
                agentRankDialog.setConfirmButton("我知道了", new View.OnClickListener(this) {
                    /* class com.one.tomato.mvp.p080ui.agent.view.AgentPerformanceActivity$initView$5.View$OnClickListenerC24091 */
                    final /* synthetic */ AgentPerformanceActivity$initView$5 this$0;

                    {
                        this.this$0 = r1;
                    }

                    public final void onClick(View view) {
                        agentRankDialog.dismiss();
                        new AgentIncomeToPackageDialog(AgentPerformanceActivity.access$getMContext$p(this.this$0.this$0), AgentPerformanceActivity.access$getBean$p(this.this$0.this$0));
                    }
                });
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
        Intrinsics.throwNpe();
        throw null;
    }
}
