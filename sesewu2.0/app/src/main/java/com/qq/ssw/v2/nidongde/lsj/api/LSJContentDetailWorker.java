package com.qq.ssw.v2.nidongde.lsj.api;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJSearchVideosResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJSearchVideosResponseType;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p258hh.C2294a;
import tencent.p258hh.LSJApi;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.C3656f;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p554r3.IVideo;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: LSJContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.LSJContentDetailWorker */
/* loaded from: classes.dex */
public final class LSJContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-0  reason: not valid java name */
    public static final List m12608search$lambda4$lambda0(LSJEncryptResponse lSJEncryptResponse) {
        C5964j.m2153e(lSJEncryptResponse, "it");
        return ((LSJSearchVideosResponse) lSJEncryptResponse.deserialization(new LSJSearchVideosResponseType())).getList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-1  reason: not valid java name */
    public static final VideoHome m12609search$lambda4$lambda1(LSJContentDetailWorker lSJContentDetailWorker, List list) {
        C5964j.m2153e(lSJContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LSJVideo lSJVideo = (LSJVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = lSJContentDetailWorker.getServiceClassName();
            bVar.f17651a = lSJVideo.getId();
            bVar.f17652b = lSJVideo.getTitle();
            bVar.f17653c = lSJVideo.getVideoImg();
            bVar.f17656f = lSJVideo.getKw();
            bVar.f17654d = lSJVideo.getPlayUrl();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-2  reason: not valid java name */
    public static final void m12610search$lambda4$lambda2(LSJContentDetailWorker lSJContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(lSJContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        lSJContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-3  reason: not valid java name */
    public static final void m12611search$lambda4$lambda3(LSJContentDetailWorker lSJContentDetailWorker, Throwable th) {
        C5964j.m2153e(lSJContentDetailWorker, "this$0");
        lSJContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        if (AbstractApplicationC3661k.f15455n == null) {
            AbstractApplicationC3661k.f15455n = new C3656f();
        }
        return AbstractApplicationC3661k.f15455n;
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
        Objects.requireNonNull(LSJApi.f10317a);
        LSJApi eVar = LSJApi.C2298a.f10319b;
        if (eVar != null) {
            getDisposable().mo1729c(OkHttpUtils.m3797E(eVar, 0, str, 0, 0, 9, null).m3712c(C2294a.f10313a).m3712c(new AbstractC5961d() { // from class: tencent.hh.b
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = LSJContentDetailWorker.m12609search$lambda4$lambda1(LSJContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.hh.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LSJContentDetailWorker.m12610search$lambda4$lambda2(LSJContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.hh.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LSJContentDetailWorker.m12611search$lambda4$lambda3(LSJContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public boolean supportLoadMoreRecommendVideos() {
        return false;
    }
}
