package com.hex.wanshiwu.v2.nidongde.engine.xingfubao;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import java.util.HashMap;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.Xing_Fu_Bao_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XingFuBaoService */
/* loaded from: classes2.dex */
public interface XingFuBaoService {
    @JsoupType(JsoupSource.xing_fu_bao)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Url String str, @HeaderMap HashMap<String, String> hashMap);

    @JsoupType(JsoupSource.xing_fu_bao)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Url String str, @HeaderMap HashMap<String, String> hashMap);
}
