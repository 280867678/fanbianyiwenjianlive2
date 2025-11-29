package com.hex.wanshiwu.v2.nidongde.engine.yumi;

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
import retrofit2.http.Path;
import retrofit2.http.Query;

@RetrofitType(RetrofitSource.Yu_Mi_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.YuMiService */
/* loaded from: classes2.dex */
public interface YuMiService {
    @JsoupType(JsoupSource.yu_mi)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/vod/reqplay/{path}")
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Path("path") String str, @Query("serial") String str2, @Query("s_device_id") String str3);

    @JsoupType(JsoupSource.yu_mi)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/vod/listing-{path}-0-0-0-0-0-0-0-0-{page}?serial=40b90322&s_device_id=c9f7717eee8c7869")
    @MethodType(MethodSource.HOME)
    Call<VideoHome> home(@Path("path") String str, @Path("page") Integer num);

    @JsoupType(JsoupSource.yu_mi)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/search")
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Query("wd") String str, @Query("page") Integer num, @Query("serial") String str2, @Query("s_device_id") String str3);
}
