package com.hex.wanshiwu.v2.nidongde.engine.bale;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

@RetrofitType(RetrofitSource.bale_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.bale.BaleService */
/* loaded from: classes2.dex */
public interface BaleService {
    @JsoupType(JsoupSource.bale)
    @RetrofitType(isJsonRequest = true)
    @MethodType(MethodSource.DETAILS)
    @Headers({"content:application/json;chartset=uft-8"})
    @POST("/api/v1/video/videoinfo")
    Call<VideoDetails> details(@Body JsonObject jsonObject, @Query("device") Integer num);

    @JsoupType(JsoupSource.bale)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @POST("/api/v1/video/searchbywords")
    Call<VideoHome> search(@Field("keyWords") String str, @Query("page") Integer num);
}
