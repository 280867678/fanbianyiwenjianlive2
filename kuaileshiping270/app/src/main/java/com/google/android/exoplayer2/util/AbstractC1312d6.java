package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_xz.bean.ActorsEntity;
import com.cxw.hv_xz.bean.HomeNavEntity;
import com.cxw.hv_xz.bean.SettingEntity;
import com.cxw.hv_xz.bean.TopIcEntity;
import com.cxw.hv_xz.bean.VideosEntity;

/* renamed from: com.google.android.exoplayer2.util.d6 */
/* loaded from: classes5.dex */
public interface AbstractC1312d6 {
    @cc0("v1/channels")
    Object OooO00o(@oc0("lower") int i, @oc0("upper") int i2, AbstractC1476hu<? super ApiResponse<TopIcEntity>> huVar);

    @cc0("v1/actors")
    Object OooO0O0(@oc0("lower") int i, @oc0("upper") int i2, @oc0("sort") String str, @oc0("cup") String str2, @oc0("status") String str3, AbstractC1476hu<? super ApiResponse<ActorsEntity>> huVar);

    @cc0("v1/groups")
    Object OooO0OO(AbstractC1476hu<? super ApiResponse<HomeNavEntity>> huVar);

    @cc0("v1/actors/{actorId}/videos")
    Object OooO0Oo(@nc0("actorId") int i, @oc0("lower") int i2, @oc0("upper") int i3, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("v1/videos")
    Object OooO0o(@oc0("keyword") String str, @oc0("lower") int i, @oc0("upper") int i2, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("v1/channels/{topicId}/videos")
    Object OooO0o0(@nc0("topicId") int i, @oc0("lower") int i2, @oc0("upper") int i3, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);

    @cc0("https://api.pv123.app/v1/settings/info")
    @gc0({"Referer: https://android.pv123.app", "Origin: https://android.pv123.app"})
    Object OooO0oO(AbstractC1476hu<? super ApiResponse<SettingEntity>> huVar);

    @cc0("v1/groups/{navId}/videos")
    Object OooO0oo(@nc0("navId") int i, @oc0("lower") int i2, @oc0("upper") int i3, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);
}
