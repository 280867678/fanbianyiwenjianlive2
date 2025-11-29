package com.hex.wanshiwu.v2.nidongde.engine.mumu;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

@RetrofitType(RetrofitSource.MuMuApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.mumu.MuMuService */
/* loaded from: classes2.dex */
public interface MuMuService {
    @JsoupType(JsoupSource.mumu)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.HOME)
    @FormUrlEncoded
    @POST("/api/photos/listAll")
    Call<VideoHome> home(@Field("_app_version") String str, @Field("_device_id") String str2, @Field("_device_type") String str3, @Field("_device_version") String str4, @Field("_sdk_version") String str5, @Field("data") String str6, @Field("sig") String str7);
}
