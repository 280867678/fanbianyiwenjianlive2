package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api;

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
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.TianMeiFake)
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeService */
/* loaded from: classes2.dex */
public interface TianMeiFakeService {
    @JsoupType(JsoupSource.tian_mei_fake)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @FormUrlEncoded
    @POST
    Call<VideoDetails> details(@Header("Referer") String str, @Url String str2, @Field("id") String str3, @Field("token") String str4);

    @JsoupType(JsoupSource.tian_mei_fake)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @POST
    Call<VideoHome> similar(@Header("Referer") String str, @Url String str2, @Field("page") Integer num, @Field("token") String str3);
}
