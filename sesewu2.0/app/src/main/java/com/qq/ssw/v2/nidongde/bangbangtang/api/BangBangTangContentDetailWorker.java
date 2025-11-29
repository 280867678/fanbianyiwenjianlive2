package com.qq.ssw.v2.nidongde.bangbangtang.api;

import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangSimilarVideoResponse;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangVideo;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p129de.BangBangTangApi;
import tencent.p129de.C1569a;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p542qm.EnumC4689a;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: BangBangTangContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.BangBangTangContentDetailWorker */
/* loaded from: classes.dex */
public final class BangBangTangContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BangBangTangContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-0  reason: not valid java name */
    public static final VideoHome m12570search$lambda0(BangBangSimilarVideoResponse bangBangSimilarVideoResponse) {
        C5964j.m2153e(bangBangSimilarVideoResponse, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (BangBangVideo bangBangVideo : bangBangSimilarVideoResponse.getLinked_films()) {
            Video bVar = new Video();
            bVar.f17655e = EnumC4689a.BangBangTang.serviceName;
            bVar.f17651a = String.valueOf(bangBangVideo.getFilm_id());
            bVar.f17652b = bangBangVideo.getTitle();
            bVar.f17653c = bangBangVideo.getImgUrl();
            bVar.f17656f = String.valueOf(bangBangVideo.getFilm_id());
            bVar.f17654d = bangBangVideo.getVideoUrl();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-1  reason: not valid java name */
    public static final void m12571search$lambda1(BangBangTangContentDetailWorker bangBangTangContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(bangBangTangContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        bangBangTangContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-2  reason: not valid java name */
    public static final void m12572search$lambda2(BangBangTangContentDetailWorker bangBangTangContentDetailWorker, Throwable th) {
        C5964j.m2153e(bangBangTangContentDetailWorker, "this$0");
        bangBangTangContentDetailWorker.searchError();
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
        BangBangTangApi.C1572a aVar = BangBangTangApi.f7807a;
        Objects.requireNonNull(aVar);
        if (BangBangTangApi.C1572a.f7809b == null) {
            searchError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar);
        BangBangTangApi dVar = BangBangTangApi.C1572a.f7809b;
        C5964j.m2155c(dVar);
        disposable.mo1729c(dVar.m9081a(4, 0, "", Integer.parseInt(str), 0, 1).m3712c(C1569a.f7804a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.de.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                BangBangTangContentDetailWorker.m12571search$lambda1(BangBangTangContentDetailWorker.this, (VideoHome) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.de.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                BangBangTangContentDetailWorker.m12572search$lambda2(BangBangTangContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public boolean supportLoadMoreRecommendVideos() {
        return false;
    }
}
