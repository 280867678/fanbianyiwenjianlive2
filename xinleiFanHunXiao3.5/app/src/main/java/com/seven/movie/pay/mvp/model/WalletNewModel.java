package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.contract.WalletNewContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class WalletNewModel extends HBaseModel implements WalletNewContract.Model {
    @Inject
    public WalletNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.WalletNewContract.Model
    public Observable<BaseRep<LiveConfigIncomep>> getBalanceInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getAgentBalanceInfo(convertBaseReq());
    }
}
