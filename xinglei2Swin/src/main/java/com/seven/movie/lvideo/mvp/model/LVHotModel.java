package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.lvideo.mvp.contract.LVHotContract$Model;
import com.seven.movie.lvideo.mvp.model.api.Api;
import com.seven.movie.lvideo.mvp.model.entity.FoundTagBean;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class LVHotModel extends HBaseModel implements LVHotContract$Model {
    @Inject
    public LVHotModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<List<FoundTagBean>>> queryWonderfulFind(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryWonderfulFind(basePageReq);
    }
}
