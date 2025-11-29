package com.seven.movie.home.mvp.model.api;

import com.seven.movie.commondata.entity.model.NewerHome;
import com.seven.movie.commondata.entity.rep.GroupPoster;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.rep.SearchAvp;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commondata.entity.req.HomePlateReq;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commondata.entity.req.QPosterMoreFlow;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.commonservice.player.bean.PreVideo;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes12.dex */
public interface Api {
    @POST("/api/app/video/info/searchByContentScoll")
    Observable<BaseRep<List<PVideoPage>>> getAvSearchInfo(@Body BasePageReq<SearchAvp> basePageReq);

    @POST("/api/app/video/info/searchByParams")
    Observable<BaseRep<List<PVideoPage>>> getSearchInfo(@Body BasePageReq<SearchInfoq> basePageReq);

    @POST("/api/app/video/vodType/searchType")
    Observable<BaseRep<List<SearchTypep>>> getSearchTypeInfo(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/homepage/homepageTabList")
    Observable<BaseRep<List<HomePageTabRep>>> homepageTabList(@Body BaseReq baseReq);

    @POST("/api/app/video/info/queryBoutiquePlate")
    Observable<BaseRep<NewerHome>> queryBoutiquePlate(@Body BaseReq<HomePlateReq> baseReq);

    @POST("/api/app/video/info/queryGifAddrs")
    Observable<BaseRep<List<PreVideo>>> queryGifAddrs(@Body BaseReq<List<Integer>> baseReq);

    @POST("/api/app/video/plate/queryModule")
    Observable<BaseRep<List<GroupPoster>>> queryModule(@Body BasePageReq<Integer> basePageReq);

    @POST("/api/app/video/plate/queryModuleFlow")
    Observable<BaseRep<List<PosterInfo>>> queryModuleFlow(@Body BasePageReq<QPosterFlow> basePageReq);

    @POST("/api/app/video/plate/queryModuleMore")
    Observable<BaseRep<List<PosterInfo>>> queryModuleMore(@Body BasePageReq<QPosterMoreFlow> basePageReq);

    @POST("/api/app/video/plate/queryPlate")
    Observable<BaseRep<List<PlateColumn>>> queryPlate(@Body BaseReq baseReq);

    @POST("/api/app/video/plate/queryUpFilmFlow")
    Observable<BaseRep<List<UpFilePoster>>> queryUpFilmFlow(@Body BasePageReq<Object> basePageReq);

    @POST("/api/app/video/vodType/searchYearType")
    Observable<BaseRep<List<Yearp>>> searchYearType(@Body BaseReq baseReq);
}
