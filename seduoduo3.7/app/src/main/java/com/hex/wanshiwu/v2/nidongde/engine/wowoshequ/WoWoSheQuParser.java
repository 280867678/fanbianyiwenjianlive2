package com.hex.wanshiwu.v2.nidongde.engine.wowoshequ;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.detail.WoWoDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.search.Datum;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.search.WoWoSheQuSearchResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.WoWoSheQuParser */
/* loaded from: classes2.dex */
public class WoWoSheQuParser implements IVideoParser {

    /* renamed from: a */
    public String f29675a = WoWoSheQuService.class.getName();

    /* renamed from: b */
    public Gson f29676b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        String str3;
        WoWoDetailResponse woWoDetailResponse = (WoWoDetailResponse) this.f29676b.m15432a(str2, (Class<Object>) WoWoDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29675a);
        video.m31573c(String.valueOf(woWoDetailResponse.getData().getId()));
        video.m31571e(woWoDetailResponse.getData().getVideoName());
        video.m31570f(woWoDetailResponse.getData().getVideoUrl());
        if (!woWoDetailResponse.getData().getClassifyName().isEmpty()) {
            str3 = woWoDetailResponse.getData().getClassifyName();
        } else {
            str3 = RandomKeywords.m14654b();
        }
        video.m31574b(str3);
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        String str3;
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((WoWoSheQuSearchResponse) this.f29676b.m15432a(str2, (Class<Object>) WoWoSheQuSearchResponse.class)).getData()) {
            Video video = new Video();
            video.m31572d(this.f29675a);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getVideoName());
            video.m31576a(datum.getVideoCover());
            if (!datum.getTags().isEmpty()) {
                String[] split = datum.getTags().split(",");
                if (split.length > 0) {
                    str3 = split[0];
                    video.m31574b(str3);
                    video.m31570f("");
                    arrayList.add(video);
                }
            }
            str3 = "";
            video.m31574b(str3);
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
