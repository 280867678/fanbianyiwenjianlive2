package com.qq.ssw.v2.nidongde.fiftygrey.api;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGSearchResult;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGSearchResultType;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p035af.C0885a;
import tencent.p035af.FGApi;
import tencent.p127dc.C1533i;
import tencent.p225gf.FGRequestBuilder;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.C3655e;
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
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: FGContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.FGContentDetailWorker */
/* loaded from: classes.dex */
public final class FGContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FGContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-1  reason: not valid java name */
    public static final List m12581search$lambda5$lambda1(FGEncryptResponse fGEncryptResponse) {
        C5964j.m2153e(fGEncryptResponse, "it");
        List<FGVideo> list = ((FGSearchResult) ((FGDecryptResponse) fGEncryptResponse.deserialization(new FGSearchResultType())).getData()).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            boolean z = true;
            if (((FGVideo) obj).getIsfree() != 1) {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-2  reason: not valid java name */
    public static final VideoHome m12582search$lambda5$lambda2(FGContentDetailWorker fGContentDetailWorker, List list) {
        C5964j.m2153e(fGContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FGVideo fGVideo = (FGVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = fGContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(fGVideo.getId());
            bVar.f17652b = fGVideo.getTitle();
            bVar.f17653c = outline.m3662D("FiftyGrey:", fGVideo.getThumb_cover());
            bVar.f17656f = "";
            bVar.f17654d = fGVideo.getSource_240();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-3  reason: not valid java name */
    public static final void m12583search$lambda5$lambda3(FGContentDetailWorker fGContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(fGContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        fGContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-4  reason: not valid java name */
    public static final void m12584search$lambda5$lambda4(FGContentDetailWorker fGContentDetailWorker, Throwable th) {
        C5964j.m2153e(fGContentDetailWorker, "this$0");
        fGContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        if (AbstractApplicationC3661k.f15454m == null) {
            AbstractApplicationC3661k.f15454m = new C3655e();
        }
        return AbstractApplicationC3661k.f15454m;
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
        Objects.requireNonNull(FGApi.f5497a);
        FGApi eVar = FGApi.C0889a.f5499b;
        if (eVar != null) {
            getDisposable().mo1729c(eVar.m9883b(C5964j.m2149i(C1533i.f7607p, "/api.php/api/MvSearch/video"), FGRequestBuilder.m8431b(i, str)).m3712c(C0885a.f5493a).m3712c(new AbstractC5961d() { // from class: tencent.af.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = FGContentDetailWorker.m12582search$lambda5$lambda2(FGContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.af.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    FGContentDetailWorker.m12583search$lambda5$lambda3(FGContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.af.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    FGContentDetailWorker.m12584search$lambda5$lambda4(FGContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
