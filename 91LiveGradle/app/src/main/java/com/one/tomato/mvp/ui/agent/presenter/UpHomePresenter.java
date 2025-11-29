package com.one.tomato.mvp.ui.agent.presenter;

import com.one.tomato.entity.AgentIncomeBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.agent.impl.UpContarct$IUpPresenter;
import com.one.tomato.mvp.ui.agent.impl.UpContarct$UpIView;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.RxUtils;

/* compiled from: UpHomePresenter.kt */
/* loaded from: classes3.dex */
public final class UpHomePresenter extends MvpBasePresenter<UpContarct$UpIView> implements UpContarct$IUpPresenter {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public final void requestUpRankList() {
        ApiImplService.Companion.getApiImplService().requestAgentIncomeTop().compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<AgentIncomeBean>() { // from class: com.one.tomato.mvp.ui.agent.presenter.UpHomePresenter$requestUpRankList$1
            public void onResult(AgentIncomeBean agentIncomeBean) {
                UpContarct$UpIView mView;
                mView = UpHomePresenter.this.getMView();
                if (mView != null) {
                    mView.handlerRankList(agentIncomeBean);
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                UpContarct$UpIView mView;
                LogUtil.d("yan");
                mView = UpHomePresenter.this.getMView();
                if (mView != null) {
                    mView.onError(responseThrowable != null ? responseThrowable.getThrowableMessage() : null);
                }
            }
        });
    }
}
