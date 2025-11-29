package com.hex.wanshiwu.v2.nidongde.engine.sebo;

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
import retrofit2.http.Header;
import retrofit2.http.Query;

@RetrofitType(RetrofitSource.Se_Bo_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.SeBoService */
/* loaded from: classes2.dex */
public interface SeBoService {
    @JsoupType(JsoupSource.se_bo)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/api/movieApi/movie/getMovieInfo")
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Header("token") String str, @Query("id") String str2);

    @JsoupType(JsoupSource.se_bo)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/api/movieApi/classification/getClassificationInfo")
    @MethodType(MethodSource.HOME)
    Call<VideoHome> home(@Query("pageSize") String str, @Query("selectType") String str2, @Query("id") String str3, @Query("page") Integer num);

    @JsoupType(JsoupSource.se_bo)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET("/api/movieApi/movie/selectOverallMovie")
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Query("limit") String str, @Query("page") Integer num, @Query("keyWord") String str2);
}
