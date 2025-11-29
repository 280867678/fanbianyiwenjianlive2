package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_sg.bean.ActorEntity;
import com.cxw.hv_sg.bean.ActorVideosEntity;
import com.cxw.hv_sg.bean.ClassifyNavEntity;
import com.cxw.hv_sg.bean.PlayVideoEntity;
import com.cxw.hv_sg.bean.SgEntity;
import com.cxw.hv_sg.bean.VideosEntity;

/* renamed from: com.google.android.exoplayer2.util.v5 */
/* loaded from: classes5.dex */
public interface AbstractC1953v5 {
    @cc0("api/rank")
    Object OooO00o(@oc0("type") String str, @oc0("page") int i, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/applogin")
    Object OooO0O0(@oc0("uuid") String str, @oc0("device") int i, AbstractC1476hu<? super ApiResponse<SgEntity>> huVar);

    @cc0("api/videoartist")
    Object OooO0OO(AbstractC1476hu<? super ApiResponse<ActorEntity>> huVar);

    @cc0("api/videosort/0")
    Object OooO0Oo(@oc0("serach") String str, @oc0("page") int i, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/artistDetail")
    Object OooO0o(@oc0("artistId") int i, @oc0("page") int i2, AbstractC1476hu<? super ApiResponse<ActorVideosEntity>> huVar);

    @cc0("api/videosort/{navId}")
    Object OooO0o0(@nc0("navId") int i, @oc0("orderby") String str, @oc0("page") int i2, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/videoplay/{vodId}")
    Object OooO0oO(@nc0("vodId") int i, AbstractC1476hu<? super ApiResponse<PlayVideoEntity>> huVar);

    @cc0("api/videosort")
    Object OooO0oo(AbstractC1476hu<? super ApiResponse<ClassifyNavEntity>> huVar);
}
