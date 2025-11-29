package com.qq.ssw.v2.nidongde.xiangjiao.api;

import com.qq.ssw.v2.nidongde.xiangjiao.model.XJHotListModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoUrlResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.RandomKeywords;
import tencent.p362ks.Schedulers;
import tencent.p388ln.C3163a;
import tencent.p388ln.C3168f;
import tencent.p388ln.XJApi;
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
import tencent.p764xr.C6840a;

/* compiled from: XJContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.api.XJContentDetailWorker */
/* loaded from: classes.dex */
public final class XJContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XJContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final XJVideoUrlResponse m12731loadVideo$lambda0(XJResponse response) {
        C5964j.m2153e(response, "it");
        return (XJVideoUrlResponse) response.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12732loadVideo$lambda1(XJContentDetailWorker xJContentDetailWorker, IVideo aVar, XJVideoUrlResponse xJVideoUrlResponse) {
        C5964j.m2153e(xJContentDetailWorker, "this$0");
        C5964j.m2153e(aVar, "$video");
        C5964j.m2153e(xJVideoUrlResponse, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = xJContentDetailWorker.getServiceClassName();
        bVar.f17651a = aVar.getId();
        bVar.f17652b = aVar.getTitle();
        bVar.f17654d = xJVideoUrlResponse.getHttpurl();
        bVar.f17656f = aVar.mo4440q();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12733loadVideo$lambda2(XJContentDetailWorker xJContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(xJContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        xJContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12734loadVideo$lambda3(XJContentDetailWorker xJContentDetailWorker, Throwable th) {
        C5964j.m2153e(xJContentDetailWorker, "this$0");
        xJContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-5  reason: not valid java name */
    public static final List m12735search$lambda9$lambda5(XJResponse response) {
        C5964j.m2153e(response, "it");
        List<XJVideoModel> vodrows = ((XJHotListModel) response.getData()).getVodrows();
        ArrayList arrayList = new ArrayList();
        for (Object obj : vodrows) {
            if (!XJUtil.m3483C((XJVideoModel) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-6  reason: not valid java name */
    public static final VideoHome m12736search$lambda9$lambda6(XJContentDetailWorker xJContentDetailWorker, List list) {
        C5964j.m2153e(xJContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            XJVideoModel xJVideoModel = (XJVideoModel) it.next();
            Video bVar = new Video();
            bVar.f17655e = xJContentDetailWorker.getServiceClassName();
            bVar.f17651a = XJUtil.m3475c(xJVideoModel);
            bVar.f17652b = xJVideoModel.getTitle();
            bVar.f17653c = xJVideoModel.getCoverpic();
            bVar.f17656f = true ^ xJVideoModel.getTags().isEmpty() ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b();
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-7  reason: not valid java name */
    public static final void m12737search$lambda9$lambda7(XJContentDetailWorker xJContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(xJContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        xJContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-8  reason: not valid java name */
    public static final void m12738search$lambda9$lambda8(XJContentDetailWorker xJContentDetailWorker, Throwable th) {
        C5964j.m2153e(xJContentDetailWorker, "this$0");
        xJContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(final IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        XJApi.C3171a aVar2 = XJApi.f13512a;
        Objects.requireNonNull(aVar2);
        if (XJApi.C3171a.f13514b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        XJApi iVar = XJApi.C3171a.f13514b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        if (id.contains("LimitV01ttIP")) {
            id = id.substring(0, id.length() - 12);
        }
        C5964j.m2154d(id, "extractRealPlayUrl(video.id)");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            sb.append((int) ((Math.random() * 190) + 50));
            if (i != 3) {
                sb.append(".");
            }
        }
        String sb2 = sb.toString();
        C5964j.m2154d(sb2, "generateRandomIp()");
        disposable.mo1729c(iVar.m7131b(id, sb2).m3723h(C3168f.f13508a).m3723h(new AbstractC5961d() { // from class: tencent.ln.g
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = XJContentDetailWorker.m12732loadVideo$lambda1(XJContentDetailWorker.this, aVar, (XJVideoUrlResponse) obj);
                return cVar;
            }
        }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ln.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                XJContentDetailWorker.m12733loadVideo$lambda2(XJContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.ln.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                XJContentDetailWorker.m12734loadVideo$lambda3(XJContentDetailWorker.this, (Throwable) obj);
            }
        }, C6840a.f25595b, C6840a.f25596c));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(XJApi.f13512a);
        XJApi iVar = XJApi.C3171a.f13514b;
        if (iVar != null) {
            getDisposable().mo1729c(iVar.m7128e(String.valueOf(i), str).m3723h(C3163a.f13503a).m3723h(new AbstractC5961d() { // from class: tencent.ln.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = XJContentDetailWorker.m12736search$lambda9$lambda6(XJContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ln.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJContentDetailWorker.m12737search$lambda9$lambda7(XJContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.ln.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJContentDetailWorker.m12738search$lambda9$lambda8(XJContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
