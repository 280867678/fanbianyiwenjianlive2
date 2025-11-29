package com.qq.ssw.v2.nidongde.youshou.api;

import java.util.HashMap;
import tencent.p081bu.Call;
import tencent.p177eu.HeaderMap;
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
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.YouShouService */
/* loaded from: classes.dex */
public interface YouShouService {
    @POST
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @JsoupType(JsoupSource.you_shou)
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@HeaderMap HashMap<String, String> hashMap, @Url String str);

    @POST
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @JsoupType(JsoupSource.you_shou)
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> similar(@HeaderMap HashMap<String, String> hashMap, @Url String str);
}
