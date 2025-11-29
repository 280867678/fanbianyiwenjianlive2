package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_sgp.bean.AnchorColumnEntity;
import com.cxw.hv_sgp.bean.AnchorDetailEntity;
import com.cxw.hv_sgp.bean.AnchorVideoEntity;
import com.cxw.hv_sgp.bean.ArticleEntity;
import com.cxw.hv_sgp.bean.FindEntity;
import com.cxw.hv_sgp.bean.HomeEntity;
import com.cxw.hv_sgp.bean.LabelDetailEntity;
import com.cxw.hv_sgp.bean.SearchEntity;
import com.cxw.hv_sgp.bean.TokenEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.x5 */
/* loaded from: classes5.dex */
public interface AbstractC2026x5 {
    @bc0
    @jc0("v1_2/articleSearch")
    Object OooO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<SearchEntity>> huVar);

    @bc0
    @jc0("v1_2/columnistList")
    Object OooO00o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<AnchorColumnEntity>> huVar);

    @bc0
    @jc0("v1_2/libraryDetail")
    Object OooO0O0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ArticleEntity>> huVar);

    @bc0
    @jc0("v1_2/anchorsList")
    Object OooO0OO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<AnchorVideoEntity>> huVar);

    @bc0
    @jc0("v1_2/anchorsDetail")
    Object OooO0Oo(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<AnchorDetailEntity>> huVar);

    @bc0
    @jc0("v1_2/tagDetail")
    Object OooO0o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<LabelDetailEntity>> huVar);

    @bc0
    @jc0("v1_2/homePage")
    Object OooO0o0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<HomeEntity>> huVar);

    @jc0("v1_2/authorization")
    Object OooO0oO(AbstractC1476hu<? super ApiResponse<TokenEntity>> huVar);

    @jc0("v1_2/find")
    Object OooO0oo(AbstractC1476hu<? super ApiResponse<FindEntity>> huVar);
}
