package com.hex.wanshiwu.v2.nidongde.zyd.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDSimilarRequest;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.ZYDApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDService */
/* loaded from: classes2.dex */
public interface ZYDService {
    @JsoupType(JsoupSource.zyd)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @POST
    Call<VideoDetails> details(@Url String str, @Body ZYDSimilarRequest zYDSimilarRequest);

    @JsoupType(JsoupSource.zyd)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @POST
    Call<VideoHome> similar(@Url String str, @Body ZYDSimilarRequest zYDSimilarRequest);
}
