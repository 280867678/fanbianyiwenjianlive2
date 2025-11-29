package com.hex.wanshiwu.v2.nidongde.yaojing.api;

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
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.YaoJingApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.YJService */
/* loaded from: classes2.dex */
public interface YJService {
    @JsoupType(JsoupSource.yaojing)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @FormUrlEncoded
    @POST
    Call<VideoDetails> details(@Url String str, @FieldMap TreeMap<String, String> treeMap);

    @JsoupType(JsoupSource.yaojing)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @FormUrlEncoded
    @POST
    Call<VideoHome> search(@Url String str, @FieldMap TreeMap<String, String> treeMap);
}
