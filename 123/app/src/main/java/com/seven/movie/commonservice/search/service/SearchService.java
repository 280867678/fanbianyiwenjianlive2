package com.seven.movie.commonservice.search.service;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public interface SearchService extends ModelService {
    Observable<BaseRep<List<SearchLongResultRep>>> askLongSearchByParams(BasePageReq basePageReq);

    Observable<BaseRep<List<LVideoPage>>> askShortVodSearchByParams(BasePageReq basePageReq);

    void getRankInfo(ObservableTransformer observableTransformer, NetModelCallback<Map<Integer, List<RankInfo>>> netModelCallback);

    void getShortRankInfo(ObservableTransformer observableTransformer, NetModelCallback<List<LVideoPage>> netModelCallback);

    Observable<BaseRep<List<SearchLongResultRep>>> longFunctionSearchByParams(BasePageReq basePageReq);
}
