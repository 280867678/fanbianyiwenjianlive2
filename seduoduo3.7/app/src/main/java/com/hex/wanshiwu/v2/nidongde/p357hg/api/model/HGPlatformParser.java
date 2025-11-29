package com.hex.wanshiwu.v2.nidongde.p357hg.api.model;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGPlatformService;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGPlatformParser */
/* loaded from: classes2.dex */
public class HGPlatformParser implements IVideoParser {
    public String clazz = HGPlatformService.class.getName();
    public Gson gson = new Gson();
    public Type VideoDetailType = new TypeToken<HGResponse<List<HGVideo>>>() { // from class: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGPlatformParser.1
    }.getType();
    public Type SimilarVideoType = new TypeToken<HGResponse<List<HGVideo>>>() { // from class: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGPlatformParser.2
    }.getType();

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String extractVideoUrl(com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideoAddress r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L23
            java.lang.String r0 = r3.getHv()
            if (r0 == 0) goto Ld
            java.lang.String r3 = r3.getHv()
            goto L25
        Ld:
            java.lang.String r0 = r3.getMv()
            if (r0 == 0) goto L18
            java.lang.String r3 = r3.getMv()
            goto L25
        L18:
            java.lang.String r0 = r3.getLv()
            if (r0 == 0) goto L23
            java.lang.String r3 = r3.getLv()
            goto L25
        L23:
            java.lang.String r3 = ""
        L25:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L3c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.hex.wanshiwu.p345v2.config.AppConst.HGConfig.f28793h
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
        L3c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.p357hg.api.model.HGPlatformParser.extractVideoUrl(com.hex.wanshiwu.v2.nidongde.hg.api.model.HGVideoAddress):java.lang.String");
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        HGVideo hGVideo = (HGVideo) ((List) ((HGResponse) this.gson.m15431a(str2, this.VideoDetailType)).getData()).get(0);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.clazz);
        video.m31573c(String.valueOf(hGVideo.getId()));
        video.m31571e(hGVideo.getMovName());
        video.m31570f(extractVideoUrl(hGVideo.getAddress()));
        video.m31574b(String.valueOf(hGVideo.getId()));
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
        for (HGVideo hGVideo : (List) ((HGResponse) this.gson.m15431a(str2, this.SimilarVideoType)).getData()) {
            Video video = new Video();
            video.m31572d(this.clazz);
            video.m31573c(String.valueOf(hGVideo.getId()));
            video.m31571e(hGVideo.getMovName());
            video.m31576a(AppConst.HGConfig.f28792g + hGVideo.getCover());
            video.m31574b(RandomKeywords.m14654b());
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
