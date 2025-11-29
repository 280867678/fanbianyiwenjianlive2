package com.hex.wanshiwu.v2.nidongde.xiongmao.api;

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
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.XiongMaoShiPin)
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoService */
/* loaded from: classes2.dex */
public interface XiongMaoService {
    @JsoupType(JsoupSource.xiong_mao_shi_pin)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @Headers({"User-Agent:okhttp/4.9.0"})
    @POST
    Call<VideoHome> similar(@Url String str, @Field("video_id") String str2);
}
