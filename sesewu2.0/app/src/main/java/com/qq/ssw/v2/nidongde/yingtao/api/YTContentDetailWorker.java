package com.qq.ssw.v2.nidongde.yingtao.api;

import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import tencent.p108cp.C1427f;
import tencent.p108cp.C1428g;
import tencent.p108cp.YTApi;
import tencent.p127dc.C1564x0;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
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

/* compiled from: YTContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.api.YTContentDetailWorker */
/* loaded from: classes.dex */
public final class YTContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YTContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final YTVideo m12759loadVideo$lambda0(YTResponse yTResponse) {
        C5964j.m2153e(yTResponse, "it");
        return (YTVideo) yTResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12760loadVideo$lambda1(YTContentDetailWorker yTContentDetailWorker, YTVideo yTVideo) {
        C5964j.m2153e(yTContentDetailWorker, "this$0");
        C5964j.m2153e(yTVideo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = yTContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(yTVideo.getId());
        bVar.f17652b = yTVideo.getTitle();
        bVar.f17654d = yTVideo.getPlayUrl();
        bVar.f17656f = yTVideo.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12761loadVideo$lambda2(YTContentDetailWorker yTContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(yTContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        yTContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12762loadVideo$lambda3(YTContentDetailWorker yTContentDetailWorker, Throwable th) {
        C5964j.m2153e(yTContentDetailWorker, "this$0");
        yTContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12763search$lambda8$lambda4(YTResponse yTResponse) {
        C5964j.m2153e(yTResponse, "it");
        return (List) yTResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12764search$lambda8$lambda5(YTContentDetailWorker yTContentDetailWorker, List list) {
        C5964j.m2153e(yTContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YTVideo yTVideo = (YTVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = yTContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(yTVideo.getId());
            bVar.f17652b = yTVideo.getTitle();
            bVar.f17653c = yTVideo.getImg();
            bVar.f17656f = "";
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        C5964j.m2153e(arrayList, "<this>");
        if (!arrayList.isEmpty()) {
            arrayList.remove(C4211b.m5268c(arrayList));
            dVar.m4734a(arrayList);
            dVar.f17660a = true;
            return dVar;
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-6  reason: not valid java name */
    public static final void m12765search$lambda8$lambda6(YTContentDetailWorker yTContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(yTContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        yTContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12766search$lambda8$lambda7(YTContentDetailWorker yTContentDetailWorker, Throwable th) {
        C5964j.m2153e(yTContentDetailWorker, "this$0");
        yTContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        YTApi.C1430a aVar2 = YTApi.f7026a;
        Objects.requireNonNull(aVar2);
        if (YTApi.C1430a.f7028b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        YTApi iVar = YTApi.C1430a.f7028b;
        C5964j.m2155c(iVar);
        String str = aVar.getId().toString();
        C5964j.m2154d("android", "XX_DEVICE_TYPE");
        String str2 = C1564x0.f7782g;
        C5964j.m2154d(str2, "DEVICE_TOKEN");
        disposable.mo1729c(iVar.m9334a(str, "android", str2).m3712c(C1428g.f7024a).m3712c(new AbstractC5961d() { // from class: tencent.cp.h
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = YTContentDetailWorker.m12760loadVideo$lambda1(YTContentDetailWorker.this, (YTVideo) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.cp.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YTContentDetailWorker.m12761loadVideo$lambda2(YTContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.cp.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YTContentDetailWorker.m12762loadVideo$lambda3(YTContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(YTApi.f7026a);
        YTApi iVar = YTApi.C1430a.f7028b;
        if (iVar != null) {
            getDisposable().mo1729c(XJUtil.m3457u(iVar, null, null, str, null, null, null, null, String.valueOf(i), null, null, 891, null).m3712c(C1427f.f7023a).m3712c(new AbstractC5961d() { // from class: tencent.cp.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = YTContentDetailWorker.m12764search$lambda8$lambda5(YTContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.cp.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YTContentDetailWorker.m12765search$lambda8$lambda6(YTContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.cp.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YTContentDetailWorker.m12766search$lambda8$lambda7(YTContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
