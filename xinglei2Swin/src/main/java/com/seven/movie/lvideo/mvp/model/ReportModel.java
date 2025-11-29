package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.lvideo.mvp.contract.ReportContract$Model;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
public class ReportModel extends HBaseModel implements ReportContract$Model {
    @Inject
    public ReportModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<String>> submitShortVideoFeedback(BaseReq baseReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).submitShortVideoFeedback(baseReq);
    }
}
