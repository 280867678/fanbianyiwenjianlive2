package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class WithdrawCheckModel extends HBaseModel implements WithdrawCheckContract.Model {
    @Inject
    public WithdrawCheckModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.WithdrawCheckContract.Model
    public Observable<BaseRep<FindAuditRecordp>> findAuditRecord() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findAuditRecord(convertBaseReq());
    }

    @Override // com.seven.movie.pay.mvp.contract.WithdrawCheckContract.Model
    public Observable<BaseRep<String>> findAuditDescription() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findAuditDescription(convertBaseReq());
    }
}
