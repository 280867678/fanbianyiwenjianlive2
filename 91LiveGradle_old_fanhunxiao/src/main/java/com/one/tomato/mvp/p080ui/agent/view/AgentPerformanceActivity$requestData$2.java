package com.one.tomato.mvp.p080ui.agent.view;

import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.AgentPerformanceBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$requestData$2 */
/* compiled from: AgentPerformanceActivity.kt */
public final class AgentPerformanceActivity$requestData$2 extends ApiDisposableObserver<AgentPerformanceBean> {
    final /* synthetic */ AgentPerformanceActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    AgentPerformanceActivity$requestData$2(AgentPerformanceActivity agentPerformanceActivity) {
        this.this$0 = agentPerformanceActivity;
    }

    public void onResult(AgentPerformanceBean agentPerformanceBean) {
        this.this$0.hideWaitingDialog();
        this.this$0.bean = agentPerformanceBean;
        if (agentPerformanceBean != null) {
            int currentLevel = agentPerformanceBean.getCurrentLevel();
            if (currentLevel == 0) {
                AgentPerformanceActivity agentPerformanceActivity = this.this$0;
                String string = agentPerformanceActivity.getString(R.string.agent_level);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.agent_level)");
                agentPerformanceActivity.setLecel(string);
                AgentPerformanceActivity agentPerformanceActivity2 = this.this$0;
                agentPerformanceActivity2.setNextLevel(this.this$0.getString(R.string.agent_update_next_rank) + this.this$0.getString(R.string.agent_level_1));
            } else if (currentLevel == 1) {
                AgentPerformanceActivity agentPerformanceActivity3 = this.this$0;
                String string2 = agentPerformanceActivity3.getString(R.string.agent_level_1);
                Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.agent_level_1)");
                agentPerformanceActivity3.setLecel(string2);
                AgentPerformanceActivity agentPerformanceActivity4 = this.this$0;
                agentPerformanceActivity4.setNextLevel(this.this$0.getString(R.string.agent_update_next_rank) + this.this$0.getString(R.string.agent_level_2));
            } else if (currentLevel == 2) {
                AgentPerformanceActivity agentPerformanceActivity5 = this.this$0;
                String string3 = agentPerformanceActivity5.getString(R.string.agent_level_2);
                Intrinsics.checkExpressionValueIsNotNull(string3, "getString(R.string.agent_level_2)");
                agentPerformanceActivity5.setLecel(string3);
                AgentPerformanceActivity agentPerformanceActivity6 = this.this$0;
                agentPerformanceActivity6.setNextLevel(this.this$0.getString(R.string.agent_update_next_rank) + this.this$0.getString(R.string.agent_level_3));
            } else if (currentLevel == 3) {
                AgentPerformanceActivity agentPerformanceActivity7 = this.this$0;
                String string4 = agentPerformanceActivity7.getString(R.string.agent_level_3);
                Intrinsics.checkExpressionValueIsNotNull(string4, "getString(R.string.agent_level_3)");
                agentPerformanceActivity7.setLecel(string4);
                AgentPerformanceActivity agentPerformanceActivity8 = this.this$0;
                agentPerformanceActivity8.setNextLevel(this.this$0.getString(R.string.agent_update_next_rank) + this.this$0.getString(R.string.agent_level_4));
            } else if (currentLevel == 4) {
                AgentPerformanceActivity agentPerformanceActivity9 = this.this$0;
                String string5 = agentPerformanceActivity9.getString(R.string.agent_level_4);
                Intrinsics.checkExpressionValueIsNotNull(string5, "getString(R.string.agent_level_4)");
                agentPerformanceActivity9.setLecel(string5);
                AgentPerformanceActivity agentPerformanceActivity10 = this.this$0;
                agentPerformanceActivity10.setNextLevel(this.this$0.getString(R.string.agent_update_next_rank) + this.this$0.getString(R.string.agent_level_5));
            } else if (currentLevel == 5) {
                AgentPerformanceActivity agentPerformanceActivity11 = this.this$0;
                String string6 = agentPerformanceActivity11.getString(R.string.agent_level_5);
                Intrinsics.checkExpressionValueIsNotNull(string6, "getString(R.string.agent_level_5)");
                agentPerformanceActivity11.setLecel(string6);
                AgentPerformanceActivity agentPerformanceActivity12 = this.this$0;
                String string7 = agentPerformanceActivity12.getString(R.string.agent_level_6);
                Intrinsics.checkExpressionValueIsNotNull(string7, "getString(R.string.agent_level_6)");
                agentPerformanceActivity12.setNextLevel(string7);
            }
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.text_rank);
            if (textView != null) {
                textView.setText(this.this$0.getLecel());
            }
            TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.text_update_rank);
            if (textView2 != null) {
                textView2.setText(this.this$0.getNextLevel());
            }
            TextView textView3 = (TextView) this.this$0._$_findCachedViewById(R$id.text_current_divided);
            if (textView3 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.this$0.getString(R.string.agent_fencheng));
                AgentPerformanceBean.AgentLevelCfgBean agentLevelCfg = agentPerformanceBean.getAgentLevelCfg();
                Intrinsics.checkExpressionValueIsNotNull(agentLevelCfg, "it.agentLevelCfg");
                sb.append(agentLevelCfg.getCurrentLevelRate());
                sb.append("%");
                textView3.setText(sb.toString());
            }
            TextView textView4 = (TextView) this.this$0._$_findCachedViewById(R$id.text_to_divided);
            if (textView4 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.this$0.getString(R.string.agent_fencheng));
                AgentPerformanceBean.AgentLevelCfgBean agentLevelCfg2 = agentPerformanceBean.getAgentLevelCfg();
                Intrinsics.checkExpressionValueIsNotNull(agentLevelCfg2, "it.agentLevelCfg");
                sb2.append(agentLevelCfg2.getNextLevelRate());
                sb2.append("%");
                textView4.setText(sb2.toString());
            }
            TextView textView5 = (TextView) this.this$0._$_findCachedViewById(R$id.text_income);
            if (textView5 != null) {
                textView5.setText(String.valueOf(agentPerformanceBean.getBalance()));
            }
            TextView textView6 = (TextView) this.this$0._$_findCachedViewById(R$id.text_today_income);
            if (textView6 != null) {
                textView6.setText(String.valueOf(agentPerformanceBean.getTodayEarn()));
            }
            TextView textView7 = (TextView) this.this$0._$_findCachedViewById(R$id.text_yesterday_income);
            if (textView7 != null) {
                textView7.setText(String.valueOf(agentPerformanceBean.getYesterdayEarn()));
            }
            TextView textView8 = (TextView) this.this$0._$_findCachedViewById(R$id.text_total_income);
            if (textView8 != null) {
                textView8.setText(String.valueOf(agentPerformanceBean.getTotalEarn()));
            }
            TextView textView9 = (TextView) this.this$0._$_findCachedViewById(R$id.text_promote_num_1);
            if (textView9 != null) {
                textView9.setText(agentPerformanceBean.getChildPersons() + "人");
            }
            TextView textView10 = (TextView) this.this$0._$_findCachedViewById(R$id.text_promote_num_2);
            if (textView10 != null) {
                textView10.setText(agentPerformanceBean.getChildPayPersons() + "人");
            }
            TextView textView11 = (TextView) this.this$0._$_findCachedViewById(R$id.text_promote_num_3);
            if (textView11 != null) {
                textView11.setText(agentPerformanceBean.getChildAgentPersons() + "人");
            }
            TextView textView12 = (TextView) this.this$0._$_findCachedViewById(R$id.promote_income_2);
            if (textView12 != null) {
                textView12.setText(this.this$0.getString(R.string.agent_share_income) + agentPerformanceBean.getEarnChildAmount() + AppUtil.getString(R.string.common_renmingbi));
            }
            TextView textView13 = (TextView) this.this$0._$_findCachedViewById(R$id.promote_income_3);
            if (textView13 != null) {
                textView13.setText(this.this$0.getString(R.string.agent_share_income) + agentPerformanceBean.getEarnLevelAmount() + AppUtil.getString(R.string.common_renmingbi));
            }
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
    }
}
