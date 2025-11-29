package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.commondata.entity.rep.SearchAvp;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.search.mvp.contract.SearchResultNewContract;
import com.seven.movie.search.mvp.model.api.Api;
import com.seven.movie.search.mvp.model.rep.AVinfop;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class SearchResultNewModel extends BaseModel implements SearchResultNewContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public SearchResultNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.search.mvp.contract.SearchResultNewContract.Model
    public Observable<BaseRep<List<AVinfop>>> getSearchResultInfo(SearchAvp searchAvp) {
        BaseReq<SearchAvp> baseReq = new BaseReq<>();
        baseReq.setData(searchAvp);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSearchResultInfo(baseReq);
    }
}
