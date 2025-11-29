package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.rep.GroupPaymentp;
import com.seven.movie.pay.mvp.model.entity.req.OrderRecordq;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public interface OnlineRechargeContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<GroupPaymentp>>> getPaymentInfo(BasePageReq<OrderRecordq> basePageReq);
    }

    /* loaded from: classes2.dex */
    public interface View extends IPageView {
        void copyOrderId(String str);
    }
}
