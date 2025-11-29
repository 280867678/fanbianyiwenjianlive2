package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import com.seven.movie.lvideo.mvp.model.entity.HotTopBean;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes14.dex */
public class HotHeaderVIewModel extends HBaseModel implements HotHeaderVIewContract.Model {
    public HotHeaderVIewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract.Model
    public Observable<BaseRep<List<HotTopBean>>> queryShortUserRankTopOne(BaseReq baseReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShortUserRankTopOne(baseReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract.Model
    public Observable<BaseRep<List<LVideoPage>>> queryShortRank(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShortRank(basePageReq);
    }
}
