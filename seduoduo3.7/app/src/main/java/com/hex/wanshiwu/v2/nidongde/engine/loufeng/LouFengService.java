package com.hex.wanshiwu.v2.nidongde.engine.loufeng;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail.LouFengDetailResponse;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.LouFengApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.loufeng.LouFengService */
/* loaded from: classes2.dex */
public interface LouFengService {
    @JsoupType(JsoupSource.loufeng)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.EXTEND)
    @FormUrlEncoded
    @Headers({"APPIMAGE:100", "VERSIONNAME:1.0.0"})
    @POST
    Call<LouFengDetailResponse> details(@Url String str, @Field("request") String str2);

    @JsoupType(JsoupSource.loufeng)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.HOME)
    @FormUrlEncoded
    @Headers({"APPIMAGE:100", "VERSIONNAME:1.0.0"})
    @POST
    Call<VideoHome> home(@Url String str, @Field("request") String str2);
}
