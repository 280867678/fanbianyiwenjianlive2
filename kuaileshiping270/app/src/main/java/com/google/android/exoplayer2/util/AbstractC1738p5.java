package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_mmmh.bean.AnimEntity;
import com.cxw.hv_mmmh.bean.AnimPageEntity;
import com.cxw.hv_mmmh.bean.ComicChapterEntity;
import com.cxw.hv_mmmh.bean.ComicEntity;
import com.cxw.hv_mmmh.bean.ComicPageEntity;
import com.cxw.hv_mmmh.bean.ComicUrlsEntity;
import com.cxw.hv_mmmh.bean.NovelEntity;
import com.cxw.hv_mmmh.bean.NovelPageEntity;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.p5 */
/* loaded from: classes5.dex */
public interface AbstractC1738p5 {
    @cc0("v2/comic/{query}")
    Object OooO(@nc0("query") String str, @pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ComicPageEntity>> huVar);

    @cc0("v2/combine/animat/index")
    Object OooO00o(@oc0("type") Integer num, AbstractC1476hu<? super ApiResponse<AnimEntity>> huVar);

    @cc0("v2/comic/directory/{id}")
    Object OooO0O0(@nc0("id") int i, AbstractC1476hu<? super ApiResponse<ComicChapterEntity>> huVar);

    @cc0("v2/search/comic")
    Object OooO0OO(@pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<ComicPageEntity>> huVar);

    @cc0("v1/animat/media/720/{m3u8}.m3u8?host=https://c.aisxdz.cn&chain=miTzoxDqFsoxs")
    Object OooO0Oo(@nc0("m3u8") String str, AbstractC1476hu<? super ApiResponse<String>> huVar);

    @cc0("v1/search/fiction")
    Object OooO0o(@pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<NovelPageEntity>> huVar);

    @cc0
    Object OooO0o0(@sc0 String str, AbstractC1476hu<? super String> huVar);

    @cc0("v2/comic/read")
    Object OooO0oO(@oc0("id") int i, @oc0("counts") int i2, @oc0("pages") int i3, AbstractC1476hu<? super ApiResponse<ComicUrlsEntity>> huVar);

    @cc0("v1/search/animat")
    Object OooO0oo(@pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<AnimPageEntity>> huVar);

    @cc0("v2/combine/fiction/index")
    Object OooOO0(AbstractC1476hu<? super ApiResponse<NovelEntity>> huVar);

    @cc0("v2/combine/comic/index")
    Object OooOO0O(@oc0("type") Integer num, AbstractC1476hu<? super ApiResponse<ComicEntity>> huVar);

    @cc0("v2/fiction/{query}")
    Object OooOO0o(@nc0("query") String str, @pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<NovelPageEntity>> huVar);

    @cc0("v2/animat/{query}")
    Object OooOOO0(@nc0("query") String str, @pc0 Map<String, Object> map, AbstractC1476hu<? super ApiResponse<AnimPageEntity>> huVar);
}
