package com.hex.wanshiwu.v2.nidongde.p358kh.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import java.util.TreeMap;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.KHApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.KHPlatformService */
/* loaded from: classes2.dex */
public interface KHPlatformService {
    @JsoupType(JsoupSource.kh)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @POST
    Call<VideoDetails> details(@Url String str, @HeaderMap TreeMap<String, String> treeMap, @Body KHCommonRequest kHCommonRequest);

    @JsoupType(JsoupSource.kh)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @POST
    Call<VideoHome> search(@Url String str, @HeaderMap TreeMap<String, String> treeMap, @Body KHCommonRequest kHCommonRequest);
}
