package com.hex.wanshiwu.v2.nidongde.engine.maomi;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.MaoMiCartoonCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail.MaoMiCartoonDetailResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.MaoMiCartoonApi)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiCartoonService */
/* loaded from: classes2.dex */
public interface MaoMiCartoonService {
    @JsoupType(JsoupSource.maomi_cartoon)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.EXTEND1)
    Call<MaoMiCartoonDetailResponse> cartoonDetail(@Url String str);

    @JsoupType(JsoupSource.maomi_cartoon)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.EXTEND)
    Call<MaoMiCartoonCategoryResponse> categoryList(@Url String str);

    @JsoupType(JsoupSource.maomi_cartoon)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.HOME)
    Call<VideoHome> home(@Url String str);
}
