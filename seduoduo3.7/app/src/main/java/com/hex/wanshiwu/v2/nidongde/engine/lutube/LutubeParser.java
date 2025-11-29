package com.hex.wanshiwu.v2.nidongde.engine.lutube;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.detail.LutubeDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.home.LutubeHomeResponse;
import java.util.ArrayList;
import java.util.Collections;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeParser */
/* loaded from: classes2.dex */
public class LutubeParser implements IVideoParser {

    /* renamed from: a */
    public String f29623a = LutubeService.class.getName();

    /* renamed from: b */
    public Gson f29624b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        String str3;
        LutubeDetailResponse lutubeDetailResponse = (LutubeDetailResponse) this.f29624b.m15432a(str2, (Class<Object>) LutubeDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29623a);
        video.m31573c(lutubeDetailResponse.getResponse().getVideo_id());
        video.m31571e(lutubeDetailResponse.getResponse().getVideo_title());
        video.m31570f(LutubeHandler.f29618a.m13765l() + lutubeDetailResponse.getResponse().getVideo_urls().get480());
        if (lutubeDetailResponse.getResponse().getVideo_category() == null || lutubeDetailResponse.getResponse().getVideo_category().isEmpty()) {
            str3 = RandomKeywords.m14654b();
        } else {
            Collections.shuffle(lutubeDetailResponse.getResponse().getVideo_category());
            str3 = lutubeDetailResponse.getResponse().getVideo_category().get(0);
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
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (com.hex.wanshiwu.v2.nidongde.engine.lutube.home.Video video : ((LutubeHomeResponse) this.f29624b.m15432a(str2, (Class<Object>) LutubeHomeResponse.class)).getResponse().getVideos()) {
            if (!video.getMain_tag().contains("VIP")) {
                Video video2 = new Video();
                video2.m31572d(this.f29623a);
                video2.m31573c(video.getVideo_id());
                video2.m31571e(video.getVideo_title());
                video2.m31576a(LutubeHandler.f29618a.m13779b(video.getThumb()));
                video2.m31574b(RandomKeywords.m14654b());
                video2.m31570f("");
                arrayList.add(video2);
            }
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
