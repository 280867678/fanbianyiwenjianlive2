package com.hex.wanshiwu.v2.nidongde.engine.yaboyule;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodSource;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import java.util.TreeMap;
import retrofit2.Call;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

@RetrofitType(RetrofitSource.YA_BO_YU_LE_API)
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeService */
/* loaded from: classes2.dex */
public interface YaBoYuLeService {
    @JsoupType(JsoupSource.ya_bo_yu_le)
    @RetrofitType(isJsoupResponse = JsoupSource.TYPE_VIDEO)
    @MethodType(MethodSource.DETAILS)
    @POST
    Call<VideoDetails> details(@HeaderMap TreeMap<String, String> treeMap, @Url String str);

    @JsoupType(JsoupSource.ya_bo_yu_le)
    @RetrofitType(isJsonRequest = true)
    @MethodType(MethodSource.SEARCH)
    @POST
    Call<VideoHome> search(@HeaderMap TreeMap<String, String> treeMap, @Url String str);
}
