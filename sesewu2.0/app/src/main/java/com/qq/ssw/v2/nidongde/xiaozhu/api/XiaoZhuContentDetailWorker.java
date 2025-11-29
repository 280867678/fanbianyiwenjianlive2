package com.qq.ssw.v2.nidongde.xiaozhu.api;

import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelContentResponse;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1558u0;
import tencent.p203fo.C2031b;
import tencent.p203fo.XiaoZhuApi;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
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
import tencent.p764xr.C6840a;

/* compiled from: XiaoZhuContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.XiaoZhuContentDetailWorker */
/* loaded from: classes.dex */
public final class XiaoZhuContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiaoZhuContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
        XiaoZhuApi.C2034a aVar4 = XiaoZhuApi.f9366a;
        Objects.requireNonNull(aVar4);
        if (XiaoZhuApi.C2034a.f9368b == null) {
            String str2 = C1558u0.f7740b;
            C5964j.m2154d(str2, "BASE_URL");
            aVar4.m8540a(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-0  reason: not valid java name */
    public static final List m12739search$lambda4$lambda0(XiaoZhuChannelContentResponse xiaoZhuChannelContentResponse) {
        C5964j.m2153e(xiaoZhuChannelContentResponse, "it");
        return xiaoZhuChannelContentResponse.getVideos();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-1  reason: not valid java name */
    public static final VideoHome m12740search$lambda4$lambda1(XiaoZhuContentDetailWorker xiaoZhuContentDetailWorker, List list) {
        C5964j.m2153e(xiaoZhuContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            XiaoZhuVideo xiaoZhuVideo = (XiaoZhuVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = xiaoZhuContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(xiaoZhuVideo.getId());
            bVar.f17652b = xiaoZhuVideo.getTitle();
            bVar.f17653c = xiaoZhuVideo.getImgUrl_4_3();
            bVar.f17656f = (xiaoZhuVideo.getTags() == null || !(true ^ xiaoZhuVideo.getTags().isEmpty())) ? "" : xiaoZhuVideo.getTags().get(0).getName();
            bVar.f17654d = C5964j.m2149i(C1558u0.f7741c, xiaoZhuVideo.getUploadedPath());
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-2  reason: not valid java name */
    public static final void m12741search$lambda4$lambda2(XiaoZhuContentDetailWorker xiaoZhuContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(xiaoZhuContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        xiaoZhuContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4$lambda-3  reason: not valid java name */
    public static final void m12742search$lambda4$lambda3(XiaoZhuContentDetailWorker xiaoZhuContentDetailWorker, Throwable th) {
        C5964j.m2153e(xiaoZhuContentDetailWorker, "this$0");
        xiaoZhuContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        VideoDetails cVar = new VideoDetails();
        Video bVar = (Video) aVar;
        String str = C1558u0.f7740b;
        bVar.m4735a(C4211b.m5263h(new Tuples("Origin", str), new Tuples("Referer", str), new Tuples("pv", C1558u0.f7743e)));
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        fetchVideoDetailSuccess(cVar);
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(XiaoZhuApi.f9366a);
        XiaoZhuApi eVar = XiaoZhuApi.C2034a.f9368b;
        if (eVar != null) {
            getDisposable().mo1729c(eVar.m8541f((i - 1) * 10, (i * 10) - 1, "valid", str).m3723h(C2031b.f9363a).m3723h(new AbstractC5961d() { // from class: tencent.fo.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = XiaoZhuContentDetailWorker.m12740search$lambda4$lambda1(XiaoZhuContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.fo.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiaoZhuContentDetailWorker.m12741search$lambda4$lambda2(XiaoZhuContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.fo.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiaoZhuContentDetailWorker.m12742search$lambda4$lambda3(XiaoZhuContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
