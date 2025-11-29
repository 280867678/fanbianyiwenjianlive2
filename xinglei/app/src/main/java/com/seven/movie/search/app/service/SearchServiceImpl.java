package com.seven.movie.search.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.mvp.model.api.Api;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import java.util.Map;

@Route(name = "搜索", path = RouterHub.SEARCH_SERVICE)
/* loaded from: classes4.dex */
public class SearchServiceImpl extends HModelService implements SearchService {
    @Override // com.seven.movie.commonservice.search.service.SearchService
    public void getRankInfo(ObservableTransformer observableTransformer, final NetModelCallback<Map<Integer, List<RankInfo>>> netModelCallback) {
        ((Api) getApi(Api.class)).getRankInfo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Map<Integer, List<RankInfo>>>() { // from class: com.seven.movie.search.app.service.SearchServiceImpl.1
            public void onSuccessHandler(Map<Integer, List<RankInfo>> map) throws Exception {
                RankDataHelper.INSTANCE.saveRankInfo(map);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(map);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.search.service.SearchService
    public void getShortRankInfo(ObservableTransformer observableTransformer, final NetModelCallback<List<LVideoPage>> netModelCallback) {
        ((Api) getApi(Api.class)).getQueryLittleInfo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<LVideoPage>>() { // from class: com.seven.movie.search.app.service.SearchServiceImpl.2
            public void onSuccessHandler(List<LVideoPage> list) throws Exception {
                RankDataHelper.INSTANCE.saveShortRankInfo(list);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.search.service.SearchService
    public Observable<BaseRep<List<SearchLongResultRep>>> askLongSearchByParams(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).askLongSearchByParams(basePageReq);
    }

    @Override // com.seven.movie.commonservice.search.service.SearchService
    public Observable<BaseRep<List<LVideoPage>>> askShortVodSearchByParams(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).askShortVodSearchByParams(basePageReq);
    }

    @Override // com.seven.movie.commonservice.search.service.SearchService
    public Observable<BaseRep<List<SearchLongResultRep>>> longFunctionSearchByParams(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).longFunctionSearchByParams(basePageReq);
    }
}
