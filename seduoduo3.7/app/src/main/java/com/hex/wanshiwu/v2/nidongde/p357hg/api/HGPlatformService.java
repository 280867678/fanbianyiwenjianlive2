package com.hex.wanshiwu.v2.nidongde.p357hg.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import java.util.TreeMap;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.HgApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.HGPlatformService */
/* loaded from: classes2.dex */
public interface HGPlatformService {
    @JsoupType(JsoupSource.hg)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Url String str, @HeaderMap TreeMap<String, String> treeMap);

    @JsoupType(JsoupSource.hg)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Url String str, @HeaderMap TreeMap<String, String> treeMap);
}
