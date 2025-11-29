package com.qq.ssw.v2.nidongde.daxiaojie.api;

import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideo;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoDetail;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoDetailResponse;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p127dc.C1531h;
import tencent.p362ks.Schedulers;
import tencent.p472oe.C4113c;
import tencent.p472oe.C4116f;
import tencent.p472oe.DXJApi;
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

/* compiled from: DXJContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.DXJContentDetailWorker */
/* loaded from: classes.dex */
public final class DXJContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DXJContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final DXJVideoDetail m12573loadVideo$lambda0(DXJVideoDetailResponse dXJVideoDetailResponse) {
        C5964j.m2153e(dXJVideoDetailResponse, "it");
        return dXJVideoDetailResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12574loadVideo$lambda1(DXJContentDetailWorker dXJContentDetailWorker, DXJVideoDetail dXJVideoDetail) {
        C5964j.m2153e(dXJContentDetailWorker, "this$0");
        C5964j.m2153e(dXJVideoDetail, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = dXJContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(dXJVideoDetail.getVideoinfo().getId());
        bVar.f17652b = dXJVideoDetail.getVideoinfo().getTitle();
        bVar.f17654d = C5964j.m2149i(dXJVideoDetail.getXl().getVideoBaseUrl(), dXJVideoDetail.getVideoinfo().getVurl());
        bVar.f17656f = String.valueOf(dXJVideoDetail.getVideoinfo().getId());
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12575loadVideo$lambda2(DXJContentDetailWorker dXJContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(dXJContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        dXJContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12576loadVideo$lambda3(DXJContentDetailWorker dXJContentDetailWorker, Throwable th) {
        C5964j.m2153e(dXJContentDetailWorker, "this$0");
        dXJContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4  reason: not valid java name */
    public static final DXJVideoDetail m12577search$lambda4(DXJVideoDetailResponse dXJVideoDetailResponse) {
        C5964j.m2153e(dXJVideoDetailResponse, "it");
        return dXJVideoDetailResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5  reason: not valid java name */
    public static final VideoHome m12578search$lambda5(DXJContentDetailWorker dXJContentDetailWorker, DXJVideoDetail dXJVideoDetail) {
        C5964j.m2153e(dXJContentDetailWorker, "this$0");
        C5964j.m2153e(dXJVideoDetail, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (DXJVideo dXJVideo : dXJVideoDetail.getLikevideos()) {
            Video bVar = new Video();
            bVar.f17655e = dXJContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(dXJVideo.getId());
            bVar.f17652b = dXJVideo.getTitle();
            bVar.f17653c = dXJVideo.getCoverimg();
            bVar.f17656f = String.valueOf(dXJVideo.getId());
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-6  reason: not valid java name */
    public static final void m12579search$lambda6(DXJContentDetailWorker dXJContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(dXJContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        dXJContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-7  reason: not valid java name */
    public static final void m12580search$lambda7(DXJContentDetailWorker dXJContentDetailWorker, Throwable th) {
        C5964j.m2153e(dXJContentDetailWorker, "this$0");
        dXJContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        String url = aVar.getUrl();
        C5964j.m2154d(url, "video.url");
        if (url.length() > 0) {
            VideoDetails cVar = new VideoDetails();
            cVar.f17659b = (Video) aVar;
            cVar.f17658a = true;
            fetchVideoDetailSuccess(cVar);
            return;
        }
        DXJApi.C4119a aVar2 = DXJApi.f16400a;
        Objects.requireNonNull(aVar2);
        if (DXJApi.C4119a.f16402b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        DXJApi iVar = DXJApi.C4119a.f16402b;
        C5964j.m2155c(iVar);
        disposable.mo1729c(iVar.m5345b(C1531h.f7581a + "/rar.ashx?action=getvideodetails&vid=" + ((Object) aVar.getId()) + "&time=" + System.currentTimeMillis()).m3712c(C4116f.f16397a).m3712c(new AbstractC5961d() { // from class: tencent.oe.d
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar2;
                cVar2 = DXJContentDetailWorker.m12574loadVideo$lambda1(DXJContentDetailWorker.this, (DXJVideoDetail) obj);
                return cVar2;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.oe.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                DXJContentDetailWorker.m12575loadVideo$lambda2(DXJContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.oe.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                DXJContentDetailWorker.m12576loadVideo$lambda3(DXJContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        DXJApi.C4119a aVar = DXJApi.f16400a;
        Objects.requireNonNull(aVar);
        if (DXJApi.C4119a.f16402b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar);
        DXJApi iVar = DXJApi.C4119a.f16402b;
        C5964j.m2155c(iVar);
        disposable.mo1729c(iVar.m5345b(C1531h.f7581a + "/rar.ashx?action=getvideodetails&vid=" + str + "&time=" + System.currentTimeMillis()).m3712c(C4113c.f16394a).m3712c(new AbstractC5961d() { // from class: tencent.oe.h
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoHome dVar;
                dVar = DXJContentDetailWorker.m12578search$lambda5(DXJContentDetailWorker.this, (DXJVideoDetail) obj);
                return dVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.oe.g
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                DXJContentDetailWorker.m12579search$lambda6(DXJContentDetailWorker.this, (VideoHome) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.oe.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                DXJContentDetailWorker.m12580search$lambda7(DXJContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public boolean supportLoadMoreRecommendVideos() {
        return false;
    }
}
