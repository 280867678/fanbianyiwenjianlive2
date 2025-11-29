package com.qq.ssw.v2.nidongde.kuai_gou.api;

import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouSearchItem;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouSearchResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import tencent.p063bc.AppApiService;
import tencent.p127dc.C1545o;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.C3659i;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p536qg.C4620b;
import tencent.p536qg.KuaiGouApi;
import tencent.p542qm.EnumC4689a;
import tencent.p554r3.IVideo;
import tencent.p578rr.SingleSource;
import tencent.p583s1.outline;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: KuaiGouContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.KuaiGouContentDetailWorker */
/* loaded from: classes.dex */
public final class KuaiGouContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KuaiGouContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-0  reason: not valid java name */
    public static final VideoHome m12605search$lambda0(KuaiGouSearchResponse kuaiGouSearchResponse) {
        C5964j.m2153e(kuaiGouSearchResponse, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (KuaiGouSearchItem kuaiGouSearchItem : kuaiGouSearchResponse.getData()) {
            Video bVar = new Video();
            bVar.f17655e = EnumC4689a.KuaiGou.serviceName;
            bVar.f17651a = kuaiGouSearchItem.getId();
            bVar.f17652b = kuaiGouSearchItem.getName();
            bVar.f17653c = kuaiGouSearchItem.getPicUrl();
            bVar.f17656f = "";
            bVar.f17654d = kuaiGouSearchItem.getVideo_url();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-1  reason: not valid java name */
    public static final void m12606search$lambda1(KuaiGouContentDetailWorker kuaiGouContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(kuaiGouContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        kuaiGouContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-2  reason: not valid java name */
    public static final void m12607search$lambda2(KuaiGouContentDetailWorker kuaiGouContentDetailWorker, Throwable th) {
        C5964j.m2153e(kuaiGouContentDetailWorker, "this$0");
        kuaiGouContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        if (AbstractApplicationC3661k.f15459r == null) {
            AbstractApplicationC3661k.f15459r = new C3659i();
        }
        return AbstractApplicationC3661k.f15459r;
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
        KuaiGouApi.C4622a aVar = KuaiGouApi.f18161a;
        Objects.requireNonNull(aVar);
        if (KuaiGouApi.C4622a.f18163b == null) {
            searchError();
            return;
        }
        String str2 = C1545o.f7665d;
        C5964j.m2154d(str2, "SEARCH_API");
        String format = String.format(str2, Arrays.copyOf(new Object[]{Integer.valueOf(i), str}, 2));
        C5964j.m2154d(format, "format(format, *args)");
        CompositeDisposable disposable = getDisposable();
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar);
        KuaiGouApi dVar = KuaiGouApi.C4622a.f18163b;
        C5964j.m2155c(dVar);
        SingleSource c = dVar.m4538a(format).m3712c(C4620b.f18159a);
        C5964j.m2154d(c, "KuaiGouApi.api!!.search(…       home\n            }");
        disposable.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.qg.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                KuaiGouContentDetailWorker.m12606search$lambda1(KuaiGouContentDetailWorker.this, (VideoHome) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.qg.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                KuaiGouContentDetailWorker.m12607search$lambda2(KuaiGouContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public boolean supportLoadMoreRecommendVideos() {
        return true;
    }
}
