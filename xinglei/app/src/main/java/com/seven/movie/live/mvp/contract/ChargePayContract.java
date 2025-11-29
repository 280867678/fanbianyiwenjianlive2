package com.seven.movie.live.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import io.reactivex.Observable;

/* loaded from: classes13.dex */
public interface ChargePayContract {

    /* loaded from: classes13.dex */
    public interface Model extends IModel {
        Observable<BaseRep<LiveDepositConfigResponse>> queryLivePayList();
    }

    /* loaded from: classes13.dex */
    public interface View extends IView {
        void showContent(boolean z);

        void updateLivePayList(LiveDepositConfigResponse liveDepositConfigResponse);
    }
}
