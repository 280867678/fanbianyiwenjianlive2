package com.hex.wanshiwu.v2.nidongde.engine.xiangjiao;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.Query;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.Xiangjiao_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiangjiaoService */
/* loaded from: classes2.dex */
public interface XiangjiaoService {
    @JsoupType(JsoupSource.xiangjiao)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> detailWithNoToken(@Url String str, @Header("X-Forwarded-For") String str2);

    @JsoupType(JsoupSource.xiangjiao)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Url String str, @Header("Cookie") String str2);

    @JsoupType(JsoupSource.xiangjiao)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("search")
    @MethodType(MethodSource.SEARCH)
    @Headers({"content:application/json;chartset=uft-8"})
    Call<VideoHome> search(@Query("page") String str, @Query("wd") String str2);
}
