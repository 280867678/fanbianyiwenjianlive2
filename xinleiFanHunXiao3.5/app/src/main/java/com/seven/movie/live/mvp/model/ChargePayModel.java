package com.seven.movie.live.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.live.mvp.contract.ChargePayContract;
import com.seven.movie.live.mvp.model.api.Api;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes13.dex */
public class ChargePayModel extends HBaseModel implements ChargePayContract.Model {
    @Inject
    public ChargePayModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.live.mvp.contract.ChargePayContract.Model
    public Observable<BaseRep<LiveDepositConfigResponse>> queryLivePayList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryLivePayList(convertBaseReq(null));
    }
}
