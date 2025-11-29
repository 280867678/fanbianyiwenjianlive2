package com.hex.wanshiwu.v2.nidongde.yaojing.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJGuessResponse;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJResponse;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJVideo;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJVideoDetailResponse;
import java.lang.reflect.Type;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.YaoJingPlatformParser */
/* loaded from: classes2.dex */
public class YaoJingPlatformParser implements IVideoParser {

    /* renamed from: a */
    public String f32019a = YJService.class.getName();

    /* renamed from: b */
    public Gson f32020b = new Gson();

    /* renamed from: c */
    public Type f32021c = new TypeToken<YJResponse<YJVideoDetailResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.yaojing.api.YaoJingPlatformParser.1
    }.getType();

    /* renamed from: d */
    public Type f32022d = new TypeToken<YJResponse<YJGuessResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.yaojing.api.YaoJingPlatformParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        YJVideoDetailResponse yJVideoDetailResponse = (YJVideoDetailResponse) ((YJResponse) this.f32020b.m15431a(str2, this.f32021c)).getExt();
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f32019a);
        video.m31573c(yJVideoDetailResponse.getId());
        video.m31571e(yJVideoDetailResponse.getTitle());
        video.m31570f(yJVideoDetailResponse.getPlayUrls().get(0).getUrl());
        video.m31574b(yJVideoDetailResponse.getId());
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
        for (YJVideo yJVideo : ((YJGuessResponse) ((YJResponse) this.f32020b.m15431a(str2, this.f32022d)).getExt()).getVodList()) {
            Video video = new Video();
            video.m31572d(this.f32019a);
            video.m31573c(yJVideo.getParam());
            video.m31571e(yJVideo.getTitle());
            video.m31576a(yJVideo.getCover());
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
