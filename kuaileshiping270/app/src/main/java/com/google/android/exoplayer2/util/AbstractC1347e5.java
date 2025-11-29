package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.e5 */
/* loaded from: classes4.dex */
public interface AbstractC1347e5 {
    @cc0("m_sns/short_video/recommend_channel_list")
    Object OooO(@oc0("channel_id") String str, @oc0("cursor") String str2, AbstractC1476hu<? super ApiResponse<C1808r4>> huVar);

    @cc0("m_sns/film/home_subject_list")
    Object OooO00o(@oc0("cursor") String str, AbstractC1476hu<? super ApiResponse<C1916u4>> huVar);

    @cc0("m_sns/film/all_film_list")
    Object OooO0O0(@pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<C1808r4>> huVar);

    @cc0("m_sns/film/home_category_list")
    Object OooO0OO(@oc0("category_type") String str, @oc0("cursor") String str2, AbstractC1476hu<? super ApiResponse<C1808r4>> huVar);

    @cc0("m_sns/short_video/recommend_home_list")
    Object OooO0Oo(@oc0("cursor") String str, AbstractC1476hu<? super ApiResponse<C1237b5>> huVar);

    @cc0("m_sns/short_videos")
    Object OooO0o(@oc0("cursor") String str, @oc0("limit") int i, AbstractC1476hu<? super ApiResponse<C1989w4>> huVar);

    @cc0("m_sns/top_navigation_category_list")
    Object OooO0o0(AbstractC1476hu<? super ApiResponse<C1201a5>> huVar);

    @cc0("m_sns/film/category_labels")
    Object OooO0oO(AbstractC1476hu<? super ApiResponse<C2099z4>> huVar);

    @cc0("m_sns/short_video/label_related_list")
    Object OooO0oo(@oc0("cursor") String str, @oc0("label_id") String str2, AbstractC1476hu<? super ApiResponse<C1808r4>> huVar);

    @cc0("m_sns/film/subject_detail_list")
    Object OooOO0(@oc0("cursor") String str, @oc0("subject_id") String str2, AbstractC1476hu<? super ApiResponse<C1808r4>> huVar);

    @cc0("m_sns/short_video/category_home_list")
    Object OooOO0O(@oc0("category_type") String str, @oc0("cursor") String str2, AbstractC1476hu<? super ApiResponse<C1808r4>> huVar);

    @cc0("m_sns/film/home_actor_list")
    Object OooOO0o(@oc0("cursor") String str, AbstractC1476hu<? super ApiResponse<C1844s4>> huVar);

    @cc0("m_sns/search")
    Object OooOOO(@oc0("cursor") String str, @oc0("search_key") String str2, @oc0("search_type") String str3, AbstractC1476hu<? super ApiResponse<C1808r4>> huVar);

    @cc0("m_sns/short_video/labels")
    Object OooOOO0(AbstractC1476hu<? super ApiResponse<C2062y4>> huVar);

    @cc0("m_sns/film/actor_detail")
    Object OooOOOO(@oc0("actor_id") String str, @oc0("cursor") String str2, AbstractC1476hu<? super ApiResponse<C1773q4>> huVar);

    @cc0("m_sns/film/film_detail")
    Object OooOOOo(@oc0("film_id") String str, AbstractC1476hu<? super ApiResponse<C2025x4>> huVar);

    @cc0("m_sns/film/search")
    Object OooOOo(@oc0("cursor") String str, @oc0("search_key") String str2, AbstractC1476hu<? super ApiResponse<C1808r4>> huVar);

    @cc0("m_sns/homepage/short_videos")
    Object OooOOo0(@oc0("cursor") String str, @oc0("user_id") String str2, AbstractC1476hu<? super ApiResponse<C1989w4>> huVar);

    @bc0
    @jc0("m_sns/video/apply_play_permission")
    Object OooOOoo(@zb0("sns_id") String str, @zb0("sns_type") String str2, AbstractC1476hu<? super ApiResponse<C1274c5>> huVar);

    @cc0
    @rc0
    Object OooOo0(@sc0 String str, AbstractC1476hu<? super c60> huVar);

    @cc0("m_sns/film/home_recommend_list")
    Object OooOo00(@oc0("cursor") String str, AbstractC1476hu<? super ApiResponse<C1881t4>> huVar);
}
