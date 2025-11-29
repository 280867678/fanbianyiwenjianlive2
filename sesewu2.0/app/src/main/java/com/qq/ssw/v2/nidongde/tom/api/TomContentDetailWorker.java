package com.qq.ssw.v2.nidongde.tom.api;

import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideo;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideoDetailResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1540l0;
import tencent.p127dc.C1559v;
import tencent.p356km.C2965b;
import tencent.p356km.C2966c;
import tencent.p356km.TomApi;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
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

/* compiled from: TomContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tom.api.TomContentDetailWorker */
/* loaded from: classes.dex */
public final class TomContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TomContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final TomVideo m12711loadVideo$lambda0(ZYDResponse zYDResponse) {
        C5964j.m2153e(zYDResponse, "it");
        return ((TomVideoDetailResponse) zYDResponse.getData()).getMovieDetail().get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12712loadVideo$lambda1(TomContentDetailWorker tomContentDetailWorker, TomVideo tomVideo) {
        C5964j.m2153e(tomContentDetailWorker, "this$0");
        C5964j.m2153e(tomVideo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = tomContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(tomVideo.getId());
        bVar.f17652b = tomVideo.getTitle();
        bVar.f17654d = tomVideo.getOnlinepath() == null ? "" : tomContentDetailWorker.parsePlayUrl(tomVideo.getOnlinepath());
        bVar.f17656f = String.valueOf(tomVideo.getId());
        bVar.m4735a(C1559v.f7746c);
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12713loadVideo$lambda2(TomContentDetailWorker tomContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(tomContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        tomContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12714loadVideo$lambda3(TomContentDetailWorker tomContentDetailWorker, Throwable th) {
        C5964j.m2153e(tomContentDetailWorker, "this$0");
        tomContentDetailWorker.fetchVideoDetailError();
    }

    private final String parsePlayUrl(String str) {
        String substring = str.substring(7, str.length() - 20);
        C5964j.m2154d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12715search$lambda8$lambda4(ZYDResponse zYDResponse) {
        C5964j.m2153e(zYDResponse, "it");
        return ((TomVideoDetailResponse) zYDResponse.getData()).getRecommendMovies();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12716search$lambda8$lambda5(TomContentDetailWorker tomContentDetailWorker, List list) {
        C5964j.m2153e(tomContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TomVideo tomVideo = (TomVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = tomContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(tomVideo.getId());
            bVar.f17652b = tomVideo.getTitle();
            bVar.f17653c = tomVideo.getTitlepic();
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
    public static final void m12717search$lambda8$lambda6(TomContentDetailWorker tomContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(tomContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        tomContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12718search$lambda8$lambda7(TomContentDetailWorker tomContentDetailWorker, Throwable th) {
        C5964j.m2153e(tomContentDetailWorker, "this$0");
        tomContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        Objects.requireNonNull(TomApi.f12924a);
        if (TomApi.C2972a.f12926b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        TomApi iVar = TomApi.C2972a.f12926b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        C5964j.m2153e(id, "movieId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(C4211b.m5265f(new Tuples("deviceId", C1540l0.f7640b), new Tuples("plat", "1")));
        linkedHashMap.put("movieId", id);
        disposable.mo1729c(iVar.m7342b(linkedHashMap).m3712c(C2965b.f12917a).m3712c(new AbstractC5961d() { // from class: tencent.km.f
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = TomContentDetailWorker.m12712loadVideo$lambda1(TomContentDetailWorker.this, (TomVideo) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.km.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                TomContentDetailWorker.m12713loadVideo$lambda2(TomContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.km.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                TomContentDetailWorker.m12714loadVideo$lambda3(TomContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(TomApi.f12924a);
        TomApi iVar = TomApi.C2972a.f12926b;
        if (iVar != null) {
            CompositeDisposable disposable = getDisposable();
            C5964j.m2153e(str, "movieId");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(C4211b.m5265f(new Tuples("deviceId", C1540l0.f7640b), new Tuples("plat", "1")));
            linkedHashMap.put("movieId", str);
            disposable.mo1729c(iVar.m7342b(linkedHashMap).m3712c(C2966c.f12918a).m3712c(new AbstractC5961d() { // from class: tencent.km.g
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = TomContentDetailWorker.m12716search$lambda8$lambda5(TomContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.km.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    TomContentDetailWorker.m12717search$lambda8$lambda6(TomContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.km.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    TomContentDetailWorker.m12718search$lambda8$lambda7(TomContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
