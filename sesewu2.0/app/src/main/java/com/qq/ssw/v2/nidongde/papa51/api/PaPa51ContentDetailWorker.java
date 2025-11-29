package com.qq.ssw.v2.nidongde.papa51.api;

import com.qq.ssw.v2.nidongde.papa51.api.model.PaPa51Response;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideoDetail;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideosResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p049at.C0969e;
import tencent.p127dc.C1514a0;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p694vj.C5897a;
import tencent.p694vj.C5903g;
import tencent.p694vj.PaPa51Api;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: PaPa51ContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.PaPa51ContentDetailWorker */
/* loaded from: classes.dex */
public final class PaPa51ContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaPa51ContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final PaPaVideoDetail m12657loadVideo$lambda0(PaPa51Response paPa51Response) {
        C5964j.m2153e(paPa51Response, "it");
        return (PaPaVideoDetail) paPa51Response.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12658loadVideo$lambda1(PaPa51ContentDetailWorker paPa51ContentDetailWorker, PaPaVideoDetail paPaVideoDetail) {
        C5964j.m2153e(paPa51ContentDetailWorker, "this$0");
        C5964j.m2153e(paPaVideoDetail, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = paPa51ContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(paPaVideoDetail.getV_id());
        bVar.f17652b = paPaVideoDetail.getV_title();
        bVar.f17654d = paPaVideoDetail.getVideoUrl();
        bVar.f17656f = paPaVideoDetail.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12659loadVideo$lambda2(PaPa51ContentDetailWorker paPa51ContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(paPa51ContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        paPa51ContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12660loadVideo$lambda3(PaPa51ContentDetailWorker paPa51ContentDetailWorker, Throwable th) {
        C5964j.m2153e(paPa51ContentDetailWorker, "this$0");
        paPa51ContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12661search$lambda8$lambda4(PaPa51Response paPa51Response) {
        C5964j.m2153e(paPa51Response, "it");
        return ((PaPaVideosResponse) paPa51Response.getData()).getRows();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12662search$lambda8$lambda5(PaPa51ContentDetailWorker paPa51ContentDetailWorker, List list) {
        C5964j.m2153e(paPa51ContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PaPaVideo paPaVideo = (PaPaVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = paPa51ContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(paPaVideo.getV_id());
            bVar.f17652b = paPaVideo.getV_title();
            bVar.f17653c = paPaVideo.getV_cover();
            bVar.f17656f = "";
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-6  reason: not valid java name */
    public static final void m12663search$lambda8$lambda6(PaPa51ContentDetailWorker paPa51ContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(paPa51ContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        paPa51ContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12664search$lambda8$lambda7(PaPa51ContentDetailWorker paPa51ContentDetailWorker, Throwable th) {
        C5964j.m2153e(paPa51ContentDetailWorker, "this$0");
        paPa51ContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        PaPa51Api.C5905a aVar2 = PaPa51Api.f22663a;
        Objects.requireNonNull(aVar2);
        if (PaPa51Api.C5905a.f22665b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        String str = C1514a0.f7514d;
        C5964j.m2154d(str, "CHANNEL_APK");
        String str2 = C1514a0.f7515e;
        C5964j.m2154d(str2, "PLATFORM");
        String str3 = C1514a0.f7516f;
        C5964j.m2154d(str3, "VERSION");
        disposable.mo1729c(iVar.m2193f(str, str2, id, str3).m3712c(C5897a.f22655a).m3712c(new AbstractC5961d() { // from class: tencent.vj.b
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = PaPa51ContentDetailWorker.m12658loadVideo$lambda1(PaPa51ContentDetailWorker.this, (PaPaVideoDetail) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.vj.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                PaPa51ContentDetailWorker.m12659loadVideo$lambda2(PaPa51ContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.vj.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                PaPa51ContentDetailWorker.m12660loadVideo$lambda3(PaPa51ContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        List p = C0969e.m9836p(str, new String[]{"#"}, false, 0, 6);
        try {
            Objects.requireNonNull(PaPa51Api.f22663a);
            PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
            if (iVar != null) {
                getDisposable().mo1729c(LSJUtil.m6761E(iVar, null, 0, i, null, (String) p.get(0), "", (String) p.get(1), "", null, 267, null).m3712c(C5903g.f22661a).m3712c(new AbstractC5961d() { // from class: tencent.vj.f
                    @Override // tencent.p702vr.AbstractC5961d
                    public final Object apply(Object obj) {
                        VideoHome dVar;
                        dVar = PaPa51ContentDetailWorker.m12662search$lambda8$lambda5(PaPa51ContentDetailWorker.this, (List) obj);
                        return dVar;
                    }
                }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.vj.h
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        PaPa51ContentDetailWorker.m12663search$lambda8$lambda6(PaPa51ContentDetailWorker.this, (VideoHome) obj);
                    }
                }, new AbstractC5960c() { // from class: tencent.vj.e
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        PaPa51ContentDetailWorker.m12664search$lambda8$lambda7(PaPa51ContentDetailWorker.this, (Throwable) obj);
                    }
                }));
            }
        } catch (Exception unused) {
            searchError();
        }
    }
}
