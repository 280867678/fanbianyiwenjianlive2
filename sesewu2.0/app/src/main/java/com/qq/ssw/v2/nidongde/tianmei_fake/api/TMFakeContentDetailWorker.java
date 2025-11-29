package com.qq.ssw.v2.nidongde.tianmei_fake.api;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideoDetailResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiVideoDetailRecommendResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p105cm.TianMeiFakeHandler;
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
import tencent.p718wc.TianMeiFakeImageUtil;
import tencent.p820zl.C7260f;
import tencent.p820zl.C7262h;
import tencent.p820zl.TianMeiFakeApi;

/* compiled from: TMFakeContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.TMFakeContentDetailWorker */
/* loaded from: classes.dex */
public final class TMFakeContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMFakeContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final TianMeiFakeVideo m12703loadVideo$lambda0(TianMeiFakeResponse tianMeiFakeResponse) {
        C5964j.m2153e(tianMeiFakeResponse, "it");
        return ((TianMeiFakeVideoDetailResponse) tianMeiFakeResponse.getData()).getVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12704loadVideo$lambda1(TMFakeContentDetailWorker tMFakeContentDetailWorker, TianMeiFakeVideo tianMeiFakeVideo) {
        C5964j.m2153e(tMFakeContentDetailWorker, "this$0");
        C5964j.m2153e(tianMeiFakeVideo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = tMFakeContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(tianMeiFakeVideo.getId());
        bVar.f17652b = tianMeiFakeVideo.getTitle();
        bVar.f17654d = tianMeiFakeVideo.getLink();
        bVar.f17656f = String.valueOf(tianMeiFakeVideo.getId());
        bVar.m4735a(TianMeiFakeHandler.f6988a.m9340c());
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12705loadVideo$lambda2(TMFakeContentDetailWorker tMFakeContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(tMFakeContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        tMFakeContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12706loadVideo$lambda3(TMFakeContentDetailWorker tMFakeContentDetailWorker, Throwable th) {
        C5964j.m2153e(tMFakeContentDetailWorker, "this$0");
        tMFakeContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12707search$lambda8$lambda4(TianMeiFakeResponse tianMeiFakeResponse) {
        C5964j.m2153e(tianMeiFakeResponse, "it");
        return ((TianMeiVideoDetailRecommendResponse) tianMeiFakeResponse.getData()).getVideos();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12708search$lambda8$lambda5(TMFakeContentDetailWorker tMFakeContentDetailWorker, List list) {
        C5964j.m2153e(tMFakeContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TianMeiFakeVideo tianMeiFakeVideo = (TianMeiFakeVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = tMFakeContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(tianMeiFakeVideo.getId());
            bVar.f17652b = tianMeiFakeVideo.getTitle();
            bVar.f17653c = TianMeiFakeImageUtil.m1796a(tianMeiFakeVideo.getImage());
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
    public static final void m12709search$lambda8$lambda6(TMFakeContentDetailWorker tMFakeContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(tMFakeContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        tMFakeContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12710search$lambda8$lambda7(TMFakeContentDetailWorker tMFakeContentDetailWorker, Throwable th) {
        C5964j.m2153e(tMFakeContentDetailWorker, "this$0");
        tMFakeContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(TianMeiFakeApi.f27558a);
        TianMeiFakeApi iVar = TianMeiFakeApi.C7263a.f27560b;
        C5964j.m2155c(iVar);
        disposable.mo1729c(iVar.m79b(TianMeiFakeHandler.f6988a.m9342a(C4211b.m5263h(new Tuples("id", aVar.getId())))).m3712c(C7262h.f27557a).m3712c(new AbstractC5961d() { // from class: tencent.zl.c
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = TMFakeContentDetailWorker.m12704loadVideo$lambda1(TMFakeContentDetailWorker.this, (TianMeiFakeVideo) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zl.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                TMFakeContentDetailWorker.m12705loadVideo$lambda2(TMFakeContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.zl.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                TMFakeContentDetailWorker.m12706loadVideo$lambda3(TMFakeContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(TianMeiFakeApi.f27558a);
        TianMeiFakeApi iVar = TianMeiFakeApi.C7263a.f27560b;
        if (iVar != null) {
            getDisposable().mo1729c(iVar.m76f(TianMeiFakeHandler.f6988a.m9342a(C4211b.m5263h(new Tuples("page", String.valueOf(i))))).m3712c(C7260f.f27555a).m3712c(new AbstractC5961d() { // from class: tencent.zl.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = TMFakeContentDetailWorker.m12708search$lambda8$lambda5(TMFakeContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zl.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    TMFakeContentDetailWorker.m12709search$lambda8$lambda6(TMFakeContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.zl.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    TMFakeContentDetailWorker.m12710search$lambda8$lambda7(TMFakeContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
