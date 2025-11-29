package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract;
import com.seven.movie.agent.mvp.model.api.Api;
import com.seven.movie.agent.mvp.model.rep.PromotionFriendp;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class PromoteFriendNewModel extends HBaseModel implements PromoteFriendNewContract.Model {
    @Inject
    public PromoteFriendNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.agent.mvp.contract.PromoteFriendNewContract.Model
    public Observable<BaseRep<List<PromotionFriendp>>> getPromotionFriends(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPromotionFriends(basePageReq);
    }

    @Override // com.seven.movie.agent.mvp.contract.PromoteFriendNewContract.Model
    public Observable<BaseRep> getSendPromotion(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSendPromotion(convertBaseReq(str));
    }
}
