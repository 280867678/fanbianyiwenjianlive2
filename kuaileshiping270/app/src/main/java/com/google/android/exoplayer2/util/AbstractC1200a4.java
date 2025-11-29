package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_hjt.bean.ActorDetailEntity;
import com.cxw.hv_hjt.bean.ActorEntity;
import com.cxw.hv_hjt.bean.UserEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.a4 */
/* loaded from: classes4.dex */
public interface AbstractC1200a4 {
    @cc0("api/meet/user/list")
    @gc0({"User-Agent: Mozilla/5.0 (Linux; Android 5.1.1; NX629J Build/LMY47I; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/52.0.2743.100 Mobile Safari/537.36;SuiRui/lf/ver=1.9.9"})
    Object OooO00o(@pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ActorEntity>> huVar);

    @cc0("api/meet/user/dtl")
    @gc0({"User-Agent: Mozilla/5.0 (Linux; Android 5.1.1; NX629J Build/LMY47I; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/52.0.2743.100 Mobile Safari/537.36;SuiRui/lf/ver=1.9.9"})
    Object OooO0O0(@oc0("meetUserId") int i, AbstractC1476hu<? super ApiResponse<ActorDetailEntity>> huVar);

    @gc0({"User-Agent: Mozilla/5.0 (Linux; Android 5.1.1; NX629J Build/LMY47I; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/52.0.2743.100 Mobile Safari/537.36;SuiRui/lf/ver=1.9.9"})
    @jc0("api/user/traveler")
    Object OooO0OO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<UserEntity>> huVar);
}
