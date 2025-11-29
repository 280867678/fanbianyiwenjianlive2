package com.hex.wanshiwu.v2.nidongde.p363mt.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2Video;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2VideoListResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.MTPlatformParser */
/* loaded from: classes2.dex */
public class MTPlatformParser implements IVideoParser {

    /* renamed from: a */
    public String f31021a = MTService.class.getName();

    /* renamed from: b */
    public Gson f31022b = new Gson();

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
        for (MTV2Video mTV2Video : ((MTV2VideoListResponse) this.f31022b.m15432a(str2, (Class<Object>) MTV2VideoListResponse.class)).getList()) {
            Video video = new Video();
            video.m31572d(this.f31021a);
            video.m31573c(String.valueOf(mTV2Video.getVoid_id()));
            video.m31571e(mTV2Video.getVod_name());
            video.m31576a(mTV2Video.getVod_pic());
            video.m31574b(mTV2Video.getKw());
            video.m31570f(mTV2Video.getVod_play_url());
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
