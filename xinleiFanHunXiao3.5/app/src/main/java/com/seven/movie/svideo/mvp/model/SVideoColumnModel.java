package com.seven.movie.svideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.svideo.mvp.contract.SVideoColumnContract;
import com.seven.movie.svideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes4.dex */
public class SVideoColumnModel extends HBaseModel implements SVideoColumnContract.Model {
    @Inject
    public SVideoColumnModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoColumnContract.Model
    public Observable<BaseRep<List<PosterInfo>>> queryShortFilmFlow(BasePageReq<QPosterFlow> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShortFilmFlow(basePageReq);
    }
}
