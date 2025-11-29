package com.seven.movie.svideo.mvp.model.api;

import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.commonservice.search.bean.SearchReq;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.svideo.mvp.model.entity.ShortVideoLoadReq;
import com.seven.movie.svideo.mvp.model.entity.ShortVideoUpLoadReq;
import com.seven.movie.svideo.mvp.model.entity.rep.ShortVideoRep;
import com.seven.movie.svideo.mvp.model.entity.req.SearchAvp;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes4.dex */
public interface Api {
    @POST("/api/app/video/info/addUserFlagSore")
    Observable<BaseRep<String>> addUserFlagSore(@Body BaseReq<String> baseReq);

    @POST("/api/app/video/info/searchByContentScoll")
    Observable<BaseRep<List<PVideoPage>>> getAvSearchInfo(@Body BasePageReq<SearchAvp> basePageReq);

    @POST("/api/app/video/info/searchByParams")
    Observable<BaseRep<List<PVideoPage>>> getSearchInfo(@Body BasePageReq<SearchInfoq> basePageReq);

    @POST("/api/app/video/vodType/searchType")
    Observable<BaseRep<List<SearchTypep>>> getSearchTypeInfo(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/info/queryShortFilmFlag")
    Observable<BaseRep<List<ShortVideoRep>>> queryShortFilmFlag(@Body BasePageReq<ShortVideoLoadReq> basePageReq);

    @POST("/api/app/video/plate/queryShortFilmFlow")
    Observable<BaseRep<List<PosterInfo>>> queryShortFilmFlow(@Body BasePageReq<QPosterFlow> basePageReq);

    @POST("/api/app/video/info/querySubscribeUsers")
    Observable<BaseRep<List<ShortAuthorRep>>> querySubscribeUsers(@Body BasePageReq basePageReq);

    @POST("/api/app/video/info/querySubscribeVideos")
    Observable<BaseRep<List<ShortVideoRep>>> querySubscribeVideos(@Body BasePageReq basePageReq);

    @POST("/api/app/video/info/queryUploaderVideos")
    Observable<BaseRep<List<ShortVideoRep>>> queryUploaderVideos(@Body BasePageReq<ShortVideoUpLoadReq> basePageReq);

    @POST("/api/app/video/info/searchLongVodOptScoll")
    Observable<BaseRep<List<SearchLongResultRep>>> searchLongVodOpt(@Body BasePageReq<SearchReq> basePageReq);

    @POST("/api/app/video/info/subscribeUploader")
    Observable<BaseRep<String>> subscribeUploader(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/info/unsubscribeUploader")
    Observable<BaseRep<String>> unsubscribeUploader(@Body BaseReq<Integer> baseReq);
}
