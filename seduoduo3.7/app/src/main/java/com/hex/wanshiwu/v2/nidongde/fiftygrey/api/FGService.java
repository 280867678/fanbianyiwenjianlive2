package com.hex.wanshiwu.v2.nidongde.fiftygrey.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.request.FGRequest;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.FGApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGService */
/* loaded from: classes2.dex */
public interface FGService {
    @JsoupType(JsoupSource.fg)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @POST
    Call<VideoHome> search(@Url String str, @Body FGRequest fGRequest);
}
