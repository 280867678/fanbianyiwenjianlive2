package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;
import io.reactivex.Observable;
import java.util.List;

public interface IncomeRecordContract {

    public interface Model extends IModel {
        Observable<BaseRep<List<PromotionRecordp>>> getRecordInfo(BasePageReq basePageReq);
    }

    public interface View extends IPageView {
        void showHeader(boolean z);
    }
}
