package com.hex.wanshiwu.v2.nidongde.ningmeng.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRelevantVideoRequest;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMVideoDetailRequest;
import java.util.HashMap;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.NingMengApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengService */
/* loaded from: classes2.dex */
public interface NingMengService {
    @JsoupType(JsoupSource.ning_meng)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @POST
    Call<VideoDetails> details(@HeaderMap HashMap<String, String> hashMap, @Url String str, @Body NMVideoDetailRequest nMVideoDetailRequest);

    @JsoupType(JsoupSource.ning_meng)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @POST
    Call<VideoHome> similar(@HeaderMap HashMap<String, String> hashMap, @Url String str, @Body NMRelevantVideoRequest nMRelevantVideoRequest);
}
