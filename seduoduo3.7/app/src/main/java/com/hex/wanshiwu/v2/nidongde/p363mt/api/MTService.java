package com.hex.wanshiwu.v2.nidongde.p363mt.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Call;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.MTApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.MTService */
/* loaded from: classes2.dex */
public interface MTService {
    @JsoupType(JsoupSource.mi_tao)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST
    Call<VideoHome> search(@Url String str);
}
