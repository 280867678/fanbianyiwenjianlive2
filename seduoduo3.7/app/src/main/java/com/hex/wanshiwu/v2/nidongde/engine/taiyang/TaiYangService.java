package com.hex.wanshiwu.v2.nidongde.engine.taiyang;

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

@RetrofitType(RetrofitSource.TaiYangAPI)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.taiyang.TaiYangService */
/* loaded from: classes2.dex */
public interface TaiYangService {
    @JsoupType(JsoupSource.tai_yang)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/api/videoplay/{id}")
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Path("id") String str, @Query("uuid") String str2, @Query("device") Integer num);

    @JsoupType(JsoupSource.tai_yang)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/api/videosort/{category}")
    @MethodType(MethodSource.HOME)
    Call<VideoHome> home(@Path("category") String str, @Query("orderby") String str2, @Query("uuid") String str3, @Query("device") Integer num, @Query("page") Integer num2);

    @JsoupType(JsoupSource.tai_yang)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/api/videosort/0")
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Query("serach") String str, @Query("uuid") String str2, @Query("device") Integer num, @Query("page") Integer num2);
}
