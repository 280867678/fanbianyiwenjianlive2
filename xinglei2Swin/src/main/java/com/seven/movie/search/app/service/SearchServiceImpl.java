package com.seven.movie.search.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.mvp.model.api.Api;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import java.util.Map;

@Route(name = "搜索", path = "/search/SearchServiceImpl")
public class SearchServiceImpl extends HModelService implements SearchService {
    public void getRankInfo(ObservableTransformer observableTransformer, NetModelCallback<Map<Integer, List<RankInfo>>> netModelCallback) {
        ((Api) getApi(Api.class)).getRankInfo(convertBaseReq()).compose(observableTransformer).subscribe(new SearchServiceImpl$1(this, netModelCallback));
    }

    public void getShortRankInfo(ObservableTransformer observableTransformer, NetModelCallback<List<LVideoPage>> netModelCallback) {
        ((Api) getApi(Api.class)).getQueryLittleInfo(convertBaseReq()).compose(observableTransformer).subscribe(new SearchServiceImpl$2(this, netModelCallback));
    }

    public Observable<BaseRep<List<SearchLongResultRep>>> askLongSearchByParams(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).askLongSearchByParams(basePageReq);
    }

    public Observable<BaseRep<List<LVideoPage>>> askShortVodSearchByParams(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).askShortVodSearchByParams(basePageReq);
    }

    public Observable<BaseRep<List<SearchLongResultRep>>> longFunctionSearchByParams(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).longFunctionSearchByParams(basePageReq);
    }
}
