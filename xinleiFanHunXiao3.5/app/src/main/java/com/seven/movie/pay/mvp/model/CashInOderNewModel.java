package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
import com.seven.movie.commonservice.pay.bean.req.AccountRecordq;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract;
import com.seven.movie.pay.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class CashInOderNewModel extends HBaseModel implements CashInOderNewContract.Model {
    @Inject
    public CashInOderNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.Model
    public Observable<BaseRep<List<AccountDetailp>>> findExchangeRecord(BasePageReq<AccountRecordq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findExchangeRecordPage(basePageReq);
    }
}
