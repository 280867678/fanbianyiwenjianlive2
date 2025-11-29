package com.qq.ssw.v2.nidongde.p009hg.api.model;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1537k;
import tencent.p127dc.RandomKeywords;
import tencent.p256hf.HGPlatformService;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p596se.IVideoParser;
import tencent.p654ua.TypeToken;

/* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGPlatformParser */
/* loaded from: classes.dex */
public class HGPlatformParser implements IVideoParser {
    private String clazz = HGPlatformService.class.getName();
    public C4098j gson = new C4098j();
    private Type VideoDetailType = new TypeToken<HGResponse<List<HGVideo>>>() { // from class: com.qq.ssw.v2.nidongde.hg.api.model.HGPlatformParser.1
    }.getType();
    private Type SimilarVideoType = new TypeToken<HGResponse<List<HGVideo>>>() { // from class: com.qq.ssw.v2.nidongde.hg.api.model.HGPlatformParser.2
    }.getType();

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String extractVideoUrl(com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideoAddress r3) {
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
            if (r0 != 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = tencent.p127dc.C1537k.f7624i
            java.lang.String r3 = tencent.p583s1.outline.m3653M(r0, r1, r3)
        L36:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.p009hg.api.model.HGPlatformParser.extractVideoUrl(com.qq.ssw.v2.nidongde.hg.api.model.HGVideoAddress):java.lang.String");
    }

    @Override // tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        HGVideo hGVideo = (HGVideo) ((List) ((HGResponse) this.gson.m5368c(str2, this.VideoDetailType)).getData()).get(0);
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = this.clazz;
        bVar.f17651a = String.valueOf(hGVideo.getId());
        bVar.f17652b = hGVideo.getMovName();
        bVar.f17654d = extractVideoUrl(hGVideo.getAddress());
        bVar.f17656f = String.valueOf(hGVideo.getId());
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome home(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome search(Retrofit b0Var, String str, String str2) {
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (HGVideo hGVideo : (List) ((HGResponse) this.gson.m5368c(str2, this.SimilarVideoType)).getData()) {
            Video bVar = new Video();
            bVar.f17655e = this.clazz;
            bVar.f17651a = String.valueOf(hGVideo.getId());
            bVar.f17652b = hGVideo.getMovName();
            bVar.f17653c = C1537k.f7623h + hGVideo.getCover();
            bVar.f17656f = RandomKeywords.m9085b();
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }
}
