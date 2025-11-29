package com.hex.wanshiwu.v2.nidongde.shanque.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.ShanQueApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueService */
/* loaded from: classes2.dex */
public interface ShanQueService {
    @JsoupType(JsoupSource.shan_que)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> userVideo(@Url String str);
}
