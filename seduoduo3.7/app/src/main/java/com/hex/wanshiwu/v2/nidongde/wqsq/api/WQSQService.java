package com.hex.wanshiwu.v2.nidongde.wqsq.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.WQSQApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQService */
/* loaded from: classes2.dex */
public interface WQSQService {
    @JsoupType(JsoupSource.wqsq)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Url String str);
}
