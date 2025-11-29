package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_dxj.bean.NavEntity;
import com.cxw.hv_dxj.bean.PicturesEntity;
import com.cxw.hv_dxj.bean.VideosEntity;
import com.cxw.hv_dxj.bean.VodEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.p3 */
/* loaded from: classes3.dex */
public interface AbstractC1736p3 {
    @cc0("rar.ashx?action=getvideodetails")
    Object OooO00o(@oc0("vid") int i, AbstractC1476hu<? super ApiResponse<VodEntity>> huVar);

    @cc0("rar.ashx?action=getphotodetails")
    Object OooO0O0(@oc0("photoid") int i, AbstractC1476hu<? super ApiResponse<PicturesEntity>> huVar);

    @cc0("rar.ashx?action=menulist")
    Object OooO0OO(AbstractC1476hu<? super ApiResponse<NavEntity>> huVar);

    @cc0("rar.ashx")
    Object OooO0Oo(@pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);
}
