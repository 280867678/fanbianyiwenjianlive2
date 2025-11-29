package com.seven.movie.svideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract;
import com.seven.movie.svideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes4.dex */
public class SVideoSearchFilterModel extends HBaseModel implements SVideoSearchFilterContract.Model {
    @Inject
    public SVideoSearchFilterModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract.Model
    public Observable<BaseRep<List<SearchTypep>>> getSearchTypes(int i) {
        BaseReq<Integer> baseReq = new BaseReq<>();
        baseReq.setData(Integer.valueOf(i));
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSearchTypeInfo(baseReq);
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract.Model
    public Observable<BaseRep<List<PVideoPage>>> getSearchInfo(BasePageReq<SearchInfoq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSearchInfo(basePageReq);
    }
}
