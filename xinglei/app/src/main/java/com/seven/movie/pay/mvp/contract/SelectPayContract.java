package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public interface SelectPayContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<BaseRep<PayResultp>> getOrderInfo(PayResultq payResultq);

        Observable<BaseRep<PayResultp>> getOrderLiveInfo(PayResultq payResultq);

        Observable<BaseRep<PaymentResultp>> getPaymentResultInfo(String str);
    }

    /* loaded from: classes2.dex */
    public interface View extends IView {
        void agentPay(int i, int i2);

        void balancePay(VIPInfop vIPInfop);

        void hiddenMyLoading();

        void otherPay(PayResultp payResultp);

        void payFailure();

        void paySuccess();

        void setData(List<String> list);

        void setName(String str);

        void setNormalBtn();

        void setPrice(String str);

        void setSelectBtn();

        void showData();

        void showMyLoading(String str);

        void showNewEmptyView();

        void showNewErrorView();

        void showResultDialog();
    }
}
