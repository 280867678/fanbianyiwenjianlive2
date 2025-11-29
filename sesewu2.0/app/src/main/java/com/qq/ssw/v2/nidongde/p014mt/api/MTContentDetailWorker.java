package com.qq.ssw.v2.nidongde.p014mt.api;

import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2Video;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2VideoListResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1555t;
import tencent.p291ij.C2454a;
import tencent.p291ij.MTApi;
import tencent.p362ks.Schedulers;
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

/* compiled from: MTContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.api.MTContentDetailWorker */
/* loaded from: classes.dex */
public final class MTContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-0  reason: not valid java name */
    public static final List m12645search$lambda4$lambda0(MTV2VideoListResponse mTV2VideoListResponse) {
        C5964j.m2153e(mTV2VideoListResponse, "it");
        return mTV2VideoListResponse.getList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-1  reason: not valid java name */
    public static final VideoHome m12646search$lambda4$lambda1(MTContentDetailWorker mTContentDetailWorker, List list) {
        C5964j.m2153e(mTContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MTV2Video mTV2Video = (MTV2Video) it.next();
            Video bVar = new Video();
            bVar.f17655e = mTContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(mTV2Video.getVoid_id());
            bVar.f17652b = mTV2Video.getVod_name();
            bVar.f17653c = mTV2Video.getVod_pic();
            bVar.f17656f = mTV2Video.getKw();
            bVar.f17654d = mTV2Video.getVod_play_url();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-2  reason: not valid java name */
    public static final void m12647search$lambda4$lambda2(MTContentDetailWorker mTContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(mTContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        mTContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-3  reason: not valid java name */
    public static final void m12648search$lambda4$lambda3(MTContentDetailWorker mTContentDetailWorker, Throwable th) {
        C5964j.m2153e(mTContentDetailWorker, "this$0");
        mTContentDetailWorker.searchError();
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
        StringBuilder sb = new StringBuilder();
        outline.m3602s0(sb, C1555t.f7718a, "/api.php//provide/vod/search/?ac=detail&wd=", str, "&pg=");
        sb.append(i);
        String sb2 = sb.toString();
        Objects.requireNonNull(MTApi.f10918a);
        MTApi eVar = MTApi.C2458a.f10920b;
        if (eVar != null) {
            getDisposable().mo1729c(eVar.m8108a(sb2).m3712c(C2454a.f10914a).m3712c(new AbstractC5961d() { // from class: tencent.ij.c
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = MTContentDetailWorker.m12646search$lambda4$lambda1(MTContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ij.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MTContentDetailWorker.m12647search$lambda4$lambda2(MTContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.ij.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MTContentDetailWorker.m12648search$lambda4$lambda3(MTContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
