package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_zy.bean.ActressInfoEntity;
import com.cxw.hv_zy.bean.ChoiceTopicEntity;
import com.cxw.hv_zy.bean.HomeNavEntity;
import com.cxw.hv_zy.bean.HomeNavRecEntity;
import com.cxw.hv_zy.bean.UserEntity;
import com.cxw.hv_zy.bean.Video;
import com.cxw.hv_zy.bean.VideosEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.p6 */
/* loaded from: classes6.dex */
public interface AbstractC1739p6 {
    @cc0("api/station/{type}")
    Object OooO(@nc0("type") String str, @pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/station/new/getStations?position=1")
    Object OooO00o(AbstractC1476hu<? super ApiResponse<HomeNavRecEntity>> huVar);

    @cc0("api/video/choice/new/list")
    Object OooO0O0(@oc0("page") int i, @oc0("pageSize") int i2, AbstractC1476hu<? super ApiResponse<ChoiceTopicEntity>> huVar);

    @cc0("api/video/newClassifyList")
    Object OooO0OO(AbstractC1476hu<? super ApiResponse<HomeNavEntity>> huVar);

    @cc0("api/video/brush/list")
    Object OooO0Oo(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/video/queryVideoByTitle")
    Object OooO0o(@oc0("pageSize") int i, @oc0("title") String str, @oc0("lastId") int i2, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("api/content/getFeaturedContentList")
    Object OooO0o0(AbstractC1476hu<? super ApiResponse<ActressInfoEntity>> huVar);

    @jc0("api/video/queryVideoByChoice")
    Object OooO0oO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @jc0("api/video/getVideos")
    Object OooO0oo(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @gc0({"User-Agent: Mozilla/5.0 (Linux; Android 5.1.1; NX629J Build/LMY47I; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/52.0.2743.100 Mobile Safari/537.36;SuiRui/z/ver=4.0.8"})
    @jc0("api/user/traveler")
    Object OooOO0(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<UserEntity>> huVar);

    @cc0("api/video/getVideoById")
    Object OooOO0O(@oc0("videoId") int i, AbstractC1476hu<? super ApiResponse<Video>> huVar);
}
