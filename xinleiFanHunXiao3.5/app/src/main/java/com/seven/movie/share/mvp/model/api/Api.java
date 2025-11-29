package com.seven.movie.share.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.share.mvp.model.entity.QQrcode;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes3.dex */
public interface Api {
    @POST("/api/app/video/qrcode/getQrcodeConfig")
    Observable<BaseRep<QQrcode>> getQrcodeConfig(@Body BaseReq baseReq);

    @POST("/api/app/video/domain/queryShareAddr")
    Observable<BaseRep<Sharep>> queryShareAddr(@Body BaseReq<String> baseReq);
}
