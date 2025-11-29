package com.qq.ssw.v2.nidongde.aiqu.api;

import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuSearchRequest;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1516b;
import tencent.p127dc.RandomKeywords;
import tencent.p347kd.AiQuApi;
import tencent.p347kd.C2889b;
import tencent.p362ks.Schedulers;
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
import tencent.p764xr.C6840a;

/* compiled from: AiQuContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.AiQuContentDetailWorker */
/* loaded from: classes.dex */
public final class AiQuContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiQuContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
        AiQuApi.C2892a aVar4 = AiQuApi.f12791a;
        Objects.requireNonNull(aVar4);
        if (AiQuApi.C2892a.f12793b == null) {
            String str2 = C1516b.f7526b;
            C5964j.m2154d(str2, "BASE_URL");
            aVar4.m7366a(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-0  reason: not valid java name */
    public static final List m12558search$lambda4$lambda0(AiQuResponse aiQuResponse) {
        C5964j.m2153e(aiQuResponse, "it");
        return ((List) aiQuResponse.getData()).subList(0, ((List) aiQuResponse.getData()).size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-1  reason: not valid java name */
    public static final VideoHome m12559search$lambda4$lambda1(AiQuContentDetailWorker aiQuContentDetailWorker, List list) {
        C5964j.m2153e(aiQuContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AiQuVideoModel aiQuVideoModel = (AiQuVideoModel) it.next();
            Video bVar = new Video();
            bVar.f17655e = aiQuContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(aiQuVideoModel.getId());
            bVar.f17652b = aiQuVideoModel.getName();
            bVar.f17653c = aiQuVideoModel.getCover();
            bVar.f17656f = RandomKeywords.m9085b();
            bVar.f17654d = aiQuVideoModel.getVideo_url();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-2  reason: not valid java name */
    public static final void m12560search$lambda4$lambda2(AiQuContentDetailWorker aiQuContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(aiQuContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        aiQuContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-3  reason: not valid java name */
    public static final void m12561search$lambda4$lambda3(AiQuContentDetailWorker aiQuContentDetailWorker, Throwable th) {
        C5964j.m2153e(aiQuContentDetailWorker, "this$0");
        aiQuContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        VideoDetails cVar = new VideoDetails();
        cVar.f17659b = (Video) aVar;
        cVar.f17658a = true;
        fetchVideoDetailSuccess(cVar);
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(AiQuApi.f12791a);
        AiQuApi eVar = AiQuApi.C2892a.f12793b;
        if (eVar != null) {
            getDisposable().mo1729c(eVar.m7367h(new AiQuSearchRequest(str, i, null, 0, 12, null)).m3723h(C2889b.f12788a).m3723h(new AbstractC5961d() { // from class: tencent.kd.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = AiQuContentDetailWorker.m12559search$lambda4$lambda1(AiQuContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.kd.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AiQuContentDetailWorker.m12560search$lambda4$lambda2(AiQuContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.kd.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AiQuContentDetailWorker.m12561search$lambda4$lambda3(AiQuContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
