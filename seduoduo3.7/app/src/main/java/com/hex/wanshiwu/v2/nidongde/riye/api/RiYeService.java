package com.hex.wanshiwu.v2.nidongde.riye.api;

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
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.RiYeApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeService */
/* loaded from: classes2.dex */
public interface RiYeService {
    @JsoupType(JsoupSource.ri_ye)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @FormUrlEncoded
    @POST
    Call<VideoDetails> details(@HeaderMap HashMap<String, String> hashMap, @Url String str, @Field("id") String str2);

    @JsoupType(JsoupSource.ri_ye)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @POST
    Call<VideoHome> similar(@HeaderMap HashMap<String, String> hashMap, @Url String str, @Field("tag_ids") String str2, @Field("page") Integer num);
}
