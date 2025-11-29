package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.model.entity.proxy.CreateOrderResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.MatchOrderResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.OrderInfoResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.RechargeRecordp;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public interface AgentRechargeContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<String> cancelOrder(String str);

        Observable<CreateOrderResponse> createOrder(String str, int i, String str2);

        Observable<BaseRep<ChannelInfop>> getChannelInfo();

        Observable<BaseRep<PaymentTypep>> getPaymentTypes(String str);

        Observable<MatchOrderResponse> matchOrderResult(String str);

        Observable<OrderInfoResponse> orderList(String str);
    }

    /* loaded from: classes2.dex */
    public interface View extends IView {
        void copy(String str);

        void hiddenMyLoading();

        void initRequest(boolean z);

        void oldOrderTips(MatchOrderResponse matchOrderResponse, String str, int i, String str2, int i2, String str3, int i3);

        void orderListResponse(List<RechargeRecordp> list);

        void setLiveLock(boolean z);

        void setVipLock(boolean z);

        void showEmpty();

        void showError();

        void showMyLoading(String str);
    }
}
