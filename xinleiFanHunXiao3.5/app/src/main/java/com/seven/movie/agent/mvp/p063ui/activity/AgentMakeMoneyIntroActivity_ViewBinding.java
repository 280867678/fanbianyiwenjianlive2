package com.seven.movie.agent.mvp.p063ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.github.piasy.biv.view.BigImageView;
import com.seven.movie.agent.C3715R;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.AgentMakeMoneyIntroActivity_ViewBinding */
/* loaded from: classes9.dex */
public class AgentMakeMoneyIntroActivity_ViewBinding implements Unbinder {
    private AgentMakeMoneyIntroActivity target;
    private View view7f0b0116;
    private View view7f0b0313;

    @UiThread
    public AgentMakeMoneyIntroActivity_ViewBinding(AgentMakeMoneyIntroActivity agentMakeMoneyIntroActivity) {
        this(agentMakeMoneyIntroActivity, agentMakeMoneyIntroActivity.getWindow().getDecorView());
    }

    @UiThread
    public AgentMakeMoneyIntroActivity_ViewBinding(final AgentMakeMoneyIntroActivity agentMakeMoneyIntroActivity, View view) {
        this.target = agentMakeMoneyIntroActivity;
        agentMakeMoneyIntroActivity.tvTitle = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_title, "field 'tvTitle'", TextView.class);
        agentMakeMoneyIntroActivity.bivAgentIntroTips = (BigImageView) Utils.findRequiredViewAsType(view, C3715R.C3720id.biv_agent_intro_tips, "field 'bivAgentIntroTips'", BigImageView.class);
        agentMakeMoneyIntroActivity.nsvScroll = (NestedScrollView) Utils.findRequiredViewAsType(view, C3715R.C3720id.nsv_scroll, "field 'nsvScroll'", NestedScrollView.class);
        View findRequiredView = Utils.findRequiredView(view, C3715R.C3720id.tv_friend, "method 'onClick'");
        this.view7f0b0313 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.AgentMakeMoneyIntroActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                agentMakeMoneyIntroActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C3715R.C3720id.iv_back, "method 'onClick'");
        this.view7f0b0116 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.AgentMakeMoneyIntroActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                agentMakeMoneyIntroActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        AgentMakeMoneyIntroActivity agentMakeMoneyIntroActivity = this.target;
        if (agentMakeMoneyIntroActivity != null) {
            this.target = null;
            agentMakeMoneyIntroActivity.tvTitle = null;
            agentMakeMoneyIntroActivity.bivAgentIntroTips = null;
            agentMakeMoneyIntroActivity.nsvScroll = null;
            this.view7f0b0313.setOnClickListener(null);
            this.view7f0b0313 = null;
            this.view7f0b0116.setOnClickListener(null);
            this.view7f0b0116 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
