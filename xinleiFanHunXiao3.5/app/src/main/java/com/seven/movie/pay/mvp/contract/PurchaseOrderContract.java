package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.model.entity.proxy.CreateOrderResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.MatchOrderResponse;
import com.seven.movie.pay.mvp.model.entity.rep.GroupPaymentp;
import com.seven.movie.pay.mvp.model.entity.req.OrderRecordq;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public interface PurchaseOrderContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<String> cancelOrder(String str);

        Observable<CreateOrderResponse> createOrder(String str, int i, String str2);

        Observable<BaseRep<List<GroupPaymentp>>> getPaymentInfo(BasePageReq<OrderRecordq> basePageReq);

        Observable<BaseRep<PaymentTypep>> getPaymentTypes(String str);

        Observable<MatchOrderResponse> matchOrderResult(String str);
    }

    /* loaded from: classes2.dex */
    public interface View extends IPageView {
        void copy(String str);

        void hiddenMyLoading();

        void oldOrderTips(MatchOrderResponse matchOrderResponse, String str, int i, int i2, String str2, int i3);

        void showMyLoading(String str);
    }
}
