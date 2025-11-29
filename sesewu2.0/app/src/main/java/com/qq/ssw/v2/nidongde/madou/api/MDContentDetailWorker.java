package com.qq.ssw.v2.nidongde.madou.api;

import com.qq.ssw.v2.nidongde.madou.api.model.request.MDSearchRequest;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1553s;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.C3653c;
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
import tencent.p785yh.C7010a;
import tencent.p785yh.MDApi;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: MDContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.MDContentDetailWorker */
/* loaded from: classes.dex */
public final class MDContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-0  reason: not valid java name */
    public static final List m12629search$lambda4$lambda0(MDResponse mDResponse) {
        C5964j.m2153e(mDResponse, "it");
        return (List) mDResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-1  reason: not valid java name */
    public static final VideoHome m12630search$lambda4$lambda1(MDContentDetailWorker mDContentDetailWorker, List list) {
        C5964j.m2153e(mDContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MDVideo mDVideo = (MDVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = mDContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(mDVideo.getVoid_id());
            bVar.f17652b = mDVideo.getVod_name();
            bVar.f17653c = mDVideo.getImageUrl();
            bVar.f17656f = mDVideo.getKeyword();
            bVar.f17654d = mDVideo.getVideoUrl();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-2  reason: not valid java name */
    public static final void m12631search$lambda4$lambda2(MDContentDetailWorker mDContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(mDContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        mDContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-3  reason: not valid java name */
    public static final void m12632search$lambda4$lambda3(MDContentDetailWorker mDContentDetailWorker, Throwable th) {
        C5964j.m2153e(mDContentDetailWorker, "this$0");
        mDContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        if (AbstractApplicationC3661k.f15452k == null) {
            AbstractApplicationC3661k.f15452k = new C3653c();
        }
        return AbstractApplicationC3661k.f15452k;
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
        Objects.requireNonNull(MDApi.f26534a);
        MDApi eVar = MDApi.C7014a.f26536b;
        if (eVar != null) {
            getDisposable().mo1729c(eVar.m532d(C5964j.m2149i(C1553s.f7708c, "rank/query"), OkHttpUtils.m3795G(new MDSearchRequest(str, i, 0, 4, null))).m3712c(C7010a.f26530a).m3712c(new AbstractC5961d() { // from class: tencent.yh.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = MDContentDetailWorker.m12630search$lambda4$lambda1(MDContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yh.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MDContentDetailWorker.m12631search$lambda4$lambda2(MDContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.yh.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MDContentDetailWorker.m12632search$lambda4$lambda3(MDContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
