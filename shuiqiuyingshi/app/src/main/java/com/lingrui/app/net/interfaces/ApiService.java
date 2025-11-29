package com.lingrui.app.net.interfaces;

import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes6.dex */
public interface ApiService {
    @GET("Video/advert")
    Observable<String> advert(@Query("csrf") String str);

    @GET("Video/appConfig")
    Observable<String> appConfig(@Query("csrf") String str);

    @GET("Video/baiduHotSearch")
    Observable<String> baiduHotSearch(@Query("tab") String str, @Query("category") String str2, @Query("country") String str3, @Query("csrf") String str4);

    @GET("Video/indexVideo")
    Observable<String> indexVideo(@Query("csrf") String str);

    @GET("Video/nav")
    Observable<String> nav(@Query("csrf") String str);

    @POST("Video/notice")
    Observable<String> noticeList(@Query("csrf") String str);

    @GET("Video/rankingList")
    Observable<String> rankingList(@Query("csrf") String str);

    @GET("Video/rankingVideoList")
    Observable<String> rankingVideoList(@Query("pg") int i, @Query("ranking_id") int i2, @Query("csrf") String str);

    @FormUrlEncoded
    @POST("Video/saveLeaveMsg")
    Observable<String> saveLeaveMsg(@Field("content") String str, @Field("ip") String str2, @Field("csrf") String str3);

    @GET("Video/search")
    Observable<String> search(@Query("pg") int i, @Query("text") String str, @Query("csrf") String str2);

    @GET("Video/searchHot")
    Observable<String> searchHot(@Query("csrf") String str);

    @GET("Video/version")
    Observable<String> version(@Query("type") String str, @Query("csrf") String str2, @Query("appid") String str3);

    @GET("Video/video")
    Observable<String> video(@Query("pg") int i, @Query("tid") int i2, @Query("class") String str, @Query("area") String str2, @Query("year") String str3, @Query("csrf") String str4);

    @GET("Video/videoDetail")
    Observable<String> videoDetail(@Query("id") int i, @Query("ck") String str, @Query("csrf") String str2);

    @GET("Video/videoPrefer")
    Observable<String> videoPrefer(@Query("tid") int i, @Query("vid") int i2, @Query("csrf") String str);
}
