package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionMyCodep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes5.dex */
public interface RedemptionMyCodeContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<RedemptionMyCodep>>> queryUserAgentCodes(BasePageReq basePageReq);
    }

    /* loaded from: classes6.dex */
    public interface View extends IPageView {
    }
}
