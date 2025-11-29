package com.seven.movie.common.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes10.dex */
public interface Api {
    @POST("/api/app/video/likes/checkLikes")
    Observable<BaseRep> checkLikes(@Body BaseReq<Likeq> baseReq);

    @POST("/api/app/video/domain/queryShareAddr")
    Observable<BaseRep<Sharep>> queryShareAddr(@Body BaseReq<String> baseReq);
}
