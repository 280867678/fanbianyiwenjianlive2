package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_khsp.bean.ChannelEntity;
import com.cxw.hv_khsp.bean.ChoiceEntity;
import com.cxw.hv_khsp.bean.ConfigEntity;
import com.cxw.hv_khsp.bean.PageEntity;
import com.cxw.hv_khsp.bean.SearchEntity;
import com.cxw.hv_khsp.bean.VideoEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.c4 */
/* loaded from: classes4.dex */
public interface AbstractC1273c4 {
    @bc0
    @jc0("appApi/index/getModuleList")
    Object OooO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @bc0
    @jc0("appApi/index/competitiveProductList")
    Object OooO00o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @bc0
    @jc0("appApi/detail/getVideoDetail")
    Object OooO0O0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<VideoEntity>> huVar);

    @bc0
    @jc0("appApi/label/getLabelListWithClassifyId")
    Object OooO0OO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @bc0
    @jc0("appApi/index/shortVideo")
    Object OooO0Oo(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @jc0("appApi/index/getIndexChannelModulList")
    Object OooO0o(AbstractC1476hu<? super ApiResponse<ChoiceEntity>> huVar);

    @jc0("appApi/subscribe/masterChannel")
    Object OooO0o0(AbstractC1476hu<? super ApiResponse<ChannelEntity>> huVar);

    @bc0
    @jc0("appApi/label/getLabelClassify")
    Object OooO0oO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @cc0("appApi/index/channelGroupList")
    Object OooO0oo(AbstractC1476hu<? super ApiResponse<String>> huVar);

    @bc0
    @jc0("appApi/index/screeningSearchList")
    Object OooOO0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @bc0
    @jc0("appApi/getPubConfig")
    Object OooOO0O(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ConfigEntity>> huVar);

    @bc0
    @jc0("appApi/index/bossRecommendProductList")
    Object OooOO0o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @bc0
    @jc0("appApi/label/getLabelProducList")
    Object OooOOO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @jc0("sysOther/addMemberLabel")
    Object OooOOO0(AbstractC1476hu<? super ApiResponse<String>> huVar);

    @bc0
    @jc0("appApi/index/getModulePageList")
    Object OooOOOO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);

    @bc0
    @jc0("searchService/search")
    Object OooOOOo(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<SearchEntity>> huVar);

    @bc0
    @jc0("appApi/getActorProductList")
    Object OooOOo0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<PageEntity>> huVar);
}
