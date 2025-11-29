package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_xrk.bean.ActorEntity;
import com.cxw.hv_xrk.bean.ActorVideosEntity;
import com.cxw.hv_xrk.bean.ClassifyNavEntity;
import com.cxw.hv_xrk.bean.PlayVideoEntity;
import com.cxw.hv_xrk.bean.VideosEntity;

/* renamed from: com.google.android.exoplayer2.util.b6 */
/* loaded from: classes5.dex */
public interface AbstractC1238b6 {
    @cc0("api/videosort/{navId}")
    Object OooO00o(@nc0("navId") int i, @oc0("orderby") String str, @oc0("serach") String str2, @oc0("page") int i2, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/artistDetail")
    Object OooO0O0(@oc0("artistId") int i, @oc0("page") int i2, AbstractC1476hu<? super ApiResponse<ActorVideosEntity>> huVar);

    @cc0("api/videosort")
    Object OooO0OO(AbstractC1476hu<? super ApiResponse<ClassifyNavEntity>> huVar);

    @cc0("api/videoplay/{videoId}")
    Object OooO0Oo(@nc0("videoId") int i, AbstractC1476hu<? super ApiResponse<PlayVideoEntity>> huVar);

    @cc0("api/rank")
    Object OooO0o(@oc0("type") String str, @oc0("page") int i, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/videoartist")
    Object OooO0o0(AbstractC1476hu<? super ApiResponse<ActorEntity>> huVar);
}
