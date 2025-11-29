package com.seven.movie.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.net.bean.CaptchaCodep;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface Api {
    @POST("/api/app/member/captcha/getCaptchaCode")
    Observable<BaseRep<CaptchaCodep>> getCaptchaCode(@Body BaseReq baseReq);
}
