package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.pay.mvp.contract.VipPayContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.Coinp;
import com.seven.movie.pay.mvp.model.entity.rep.ExChangeInfop;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import io.reactivex.Observable;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes2.dex */
public class VipPayModel extends HBaseModel implements VipPayContract.Model {
    @Inject
    public VipPayModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.Model
    public Observable<BaseRep<ExChangeInfop>> queryAgentGoodsList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryAgentGoodsList(convertBaseReq());
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.Model
    public Observable<BaseRep<VIPListInfop>> getVIPInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getVipInfo(convertBaseReq());
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.Model
    public Observable<BaseRep<LiveConfigResponse>> queryLivePayList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryLivePayList(convertBaseReq());
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.Model
    public Observable<BaseRep<PayResultp>> getOrderInfo(PayResultq payResultq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getOrderInfo(convertBaseReq(payResultq));
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.Model
    public Observable<BaseRep<PayResultp>> getOrderLiveInfo(PayResultq payResultq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getOrderLiveInfo(convertBaseReq(payResultq));
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.Model
    public Observable<BaseRep<PaymentResultp>> getPaymentResultInfo(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getResultInfo(convertBaseReq(str));
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.Model
    public Observable<BaseRep<WalletPayp>> queryWalletGoodsList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryWalletGoodsList(convertBaseReq());
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.Model
    public Observable<BaseRep<Coinp>> getCoin(Integer num) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getCoin(convertBaseReq(num));
    }
}
