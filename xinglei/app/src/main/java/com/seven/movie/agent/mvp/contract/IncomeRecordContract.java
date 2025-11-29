package com.seven.movie.agent.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.agent.mvp.model.rep.PromotionRecordp;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes8.dex */
public interface IncomeRecordContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PromotionRecordp>>> getRecordInfo(BasePageReq basePageReq);
    }

    /* loaded from: classes9.dex */
    public interface View extends IPageView {
        void showHeader(boolean z);
    }
}
