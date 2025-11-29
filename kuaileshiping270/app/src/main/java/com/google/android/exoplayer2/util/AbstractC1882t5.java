package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_mt.bean.ChoicesTopicsEntity;
import com.cxw.hv_mt.bean.CoverTitleEntity;
import com.cxw.hv_mt.bean.CoverTitlesEntity;
import com.cxw.hv_mt.bean.NavEntity;
import com.cxw.hv_mt.bean.OriginalEntity;
import com.cxw.hv_mt.bean.PageEntity;
import com.cxw.hv_mt.bean.PopularActressEntity;
import com.cxw.hv_mt.bean.UserEntity;

/* renamed from: com.google.android.exoplayer2.util.t5 */
/* loaded from: classes5.dex */
public interface AbstractC1882t5 {
    @cc0("api/video/choice/list")
    Object OooO(AbstractC1476hu<? super ApiResponse<ChoicesTopicsEntity>> huVar);

    @gc0({"User-Agent: Mozilla/5.0 (Linux; Android 5.1.1; NX629J Build/LMY47I; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/52.0.2743.100 Mobile Safari/537.36;SuiRui/t/ver=2.3.8"})
    @jc0("api/user/traveler")
    Object OooO00o(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<UserEntity>> huVar);

    @cc0("api/content/getContentList")
    Object OooO0O0(@oc0("lastId") int i, @oc0("pageSize") int i2, AbstractC1476hu<? super ApiResponse<OriginalEntity>> huVar);

    @cc0("api/video/brush/list")
    Object OooO0OO(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @cc0("api/station/queryStations")
    Object OooO0Oo(@oc0("classifyId") int i, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @cc0("api/video/getVideoById")
    Object OooO0o(@oc0("videoId") int i, AbstractC1476hu<? super ApiResponse<CoverTitleEntity>> huVar);

    @cc0("api/video/tags/getTagsByClassify")
    Object OooO0o0(@oc0("classifyId") int i, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @cc0("api/video/classifyList")
    Object OooO0oO(AbstractC1476hu<? super ApiResponse<NavEntity>> huVar);

    @cc0("api/content/getFeaturedContentList")
    Object OooO0oo(AbstractC1476hu<? super ApiResponse<PopularActressEntity>> huVar);

    @jc0("api/video/getVideos")
    Object OooOO0(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar);

    @cc0("api/station/queryContentVideo")
    Object OooOO0O(@oc0("contentId") int i, @oc0("lastId") int i2, @oc0("pageSize") int i3, AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar);

    @cc0("api/station/queryVideoMore")
    Object OooOO0o(@oc0("stationId") int i, @oc0("lastId") int i2, @oc0("pageSize") int i3, AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar);

    @jc0("api/video/queryVideoByChoice")
    Object OooOOO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar);

    @cc0("api/video/queryVideoByTitle")
    Object OooOOO0(@oc0("pageSize") int i, @oc0("title") String str, @oc0("lastId") int i2, @oc0("videoType") int i3, AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar);
}
