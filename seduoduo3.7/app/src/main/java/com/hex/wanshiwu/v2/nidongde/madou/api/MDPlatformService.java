package com.hex.wanshiwu.v2.nidongde.madou.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.MDApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.MDPlatformService */
/* loaded from: classes2.dex */
public interface MDPlatformService {
    @JsoupType(JsoupSource.md)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @POST
    Call<VideoDetails> details(@Url String str, @Body RequestBody requestBody);

    @JsoupType(JsoupSource.md)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @POST
    Call<VideoHome> search(@Url String str, @Body RequestBody requestBody);
}
