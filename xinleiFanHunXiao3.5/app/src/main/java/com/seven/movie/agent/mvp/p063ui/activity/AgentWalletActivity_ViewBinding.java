package com.seven.movie.agent.mvp.p063ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.agent.C3715R;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity_ViewBinding */
/* loaded from: classes9.dex */
public class AgentWalletActivity_ViewBinding implements Unbinder {
    private AgentWalletActivity target;
    private View view7f0b0071;
    private View view7f0b0072;
    private View view7f0b0073;
    private View view7f0b0074;

    @UiThread
    public AgentWalletActivity_ViewBinding(AgentWalletActivity agentWalletActivity) {
        this(agentWalletActivity, agentWalletActivity.getWindow().getDecorView());
    }

    @UiThread
    public AgentWalletActivity_ViewBinding(final AgentWalletActivity agentWalletActivity, View view) {
        this.target = agentWalletActivity;
        agentWalletActivity.tvAgentMoney = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_money, "field 'tvAgentMoney'", TextView.class);
        agentWalletActivity.tvAgentDownloadPerson = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_download_person, "field 'tvAgentDownloadPerson'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C3715R.C3720id.btn_agent_withdraw, "field 'btnAgentWithdraw' and method 'onViewClicked'");
        agentWalletActivity.btnAgentWithdraw = (TextView) Utils.castView(findRequiredView, C3715R.C3720id.btn_agent_withdraw, "field 'btnAgentWithdraw'", TextView.class);
        this.view7f0b0074 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                agentWalletActivity.onViewClicked(view2);
            }
        });
        agentWalletActivity.tvAgentCurrentIncome = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_current_income, "field 'tvAgentCurrentIncome'", TextView.class);
        agentWalletActivity.tvAgentCurrentNewAddition = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_current_new_addition, "field 'tvAgentCurrentNewAddition'", TextView.class);
        agentWalletActivity.tvAgentDownloadPersonOne = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_download_person_one, "field 'tvAgentDownloadPersonOne'", TextView.class);
        agentWalletActivity.tvAgentDownloadPersonTwo = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_download_person_two, "field 'tvAgentDownloadPersonTwo'", TextView.class);
        agentWalletActivity.tvAgentDownloadPersonThree = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_download_person_three, "field 'tvAgentDownloadPersonThree'", TextView.class);
        agentWalletActivity.tvAgentDownloadPersonFour = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_download_person_four, "field 'tvAgentDownloadPersonFour'", TextView.class);
        agentWalletActivity.tvAgentDownloadPersonFive = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_agent_download_person_five, "field 'tvAgentDownloadPersonFive'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, C3715R.C3720id.btn_agent_invite_more_user, "field 'btnAgentInviteMoreUser' and method 'onViewClicked'");
        agentWalletActivity.btnAgentInviteMoreUser = (TextView) Utils.castView(findRequiredView2, C3715R.C3720id.btn_agent_invite_more_user, "field 'btnAgentInviteMoreUser'", TextView.class);
        this.view7f0b0071 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                agentWalletActivity.onViewClicked(view2);
            }
        });
        agentWalletActivity.viewAgentIncomeDetailLine = Utils.findRequiredView(view, C3715R.C3720id.view_agent_income_detail_line, "field 'viewAgentIncomeDetailLine'");
        agentWalletActivity.llAgentIncomeDetailHeader = (LinearLayout) Utils.findRequiredViewAsType(view, C3715R.C3720id.ll_agent_income_detail_header, "field 'llAgentIncomeDetailHeader'", LinearLayout.class);
        agentWalletActivity.rvAgentIncome = (RecyclerView) Utils.findRequiredViewAsType(view, C3715R.C3720id.rv_agent_income, "field 'rvAgentIncome'", RecyclerView.class);
        View findRequiredView3 = Utils.findRequiredView(view, C3715R.C3720id.btn_agent_view_more_detail, "field 'btnAgentViewMoreDetail' and method 'onViewClicked'");
        agentWalletActivity.btnAgentViewMoreDetail = (TextView) Utils.castView(findRequiredView3, C3715R.C3720id.btn_agent_view_more_detail, "field 'btnAgentViewMoreDetail'", TextView.class);
        this.view7f0b0073 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                agentWalletActivity.onViewClicked(view2);
            }
        });
        agentWalletActivity.llAgentIncomeDetailContainer = (LinearLayout) Utils.findRequiredViewAsType(view, C3715R.C3720id.ll_agent_income_detail_container, "field 'llAgentIncomeDetailContainer'", LinearLayout.class);
        View findRequiredView4 = Utils.findRequiredView(view, C3715R.C3720id.btn_agent_now_buy, "field 'btnAgentNowBuy' and method 'onViewClicked'");
        agentWalletActivity.btnAgentNowBuy = (TextView) Utils.castView(findRequiredView4, C3715R.C3720id.btn_agent_now_buy, "field 'btnAgentNowBuy'", TextView.class);
        this.view7f0b0072 = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                agentWalletActivity.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        AgentWalletActivity agentWalletActivity = this.target;
        if (agentWalletActivity != null) {
            this.target = null;
            agentWalletActivity.tvAgentMoney = null;
            agentWalletActivity.tvAgentDownloadPerson = null;
            agentWalletActivity.btnAgentWithdraw = null;
            agentWalletActivity.tvAgentCurrentIncome = null;
            agentWalletActivity.tvAgentCurrentNewAddition = null;
            agentWalletActivity.tvAgentDownloadPersonOne = null;
            agentWalletActivity.tvAgentDownloadPersonTwo = null;
            agentWalletActivity.tvAgentDownloadPersonThree = null;
            agentWalletActivity.tvAgentDownloadPersonFour = null;
            agentWalletActivity.tvAgentDownloadPersonFive = null;
            agentWalletActivity.btnAgentInviteMoreUser = null;
            agentWalletActivity.viewAgentIncomeDetailLine = null;
            agentWalletActivity.llAgentIncomeDetailHeader = null;
            agentWalletActivity.rvAgentIncome = null;
            agentWalletActivity.btnAgentViewMoreDetail = null;
            agentWalletActivity.llAgentIncomeDetailContainer = null;
            agentWalletActivity.btnAgentNowBuy = null;
            this.view7f0b0074.setOnClickListener(null);
            this.view7f0b0074 = null;
            this.view7f0b0071.setOnClickListener(null);
            this.view7f0b0071 = null;
            this.view7f0b0073.setOnClickListener(null);
            this.view7f0b0073 = null;
            this.view7f0b0072.setOnClickListener(null);
            this.view7f0b0072 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
