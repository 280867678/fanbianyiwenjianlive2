package com.qq.ssw.v2.nidongde.shanque.api;

import com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1534i0;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p479ol.C4181a;
import tencent.p479ol.ShanQueApi;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.shanque.api.ShanQueContentDetailWorker */
/* loaded from: classes.dex */
public final class ShanQueContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShanQueContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
        if ((r2.getTitle().length() > 0) != false) goto L13;
     */
    /* renamed from: search$lambda-5$lambda-1  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List m12692search$lambda5$lambda1(com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoResponse r6) {
        /*
            java.lang.String r0 = "it"
            tencent.p703vs.C5964j.m2153e(r6, r0)
            com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueData r6 = r6.getData()
            java.util.List r6 = r6.getInfo()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L16:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r6.next()
            r2 = r1
            com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoInfo r2 = (com.p003qq.ssw.p004v2.nidongde.shanque.api.model.ShanQueVideoInfo) r2
            java.lang.String r3 = r2.is_ad()
            java.lang.String r4 = "0"
            boolean r3 = tencent.p703vs.C5964j.m2157a(r3, r4)
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L41
            java.lang.String r2 = r2.getTitle()
            int r2 = r2.length()
            if (r2 <= 0) goto L3d
            r2 = r4
            goto L3e
        L3d:
            r2 = r5
        L3e:
            if (r2 == 0) goto L41
            goto L42
        L41:
            r4 = r5
        L42:
            if (r4 == 0) goto L16
            r0.add(r1)
            goto L16
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.shanque.api.ShanQueContentDetailWorker.m12692search$lambda5$lambda1(com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoResponse):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-2  reason: not valid java name */
    public static final VideoHome m12693search$lambda5$lambda2(ShanQueContentDetailWorker shanQueContentDetailWorker, List list) {
        C5964j.m2153e(shanQueContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShanQueVideoInfo shanQueVideoInfo = (ShanQueVideoInfo) it.next();
            Video bVar = new Video();
            bVar.f17655e = shanQueContentDetailWorker.getServiceClassName();
            bVar.f17651a = shanQueVideoInfo.getPlayUrl();
            bVar.f17652b = shanQueVideoInfo.getTitle();
            bVar.f17653c = shanQueVideoInfo.getThumb();
            bVar.f17656f = "";
            bVar.f17654d = shanQueVideoInfo.getPlayUrl();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-3  reason: not valid java name */
    public static final void m12694search$lambda5$lambda3(ShanQueContentDetailWorker shanQueContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(shanQueContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        shanQueContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-4  reason: not valid java name */
    public static final void m12695search$lambda5$lambda4(ShanQueContentDetailWorker shanQueContentDetailWorker, Throwable th) {
        C5964j.m2153e(shanQueContentDetailWorker, "this$0");
        shanQueContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        VideoDetails cVar = new VideoDetails();
        Video bVar = (Video) aVar;
        bVar.m4735a(C4211b.m5263h(new Tuples("User-Agent", C1534i0.f7609b)));
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        fetchVideoDetailSuccess(cVar);
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        StringBuilder sb = new StringBuilder();
        outline.m3602s0(sb, C1534i0.f7608a, "/api/public/?service=Video.getHomeVideo&uid=-1&touid=", str, "&p=");
        sb.append(i);
        String sb2 = sb.toString();
        Objects.requireNonNull(ShanQueApi.f16501a);
        ShanQueApi eVar = ShanQueApi.C4185a.f16503b;
        if (eVar != null) {
            getDisposable().mo1729c(eVar.m5306a(sb2).m3712c(C4181a.f16497a).m3712c(new AbstractC5961d() { // from class: tencent.ol.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = ShanQueContentDetailWorker.m12693search$lambda5$lambda2(ShanQueContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ol.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ShanQueContentDetailWorker.m12694search$lambda5$lambda3(ShanQueContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.ol.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ShanQueContentDetailWorker.m12695search$lambda5$lambda4(ShanQueContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
