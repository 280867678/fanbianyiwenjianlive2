package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_aq.bean.ClassifyListEntity;
import com.cxw.hv_aq.bean.FindListEntity;
import com.cxw.hv_aq.bean.MovieListEntity;
import com.cxw.hv_aq.bean.PicAndNovelDetailListEntity;
import com.cxw.hv_aq.bean.PicAndNovelListEntity;
import com.cxw.hv_aq.bean.ReadPicAndNovelEntity;
import com.cxw.hv_aq.bean.SectionDetailEntity;
import com.cxw.hv_aq.bean.SectionListEntity;

/* renamed from: com.google.android.exoplayer2.util.j3 */
/* loaded from: classes3.dex */
public interface AbstractC1521j3 {
    @jc0("App/Movie/sectionList")
    Object OooO00o(AbstractC1476hu<? super ApiResponse<SectionListEntity>> huVar);

    @jc0("app/Resource/getResourceList")
    Object OooO0O0(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<PicAndNovelDetailListEntity>> huVar);

    @jc0("App/Movie/classifyList")
    Object OooO0OO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<ClassifyListEntity>> huVar);

    @jc0("App/Movie/movieList")
    Object OooO0Oo(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<MovieListEntity>> huVar);

    @jc0("App/Movie/findList")
    Object OooO0o(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<FindListEntity>> huVar);

    @jc0("App/Movie/sectionDetail")
    Object OooO0o0(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<SectionDetailEntity>> huVar);

    @jc0("app/Resource/getResponseInfo")
    Object OooO0oO(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<ReadPicAndNovelEntity>> huVar);

    @jc0("app/Resource/getResponseClassify")
    Object OooO0oo(AbstractC1476hu<? super ApiResponse<PicAndNovelListEntity>> huVar);
}
