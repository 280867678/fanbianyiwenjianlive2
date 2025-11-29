package com.hex.wanshiwu.v2.nidongde.tom.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import java.util.LinkedHashMap;
import retrofit2.Call;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.TomApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.TomService */
/* loaded from: classes2.dex */
public interface TomService {
    @JsoupType(JsoupSource.tom)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @FormUrlEncoded
    @POST
    Call<VideoDetails> details(@Url String str, @FieldMap LinkedHashMap<String, String> linkedHashMap);

    @JsoupType(JsoupSource.tom)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @POST
    Call<VideoHome> search(@Url String str, @FieldMap LinkedHashMap<String, String> linkedHashMap);
}
