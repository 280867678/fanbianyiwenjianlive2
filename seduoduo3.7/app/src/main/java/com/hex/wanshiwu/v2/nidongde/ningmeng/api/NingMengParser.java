package com.hex.wanshiwu.v2.nidongde.ningmeng.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetail;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetailInfo;
import com.hex.wanshiwu.v2.nidongde.ningmeng.util.NingMengDecrypt;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengParser */
/* loaded from: classes2.dex */
public class NingMengParser implements IVideoParser {

    /* renamed from: a */
    public String f31050a = NingMengService.class.getName();

    /* renamed from: b */
    public Gson f31051b = new Gson();

    /* renamed from: c */
    public final Type f31052c = new TypeToken<NMResponse<NingMengVideoDetail>>() { // from class: com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengParser.1
    }.getType();

    /* renamed from: d */
    public final Type f31053d = new TypeToken<NMResponse<List<NingMengVideo>>>() { // from class: com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        NingMengVideoDetailInfo videoInfo = ((NingMengVideoDetail) ((NMResponse) this.f31051b.m15431a(str2, this.f31052c)).getData()).getVideoInfo();
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f31050a);
        video.m31573c(videoInfo.getVId());
        video.m31571e(videoInfo.getVTitle());
        video.m31570f(NingMengDecrypt.m11716a(videoInfo.getPlayUrl()));
        video.m31574b(videoInfo.getVId());
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", "okhttp/3.12.0");
        video.m31575a(hashMap);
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
        for (NingMengVideo ningMengVideo : (List) ((NMResponse) this.f31051b.m15431a(str2, this.f31053d)).getData()) {
            if (ningMengVideo.getId() != null) {
                Video video = new Video();
                video.m31572d(this.f31050a);
                video.m31573c(String.valueOf(ningMengVideo.getId()));
                video.m31571e(ningMengVideo.getTitle());
                video.m31576a(ningMengVideo.getCover());
                video.m31574b(String.valueOf(ningMengVideo.getId()));
                video.m31570f("");
                arrayList.add(video);
            }
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
