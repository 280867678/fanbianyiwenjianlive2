package com.qq.ssw.v2.nidongde.yaojing.api;

import com.qq.ssw.v2.nidongde.yaojing.api.response.YJGuessResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJVideo;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJVideoDetailResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p792yo.C7071b;
import tencent.p792yo.C7076g;
import tencent.p792yo.YJApi;

/* compiled from: YJContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.YJContentDetailWorker */
/* loaded from: classes.dex */
public final class YJContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YJContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final YJVideoDetailResponse m12751loadVideo$lambda0(YJResponse yJResponse) {
        C5964j.m2153e(yJResponse, "it");
        return (YJVideoDetailResponse) yJResponse.getExt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12752loadVideo$lambda1(YJContentDetailWorker yJContentDetailWorker, YJVideoDetailResponse yJVideoDetailResponse) {
        C5964j.m2153e(yJContentDetailWorker, "this$0");
        C5964j.m2153e(yJVideoDetailResponse, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = yJContentDetailWorker.getServiceClassName();
        bVar.f17651a = yJVideoDetailResponse.getId();
        bVar.f17652b = yJVideoDetailResponse.getTitle();
        bVar.f17654d = yJVideoDetailResponse.getPlayUrls().get(0).getUrl();
        bVar.f17656f = yJVideoDetailResponse.getId();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12753loadVideo$lambda2(YJContentDetailWorker yJContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(yJContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        yJContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12754loadVideo$lambda3(YJContentDetailWorker yJContentDetailWorker, Throwable th) {
        C5964j.m2153e(yJContentDetailWorker, "this$0");
        yJContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12755search$lambda8$lambda4(YJResponse yJResponse) {
        C5964j.m2153e(yJResponse, "it");
        return ((YJGuessResponse) yJResponse.getExt()).getVodList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12756search$lambda8$lambda5(YJContentDetailWorker yJContentDetailWorker, List list) {
        C5964j.m2153e(yJContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YJVideo yJVideo = (YJVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = yJContentDetailWorker.getServiceClassName();
            bVar.f17651a = yJVideo.getParam();
            bVar.f17652b = yJVideo.getTitle();
            bVar.f17653c = yJVideo.getCover();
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
    public static final void m12757search$lambda8$lambda6(YJContentDetailWorker yJContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(yJContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        yJContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12758search$lambda8$lambda7(YJContentDetailWorker yJContentDetailWorker, Throwable th) {
        C5964j.m2153e(yJContentDetailWorker, "this$0");
        yJContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(YJApi.f26635a);
        YJApi iVar = YJApi.C7078a.f26637b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        TreeMap treeMap = new TreeMap();
        XJUtil.m3474d(treeMap);
        C5964j.m2154d(treeMap, "buildRequestParam(TreeMap())");
        disposable.mo1729c(iVar.m498b(id, treeMap).m3712c(C7076g.f26633a).m3712c(new AbstractC5961d() { // from class: tencent.yo.c
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = YJContentDetailWorker.m12752loadVideo$lambda1(YJContentDetailWorker.this, (YJVideoDetailResponse) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yo.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YJContentDetailWorker.m12753loadVideo$lambda2(YJContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.yo.h
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YJContentDetailWorker.m12754loadVideo$lambda3(YJContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        TreeMap treeMap = new TreeMap();
        treeMap.put("page", String.valueOf(i));
        treeMap.put("type", "vod");
        XJUtil.m3474d(treeMap);
        Objects.requireNonNull(YJApi.f26635a);
        YJApi iVar = YJApi.C7078a.f26637b;
        if (iVar != null) {
            CompositeDisposable disposable = getDisposable();
            C5964j.m2154d(treeMap, "param");
            disposable.mo1729c(iVar.m495f(treeMap).m3712c(C7071b.f26628a).m3712c(new AbstractC5961d() { // from class: tencent.yo.e
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = YJContentDetailWorker.m12756search$lambda8$lambda5(YJContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yo.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YJContentDetailWorker.m12757search$lambda8$lambda6(YJContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.yo.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YJContentDetailWorker.m12758search$lambda8$lambda7(YJContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
