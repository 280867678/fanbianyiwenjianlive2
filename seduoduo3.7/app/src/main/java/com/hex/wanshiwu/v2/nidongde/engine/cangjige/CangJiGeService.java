package com.hex.wanshiwu.v2.nidongde.engine.cangjige;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

@RetrofitType(RetrofitSource.Cang_Ji_Ge)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.cangjige.CangJiGeService */
/* loaded from: classes2.dex */
public interface CangJiGeService {
    @JsoupType(JsoupSource.cang_ji_ge)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/sitejs/app/vdata/list/{category}/{page}.json")
    @MethodType(MethodSource.HOME)
    Call<VideoHome> home(@Path("category") String str, @Path("page") String str2);
}
