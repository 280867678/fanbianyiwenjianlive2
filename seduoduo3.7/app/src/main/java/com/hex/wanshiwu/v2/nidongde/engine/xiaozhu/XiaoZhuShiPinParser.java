package com.hex.wanshiwu.v2.nidongde.engine.xiaozhu;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.model.search.XiaoZhuShiPinSearchResponse;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.XiaoZhuShiPinParser */
/* loaded from: classes2.dex */
public class XiaoZhuShiPinParser implements IVideoParser {

    /* renamed from: a */
    public String f29681a = XiaoZhuShiPinService.class.getName();

    /* renamed from: b */
    public Gson f29682b = new Gson();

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
        for (XiaoZhuVideo xiaoZhuVideo : ((XiaoZhuShiPinSearchResponse) this.f29682b.m15432a(str2, (Class<Object>) XiaoZhuShiPinSearchResponse.class)).getVideos()) {
            Video video = new Video();
            video.m31572d(this.f29681a);
            video.m31573c(String.valueOf(xiaoZhuVideo.getId()));
            video.m31571e(xiaoZhuVideo.getTitle());
            video.m31576a(xiaoZhuVideo.getImgUrl_4_3());
            video.m31574b((xiaoZhuVideo.getTags() == null || xiaoZhuVideo.getTags().isEmpty()) ? "" : xiaoZhuVideo.getTags().get(0).getName());
            video.m31574b("");
            video.m31570f(AppConst.XiaoZhuConfig.f28948b + xiaoZhuVideo.getUploadedPath());
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
