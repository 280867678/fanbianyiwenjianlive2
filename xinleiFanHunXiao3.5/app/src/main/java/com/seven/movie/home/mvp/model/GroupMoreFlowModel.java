package com.seven.movie.home.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterMoreFlow;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract;
import com.seven.movie.home.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes12.dex */
public class GroupMoreFlowModel extends HBaseModel implements GroupMoreFlowContract.Model {
    @Inject
    public GroupMoreFlowModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.home.mvp.contract.GroupMoreFlowContract.Model
    public Observable<BaseRep<List<PosterInfo>>> queryModuleMore(BasePageReq<QPosterMoreFlow> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryModuleMore(basePageReq);
    }
}
