package com.seven.movie.net.mvp.model.api;

import com.seven.movie.commonres.entity.LoginPasswordReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.entity.SessionToken;
import com.seven.movie.commonservice.net.bean.CaptchaCodep;
import com.seven.movie.net.mvp.model.entity.PDomain;
import com.seven.movie.net.mvp.model.entity.PStartup;
import com.seven.movie.net.mvp.model.entity.Startup;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes14.dex */
public interface Api {
    @POST("/api/app/member/user/checkUserInfo")
    Observable<BaseRep<Boolean>> checkUserInfo(@Body BaseReq<LoginPasswordReq> baseReq);

    @POST("/api/app/member/token/fetchPromotionToken")
    Observable<BaseRep<String>> fetchPromotionToken(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/member/token/fetchToken")
    Observable<BaseRep<SessionToken>> fetchToken(@Body BaseReq<SessionToken> baseReq);

    @POST("/api/app/member/captcha/getCaptchaCode")
    Observable<BaseRep<CaptchaCodep>> getCaptchaCode(@Body BaseReq baseReq);

    @POST("/api/open/video/queryApiAddr/{terminal}/{brandId}/{packageId}")
    Observable<BaseRep<List<PDomain>>> queryDomain(@Path("terminal") int i, @Path("brandId") String str, @Path("packageId") String str2);

    @POST("/api/app/member/user/startup")
    Observable<BaseRep<PStartup>> startup(@Body BaseReq<Startup> baseReq);
}
