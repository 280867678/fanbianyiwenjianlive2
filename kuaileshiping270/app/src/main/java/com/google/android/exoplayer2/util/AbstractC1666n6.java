package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_zlt.bean.ActressEntity;
import com.cxw.hv_zlt.bean.AuthorVideosEntity;
import com.cxw.hv_zlt.bean.FindEntity;
import com.cxw.hv_zlt.bean.HomeNavEntity;
import com.cxw.hv_zlt.bean.HomeVideosEntity;
import com.cxw.hv_zlt.bean.HotRankAlbumDetailEntity;
import com.cxw.hv_zlt.bean.HotRankEntity;
import com.cxw.hv_zlt.bean.HotRankTopicDetailEntity;
import com.cxw.hv_zlt.bean.PageVideosEntity;
import com.cxw.hv_zlt.bean.RecShortVideosEntity;
import com.cxw.hv_zlt.bean.SelectTagNavEntity;
import com.cxw.hv_zlt.bean.UserEntity;
import com.cxw.hv_zlt.bean.VideoInfoEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.n6 */
/* loaded from: classes6.dex */
public interface AbstractC1666n6 {
    @bc0
    @jc0("v1_2_1/videoInfo")
    Object OooO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<VideoInfoEntity>> huVar);

    @bc0
    @jc0("v1_2_1/hotList")
    Object OooO00o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<HotRankEntity>> huVar);

    @bc0
    @jc0("v1_2_1/subjectList")
    Object OooO0O0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<HotRankAlbumDetailEntity>> huVar);

    @bc0
    @jc0("v1_2_1/modularContentNew")
    Object OooO0OO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<HomeVideosEntity>> huVar);

    @bc0
    @jc0("v1_2_1/rankDetailList")
    Object OooO0Oo(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageVideosEntity>> huVar);

    @bc0
    @jc0("v1_2_1/topicDetail")
    Object OooO0o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<HotRankTopicDetailEntity>> huVar);

    @bc0
    @jc0("v1_2_1/oriGodList")
    Object OooO0o0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ActressEntity>> huVar);

    @bc0
    @jc0("v1_2_1/topList")
    Object OooO0oO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<HotRankEntity>> huVar);

    @bc0
    @jc0("v1_2_1/find")
    Object OooO0oo(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<FindEntity>> huVar);

    @bc0
    @jc0("v1_2_1/selSecTag")
    Object OooOO0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<SelectTagNavEntity>> huVar);

    @bc0
    @jc0("v1_2_1/selSec")
    Object OooOO0O(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageVideosEntity>> huVar);

    @bc0
    @jc0("v1_2_1/authorUri")
    Object OooOO0o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<AuthorVideosEntity>> huVar);

    @bc0
    @jc0("v1_2_1/shortVideoDetail")
    Object OooOOO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<RecShortVideosEntity>> huVar);

    @jc0("v1_2_1/authorization")
    Object OooOOO0(AbstractC1476hu<? super ApiResponse<UserEntity>> huVar);

    @jc0("v1_2_1/hdModular")
    Object OooOOOO(AbstractC1476hu<? super ApiResponse<HomeNavEntity>> huVar);

    @bc0
    @jc0("v1_2_1/search")
    Object OooOOOo(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageVideosEntity>> huVar);
}
