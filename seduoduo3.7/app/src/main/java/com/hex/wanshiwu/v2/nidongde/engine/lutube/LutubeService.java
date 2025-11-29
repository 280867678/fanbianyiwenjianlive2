package com.hex.wanshiwu.v2.nidongde.engine.lutube;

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
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.LutubeApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeService */
/* loaded from: classes2.dex */
public interface LutubeService {
    @JsoupType(JsoupSource.lutube)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    Call<VideoDetails> details(@Url String str, @Field("payload") String str2);

    @JsoupType(JsoupSource.lutube)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @Headers({"user-agent:okhttp/3.12.12"})
    @POST
    Call<VideoHome> search(@Url String str, @Field("payload") String str2);
}
