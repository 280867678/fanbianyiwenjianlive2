package com.hex.wanshiwu.v2.nidongde.engine.nangua;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.response.home.AiQuHomeResponse;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.response.home.Datum;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.response.search.AiQuSearchResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.nangua.NanGuaShiPinParser */
/* loaded from: classes2.dex */
public class NanGuaShiPinParser implements IVideoParser {

    /* renamed from: a */
    public String f29655a = NanGuaService.class.getName();

    /* renamed from: b */
    public Gson f29656b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((AiQuHomeResponse) this.f29656b.m15432a(str2, (Class<Object>) AiQuHomeResponse.class)).getData()) {
            Video video = new Video();
            video.m31572d(this.f29655a);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getName());
            video.m31576a(datum.getCover());
            video.m31574b(RandomKeywords.m14654b());
            video.m31570f(datum.getVideoUrl());
            arrayList.add(video);
        }
        arrayList.remove(arrayList.size() - 1);
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.response.search.Datum datum : ((AiQuSearchResponse) this.f29656b.m15432a(str2, (Class<Object>) AiQuSearchResponse.class)).getData()) {
            Video video = new Video();
            video.m31572d(this.f29655a);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getName());
            video.m31576a(datum.getCover());
            video.m31574b(RandomKeywords.m14654b());
            video.m31570f(datum.getVideoUrl());
            arrayList.add(video);
        }
        arrayList.remove(arrayList.size() - 1);
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
