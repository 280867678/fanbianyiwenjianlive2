package com.one.tomato.mvp.p080ui.agent.presenter;

import com.one.tomato.entity.AgentIncomeBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.agent.impl.UpContarct$UpIView;
import com.one.tomato.utils.LogUtil;

/* renamed from: com.one.tomato.mvp.ui.agent.presenter.UpHomePresenter$requestUpRankList$1 */
/* compiled from: UpHomePresenter.kt */
public final class UpHomePresenter$requestUpRankList$1 extends ApiDisposableObserver<AgentIncomeBean> {
    final /* synthetic */ UpHomePresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    UpHomePresenter$requestUpRankList$1(UpHomePresenter upHomePresenter) {
        this.this$0 = upHomePresenter;
    }

    public void onResult(AgentIncomeBean agentIncomeBean) {
        UpContarct$UpIView access$getMView$p = UpHomePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handlerRankList(agentIncomeBean);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        LogUtil.m2056d("yan");
        UpContarct$UpIView access$getMView$p = UpHomePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.onError(responseThrowable != null ? responseThrowable.getThrowableMessage() : null);
        }
    }
}
