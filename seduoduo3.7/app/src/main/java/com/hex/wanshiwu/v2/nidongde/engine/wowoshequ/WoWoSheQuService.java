package com.hex.wanshiwu.v2.nidongde.engine.wowoshequ;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.request.WoWoSheQuSearchRequest;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.request.WoWoVideoDetailRequest;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

@RetrofitType(RetrofitSource.Wo_Wo_She_Qu_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.WoWoSheQuService */
/* loaded from: classes2.dex */
public interface WoWoSheQuService {
    @JsoupType(JsoupSource.wo_wo_she_qu)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @POST("/ying/getVideoDetail")
    Call<VideoDetails> details(@Header("token") String str, @Body WoWoVideoDetailRequest woWoVideoDetailRequest);

    @JsoupType(JsoupSource.wo_wo_she_qu)
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.SEARCH)
    @POST("/openapi/selectOPenVideo")
    Call<VideoHome> search(@Header("token") String str, @Body WoWoSheQuSearchRequest woWoSheQuSearchRequest);
}
