package com.seven.movie.home.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.home.mvp.contract.ColumnFlowContract;
import com.seven.movie.home.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes12.dex */
public class ColumnFlowModel extends HBaseModel implements ColumnFlowContract.Model {
    @Inject
    public ColumnFlowModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnFlowContract.Model
    public Observable<BaseRep<List<PosterInfo>>> queryModuleFlow(BasePageReq<QPosterFlow> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryModuleFlow(basePageReq);
    }
}
