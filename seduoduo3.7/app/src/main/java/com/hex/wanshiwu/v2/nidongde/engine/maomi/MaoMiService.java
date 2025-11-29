package com.hex.wanshiwu.v2.nidongde.engine.maomi;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.MaoMiApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiService */
/* loaded from: classes2.dex */
public interface MaoMiService {
    @JsoupType(JsoupSource.maomi)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Url String str);

    @JsoupType(JsoupSource.maomi)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.HOME)
    Call<VideoHome> home(@Url String str);
}
