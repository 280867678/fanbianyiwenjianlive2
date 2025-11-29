package com.qq.ssw.v2.nidongde.qiyou.api;

import tencent.p081bu.Call;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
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
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.QiYouService */
/* loaded from: classes.dex */
public interface QiYouService {
    @POST
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @FormUrlEncoded
    @JsoupType(JsoupSource.qi_you)
    @MethodType(MethodSource.DETAILS)
    Call<VideoDetails> details(@Url String str, @Field("timestamp") Long l, @Field("data") String str2, @Field("sign") String str3);

    @POST
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @FormUrlEncoded
    @JsoupType(JsoupSource.qi_you)
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Url String str, @Field("timestamp") Long l, @Field("data") String str2, @Field("sign") String str3);
}
