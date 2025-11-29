package com.qq.ssw.v2.nidongde.zyd.api;

import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDSimilarRequest;
import tencent.p081bu.Call;
import tencent.p177eu.Body;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p492p3.JsoupSource;
import tencent.p492p3.JsoupType;
import tencent.p492p3.MethodSource;
import tencent.p492p3.MethodType;
import tencent.p492p3.RetrofitType;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;

@RetrofitType
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.ZYDService */
/* loaded from: classes.dex */
public interface ZYDService {
    @POST
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @JsoupType(JsoupSource.zyd)
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Url String str, @Body ZYDSimilarRequest zYDSimilarRequest);

    @POST
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @JsoupType(JsoupSource.zyd)
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> similar(@Url String str, @Body ZYDSimilarRequest zYDSimilarRequest);
}
