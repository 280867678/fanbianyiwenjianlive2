package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.rep.CashInOrderp;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public interface CashInOderContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<CashInOrderp>>> getCashInOrderInfo(BasePageReq basePageReq);
    }

    /* loaded from: classes2.dex */
    public interface View extends IPageView {
    }
}
