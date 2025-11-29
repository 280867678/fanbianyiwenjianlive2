package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.contract.WalletNewContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
public class WalletNewModel extends HBaseModel implements Model {
    @Inject
    public WalletNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<LiveConfigIncomep>> getBalanceInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getAgentBalanceInfo(convertBaseReq());
    }
}
