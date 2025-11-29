package com.hex.wanshiwu.v2.nidongde.yingtao.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTVideo;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.YTParser */
/* loaded from: classes2.dex */
public class YTParser implements IVideoParser {

    /* renamed from: a */
    public final String f32045a = YTService.class.getName();

    /* renamed from: b */
    public Gson f32046b = new Gson();

    /* renamed from: c */
    public final Type f32047c = new TypeToken<YTResponse<YTVideo>>() { // from class: com.hex.wanshiwu.v2.nidongde.yingtao.api.YTParser.1
    }.getType();

    /* renamed from: d */
    public final Type f32048d = new TypeToken<YTResponse<List<YTVideo>>>() { // from class: com.hex.wanshiwu.v2.nidongde.yingtao.api.YTParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        YTVideo yTVideo = (YTVideo) ((YTResponse) this.f32046b.m15431a(str2, this.f32047c)).getData();
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f32045a);
        video.m31573c(String.valueOf(yTVideo.getId()));
        video.m31571e(yTVideo.getTitle());
        video.m31570f(yTVideo.getPlayUrl());
        video.m31574b(yTVideo.getKw());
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
        for (YTVideo yTVideo : (List) ((YTResponse) this.f32046b.m15431a(str2, this.f32048d)).getData()) {
            Video video = new Video();
            video.m31572d(this.f32045a);
            video.m31573c(String.valueOf(yTVideo.getId()));
            video.m31571e(yTVideo.getTitle());
            video.m31576a(yTVideo.getImg());
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        arrayList.remove(arrayList.size() - 1);
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
