package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_xj.bean.ChannelEntity;
import com.cxw.hv_xj.bean.ChannelSectionMoreEntity;
import com.cxw.hv_xj.bean.ClassifyEntity;
import com.cxw.hv_xj.bean.HomeEntity;
import com.cxw.hv_xj.bean.HotSpotEntity;
import com.cxw.hv_xj.bean.VodInfoEntity;

/* renamed from: com.google.android.exoplayer2.util.z5 */
/* loaded from: classes5.dex */
public interface AbstractC2100z5 {
    @cc0("vod/{type}-0-0-0-0-0-0-0-0-0-{page}")
    Object OooO00o(@nc0("type") String str, @nc0("page") int i, @oc0("timestamp") long j, AbstractC1476hu<? super ApiResponse<HotSpotEntity>> huVar);

    @cc0("special/detail/{id}")
    Object OooO0O0(@nc0("id") String str, AbstractC1476hu<? super ApiResponse<ChannelSectionMoreEntity>> huVar);

    @cc0("special/listing-0-0-{page}")
    Object OooO0OO(@nc0("page") int i, AbstractC1476hu<? super ApiResponse<ChannelEntity>> huVar);

    @cc0("vod/{path}")
    Object OooO0Oo(@nc0("path") String str, @oc0("timestamp") long j, AbstractC1476hu<? super ApiResponse<ClassifyEntity>> huVar);

    @cc0("minivod/{path}")
    Object OooO0o(@nc0("path") String str, AbstractC1476hu<? super ApiResponse<HotSpotEntity>> huVar);

    @cc0("{path}/reqplay/{vodId}")
    Object OooO0o0(@nc0("path") String str, @nc0("vodId") String str2, AbstractC1476hu<? super ApiResponse<VodInfoEntity>> huVar);

    @cc0("search")
    Object OooO0oO(@oc0("page") int i, @oc0("wd") String str, AbstractC1476hu<? super ApiResponse<HotSpotEntity>> huVar);

    @cc0("index")
    Object OooO0oo(AbstractC1476hu<? super ApiResponse<HomeEntity>> huVar);
}
