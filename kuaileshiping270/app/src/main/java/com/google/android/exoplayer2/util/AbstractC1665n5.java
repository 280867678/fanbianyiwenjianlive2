package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_mhsp.bean.ColumnActorBean;
import com.cxw.hv_mhsp.bean.ColumnActorVodBean;
import com.cxw.hv_mhsp.bean.ColumnBean;
import com.cxw.hv_mhsp.bean.HomeVodEntity;
import com.cxw.hv_mhsp.bean.InfoEntity;
import com.cxw.hv_mhsp.bean.NavEntity;
import com.cxw.hv_mhsp.bean.NavInRecEntity;
import com.cxw.hv_mhsp.bean.SearchEntity;
import com.cxw.hv_mhsp.bean.ShortVideoEntity;
import com.cxw.hv_mhsp.bean.TopicDetailEntity;
import com.cxw.hv_mhsp.bean.Video;

/* renamed from: com.google.android.exoplayer2.util.n5 */
/* loaded from: classes5.dex */
public interface AbstractC1665n5 {
    @jc0("rank/query")
    Object OooO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<SearchEntity>> huVar);

    @jc0("column/actorVod")
    Object OooO00o(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<ColumnActorVodBean>> huVar);

    @jc0("home/video")
    Object OooO0O0(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<TopicDetailEntity>> huVar);

    @jc0("shortvod/dayVod")
    Object OooO0OO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<NavInRecEntity>> huVar);

    @jc0("home/nav")
    Object OooO0Oo(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<NavEntity>> huVar);

    @cc0("api")
    Object OooO0o(AbstractC1476hu<? super ApiResponse<InfoEntity>> huVar);

    @jc0("home/vod")
    Object OooO0o0(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<HomeVodEntity>> huVar);

    @jc0("fvod/getVod")
    Object OooO0oO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<Video>> huVar);

    @jc0("shortvod/{path}")
    Object OooO0oo(@nc0("path") String str, @xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<ShortVideoEntity>> huVar);

    @jc0("column/actor")
    Object OooOO0(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<ColumnActorBean>> huVar);

    @jc0("fvod/vod")
    Object OooOO0O(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<ColumnActorVodBean>> huVar);

    @jc0("column/special")
    Object OooOO0o(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<ColumnBean>> huVar);
}
