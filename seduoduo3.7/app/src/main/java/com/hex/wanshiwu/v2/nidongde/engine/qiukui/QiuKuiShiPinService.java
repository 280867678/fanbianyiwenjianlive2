package com.hex.wanshiwu.v2.nidongde.engine.qiukui;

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
import retrofit2.http.Path;
import retrofit2.http.Query;

@RetrofitType(RetrofitSource.Qiu_Kui_Shi_Pin_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.qiukui.QiuKuiShiPinService */
/* loaded from: classes2.dex */
public interface QiuKuiShiPinService {
    @JsoupType(JsoupSource.qiu_kui_shi_pin)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/api/videoplay/{path}")
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Path("path") String str, @Query("uuid") String str2, @Query("device") String str3);

    @JsoupType(JsoupSource.qiu_kui_shi_pin)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/api/videosort/0")
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Query("serach") String str, @Query("page") Integer num, @Query("uuid") String str2, @Query("device") String str3);
}
