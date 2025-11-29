package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_hhlz.bean.BaseMoreEntity;
import com.cxw.hv_hhlz.bean.BaseSearchEntity;
import com.cxw.hv_hhlz.bean.ComicChapterEntity;
import com.cxw.hv_hhlz.bean.ComicContentEntity;
import com.cxw.hv_hhlz.bean.ComicEntity;
import com.cxw.hv_hhlz.bean.NovelChapterEntity;
import com.cxw.hv_hhlz.bean.NovelContentEntity;
import com.cxw.hv_hhlz.bean.NovelEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.y3 */
/* loaded from: classes4.dex */
public interface AbstractC2061y3 {
    @bc0
    @jc0("book/store")
    Object OooO00o(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<NovelEntity>> huVar);

    @bc0
    @jc0("chapter/text")
    Object OooO0O0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<NovelContentEntity>> huVar);

    @bc0
    @jc0("comic/catalog")
    Object OooO0OO(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ComicChapterEntity>> huVar);

    @bc0
    @jc0("comic/chapter")
    Object OooO0Oo(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ComicContentEntity>> huVar);

    @bc0
    @jc0("{url}")
    Object OooO0o(@nc0("url") String str, @ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<BaseMoreEntity>> huVar);

    @bc0
    @jc0("chapter/catalog")
    Object OooO0o0(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<NovelChapterEntity>> huVar);

    @bc0
    @jc0("{url}")
    Object OooO0oO(@nc0("url") String str, AbstractC1476hu<? super ApiResponse<BaseSearchEntity>> huVar);

    @bc0
    @jc0("comic/home-stock")
    Object OooO0oo(@ac0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ComicEntity>> huVar);
}
