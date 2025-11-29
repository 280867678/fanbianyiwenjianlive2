package com.hex.wanshiwu.v2.nidongde.lsj.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJSearchVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJSearchVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.LSJPlatformParser */
/* loaded from: classes2.dex */
public class LSJPlatformParser implements IVideoParser {

    /* renamed from: a */
    public String f30450a = LSJService.class.getName();

    /* renamed from: b */
    public Gson f30451b = new Gson();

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
        for (LSJVideo lSJVideo : ((LSJSearchVideosResponse) ((LSJEncryptResponse) this.f30451b.m15432a(str2, (Class<Object>) LSJEncryptResponse.class)).deserialization(new LSJSearchVideosResponseType())).getList()) {
            Video video = new Video();
            video.m31572d(this.f30450a);
            video.m31573c(lSJVideo.getId());
            video.m31571e(lSJVideo.getTitle());
            video.m31576a(lSJVideo.getVideoImg());
            video.m31574b(lSJVideo.getKw());
            video.m31570f(lSJVideo.getPlayUrl());
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
