package com.qq.ssw.v2.nidongde.riye.api;

import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeTagVideoResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideo;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p041al.RiYeUserExpiredEvent;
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
import tencent.p735wt.C6308c;
import tencent.p788yk.C7043f;
import tencent.p788yk.C7045h;
import tencent.p788yk.RiYeApi;

/* compiled from: RiYeContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.RiYeContentDetailWorker */
/* loaded from: classes.dex */
public final class RiYeContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiYeContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final RiYeVideoDetail m12681loadVideo$lambda0(RiYeResponse riYeResponse) {
        C5964j.m2153e(riYeResponse, "it");
        return (RiYeVideoDetail) riYeResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12682loadVideo$lambda1(RiYeContentDetailWorker riYeContentDetailWorker, IVideo aVar, RiYeVideoDetail riYeVideoDetail) {
        C5964j.m2153e(riYeContentDetailWorker, "this$0");
        C5964j.m2153e(aVar, "$video");
        C5964j.m2153e(riYeVideoDetail, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = riYeContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(riYeVideoDetail.getId());
        bVar.f17652b = aVar.getTitle();
        bVar.f17654d = riYeVideoDetail.getPlayUrl();
        boolean z = true;
        if (riYeVideoDetail.getPlayUrl().length() == 0) {
            C6308c.m1725b().m1721f(new RiYeUserExpiredEvent());
        }
        bVar.f17656f = riYeVideoDetail.getKw();
        cVar.f17659b = bVar;
        if (riYeVideoDetail.getPlayUrl().length() <= 0) {
            z = false;
        }
        cVar.f17658a = z;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12683loadVideo$lambda2(RiYeContentDetailWorker riYeContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(riYeContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        riYeContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12684loadVideo$lambda3(RiYeContentDetailWorker riYeContentDetailWorker, Throwable th) {
        C5964j.m2153e(riYeContentDetailWorker, "this$0");
        riYeContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12685search$lambda8$lambda4(RiYeResponse riYeResponse) {
        C5964j.m2153e(riYeResponse, "it");
        return ((RiYeTagVideoResponse) riYeResponse.getData()).getList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12686search$lambda8$lambda5(RiYeContentDetailWorker riYeContentDetailWorker, List list) {
        C5964j.m2153e(riYeContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RiYeVideo riYeVideo = (RiYeVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = riYeContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(riYeVideo.getId());
            bVar.f17652b = riYeVideo.getTitle();
            String cover = riYeVideo.getCover();
            C5964j.m2153e(cover, "originalImgPath");
            bVar.f17653c = C5964j.m2149i("RIYE211114:", cover);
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
    public static final void m12687search$lambda8$lambda6(RiYeContentDetailWorker riYeContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(riYeContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        riYeContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12688search$lambda8$lambda7(RiYeContentDetailWorker riYeContentDetailWorker, Throwable th) {
        C5964j.m2153e(riYeContentDetailWorker, "this$0");
        riYeContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(final IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        RiYeApi.C7046a aVar2 = RiYeApi.f26581a;
        Objects.requireNonNull(aVar2);
        if (RiYeApi.C7046a.f26583b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        RiYeApi iVar = RiYeApi.C7046a.f26583b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        disposable.mo1729c(iVar.m524b(id).m3712c(C7045h.f26580a).m3712c(new AbstractC5961d() { // from class: tencent.yk.d
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = RiYeContentDetailWorker.m12682loadVideo$lambda1(RiYeContentDetailWorker.this, aVar, (RiYeVideoDetail) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yk.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                RiYeContentDetailWorker.m12683loadVideo$lambda2(RiYeContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.yk.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                RiYeContentDetailWorker.m12684loadVideo$lambda3(RiYeContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(RiYeApi.f26581a);
        RiYeApi iVar = RiYeApi.C7046a.f26583b;
        if (iVar != null) {
            getDisposable().mo1729c(iVar.m520f(str, i).m3712c(C7043f.f26578a).m3712c(new AbstractC5961d() { // from class: tencent.yk.c
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = RiYeContentDetailWorker.m12686search$lambda8$lambda5(RiYeContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yk.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    RiYeContentDetailWorker.m12687search$lambda8$lambda6(RiYeContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.yk.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    RiYeContentDetailWorker.m12688search$lambda8$lambda7(RiYeContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
