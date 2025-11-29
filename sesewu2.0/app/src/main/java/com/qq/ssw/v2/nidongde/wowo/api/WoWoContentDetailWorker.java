package com.qq.ssw.v2.nidongde.wowo.api;

import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoDetailData;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoDetailResponse;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoSearchResponse;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoSheQuSearchRequest;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideo;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideoDetailRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1546o0;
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
import tencent.p666um.C5632a;
import tencent.p666um.C5633b;
import tencent.p666um.WoWoApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* compiled from: WoWoContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.WoWoContentDetailWorker */
/* loaded from: classes.dex */
public final class WoWoContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WoWoContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final WoWoDetailData m12719loadVideo$lambda0(WoWoDetailResponse woWoDetailResponse) {
        C5964j.m2153e(woWoDetailResponse, "it");
        return woWoDetailResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12720loadVideo$lambda1(WoWoContentDetailWorker woWoContentDetailWorker, WoWoDetailData woWoDetailData) {
        C5964j.m2153e(woWoContentDetailWorker, "this$0");
        C5964j.m2153e(woWoDetailData, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = woWoContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(woWoDetailData.getId());
        bVar.f17652b = woWoDetailData.getVideoName();
        bVar.f17654d = woWoDetailData.getVideoUrl();
        bVar.f17656f = woWoDetailData.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12721loadVideo$lambda2(WoWoContentDetailWorker woWoContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(woWoContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        woWoContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12722loadVideo$lambda3(WoWoContentDetailWorker woWoContentDetailWorker, Throwable th) {
        C5964j.m2153e(woWoContentDetailWorker, "this$0");
        woWoContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12723search$lambda8$lambda4(WoWoSearchResponse woWoSearchResponse) {
        C5964j.m2153e(woWoSearchResponse, "it");
        return woWoSearchResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12724search$lambda8$lambda5(WoWoContentDetailWorker woWoContentDetailWorker, List list) {
        C5964j.m2153e(woWoContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WoWoVideo woWoVideo = (WoWoVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = woWoContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(woWoVideo.getId());
            bVar.f17652b = woWoVideo.getVideoName();
            bVar.f17653c = woWoVideo.getVideoCover();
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
    public static final void m12725search$lambda8$lambda6(WoWoContentDetailWorker woWoContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(woWoContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        woWoContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12726search$lambda8$lambda7(WoWoContentDetailWorker woWoContentDetailWorker, Throwable th) {
        C5964j.m2153e(woWoContentDetailWorker, "this$0");
        woWoContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        WoWoApi.C5640a aVar2 = WoWoApi.f21528a;
        Objects.requireNonNull(aVar2);
        if (WoWoApi.C5640a.f21530b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        WoWoApi iVar = WoWoApi.C5640a.f21530b;
        C5964j.m2155c(iVar);
        String str = C1546o0.f7673c;
        C5964j.m2154d(str, "TOKEN");
        disposable.mo1729c(iVar.m3009d(str, new WoWoVideoDetailRequest(aVar.getId())).m3723h(C5633b.f21521a).m3723h(new AbstractC5961d() { // from class: tencent.um.f
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = WoWoContentDetailWorker.m12720loadVideo$lambda1(WoWoContentDetailWorker.this, (WoWoDetailData) obj);
                return cVar;
            }
        }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.um.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                WoWoContentDetailWorker.m12721loadVideo$lambda2(WoWoContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.um.h
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                WoWoContentDetailWorker.m12722loadVideo$lambda3(WoWoContentDetailWorker.this, (Throwable) obj);
            }
        }, C6840a.f25595b, C6840a.f25596c));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        WoWoSheQuSearchRequest woWoSheQuSearchRequest = new WoWoSheQuSearchRequest(String.valueOf(i), str);
        Objects.requireNonNull(WoWoApi.f21528a);
        WoWoApi iVar = WoWoApi.C5640a.f21530b;
        if (iVar != null) {
            CompositeDisposable disposable = getDisposable();
            String str2 = C1546o0.f7673c;
            C5964j.m2154d(str2, "TOKEN");
            disposable.mo1729c(iVar.m3010c(str2, woWoSheQuSearchRequest).m3723h(C5632a.f21520a).m3723h(new AbstractC5961d() { // from class: tencent.um.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = WoWoContentDetailWorker.m12724search$lambda8$lambda5(WoWoContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.um.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WoWoContentDetailWorker.m12725search$lambda8$lambda6(WoWoContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.um.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WoWoContentDetailWorker.m12726search$lambda8$lambda7(WoWoContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
