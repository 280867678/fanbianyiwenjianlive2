package com.hex.wanshiwu.v2.nidongde.shanque.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoInfo;
import com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoResponse;
import java.lang.reflect.Type;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueParser */
/* loaded from: classes2.dex */
public class ShanQueParser implements IVideoParser {

    /* renamed from: a */
    public String f31287a = ShanQueService.class.getName();

    /* renamed from: b */
    public Gson f31288b = new Gson();

    /* renamed from: c */
    public final Type f31289c = new TypeToken<ShanQueVideoResponse>() { // from class: com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueParser.1
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (ShanQueVideoInfo shanQueVideoInfo : ((ShanQueVideoResponse) this.f31288b.m15431a(str2, this.f31289c)).getData().getInfo()) {
            if (shanQueVideoInfo.is_ad().equals("0") && !shanQueVideoInfo.getTitle().isEmpty()) {
                Video video = new Video();
                video.m31572d(this.f31287a);
                video.m31573c(shanQueVideoInfo.getPlayUrl());
                video.m31571e(shanQueVideoInfo.getTitle());
                video.m31576a(shanQueVideoInfo.getThumb());
                video.m31574b("");
                video.m31570f(shanQueVideoInfo.getPlayUrl());
                arrayList.add(video);
            }
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
