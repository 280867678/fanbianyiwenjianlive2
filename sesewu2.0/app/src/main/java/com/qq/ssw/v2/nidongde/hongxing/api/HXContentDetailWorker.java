package com.qq.ssw.v2.nidongde.hongxing.api;

import com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveData;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXSearchRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideoDetailResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HongXingDetailRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HongXingLiveDetailRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p362ks.Schedulers;
import tencent.p473of.C4124d;
import tencent.p473of.C4127g;
import tencent.p473of.C4131k;
import tencent.p473of.HXApi;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p659uf.HXImgUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* compiled from: HXContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.HXContentDetailWorker */
/* loaded from: classes.dex */
public final class HXContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HXContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final HXLiveData m12585loadVideo$lambda0(HXResponse hXResponse) {
        C5964j.m2153e(hXResponse, "it");
        return (HXLiveData) hXResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12586loadVideo$lambda1(HXContentDetailWorker hXContentDetailWorker, HXLiveData hXLiveData) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        C5964j.m2153e(hXLiveData, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = hXContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(hXLiveData.f2764id);
        bVar.f17652b = hXLiveData.desc;
        bVar.f17654d = hXLiveData.play_url;
        bVar.f17656f = RandomKeywords.m9085b();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12587loadVideo$lambda2(HXContentDetailWorker hXContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        hXContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12588loadVideo$lambda3(HXContentDetailWorker hXContentDetailWorker, Throwable th) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        hXContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-4  reason: not valid java name */
    public static final HXVideo m12589loadVideo$lambda4(HXResponse hXResponse) {
        C5964j.m2153e(hXResponse, "it");
        return ((HXVideoDetailResponse) hXResponse.getData()).getVideo_info();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-5  reason: not valid java name */
    public static final VideoDetails m12590loadVideo$lambda5(HXContentDetailWorker hXContentDetailWorker, HXVideo hXVideo) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        C5964j.m2153e(hXVideo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = hXContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(hXVideo.getId());
        bVar.f17652b = hXVideo.getTitle();
        bVar.f17654d = hXVideo.getPlay_url();
        bVar.f17656f = hXVideo.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-6  reason: not valid java name */
    public static final void m12591loadVideo$lambda6(HXContentDetailWorker hXContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        hXContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-7  reason: not valid java name */
    public static final void m12592loadVideo$lambda7(HXContentDetailWorker hXContentDetailWorker, Throwable th) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        hXContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-12$lambda-10  reason: not valid java name */
    public static final void m12593search$lambda12$lambda10(HXContentDetailWorker hXContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        hXContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-12$lambda-11  reason: not valid java name */
    public static final void m12594search$lambda12$lambda11(HXContentDetailWorker hXContentDetailWorker, Throwable th) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        hXContentDetailWorker.searchError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-12$lambda-8  reason: not valid java name */
    public static final List m12595search$lambda12$lambda8(HXResponse hXResponse) {
        C5964j.m2153e(hXResponse, "it");
        return (List) hXResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-12$lambda-9  reason: not valid java name */
    public static final VideoHome m12596search$lambda12$lambda9(HXContentDetailWorker hXContentDetailWorker, List list) {
        C5964j.m2153e(hXContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HXVideo hXVideo = (HXVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = hXContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(hXVideo.getId());
            bVar.f17652b = hXVideo.getTitle();
            bVar.f17653c = HXImgUtil.m3046b(hXVideo.getThumb());
            bVar.f17656f = "";
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        Objects.requireNonNull(HXApi.f16417a);
        if (HXApi.C4133a.f16419b == null) {
            fetchVideoDetailError();
            return;
        }
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        C5964j.m2153e(id, "id");
        if (C0969e.m9850b(id, "LIVE_VIDEO_FLAG", false, 2)) {
            CompositeDisposable disposable = getDisposable();
            HXApi mVar = HXApi.C4133a.f16419b;
            C5964j.m2155c(mVar);
            String str = new Random().nextInt(99999999) + "";
            String id2 = aVar.getId();
            C5964j.m2154d(id2, "video.id");
            C5964j.m2153e(id2, "id");
            C5964j.m2153e(id2, "<this>");
            C5964j.m2153e("LIVE_VIDEO_FLAG", "delimiter");
            C5964j.m2153e(id2, "missingDelimiterValue");
            int h = C0969e.m9844h(id2, "LIVE_VIDEO_FLAG", 0, false, 6);
            if (h != -1) {
                id2 = id2.substring(h + 15, id2.length());
                C5964j.m2154d(id2, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            disposable.mo1729c(mVar.m5335g(new HongXingLiveDetailRequest(str, id2)).m3723h(C4131k.f16415a).m3723h(new AbstractC5961d() { // from class: tencent.of.c
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoDetails cVar;
                    cVar = HXContentDetailWorker.m12586loadVideo$lambda1(HXContentDetailWorker.this, (HXLiveData) obj);
                    return cVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.of.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXContentDetailWorker.m12587loadVideo$lambda2(HXContentDetailWorker.this, (VideoDetails) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.of.j
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXContentDetailWorker.m12588loadVideo$lambda3(HXContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
            return;
        }
        CompositeDisposable disposable2 = getDisposable();
        HXApi mVar2 = HXApi.C4133a.f16419b;
        C5964j.m2155c(mVar2);
        disposable2.mo1729c(mVar2.m5333i(new HongXingDetailRequest(new Random().nextInt(99999999) + "", aVar.getId())).m3723h(C4124d.f16408a).m3723h(new AbstractC5961d() { // from class: tencent.of.f
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = HXContentDetailWorker.m12590loadVideo$lambda5(HXContentDetailWorker.this, (HXVideo) obj);
                return cVar;
            }
        }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.of.i
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                HXContentDetailWorker.m12591loadVideo$lambda6(HXContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.of.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                HXContentDetailWorker.m12592loadVideo$lambda7(HXContentDetailWorker.this, (Throwable) obj);
            }
        }, C6840a.f25595b, C6840a.f25596c));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(HXApi.f16417a);
        HXApi mVar = HXApi.C4133a.f16419b;
        if (mVar != null) {
            getDisposable().mo1729c(mVar.m5334h(new HXSearchRequest(str, String.valueOf(i), null, 4, null)).m3723h(C4127g.f16411a).m3723h(new AbstractC5961d() { // from class: tencent.of.e
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = HXContentDetailWorker.m12596search$lambda12$lambda9(HXContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.of.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXContentDetailWorker.m12593search$lambda12$lambda10(HXContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.of.l
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXContentDetailWorker.m12594search$lambda12$lambda11(HXContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
