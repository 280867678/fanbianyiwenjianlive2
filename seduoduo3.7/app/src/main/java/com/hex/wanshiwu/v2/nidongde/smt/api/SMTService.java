package com.hex.wanshiwu.v2.nidongde.smt.api;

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

@RetrofitType(RetrofitSource.SMTApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.SMTService */
/* loaded from: classes2.dex */
public interface SMTService {
    @JsoupType(JsoupSource.smt)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @FormUrlEncoded
    @POST
    Call<VideoDetails> details(@HeaderMap HashMap<String, String> hashMap, @Url String str, @Field("timestamp") Long l, @Field("data") String str2, @Field("sign") String str3);

    @JsoupType(JsoupSource.smt)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @POST
    Call<VideoHome> search(@HeaderMap HashMap<String, String> hashMap, @Url String str, @Field("timestamp") Long l, @Field("data") String str2, @Field("sign") String str3);
}
