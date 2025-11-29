package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_fulao2.bean.ActorEntity;
import com.cxw.hv_fulao2.bean.ActorVideosEntity;
import com.cxw.hv_fulao2.bean.Item1;
import com.cxw.hv_fulao2.bean.Item2;
import com.cxw.hv_fulao2.bean.Item3;
import com.cxw.hv_fulao2.bean.Item4;
import com.cxw.hv_fulao2.bean.Item5;
import com.cxw.hv_fulao2.bean.Item6;
import com.cxw.hv_fulao2.bean.Item7;
import com.cxw.hv_fulao2.bean.Item8;
import com.cxw.hv_fulao2.bean.NavEntity;
import com.cxw.hv_fulao2.bean.VideoCategoryEntity;
import com.cxw.hv_fulao2.bean.VideoEntity;
import com.cxw.hv_fulao2.bean.VideosEntity;

/* renamed from: com.google.android.exoplayer2.util.v3 */
/* loaded from: classes4.dex */
public interface AbstractC1951v3 {
    @cc0("v1/menu/type")
    Object OooO(@oc0("payload") String str, AbstractC1476hu<? super ApiResponse<NavEntity>> huVar);

    @cc0("v1/videos/popular/lists")
    Object OooO00o(@oc0("payload") String str, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("v1/{path}/videos/6")
    Object OooO0O0(@nc0("path") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<Item6>> huVar);

    @cc0("v1/actors")
    Object OooO0OO(@oc0("payload") String str, AbstractC1476hu<? super ApiResponse<ActorEntity>> huVar);

    @cc0("v1/{path}/videos/5")
    Object OooO0Oo(@nc0("path") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<Item5>> huVar);

    @cc0("v2/search/{code}/{key}")
    Object OooO0o(@nc0("code") String str, @nc0("key") String str2, @oc0("payload") String str3, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("v1/{path}/videos/4")
    Object OooO0o0(@nc0("path") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<Item4>> huVar);

    @cc0("v1/{path}/videos/3")
    Object OooO0oO(@nc0("path") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<Item3>> huVar);

    @cc0
    Object OooO0oo(@sc0 String str, AbstractC1476hu<? super String> huVar);

    @cc0("v1/{path}/videos/1")
    Object OooOO0(@nc0("path") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<Item1>> huVar);

    @cc0("v1/{path}/videos/2")
    Object OooOO0O(@nc0("path") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<Item2>> huVar);

    @cc0("v1/videos/menu/{navId}")
    Object OooOO0o(@nc0("navId") int i, @oc0("payload") String str, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("v1/category/long")
    Object OooOOO(@oc0("payload") String str, AbstractC1476hu<? super ApiResponse<VideoCategoryEntity>> huVar);

    @cc0("v1/video/info/{videoId}")
    Object OooOOO0(@nc0("videoId") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<VideoEntity>> huVar);

    @cc0("v1/{path}/videos/8")
    Object OooOOOO(@nc0("path") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<Item8>> huVar);

    @cc0("v1/actor/{actorId}")
    Object OooOOOo(@nc0("actorId") int i, @oc0("payload") String str, AbstractC1476hu<? super ApiResponse<ActorVideosEntity>> huVar);

    @cc0("v1/{path}/videos/7")
    Object OooOOo0(@nc0("path") String str, @oc0("payload") String str2, AbstractC1476hu<? super ApiResponse<Item7>> huVar);
}
