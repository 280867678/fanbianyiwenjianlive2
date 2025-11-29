package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_bl.bean.ActorEntity;
import com.cxw.hv_bl.bean.ActorVideosEntity;
import com.cxw.hv_bl.bean.ClassifyNavEntity;
import com.cxw.hv_bl.bean.PlayVideoEntity;
import com.cxw.hv_bl.bean.VideosEntity;

/* renamed from: com.google.android.exoplayer2.util.l3 */
/* loaded from: classes3.dex */
public interface AbstractC1592l3 {
    @cc0("api/v1/video/videoinfo")
    Object OooO00o(@oc0("videoId") int i, AbstractC1476hu<? super ApiResponse<PlayVideoEntity>> huVar);

    @cc0("api/v1/video/sort")
    Object OooO0O0(AbstractC1476hu<? super ApiResponse<ClassifyNavEntity>> huVar);

    @bc0
    @jc0("api/v1/video/searchbywords")
    Object OooO0OO(@zb0("keyWords") String str, @oc0("page") int i, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/v1/video/rank")
    Object OooO0Oo(@oc0("type") String str, @oc0("page") int i, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/v2/video/artist")
    Object OooO0o(AbstractC1476hu<? super ApiResponse<ActorEntity>> huVar);

    @jc0("api/v1/video/list")
    Object OooO0o0(@oc0("page") int i, @xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @jc0("api/v1/video/artistvideo")
    Object OooO0oO(@oc0("artistId") int i, AbstractC1476hu<? super ApiResponse<ActorVideosEntity>> huVar);
}
