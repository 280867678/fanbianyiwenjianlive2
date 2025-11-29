package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.pay.mvp.contract.SelectPayContract;
import com.seven.movie.pay.mvp.model.api.Api;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class SelectPayModel extends HBaseModel implements SelectPayContract.Model {
    @Inject
    public SelectPayModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.Model
    public Observable<BaseRep<PayResultp>> getOrderInfo(PayResultq payResultq) {
        BaseReq<PayResultq> baseReq = new BaseReq<>();
        baseReq.setData(payResultq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getOrderInfo(baseReq);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.Model
    public Observable<BaseRep<PayResultp>> getOrderLiveInfo(PayResultq payResultq) {
        BaseReq<PayResultq> baseReq = new BaseReq<>();
        baseReq.setData(payResultq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getOrderLiveInfo(baseReq);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.Model
    public Observable<BaseRep<PaymentResultp>> getPaymentResultInfo(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getResultInfo(convertBaseReq(str));
    }
}
