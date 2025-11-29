package com.hex.wanshiwu.v2.nidongde.engine.cangjige;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.cangjige.model.home.CangJiGeHomeResponse;
import com.hex.wanshiwu.v2.nidongde.engine.cangjige.model.home.Datum;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.cangjige.CangJiGeParser */
/* loaded from: classes2.dex */
public class CangJiGeParser implements IVideoParser {

    /* renamed from: a */
    public String f29597a = CangJiGeService.class.getName();

    /* renamed from: b */
    public Gson f29598b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((CangJiGeHomeResponse) this.f29598b.m15432a(str2, (Class<Object>) CangJiGeHomeResponse.class)).getData()) {
            Video video = new Video();
            video.m31572d(this.f29597a);
            video.m31573c(String.valueOf(datum.getDId()));
            video.m31571e(datum.getDName());
            video.m31576a(datum.getDPic());
            video.m31574b(RandomKeywords.m14654b());
            video.m31570f(datum.getDPlayurl());
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        return null;
    }
}
