package com.hex.wanshiwu.v2.nidongde.engine.yumi;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.model.detail.YuMiDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.Vodrow;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.YuMiHomeResponse;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.model.search.YuMiSearchResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.YuMiParser */
/* loaded from: classes2.dex */
public class YuMiParser implements IVideoParser {

    /* renamed from: a */
    public String f29703a = YuMiService.class.getName();

    /* renamed from: b */
    public Gson f29704b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        YuMiDetailResponse yuMiDetailResponse = (YuMiDetailResponse) this.f29704b.m15432a(str2, (Class<Object>) YuMiDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29703a);
        String str3 = "";
        video.m31573c(str3);
        video.m31571e(str3);
        boolean z = yuMiDetailResponse.getRetcode() == 0;
        if (z) {
            str3 = yuMiDetailResponse.getData().getHttpurl();
        }
        video.m31570f(str3);
        videoDetails.m31568a(video);
        videoDetails.m31566a(z);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Vodrow vodrow : ((YuMiHomeResponse) this.f29704b.m15432a(str2, (Class<Object>) YuMiHomeResponse.class)).getData().getVodrows()) {
            Video video = new Video();
            video.m31572d(this.f29703a);
            video.m31573c(String.valueOf(vodrow.getVodid()));
            video.m31571e(vodrow.getTitle());
            video.m31576a(vodrow.getCoverpic());
            video.m31574b((vodrow.getTags() == null || vodrow.getTags().isEmpty()) ? "" : vodrow.getTags().get(0).getTagname());
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (com.hex.wanshiwu.v2.nidongde.engine.yumi.model.search.Vodrow vodrow : ((YuMiSearchResponse) this.f29704b.m15432a(str2, (Class<Object>) YuMiSearchResponse.class)).getData().getVodrows()) {
            Video video = new Video();
            video.m31572d(this.f29703a);
            video.m31573c(String.valueOf(vodrow.getVodid()));
            video.m31571e(vodrow.getTitle());
            video.m31576a(vodrow.getCoverpic());
            video.m31574b((vodrow.getTags() == null || vodrow.getTags().isEmpty()) ? "" : vodrow.getTags().get(0).getTagname());
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
