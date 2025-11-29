package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionCodep;
import com.seven.movie.user.mvp.model.entity.req.RedemptionCodeListq;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes6.dex */
public interface RedemptionRecordContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<RedemptionCodep>>> getRedemptionListInfo(BasePageReq<RedemptionCodeListq> basePageReq);
    }

    /* loaded from: classes6.dex */
    public interface View extends IPageView {
    }
}
