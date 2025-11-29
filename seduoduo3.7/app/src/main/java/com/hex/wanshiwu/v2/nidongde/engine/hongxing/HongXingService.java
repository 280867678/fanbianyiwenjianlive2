package com.hex.wanshiwu.v2.nidongde.engine.hongxing;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingDetailRequest;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingLiveDetailRequest;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingSearchRequest;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.HongXingAPI)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.HongXingService */
/* loaded from: classes2.dex */
public interface HongXingService {
    @JsoupType(JsoupSource.hongXing)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @POST
    Call<VideoDetails> details(@Url String str, @Body HongXingDetailRequest hongXingDetailRequest);

    @JsoupType(JsoupSource.hongXing)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.EXTEND)
    @POST
    Call<VideoDetails> liveDetails(@Url String str, @Body HongXingLiveDetailRequest hongXingLiveDetailRequest);

    @JsoupType(JsoupSource.hongXing)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @POST
    Call<VideoHome> search(@Url String str, @Body HongXingSearchRequest hongXingSearchRequest);
}
