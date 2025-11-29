package com.seven.movie.agent.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.agent.mvp.model.rep.PromotionFriendp;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes9.dex */
public interface PromoteFriendNewContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PromotionFriendp>>> getPromotionFriends(BasePageReq basePageReq);

        Observable<BaseRep> getSendPromotion(String str);
    }

    /* loaded from: classes9.dex */
    public interface View extends IPageView {
        void setSuccess(int i);
    }
}
