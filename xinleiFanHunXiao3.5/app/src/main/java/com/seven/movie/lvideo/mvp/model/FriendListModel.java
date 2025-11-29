package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.mvp.contract.FriendListContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class FriendListModel extends HBaseModel implements FriendListContract.Model {
    @Inject
    public FriendListModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.FriendListContract.Model
    public Observable<BaseRep<List<ShortAuthorRep>>> queryFansList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryFansList(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.FriendListContract.Model
    public Observable<BaseRep<List<ShortAuthorRep>>> queryFollowerList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryFollowerList(basePageReq);
    }
}
