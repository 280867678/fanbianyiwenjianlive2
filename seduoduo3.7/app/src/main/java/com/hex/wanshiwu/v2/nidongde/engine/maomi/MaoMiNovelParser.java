package com.hex.wanshiwu.v2.nidongde.engine.maomi;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel.Data;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiNovelParser */
/* loaded from: classes2.dex */
public class MaoMiNovelParser implements IVideoParser {

    /* renamed from: a */
    public String f29627a = MaoMiNovelService.class.getName();

    /* renamed from: b */
    public Gson f29628b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        String a = MaoMi.m13760a(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Data data : ((MaoMiNovelHomeResponse) this.f29628b.m15432a(a, (Class<Object>) MaoMiNovelHomeResponse.class)).getData()) {
            Video video = new Video();
            video.m31572d(this.f29627a);
            video.m31573c(String.valueOf(data.getId()));
            video.m31571e(data.getTitle());
            video.m31576a(data.getThumb());
            video.m31570f(data.getUrl());
            video.m31574b("");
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
