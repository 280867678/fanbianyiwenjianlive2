package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
public class WithdrawCheckModel extends HBaseModel implements Model {
    @Inject
    public WithdrawCheckModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<FindAuditRecordp>> findAuditRecord() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findAuditRecord(convertBaseReq());
    }

    public Observable<BaseRep<String>> findAuditDescription() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findAuditDescription(convertBaseReq());
    }
}
