package com.hex.wanshiwu.v2.nidongde.p358kh.api;

import android.net.Uri;
import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCollectionContentResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHVideoLabel;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHApiDecrypt;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHM3U8Encrypt;
import java.lang.reflect.Type;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.KHPlatformParser */
/* loaded from: classes2.dex */
public class KHPlatformParser implements IVideoParser {

    /* renamed from: a */
    public final String f30001a = KHPlatformService.class.getName();

    /* renamed from: b */
    public Gson f30002b = new Gson();

    /* renamed from: c */
    public final Type f30003c = new TypeToken<KHResponse<KHVideo>>() { // from class: com.hex.wanshiwu.v2.nidongde.kh.api.KHPlatformParser.1
    }.getType();

    /* renamed from: d */
    public final Type f30004d = new TypeToken<KHResponse<KHCollectionContentResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.kh.api.KHPlatformParser.2
    }.getType();

    /* renamed from: a */
    public final String m13259a(String str) {
        return KHM3U8Encrypt.m13074a(AppConst.KHConfig.f28800b + Uri.parse(str).getPath(), 1);
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        KHVideo kHVideo = (KHVideo) ((KHResponse) this.f30002b.m15431a(KHApiDecrypt.m13085a(str2), this.f30003c)).getData();
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f30001a);
        video.m31573c(kHVideo.getId());
        video.m31571e(kHVideo.getTitle());
        video.m31570f(m13259a(kHVideo.getUrl()));
        StringBuilder sb = new StringBuilder();
        sb.append(kHVideo.getId());
        sb.append(",");
        sb.append(kHVideo.getChannelId());
        sb.append(",");
        if (kHVideo.getLableList() != null) {
            for (KHVideoLabel kHVideoLabel : kHVideo.getLableList()) {
                sb.append(kHVideoLabel.getLableId());
                sb.append(",");
            }
        }
        video.m31574b(sb.toString());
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
        for (KHVideo kHVideo : ((KHCollectionContentResponse) ((KHResponse) this.f30002b.m15431a(KHApiDecrypt.m13085a(str2), this.f30004d)).getData()).getRecords()) {
            Video video = new Video();
            video.m31572d(this.f30001a);
            video.m31573c(kHVideo.getId());
            video.m31571e(kHVideo.getTitle());
            video.m31576a(kHVideo.getCover());
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
