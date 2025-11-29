package com.seven.movie.home.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.rep.GroupPoster;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.home.mvp.contract.ColumnContract;
import com.seven.movie.home.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes12.dex */
public class ColumnModel extends HBaseModel implements ColumnContract.Model {
    @Inject
    public ColumnModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnContract.Model
    public Observable<BaseRep<List<GroupPoster>>> queryModule(BasePageReq<Integer> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryModule(basePageReq);
    }
}
