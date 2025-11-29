package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.LouFengInfop;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.pay.mvp.model.entity.rep.Coinp;
import com.seven.movie.pay.mvp.model.entity.rep.ExChangeInfop;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public interface VipPayContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Coinp>> getCoin(Integer num);

        Observable<BaseRep<PayResultp>> getOrderInfo(PayResultq payResultq);

        Observable<BaseRep<PayResultp>> getOrderLiveInfo(PayResultq payResultq);

        Observable<BaseRep<PaymentResultp>> getPaymentResultInfo(String str);

        Observable<BaseRep<VIPListInfop>> getVIPInfo();

        Observable<BaseRep<ExChangeInfop>> queryAgentGoodsList();

        Observable<BaseRep<LiveConfigResponse>> queryLivePayList();

        Observable<BaseRep<WalletPayp>> queryWalletGoodsList();
    }

    /* loaded from: classes2.dex */
    public interface View extends IView {
        String getPayType();

        boolean isFragmentVisiable();

        void otherPay(PayResultp payResultp);

        void payFailure();

        void paySuccess();

        void setDefualtId(int i, int i2);

        void setDefualtPrice(int i, int i2, boolean z, boolean z2);

        void setEnableBtn(boolean z);

        void setGoodsInit();

        void setGoodsList(List<ExchangeCodep> list);

        void setLiveInit();

        void setLiveList(List<LiveConfigResponse.AmountListBean> list);

        void setLoufengInfo(LouFengInfop louFengInfop);

        void setLoufengPayInit(LouFengInfop louFengInfop);

        void setMinMoney(int i);

        void setMoney(String str);

        void setPayMentData(List<Payp> list);

        void setVIPInit();

        void setVIPList(List<VIPInfop> list);

        void setVipMarquee();

        void setWalletPayInit();

        void setWalletPayList(List<WalletPayNewp> list);

        void showPamentRecord(boolean z);

        void showRed(boolean z);

        void showResultDialog();
    }
}
