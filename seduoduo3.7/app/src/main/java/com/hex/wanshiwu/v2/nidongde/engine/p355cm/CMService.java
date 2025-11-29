package com.hex.wanshiwu.v2.nidongde.engine.p355cm;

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
import retrofit2.http.Headers;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.CM_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.cm.CMService */
/* loaded from: classes2.dex */
public interface CMService {
    @JsoupType(JsoupSource.cm)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.DETAILS)
    @Headers({"content:application/json;chartset=uft-8"})
    Call<VideoDetails> details(@Url String str);

    @JsoupType(JsoupSource.cm)
    @RetrofitType(isJsonRequest = true)
    @GET
    @MethodType(MethodSource.SEARCH)
    @Headers({"content:application/json;chartset=uft-8"})
    Call<VideoHome> search(@Url String str);
}
