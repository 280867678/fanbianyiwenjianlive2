package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.pay.mvp.contract.VipPayContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.Coinp;
import com.seven.movie.pay.mvp.model.entity.rep.ExChangeInfop;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import io.reactivex.Observable;
import javax.inject.Inject;

@FragmentScope
public class VipPayModel extends HBaseModel implements Model {
    @Inject
    public VipPayModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<ExChangeInfop>> queryAgentGoodsList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryAgentGoodsList(convertBaseReq());
    }

    public Observable<BaseRep<VIPListInfop>> getVIPInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getVipInfo(convertBaseReq());
    }

    public Observable<BaseRep<LiveConfigResponse>> queryLivePayList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryLivePayList(convertBaseReq());
    }

    public Observable<BaseRep<PayResultp>> getOrderInfo(PayResultq payResultq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getOrderInfo(convertBaseReq(payResultq));
    }

    public Observable<BaseRep<PayResultp>> getOrderLiveInfo(PayResultq payResultq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getOrderLiveInfo(convertBaseReq(payResultq));
    }

    public Observable<BaseRep<PaymentResultp>> getPaymentResultInfo(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getResultInfo(convertBaseReq(str));
    }

    public Observable<BaseRep<WalletPayp>> queryWalletGoodsList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryWalletGoodsList(convertBaseReq());
    }

    public Observable<BaseRep<Coinp>> getCoin(Integer num) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getCoin(convertBaseReq(num));
    }
}
