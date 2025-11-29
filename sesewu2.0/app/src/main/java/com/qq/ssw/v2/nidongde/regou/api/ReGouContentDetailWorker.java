package com.qq.ssw.v2.nidongde.regou.api;

import android.util.Log;

import com.qq.ssw.v2.nidongde.regou.api.model.request.ReGouDSPPlayUrlRequest;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouVideoPlayUrlResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1526e0;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p455ns.Tuples;
import tencent.p478ok.C4173h;
import tencent.p478ok.C4176k;
import tencent.p478ok.ReGouAccountRepo;
import tencent.p478ok.ReGouApi;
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

/* compiled from: ReGouContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.ReGouContentDetailWorker */
/* loaded from: classes.dex */
public final class ReGouContentDetailWorker extends AbsContentDetailWorker {

    /* compiled from: ReGouContentDetailWorker.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.regou.api.ReGouContentDetailWorker$a */
    /* loaded from: classes.dex */
    public static final class C0508a extends RuntimeException {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReGouContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final ReGouVideoPlayUrlResponse m12673loadVideo$lambda0(ReGouBaseResponse reGouBaseResponse) {
        C5964j.m2153e(reGouBaseResponse, "it");
        if (reGouBaseResponse.getCode() != 701) {
            return (ReGouVideoPlayUrlResponse) reGouBaseResponse.getData();
        }
        throw new C0508a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12674loadVideo$lambda1(ReGouContentDetailWorker reGouContentDetailWorker, IVideo aVar, ReGouVideoPlayUrlResponse reGouVideoPlayUrlResponse) {
        C5964j.m2153e(reGouContentDetailWorker, "this$0");
        C5964j.m2153e(aVar, "$video");
        C5964j.m2153e(reGouVideoPlayUrlResponse, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = reGouContentDetailWorker.getServiceClassName();
        bVar.f17651a = aVar.getId();
        bVar.f17652b = aVar.getTitle();
        bVar.f17654d = reGouVideoPlayUrlResponse.getVideoRouteVoList().get(0).fetchPlayUrl();
        bVar.f17656f = aVar.mo4440q();
        bVar.m4735a(C4211b.m5263h(new Tuples("User-Agent", C1526e0.f7564g)));
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12675loadVideo$lambda2(ReGouContentDetailWorker reGouContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(reGouContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        reGouContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12676loadVideo$lambda3(ReGouContentDetailWorker reGouContentDetailWorker, Throwable th) {
        C5964j.m2153e(reGouContentDetailWorker, "this$0");
        if (th instanceof C0508a) {
            Log.d("ReGouDSPVideoFragment", "热狗达到观影次数,从新注册");
            ReGouAccountRepo.f16490a.m5316a(reGouContentDetailWorker.getDisposable(), null);
        }
        reGouContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-5  reason: not valid java name */
    public static final List m12677search$lambda9$lambda5(ReGouBaseResponse reGouBaseResponse) {
        C5964j.m2153e(reGouBaseResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) reGouBaseResponse.getData()) {
            if (((ReGouDSPVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-6  reason: not valid java name */
    public static final VideoHome m12678search$lambda9$lambda6(ReGouContentDetailWorker reGouContentDetailWorker, List list) {
        C5964j.m2153e(reGouContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReGouDSPVideo reGouDSPVideo = (ReGouDSPVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = reGouContentDetailWorker.getServiceClassName();
            bVar.f17651a = reGouDSPVideo.getCode();
            bVar.f17652b = reGouDSPVideo.getName();
            bVar.f17653c = reGouDSPVideo.getPoster();
            bVar.f17656f = reGouDSPVideo.getKw();
            bVar.f17654d = reGouDSPVideo.getPlayUrl();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-7  reason: not valid java name */
    public static final void m12679search$lambda9$lambda7(ReGouContentDetailWorker reGouContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(reGouContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        reGouContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-8  reason: not valid java name */
    public static final void m12680search$lambda9$lambda8(ReGouContentDetailWorker reGouContentDetailWorker, Throwable th) {
        C5964j.m2153e(reGouContentDetailWorker, "this$0");
        reGouContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(final IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(ReGouApi.f16492a);
        ReGouApi nVar = ReGouApi.C4179a.f16494b;
        C5964j.m2155c(nVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        disposable.mo1729c(nVar.m5313c(new ReGouDSPPlayUrlRequest(id, 0, 0, 6, null)).m3712c(C4176k.f16488a).m3712c(new AbstractC5961d() { // from class: tencent.ok.j
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = ReGouContentDetailWorker.m12674loadVideo$lambda1(ReGouContentDetailWorker.this, aVar, (ReGouVideoPlayUrlResponse) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ok.l
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                ReGouContentDetailWorker.m12675loadVideo$lambda2(ReGouContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.ok.g
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                ReGouContentDetailWorker.m12676loadVideo$lambda3(ReGouContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(ReGouApi.f16492a);
        ReGouApi nVar = ReGouApi.C4179a.f16494b;
        if (nVar != null) {
            getDisposable().mo1729c(LSJUtil.m6760F(nVar, 0, str, i, 0, 9, null).m3712c(C4173h.f16484a).m3712c(new AbstractC5961d() { // from class: tencent.ok.i
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = ReGouContentDetailWorker.m12678search$lambda9$lambda6(ReGouContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ok.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ReGouContentDetailWorker.m12679search$lambda9$lambda7(ReGouContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.ok.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ReGouContentDetailWorker.m12680search$lambda9$lambda8(ReGouContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
