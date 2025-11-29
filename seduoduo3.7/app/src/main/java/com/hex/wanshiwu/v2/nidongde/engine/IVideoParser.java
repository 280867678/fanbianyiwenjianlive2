package com.hex.wanshiwu.v2.nidongde.engine;

import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.IVideoParser */
/* loaded from: classes2.dex */
public interface IVideoParser {
    VideoDetails details(Retrofit retrofit, String str, String str2);

    VideoHome home(Retrofit retrofit, String str, String str2);

    VideoHome search(Retrofit retrofit, String str, String str2);
}
