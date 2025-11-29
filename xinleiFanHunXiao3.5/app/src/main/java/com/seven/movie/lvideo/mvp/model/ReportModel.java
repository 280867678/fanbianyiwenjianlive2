package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.lvideo.mvp.contract.ReportContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class ReportModel extends HBaseModel implements ReportContract.Model {
    @Inject
    public ReportModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.ReportContract.Model
    public Observable<BaseRep<String>> submitShortVideoFeedback(BaseReq baseReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).submitShortVideoFeedback(baseReq);
    }
}
