package com.seven.movie.ad.mvp.model.api;

import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.UserWelfareByAd;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes8.dex */
public interface Api {
    @POST("/api/app/member/user/addUserWelfareByAd")
    Observable<BaseRep<String>> addUserWelfareByAd(@Body BaseReq<UserWelfareByAd> baseReq);

    @POST("/api/app/member/token/fetchAppletToken")
    Observable<BaseRep> fetchAppletToken(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/bootads/queryAllAdExt")
    Observable<BaseRep<Map<String, List<PBootADs>>>> queryAllAd(@Body BaseReq baseReq);

    @POST("/api/app/video/bootads/queryBootads")
    Observable<BaseRep<List<PBootADs>>> queryBootads(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/notice/newSelectNotice")
    Observable<BaseRep<List<SessionNotice>>> selectNotice(@Body BaseReq baseReq);
}
