package com.hex.wanshiwu.v2.nidongde.engine.nangua;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.request.AiQuHomeRequest;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.request.AiQuSearchRequest;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

@RetrofitType(RetrofitSource.Nan_Gua_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.nangua.NanGuaService */
/* loaded from: classes2.dex */
public interface NanGuaService {
    @JsoupType(JsoupSource.nan_gua)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.HOME)
    @POST("/App/Movie/movieList")
    Call<VideoHome> home(@Body AiQuHomeRequest aiQuHomeRequest);

    @JsoupType(JsoupSource.nan_gua)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @POST("/App/Movie/movieList")
    Call<VideoHome> search(@Body AiQuSearchRequest aiQuSearchRequest);
}
