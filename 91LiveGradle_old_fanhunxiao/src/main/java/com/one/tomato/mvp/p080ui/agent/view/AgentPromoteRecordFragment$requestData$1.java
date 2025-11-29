package com.one.tomato.mvp.p080ui.agent.view;

import com.one.tomato.entity.AgentPromoteRecordBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPromoteRecordFragment$requestData$1 */
/* compiled from: AgentPromoteRecordFragment.kt */
public final class AgentPromoteRecordFragment$requestData$1 extends ApiDisposableObserver<ArrayList<AgentPromoteRecordBean>> {
    final /* synthetic */ AgentPromoteRecordFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    AgentPromoteRecordFragment$requestData$1(AgentPromoteRecordFragment agentPromoteRecordFragment) {
        this.this$0 = agentPromoteRecordFragment;
    }

    public void onResult(ArrayList<AgentPromoteRecordBean> arrayList) {
        AgentPromoteRecordFragment.access$updateData(this.this$0, arrayList);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        AgentPromoteRecordFragment.access$updateDataFail(this.this$0);
    }
}
