package com.hex.wanshiwu.v2.nidongde.tom.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomResponse;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideo;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideoDetailResponse;
import com.hex.wanshiwu.v2.nidongde.tom.util.TomDecrypt;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.TomPlatformParser */
/* loaded from: classes2.dex */
public class TomPlatformParser implements IVideoParser {

    /* renamed from: a */
    public String f31453a = TomService.class.getName();

    /* renamed from: b */
    public Gson f31454b = new Gson();

    /* renamed from: c */
    public Type f31455c = new TypeToken<TomResponse<TomVideoDetailResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.tom.api.TomPlatformParser.1
    }.getType();

    /* renamed from: d */
    public Map<String, String> f31456d = new HashMap();

    public TomPlatformParser() {
        this.f31456d.put("User-Agent", "com.yulong.tomMovie.MainApplication/1.2.4 (Linux;Android 8.1.0) ExoPlayerLib/2.11.1");
    }

    /* renamed from: a */
    public final String m10859a(String str) {
        return str.substring(7, str.length() - 20);
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        TomVideo tomVideo = ((TomVideoDetailResponse) ((TomResponse) this.f31454b.m15431a(TomDecrypt.m10815a(str2), this.f31455c)).getData()).getMovieDetail().get(0);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f31453a);
        video.m31573c(String.valueOf(tomVideo.getId()));
        video.m31571e(tomVideo.getTitle());
        video.m31570f(m10859a(tomVideo.getOnlinepath()));
        video.m31574b(String.valueOf(tomVideo.getId()));
        video.m31575a(this.f31456d);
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
        String a = TomDecrypt.m10815a(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (TomVideo tomVideo : ((TomVideoDetailResponse) ((TomResponse) this.f31454b.m15431a(a, this.f31455c)).getData()).getRecommendMovies()) {
            Video video = new Video();
            video.m31572d(this.f31453a);
            video.m31573c(String.valueOf(tomVideo.getId()));
            video.m31571e(tomVideo.getTitle());
            video.m31576a(tomVideo.getTitlepic());
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
