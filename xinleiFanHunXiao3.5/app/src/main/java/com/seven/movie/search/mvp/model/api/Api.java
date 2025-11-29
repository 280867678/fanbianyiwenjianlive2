package com.seven.movie.search.mvp.model.api;

import com.seven.movie.commondata.entity.rep.SearchAvp;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.PageParamReq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.commonservice.search.bean.SearchLongByParamsq;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.mvp.model.rep.AVinfop;
import io.reactivex.Observable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes3.dex */
public interface Api {
    @POST("/api/app/video/info/askLongSearchByParams")
    Observable<BaseRep<List<SearchLongResultRep>>> askLongSearchByParams(@Body BasePageReq<SearchLongParamsq> basePageReq);

    @POST("/api/app/video/shortvideo/askShortVodSearchByParams")
    Observable<BaseRep<List<LVideoPage>>> askShortVodSearchByParams(@Body BasePageReq<SearchLongParamsq> basePageReq);

    @POST("/api/app/commonVideo/info/newSearchByContentScoll")
    Observable<BaseRep<List<PVideoPage>>> getAvSearchInfo(@Body BasePageReq<SearchAvp> basePageReq);

    @POST("/api/app/video/shortvideo/queryShortHotSearch")
    Observable<BaseRep<List<LVideoPage>>> getQueryLittleInfo(@Body BaseReq baseReq);

    @POST("/api/app/video/info/newQueryHotSearch")
    Observable<BaseRep<Map<Integer, List<RankInfo>>>> getRankInfo(@Body BaseReq baseReq);

    @POST("/api/app/video/info/searchByParams")
    Observable<BaseRep<List<PVideoPage>>> getSearchInfo(@Body BasePageReq<SearchInfoq> basePageReq);

    @POST("/api/app/video/info/searchByContent")
    Observable<BaseRep<List<AVinfop>>> getSearchResultInfo(@Body BaseReq<SearchAvp> baseReq);

    @POST("/api/app/video/vodType/searchType")
    Observable<BaseRep<List<SearchTypep>>> getSearchTypeInfo(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/info/longFunctionSearchByParams")
    Observable<BaseRep<List<SearchLongResultRep>>> longFunctionSearchByParams(@Body BasePageReq<SearchLongByParamsq> basePageReq);

    @POST("/api/app/video/info/querySearchBy7Days")
    Observable<BaseRep<LinkedList<String>>> querySearchBy7Days(@Body BaseReq baseReq);

    @POST("/api/app/video/info/searchEpisodePage")
    Observable<BaseRep<List<VideoListBean>>> searchEpisodePage(@Body BaseReq<PageParamReq> baseReq);

    @POST("/api/app/video/vodType/searchYearType")
    Observable<BaseRep<List<Yearp>>> searchYearType(@Body BaseReq baseReq);
}
