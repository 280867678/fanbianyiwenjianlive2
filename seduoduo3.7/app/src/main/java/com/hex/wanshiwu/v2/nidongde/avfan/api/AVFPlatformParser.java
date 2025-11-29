package com.hex.wanshiwu.v2.nidongde.avfan.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFSearchVideosResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFSearchVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.AVFPlatformParser */
/* loaded from: classes2.dex */
public class AVFPlatformParser implements IVideoParser {

    /* renamed from: a */
    public String f29318a = AVFService.class.getName();

    /* renamed from: b */
    public Gson f29319b = new Gson();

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
        for (AVFVideo aVFVideo : ((AVFSearchVideosResponse) ((AVFEncryptResponse) this.f29319b.m15432a(str2, (Class<Object>) AVFEncryptResponse.class)).deserialization(new AVFSearchVideosResponseType())).getList()) {
            Video video = new Video();
            video.m31572d(this.f29318a);
            video.m31573c(aVFVideo.getId());
            video.m31571e(aVFVideo.getTitle());
            video.m31576a(aVFVideo.getVideoImg());
            video.m31574b(aVFVideo.getKw());
            video.m31570f(aVFVideo.getPlayUrl());
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
