package com.hex.wanshiwu.v2.nidongde.yingtao.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import java.util.HashMap;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.YTApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.YTService */
/* loaded from: classes2.dex */
public interface YTService {
    @JsoupType(JsoupSource.yt)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Url String str, @Header("xx-device-type") String str2, @Header("xx-token") String str3);

    @JsoupType(JsoupSource.yt)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Url String str, @HeaderMap HashMap<String, String> hashMap);
}
