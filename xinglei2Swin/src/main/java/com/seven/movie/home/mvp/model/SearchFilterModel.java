package com.seven.movie.home.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.home.mvp.contract.SearchFilterContract$Model;
import com.seven.movie.home.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class SearchFilterModel extends HBaseModel implements SearchFilterContract$Model {
    @Inject
    public SearchFilterModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<List<SearchTypep>>> getSearchTypes(int i) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(Integer.valueOf(i));
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSearchTypeInfo(baseReq);
    }

    public Observable<BaseRep<List<PVideoPage>>> getSearchInfo(BasePageReq<SearchInfoq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSearchInfo(basePageReq);
    }

    public Observable<BaseRep<List<Yearp>>> searchYearType() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchYearType(convertBaseReq());
    }
}
