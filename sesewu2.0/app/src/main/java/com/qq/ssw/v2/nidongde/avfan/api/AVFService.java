package com.qq.ssw.v2.nidongde.avfan.api;

import java.util.HashMap;
import tencent.p081bu.Call;
import tencent.p177eu.GET;
import tencent.p177eu.HeaderMap;
import tencent.p177eu.Url;
import tencent.p492p3.JsoupSource;
import tencent.p492p3.JsoupType;
import tencent.p492p3.MethodSource;
import tencent.p492p3.MethodType;
import tencent.p492p3.RetrofitType;
import tencent.p523q3.VideoHome;

@RetrofitType
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.AVFService */
/* loaded from: classes.dex */
public interface AVFService {
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @JsoupType(JsoupSource.avf)
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Url String str, @HeaderMap HashMap<String, String> hashMap);
}
