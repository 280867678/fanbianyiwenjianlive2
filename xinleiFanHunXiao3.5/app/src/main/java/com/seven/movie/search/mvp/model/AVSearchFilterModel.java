package com.seven.movie.search.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract;
import com.seven.movie.search.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class AVSearchFilterModel extends HBaseModel implements AVSearchFilterContract.Model {
    @Inject
    public AVSearchFilterModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.search.mvp.contract.AVSearchFilterContract.Model
    public Observable<BaseRep<List<SearchTypep>>> getSearchTypes(int i) {
        BaseReq<Integer> baseReq = new BaseReq<>();
        baseReq.setData(Integer.valueOf(i));
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSearchTypeInfo(baseReq);
    }

    @Override // com.seven.movie.search.mvp.contract.AVSearchFilterContract.Model
    public Observable<BaseRep<List<PVideoPage>>> getSearchInfo(BasePageReq<SearchInfoq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSearchInfo(basePageReq);
    }

    @Override // com.seven.movie.search.mvp.contract.AVSearchFilterContract.Model
    public Observable<BaseRep<List<Yearp>>> searchYearType() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchYearType(convertBaseReq());
    }
}
