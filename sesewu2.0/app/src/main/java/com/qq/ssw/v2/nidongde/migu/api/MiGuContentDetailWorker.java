package com.qq.ssw.v2.nidongde.migu.api;

import com.qq.ssw.v2.nidongde.migu.api.model.MiGuResponse;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVIdeo;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVideoDetail;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVideoDetailResponse;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p039aj.C0907a;
import tencent.p039aj.C0911e;
import tencent.p039aj.MiGuApi;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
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

/* compiled from: MiGuContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.api.MiGuContentDetailWorker */
/* loaded from: classes.dex */
public final class MiGuContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiGuContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final MiGuVideoDetail m12637loadVideo$lambda0(MiGuResponse miGuResponse) {
        C5964j.m2153e(miGuResponse, "it");
        return ((MiGuVideoDetailResponse) miGuResponse.getData().getInfo()).getDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12638loadVideo$lambda1(MiGuContentDetailWorker miGuContentDetailWorker, MiGuVideoDetail miGuVideoDetail) {
        C5964j.m2153e(miGuContentDetailWorker, "this$0");
        C5964j.m2153e(miGuVideoDetail, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = miGuContentDetailWorker.getServiceClassName();
        bVar.f17651a = miGuVideoDetail.getId();
        bVar.f17652b = miGuVideoDetail.getTitle();
        bVar.f17654d = miGuVideoDetail.getM3u8_url();
        bVar.f17656f = miGuVideoDetail.getId();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12639loadVideo$lambda2(MiGuContentDetailWorker miGuContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(miGuContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        miGuContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12640loadVideo$lambda3(MiGuContentDetailWorker miGuContentDetailWorker, Throwable th) {
        C5964j.m2153e(miGuContentDetailWorker, "this$0");
        miGuContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12641search$lambda8$lambda4(MiGuResponse miGuResponse) {
        C5964j.m2153e(miGuResponse, "it");
        return ((MiGuVideoDetailResponse) miGuResponse.getData().getInfo()).getRecommlist();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12642search$lambda8$lambda5(MiGuContentDetailWorker miGuContentDetailWorker, List list) {
        C5964j.m2153e(miGuContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MiGuVIdeo miGuVideo = (MiGuVIdeo) it.next();
            Video bVar = new Video();
            bVar.f17655e = miGuContentDetailWorker.getServiceClassName();
            bVar.f17651a = miGuVideo.getId().toString();
            bVar.f17652b = miGuVideo.getTitle();
            bVar.f17653c = miGuVideo.getFace_img();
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
    public static final void m12643search$lambda8$lambda6(MiGuContentDetailWorker miGuContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(miGuContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        miGuContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12644search$lambda8$lambda7(MiGuContentDetailWorker miGuContentDetailWorker, Throwable th) {
        C5964j.m2153e(miGuContentDetailWorker, "this$0");
        miGuContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        MiGuApi.C0915a aVar2 = MiGuApi.f5538a;
        Objects.requireNonNull(aVar2);
        if (MiGuApi.C0915a.f5540b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        MiGuApi iVar = MiGuApi.C0915a.f5540b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        disposable.mo1729c(LSJUtil.m6751i(iVar, null, null, null, null, id, null, null, UMErrorCode.E_UM_BE_CREATE_FAILED, null).m3712c(C0911e.f5534a).m3712c(new AbstractC5961d() { // from class: tencent.aj.g
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = MiGuContentDetailWorker.m12638loadVideo$lambda1(MiGuContentDetailWorker.this, (MiGuVideoDetail) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.aj.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                MiGuContentDetailWorker.m12639loadVideo$lambda2(MiGuContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.aj.f
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                MiGuContentDetailWorker.m12640loadVideo$lambda3(MiGuContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(MiGuApi.f5538a);
        MiGuApi iVar = MiGuApi.C0915a.f5540b;
        if (iVar != null) {
            getDisposable().mo1729c(LSJUtil.m6751i(iVar, null, null, null, null, str, null, null, UMErrorCode.E_UM_BE_CREATE_FAILED, null).m3712c(C0907a.f5530a).m3712c(new AbstractC5961d() { // from class: tencent.aj.c
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = MiGuContentDetailWorker.m12642search$lambda8$lambda5(MiGuContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.aj.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MiGuContentDetailWorker.m12643search$lambda8$lambda6(MiGuContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.aj.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MiGuContentDetailWorker.m12644search$lambda8$lambda7(MiGuContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public boolean supportLoadMoreRecommendVideos() {
        return false;
    }
}
