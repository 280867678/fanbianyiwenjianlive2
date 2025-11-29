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
import tencent.p444nh.LSJUtil;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.C3654d;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p537qh.C4626c;
import tencent.p537qh.C4628e;
import tencent.p537qh.C4630g;
import tencent.p537qh.LTApi;
import tencent.p542qm.EnumC4689a;
import tencent.p554r3.IVideo;
import tencent.p578rr.Observable;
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
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: LTContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.LTContentDetailWorker */
/* loaded from: classes.dex */
public final class LTContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    private final Observable<LTResponse<LTCommonVideosResponse>> internalBuildSearchRequest(String str, int i) {
        String d = LSJUtil.m6737w() ? LutubeHandler.f23749a.m1782d(str, i) : LutubeHandler.f23749a.m1781e(str, i);
        if (LSJUtil.m6737w()) {
            LutubeHandler bVar = LutubeHandler.f23749a;
            String str2 = LutubeHandler.f23750b.type == EnumC4689a.FuLaoWuMa_GuoNei.type ? "uncensored" : "censored";
            Objects.requireNonNull(LTApi.f18183a);
            LTApi rVar = LTApi.C4641a.f18185b;
            C5964j.m2155c(rVar);
            return rVar.m4515s(str2, str, d);
        }
        Objects.requireNonNull(LTApi.f18183a);
        LTApi rVar2 = LTApi.C4641a.f18185b;
        C5964j.m2155c(rVar2);
        return rVar2.m4529e(LutubeHandler.f23749a.m1779g(), d);
    }

    private final Observable<LTVideoDetail> internalBuildVideoDetailRequest(IVideo aVar) {
        LutubeHandler bVar = LutubeHandler.f23749a;
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        String f = bVar.m1780f(id);
        if (LSJUtil.m6737w()) {
            Objects.requireNonNull(LTApi.f18183a);
            LTApi rVar = LTApi.C4641a.f18185b;
            C5964j.m2155c(rVar);
            String id2 = aVar.getId();
            C5964j.m2154d(id2, "video.id");
            Observable h = rVar.m4520n(id2, f).m3723h(C4626c.f18168a);
            C5964j.m2154d(h, "{\n            LTApi.api!…e\n            }\n        }");
            return h;
        }
        Objects.requireNonNull(LTApi.f18183a);
        LTApi rVar2 = LTApi.C4641a.f18185b;
        C5964j.m2155c(rVar2);
        Observable h2 = rVar2.m4532b(bVar.m1779g(), f).m3723h(C4628e.f18170a);
        C5964j.m2154d(h2, "{\n            LTApi.api!…e\n            }\n        }");
        return h2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: internalBuildVideoDetailRequest$lambda-0  reason: not valid java name */
    public static final LTVideoDetail m12612internalBuildVideoDetailRequest$lambda0(LTResponse lTResponse) {
        C5964j.m2153e(lTResponse, "it");
        return (LTVideoDetail) lTResponse.getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: internalBuildVideoDetailRequest$lambda-1  reason: not valid java name */
    public static final LTVideoDetail m12613internalBuildVideoDetailRequest$lambda1(LTResponse lTResponse) {
        C5964j.m2153e(lTResponse, "it");
        return (LTVideoDetail) lTResponse.getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final VideoDetails m12614loadVideo$lambda2(LTContentDetailWorker lTContentDetailWorker, LTVideoDetail lTVideoDetail) {
        C5964j.m2153e(lTContentDetailWorker, "this$0");
        C5964j.m2153e(lTVideoDetail, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = lTContentDetailWorker.getServiceClassName();
        bVar.f17651a = lTVideoDetail.getVideo_id();
        bVar.f17652b = lTVideoDetail.getVideo_title();
        bVar.f17654d = lTVideoDetail.getVideoUrl();
        bVar.f17656f = lTVideoDetail.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12615loadVideo$lambda3(LTContentDetailWorker lTContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(lTContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        lTContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-4  reason: not valid java name */
    public static final void m12616loadVideo$lambda4(LTContentDetailWorker lTContentDetailWorker, Throwable th) {
        C5964j.m2153e(lTContentDetailWorker, "this$0");
        lTContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-6  reason: not valid java name */
    public static final List m12617search$lambda6(LTResponse lTResponse) {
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
    /* renamed from: search$lambda-7  reason: not valid java name */
    public static final VideoHome m12618search$lambda7(LTContentDetailWorker lTContentDetailWorker, List list) {
        C5964j.m2153e(lTContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LTVideoModel lTVideoModel = (LTVideoModel) it.next();
            Video bVar = new Video();
            bVar.f17655e = lTContentDetailWorker.getServiceClassName();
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
    /* renamed from: search$lambda-8  reason: not valid java name */
    public static final void m12619search$lambda8(LTContentDetailWorker lTContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(lTContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        lTContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9  reason: not valid java name */
    public static final void m12620search$lambda9(LTContentDetailWorker lTContentDetailWorker, Throwable th) {
        C5964j.m2153e(lTContentDetailWorker, "this$0");
        lTContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        if (AbstractApplicationC3661k.f15453l == null) {
            AbstractApplicationC3661k.f15453l = new C3654d();
        }
        return AbstractApplicationC3661k.f15453l;
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        Objects.requireNonNull(LTApi.f18183a);
        if (LTApi.C4641a.f18185b == null) {
            fetchVideoDetailError();
        } else {
            getDisposable().mo1729c(internalBuildVideoDetailRequest(aVar).m3723h(new AbstractC5961d() { // from class: tencent.qh.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoDetails cVar;
                    cVar = LTContentDetailWorker.m12614loadVideo$lambda2(LTContentDetailWorker.this, (LTVideoDetail) obj);
                    return cVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.qh.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTContentDetailWorker.m12615loadVideo$lambda3(LTContentDetailWorker.this, (VideoDetails) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.qh.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTContentDetailWorker.m12616loadVideo$lambda4(LTContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(LTApi.f18183a);
        if (LTApi.C4641a.f18185b != null) {
            getDisposable().mo1729c(internalBuildSearchRequest(str, i).m3723h(C4630g.f18172a).m3723h(new AbstractC5961d() { // from class: tencent.qh.f
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = LTContentDetailWorker.m12618search$lambda7(LTContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.qh.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTContentDetailWorker.m12619search$lambda8(LTContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.qh.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTContentDetailWorker.m12620search$lambda9(LTContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
