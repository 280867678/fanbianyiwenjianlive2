package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract;
import com.seven.movie.svideo.mvp.model.api.Api;
import com.seven.movie.svideo.mvp.model.entity.req.SearchAvp;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes4.dex */
public class SVideoSearchResultModel extends BaseModel implements SVideoSearchResultContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public SVideoSearchResultModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract.Model
    public Observable<BaseRep<List<PVideoPage>>> getSearchInfo(BasePageReq<SearchAvp> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getAvSearchInfo(basePageReq);
    }
}
