package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_km.bean.VideosEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.e4 */
/* loaded from: classes4.dex */
public interface AbstractC1346e4 {
    @bc0
    @jc0("api/videos/detail")
    Object OooO00o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<VideosEntity.C1004T>> huVar);

    @bc0
    @jc0("{url}")
    Object OooO0O0(@nc0("url") String str, @ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar);
}
