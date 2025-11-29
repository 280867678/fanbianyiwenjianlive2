package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_mmsh.bean.AvNavEntity;
import com.cxw.hv_mmsh.bean.AvRecEntity;
import com.cxw.hv_mmsh.bean.TopicEntity;
import com.cxw.hv_mmsh.bean.UserEntity;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.bean.VideosEntity;

/* renamed from: com.google.android.exoplayer2.util.r5 */
/* loaded from: classes5.dex */
public interface AbstractC1809r5 {
    @jc0("api/user/traveler")
    Object OooO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<UserEntity>> huVar);

    @cc0("api/video/userWorks")
    Object OooO00o(@oc0("userId") int i, @oc0("pageSize") int i2, @oc0("page") int i3, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/avVideo/getBatchVideoWithPage")
    Object OooO0O0(@oc0("stationId") int i, @oc0("pageSize") int i2, @oc0("lastId") int i3, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/video/queryVideoByTitle")
    Object OooO0OO(@oc0("title") String str, @oc0("pageSize") int i, @oc0("lastId") int i2, @oc0("videoType") int i3, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/avVideo/classifyData?classifyId=1")
    Object OooO0Oo(AbstractC1476hu<? super ApiResponse<AvRecEntity>> huVar);

    @cc0("api/video/recommendVideo")
    Object OooO0o(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/video/choice/list?posType=0")
    Object OooO0o0(AbstractC1476hu<? super ApiResponse<TopicEntity>> huVar);

    @cc0("api/avVideo/classifyVideos")
    Object OooO0oO(@oc0("classifyId") int i, @oc0("pageSize") int i2, @oc0("lastId") int i3, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/video/getVideoById")
    Object OooO0oo(@oc0("videoId") int i, AbstractC1476hu<? super ApiResponse<Video>> huVar);

    @jc0("api/video/{url}")
    Object OooOO0(@nc0("url") String str, @xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/avVideo/classifyList")
    Object OooOO0O(AbstractC1476hu<? super ApiResponse<AvNavEntity>> huVar);
}
