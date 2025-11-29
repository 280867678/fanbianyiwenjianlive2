package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.pay.mvp.contract.SelectPayContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
public class SelectPayModel extends HBaseModel implements Model {
    @Inject
    public SelectPayModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<PayResultp>> getOrderInfo(PayResultq payResultq) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(payResultq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getOrderInfo(baseReq);
    }

    public Observable<BaseRep<PayResultp>> getOrderLiveInfo(PayResultq payResultq) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(payResultq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getOrderLiveInfo(baseReq);
    }

    public Observable<BaseRep<PaymentResultp>> getPaymentResultInfo(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getResultInfo(convertBaseReq(str));
    }
}
