package com.one.tomato.mvp.p080ui.agent.view;

import android.view.View;
import com.one.tomato.p083ui.mine.MyShareActivity;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentHtmlActivity$initWebView$1 */
/* compiled from: AgentHtmlActivity.kt */
final class AgentHtmlActivity$initWebView$1 implements View.OnClickListener {
    final /* synthetic */ AgentHtmlActivity this$0;

    AgentHtmlActivity$initWebView$1(AgentHtmlActivity agentHtmlActivity) {
        this.this$0 = agentHtmlActivity;
    }

    public final void onClick(View view) {
        MyShareActivity.startActivity(AgentHtmlActivity.access$getMContext$p(this.this$0));
    }
}
