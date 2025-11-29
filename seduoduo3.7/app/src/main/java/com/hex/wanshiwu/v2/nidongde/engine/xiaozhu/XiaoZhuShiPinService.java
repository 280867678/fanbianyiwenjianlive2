package com.hex.wanshiwu.v2.nidongde.engine.xiaozhu;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoHome;
import java.util.HashMap;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Query;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.Xiao_Zhu_Shi_Pin_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.XiaoZhuShiPinService */
/* loaded from: classes2.dex */
public interface XiaoZhuShiPinService {
    @JsoupType(JsoupSource.xiao_zhu_shi_pin)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @GET
    @MethodType(MethodSource.SEARCH)
    Call<VideoHome> search(@Url String str, @Query("keyword") String str2, @Query("lower") Integer num, @Query("upper") Integer num2, @HeaderMap HashMap<String, String> hashMap);
}
