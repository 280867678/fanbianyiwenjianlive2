package com.qq.ssw.v2.nidongde.lutube.api;

import com.qq.ssw.v2.nidongde.lutube.api.model.LTCommonVideosResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoDetail;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p537qh.C4636m;
import tencent.p537qh.C4640q;
import tencent.p537qh.LTApi;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p764xr.C6840a;

/* compiled from: NaNaContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.NaNaContentDetailWorker */
/* loaded from: classes.dex */
public final class NaNaContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NaNaContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final LTVideoDetail m12621loadVideo$lambda0(LTResponse lTResponse) {
        C5964j.m2153e(lTResponse, "it");
        return (LTVideoDetail) lTResponse.getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12622loadVideo$lambda1(NaNaContentDetailWorker naNaContentDetailWorker, LTVideoDetail lTVideoDetail) {
        C5964j.m2153e(naNaContentDetailWorker, "this$0");
        C5964j.m2153e(lTVideoDetail, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = naNaContentDetailWorker.getServiceClassName();
        bVar.f17651a = lTVideoDetail.getVideo_id();
        bVar.f17652b = lTVideoDetail.getVideo_title();
        bVar.f17654d = lTVideoDetail.getVideoUrl();
        bVar.f17656f = lTVideoDetail.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12623loadVideo$lambda2(NaNaContentDetailWorker naNaContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(naNaContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        naNaContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12624loadVideo$lambda3(NaNaContentDetailWorker naNaContentDetailWorker, Throwable th) {
        C5964j.m2153e(naNaContentDetailWorker, "this$0");
        naNaContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-5  reason: not valid java name */
    public static final List m12625search$lambda9$lambda5(LTResponse lTResponse) {
        C5964j.m2153e(lTResponse, "it");
        List<LTVideoModel> videos = ((LTCommonVideosResponse) lTResponse.getResponse()).getVideos();
        ArrayList arrayList = new ArrayList();
        for (Object obj : videos) {
            if (((LTVideoModel) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-6  reason: not valid java name */
    public static final VideoHome m12626search$lambda9$lambda6(NaNaContentDetailWorker naNaContentDetailWorker, List list) {
        C5964j.m2153e(naNaContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LTVideoModel lTVideoModel = (LTVideoModel) it.next();
            Video bVar = new Video();
            bVar.f17655e = naNaContentDetailWorker.getServiceClassName();
            bVar.f17651a = lTVideoModel.getVideo_id();
            bVar.f17652b = lTVideoModel.getVideo_title();
            bVar.f17653c = LutubeHandler.f23749a.m1783c(lTVideoModel.getCover());
            bVar.f17656f = "";
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-7  reason: not valid java name */
    public static final void m12627search$lambda9$lambda7(NaNaContentDetailWorker naNaContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(naNaContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        naNaContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-8  reason: not valid java name */
    public static final void m12628search$lambda9$lambda8(NaNaContentDetailWorker naNaContentDetailWorker, Throwable th) {
        C5964j.m2153e(naNaContentDetailWorker, "this$0");
        naNaContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        LTApi.C4641a aVar2 = LTApi.f18183a;
        Objects.requireNonNull(aVar2);
        if (LTApi.C4641a.f18185b == null) {
            fetchVideoDetailError();
            return;
        }
        LutubeHandler bVar = LutubeHandler.f23749a;
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        String f = bVar.m1780f(id);
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        LTApi rVar = LTApi.C4641a.f18185b;
        C5964j.m2155c(rVar);
        disposable.mo1729c(rVar.m4532b(bVar.m1779g(), f).m3723h(C4640q.f18182a).m3723h(new AbstractC5961d() { // from class: tencent.qh.n
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = NaNaContentDetailWorker.m12622loadVideo$lambda1(NaNaContentDetailWorker.this, (LTVideoDetail) obj);
                return cVar;
            }
        }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.qh.k
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                NaNaContentDetailWorker.m12623loadVideo$lambda2(NaNaContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.qh.o
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                NaNaContentDetailWorker.m12624loadVideo$lambda3(NaNaContentDetailWorker.this, (Throwable) obj);
            }
        }, C6840a.f25595b, C6840a.f25596c));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(LTApi.f18183a);
        LTApi rVar = LTApi.C4641a.f18185b;
        if (rVar != null) {
            LutubeHandler bVar = LutubeHandler.f23749a;
            getDisposable().mo1729c(rVar.m4529e(bVar.m1779g(), bVar.m1781e(str, i)).m3723h(C4636m.f18178a).m3723h(new AbstractC5961d() { // from class: tencent.qh.l
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = NaNaContentDetailWorker.m12626search$lambda9$lambda6(NaNaContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.qh.j
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NaNaContentDetailWorker.m12627search$lambda9$lambda7(NaNaContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.qh.p
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NaNaContentDetailWorker.m12628search$lambda9$lambda8(NaNaContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
