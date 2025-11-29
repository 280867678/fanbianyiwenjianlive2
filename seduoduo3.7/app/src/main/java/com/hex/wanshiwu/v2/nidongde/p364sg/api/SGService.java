package com.hex.wanshiwu.v2.nidongde.p364sg.api;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.SGApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.api.SGService */
/* loaded from: classes2.dex */
public interface SGService {
    @JsoupType(JsoupSource.sg)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Url String str);
}
