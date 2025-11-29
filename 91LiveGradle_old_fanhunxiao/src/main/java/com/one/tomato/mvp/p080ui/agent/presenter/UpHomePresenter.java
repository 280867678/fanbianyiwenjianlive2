package com.one.tomato.mvp.p080ui.agent.presenter;

import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.agent.impl.UpContarct;
import com.one.tomato.mvp.p080ui.agent.impl.UpContarct$UpIView;
import com.one.tomato.utils.RxUtils;

/* renamed from: com.one.tomato.mvp.ui.agent.presenter.UpHomePresenter */
public final class UpHomePresenter extends MvpBasePresenter<UpContarct$UpIView> implements UpContarct {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ UpContarct$UpIView access$getMView$p(UpHomePresenter upHomePresenter) {
        return (UpContarct$UpIView) upHomePresenter.getMView();
    }

    public final void requestUpRankList() {
        ApiImplService.Companion.getApiImplService().requestAgentIncomeTop().compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new UpHomePresenter$requestUpRankList$1(this));
    }
}
