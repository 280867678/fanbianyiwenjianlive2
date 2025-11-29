package com.one.tomato.mvp.p080ui.agent.view;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$requestData$1 */
/* compiled from: AgentPerformanceActivity.kt */
final class AgentPerformanceActivity$requestData$1<T> implements Consumer<Disposable> {
    final /* synthetic */ AgentPerformanceActivity this$0;

    AgentPerformanceActivity$requestData$1(AgentPerformanceActivity agentPerformanceActivity) {
        this.this$0 = agentPerformanceActivity;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showWaitingDialog();
    }
}
