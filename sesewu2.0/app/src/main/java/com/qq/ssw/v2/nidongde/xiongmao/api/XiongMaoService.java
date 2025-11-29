package com.qq.ssw.v2.nidongde.xiongmao.api;

import tencent.p081bu.Call;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.Headers;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p492p3.JsoupSource;
import tencent.p492p3.JsoupType;
import tencent.p492p3.MethodSource;
import tencent.p492p3.MethodType;
import tencent.p492p3.RetrofitType;
import tencent.p523q3.VideoHome;

@RetrofitType
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.XiongMaoService */
/* loaded from: classes.dex */
public interface XiongMaoService {
    @POST
    @RetrofitType(isJsonRequest = true, isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @FormUrlEncoded
    @Headers({"User-Agent:okhttp/4.9.0"})
    @JsoupType(JsoupSource.xiong_mao_shi_pin)
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> similar(@Url String str, @Field("video_id") String str2);
}
