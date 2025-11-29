package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVideoInfoListModel extends HBaseModel implements LVideoInfoListContract.Model {
    @Inject
    public LVideoInfoListModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract.Model
    public Observable<BaseRep<List<LVideoPage>>> worksVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).worksVideoList(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract.Model
    public Observable<BaseRep<List<LVideoPage>>> likesVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).likesVideoList(basePageReq);
    }
}
