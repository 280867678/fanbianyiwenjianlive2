package com.qq.ssw.v2.nidongde.wqsq.api;

import com.qq.ssw.v2.nidongde.wqsq.api.model.request.WQSQRelateVideoRequest;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p202fn.WQSQRequestUtil;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.AbstractMovieApplication;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p821zm.C7267c;
import tencent.p821zm.WQSQApi;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: WQSQContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.WQSQContentDetailWorker */
/* loaded from: classes.dex */
public final class WQSQContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQSQContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-1  reason: not valid java name */
    public static final List m12727search$lambda5$lambda1(WQSQResponse wQSQResponse) {
        C5964j.m2153e(wQSQResponse, "it");
        List<WQSQVideo> lists = ((WQSQCommonVideoResponse) wQSQResponse.getData()).getLists();
        ArrayList arrayList = new ArrayList();
        for (Object obj : lists) {
            if (((WQSQVideo) obj).getNick_name() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-2  reason: not valid java name */
    public static final VideoHome m12728search$lambda5$lambda2(WQSQContentDetailWorker wQSQContentDetailWorker, List list) {
        C5964j.m2153e(wQSQContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WQSQVideo wQSQVideo = (WQSQVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = wQSQContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(wQSQVideo.getId());
            bVar.f17652b = wQSQVideo.getName();
            bVar.f17653c = wQSQVideo.getLogo();
            bVar.f17656f = String.valueOf(wQSQVideo.getId());
            bVar.f17654d = wQSQVideo.getVideo_url();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-3  reason: not valid java name */
    public static final void m12729search$lambda5$lambda3(WQSQContentDetailWorker wQSQContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(wQSQContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        wQSQContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5$lambda-4  reason: not valid java name */
    public static final void m12730search$lambda5$lambda4(WQSQContentDetailWorker wQSQContentDetailWorker, Throwable th) {
        C5964j.m2153e(wQSQContentDetailWorker, "this$0");
        wQSQContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        if (AbstractApplicationC3661k.f15458q == null) {
            AbstractApplicationC3661k.f15458q = new AbstractMovieApplication();
        }
        return AbstractApplicationC3661k.f15458q;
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
        Objects.requireNonNull(WQSQApi.f27567a);
        WQSQApi eVar = WQSQApi.C7269a.f27569b;
        if (eVar != null) {
            CompositeDisposable disposable = getDisposable();
            String b = WQSQRequestUtil.m8553b(GsonUtil.m2229c(new WQSQRelateVideoRequest("0", str)));
            C5964j.m2154d(b, "encrypt(\n               …  )\n                    )");
            disposable.mo1729c(eVar.m63f(b).m3712c(C7267c.f27565a).m3712c(new AbstractC5961d() { // from class: tencent.zm.b
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = WQSQContentDetailWorker.m12728search$lambda5$lambda2(WQSQContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zm.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WQSQContentDetailWorker.m12729search$lambda5$lambda3(WQSQContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.zm.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WQSQContentDetailWorker.m12730search$lambda5$lambda4(WQSQContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public boolean supportLoadMoreRecommendVideos() {
        return false;
    }
}
