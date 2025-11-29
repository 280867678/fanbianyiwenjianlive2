package com.hex.wanshiwu.v2.nidongde.engine.meimeng;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.Mei_Meng_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.meimeng.MeiMengService */
/* loaded from: classes2.dex */
public interface MeiMengService {
    @JsoupType(JsoupSource.mei_meng)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @FormUrlEncoded
    @Headers({"channel_id: default_channel", "loadimgtype: 1"})
    @POST
    Call<VideoDetails> details(@Url String str, @Header("user_id") String str2, @Header("token") String str3, @Header("device_id") String str4, @Field("id") String str5);

    @JsoupType(JsoupSource.mei_meng)
    @RetrofitType(isJsonRequest = true)
    @MethodType(MethodSource.HOME)
    @FormUrlEncoded
    @Headers({"channel_id: default_channel", "loadimgtype: 1"})
    @POST
    Call<VideoHome> home(@Url String str, @Header("user_id") String str2, @Header("token") String str3, @Header("device_id") String str4, @Field("sub_category_id") String str5, @Field("category_id") String str6, @Field("page") String str7);

    @JsoupType(JsoupSource.mei_meng)
    @RetrofitType(isJsonRequest = true)
    @MethodType(MethodSource.INIT)
    @FormUrlEncoded
    @Headers({"User-Agent: okhttp/3.14.1"})
    @POST
    Call<VideoHome> init(@Url String str, @Header("device_id") String str2, @Field("device_id") String str3);

    @JsoupType(JsoupSource.mei_meng)
    @RetrofitType(isJsonRequest = true)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @Headers({"channel_id: default_channel", "loadimgtype: 1"})
    @POST
    Call<VideoHome> search(@Url String str, @Header("user_id") String str2, @Header("token") String str3, @Header("device_id") String str4, @Field("keywords") String str5, @Field("page") String str6);
}
