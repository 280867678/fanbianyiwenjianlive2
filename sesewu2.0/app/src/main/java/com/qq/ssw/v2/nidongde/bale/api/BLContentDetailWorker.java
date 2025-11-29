package com.qq.ssw.v2.nidongde.bale.api;

import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideoDetailRequest;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideoListResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1519c;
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
import tencent.p750xd.BLApi;
import tencent.p750xd.C6759f;
import tencent.p750xd.C6760g;
import tencent.p764xr.C6840a;

/* compiled from: BLContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.BLContentDetailWorker */
/* loaded from: classes.dex */
public final class BLContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BLContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
        BLApi.C6762a aVar4 = BLApi.f25411a;
        Objects.requireNonNull(aVar4);
        if (BLApi.C6762a.f25413b == null) {
            String str2 = C1519c.f7532b;
            C5964j.m2154d(str2, "API_URL");
            aVar4.m1238a(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final BLVideo m12562loadVideo$lambda0(BLResponse bLResponse) {
        C5964j.m2153e(bLResponse, "it");
        return (BLVideo) bLResponse.getResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12563loadVideo$lambda1(BLContentDetailWorker bLContentDetailWorker, BLVideo bLVideo) {
        C5964j.m2153e(bLContentDetailWorker, "this$0");
        C5964j.m2153e(bLVideo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = bLContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(bLVideo.getId());
        bVar.f17652b = bLVideo.getTitle();
        bVar.f17654d = bLVideo.getUrl();
        bVar.f17656f = bLVideo.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12564loadVideo$lambda2(BLContentDetailWorker bLContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(bLContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        bLContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12565loadVideo$lambda3(BLContentDetailWorker bLContentDetailWorker, Throwable th) {
        C5964j.m2153e(bLContentDetailWorker, "this$0");
        bLContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12566search$lambda8$lambda4(BLResponse bLResponse) {
        C5964j.m2153e(bLResponse, "it");
        return ((BLVideoListResponse) bLResponse.getResult()).getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12567search$lambda8$lambda5(BLContentDetailWorker bLContentDetailWorker, List list) {
        C5964j.m2153e(bLContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BLVideo bLVideo = (BLVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = bLContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(bLVideo.getId());
            bVar.f17652b = bLVideo.getTitle();
            String url = bLVideo.getCoverbase64().getUrl();
            C5964j.m2153e(url, "imageUrl");
            String str = "BL210526:" + url;
            C5964j.m2154d(str, "pack(imageUrl)");
            bVar.f17653c = str;
            bVar.f17656f = bLVideo.getKw();
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-6  reason: not valid java name */
    public static final void m12568search$lambda8$lambda6(BLContentDetailWorker bLContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(bLContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        bLContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12569search$lambda8$lambda7(BLContentDetailWorker bLContentDetailWorker, Throwable th) {
        C5964j.m2153e(bLContentDetailWorker, "this$0");
        bLContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        BLApi.C6762a aVar2 = BLApi.f25411a;
        Objects.requireNonNull(aVar2);
        if (BLApi.C6762a.f25413b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        BLApi iVar = BLApi.C6762a.f25413b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        disposable.mo1729c(iVar.m1240g(new BLVideoDetailRequest(id), 0).m3723h(C6759f.f25408a).m3723h(new AbstractC5961d() { // from class: tencent.xd.c
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = BLContentDetailWorker.m12563loadVideo$lambda1(BLContentDetailWorker.this, (BLVideo) obj);
                return cVar;
            }
        }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.xd.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                BLContentDetailWorker.m12564loadVideo$lambda2(BLContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.xd.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                BLContentDetailWorker.m12565loadVideo$lambda3(BLContentDetailWorker.this, (Throwable) obj);
            }
        }, C6840a.f25595b, C6840a.f25596c));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(BLApi.f25411a);
        BLApi iVar = BLApi.C6762a.f25413b;
        if (iVar != null) {
            getDisposable().mo1729c(iVar.m1246a(str, i).m3723h(C6760g.f25409a).m3723h(new AbstractC5961d() { // from class: tencent.xd.e
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = BLContentDetailWorker.m12567search$lambda8$lambda5(BLContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.xd.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BLContentDetailWorker.m12568search$lambda8$lambda6(BLContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.xd.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BLContentDetailWorker.m12569search$lambda8$lambda7(BLContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
