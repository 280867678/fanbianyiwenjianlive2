package com.qq.ssw.v2.nidongde.yabo.api;

import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoSearchResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p127dc.C1566y0;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.C3660j;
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
import tencent.p730wo.C6273e;
import tencent.p730wo.C6274f;
import tencent.p730wo.YaBoApi;
import tencent.p730wo.YaBoYuLeConfig;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: YaBoContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.YaBoContentDetailWorker */
/* loaded from: classes.dex */
public final class YaBoContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YaBoContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final YaBoVideo m12743loadVideo$lambda0(YaBoResponse yaBoResponse) {
        C5964j.m2153e(yaBoResponse, "it");
        return (YaBoVideo) yaBoResponse.getResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12744loadVideo$lambda1(YaBoContentDetailWorker yaBoContentDetailWorker, YaBoVideo yaBoVideo) {
        C5964j.m2153e(yaBoContentDetailWorker, "this$0");
        C5964j.m2153e(yaBoVideo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = yaBoContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(yaBoVideo.getId());
        bVar.f17652b = yaBoVideo.getTitle();
        bVar.f17654d = yaBoVideo.getUrl();
        bVar.f17656f = yaBoVideo.getKw();
        bVar.m4735a(YaBoYuLeConfig.f23888b);
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12745loadVideo$lambda2(YaBoContentDetailWorker yaBoContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(yaBoContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        yaBoContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12746loadVideo$lambda3(YaBoContentDetailWorker yaBoContentDetailWorker, Throwable th) {
        C5964j.m2153e(yaBoContentDetailWorker, "this$0");
        yaBoContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12747search$lambda8$lambda4(YaBoResponse yaBoResponse) {
        C5964j.m2153e(yaBoResponse, "it");
        return ((YaBoSearchResponse) yaBoResponse.getResult()).getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12748search$lambda8$lambda5(YaBoContentDetailWorker yaBoContentDetailWorker, List list) {
        C5964j.m2153e(yaBoContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YaBoVideo yaBoVideo = (YaBoVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = yaBoContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(yaBoVideo.getId());
            bVar.f17652b = yaBoVideo.getTitle();
            bVar.f17653c = yaBoVideo.fetchYaBoImg();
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
    public static final void m12749search$lambda8$lambda6(YaBoContentDetailWorker yaBoContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(yaBoContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        yaBoContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12750search$lambda8$lambda7(YaBoContentDetailWorker yaBoContentDetailWorker, Throwable th) {
        C5964j.m2153e(yaBoContentDetailWorker, "this$0");
        yaBoContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        if (AbstractApplicationC3661k.f15457p == null) {
            AbstractApplicationC3661k.f15457p = new C3660j();
        }
        return AbstractApplicationC3661k.f15457p;
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        YaBoApi.C6277a aVar2 = YaBoApi.f23882a;
        Objects.requireNonNull(aVar2);
        if (YaBoApi.C6277a.f23884b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        YaBoApi iVar = YaBoApi.C6277a.f23884b;
        C5964j.m2155c(iVar);
        TreeMap<String, String> treeMap = YaBoYuLeConfig.f23888b;
        C5964j.m2154d(treeMap, "commonHeaders");
        String id = aVar.getId();
        String str = YaBoYuLeConfig.f23887a;
        StringBuilder sb = new StringBuilder();
        outline.m3602s0(sb, C1566y0.f7790a, "/api/v1/video/videoinfo?videoId=", id, "&jwt=");
        sb.append(C1566y0.f7796g);
        sb.append("&videoSpaceId=");
        sb.append(str);
        String sb2 = sb.toString();
        C5964j.m2154d(sb2, "buildDetailRequestUrl(vi…d, YaBoYuLeConfig.siteID)");
        disposable.mo1729c(iVar.m1753d(treeMap, sb2).m3712c(C6274f.f23879a).m3712c(new AbstractC5961d() { // from class: tencent.wo.b
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = YaBoContentDetailWorker.m12744loadVideo$lambda1(YaBoContentDetailWorker.this, (YaBoVideo) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wo.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YaBoContentDetailWorker.m12745loadVideo$lambda2(YaBoContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.wo.g
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YaBoContentDetailWorker.m12746loadVideo$lambda3(YaBoContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(YaBoApi.f23882a);
        YaBoApi iVar = YaBoApi.C6277a.f23884b;
        if (iVar != null) {
            CompositeDisposable disposable = getDisposable();
            TreeMap<String, String> treeMap = YaBoYuLeConfig.f23888b;
            C5964j.m2154d(treeMap, "commonHeaders");
            String valueOf = String.valueOf(i);
            String str2 = C1566y0.f7796g;
            C5964j.m2154d(str2, "JWT_TOKEN");
            String str3 = YaBoYuLeConfig.f23887a;
            C5964j.m2154d(str3, "siteID");
            disposable.mo1729c(iVar.m1755b(treeMap, str, valueOf, str2, str3).m3712c(C6273e.f23878a).m3712c(new AbstractC5961d() { // from class: tencent.wo.c
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = YaBoContentDetailWorker.m12748search$lambda8$lambda5(YaBoContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wo.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YaBoContentDetailWorker.m12749search$lambda8$lambda6(YaBoContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.wo.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YaBoContentDetailWorker.m12750search$lambda8$lambda7(YaBoContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
