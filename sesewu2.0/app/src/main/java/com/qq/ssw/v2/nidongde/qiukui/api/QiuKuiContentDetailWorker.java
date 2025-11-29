package com.qq.ssw.v2.nidongde.qiukui.api;

import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p071bk.C1096a;
import tencent.p071bk.C1100e;
import tencent.p071bk.QiuKuiApi;
import tencent.p127dc.C1527f;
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
import tencent.p764xr.C6840a;

/* compiled from: QiuKuiContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.QiuKuiContentDetailWorker */
/* loaded from: classes.dex */
public final class QiuKuiContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiuKuiContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
        QiuKuiApi.C1104a aVar4 = QiuKuiApi.f6088a;
        Objects.requireNonNull(aVar4);
        if (QiuKuiApi.C1104a.f6090b == null) {
            String str2 = C1527f.f7568a;
            C5964j.m2154d(str2, "API_URL");
            aVar4.m9657a(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final QiuKuiVideo m12665loadVideo$lambda0(QiuKuiResponse qiuKuiResponse) {
        C5964j.m2153e(qiuKuiResponse, "it");
        return (QiuKuiVideo) qiuKuiResponse.getRescont();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12666loadVideo$lambda1(QiuKuiContentDetailWorker qiuKuiContentDetailWorker, QiuKuiVideo qiuKuiVideo) {
        C5964j.m2153e(qiuKuiContentDetailWorker, "this$0");
        C5964j.m2153e(qiuKuiVideo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = qiuKuiContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(qiuKuiVideo.getId());
        bVar.f17652b = qiuKuiVideo.getTitle();
        bVar.f17654d = qiuKuiVideo.getVideopath();
        bVar.f17656f = qiuKuiVideo.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12667loadVideo$lambda2(QiuKuiContentDetailWorker qiuKuiContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(qiuKuiContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        qiuKuiContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12668loadVideo$lambda3(QiuKuiContentDetailWorker qiuKuiContentDetailWorker, Throwable th) {
        C5964j.m2153e(qiuKuiContentDetailWorker, "this$0");
        qiuKuiContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12669search$lambda8$lambda4(QiuKuiResponse qiuKuiResponse) {
        C5964j.m2153e(qiuKuiResponse, "it");
        return ((QiuKuiTuiJianResponse) qiuKuiResponse.getRescont()).getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12670search$lambda8$lambda5(QiuKuiContentDetailWorker qiuKuiContentDetailWorker, List list) {
        C5964j.m2153e(qiuKuiContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QiuKuiVideo qiuKuiVideo = (QiuKuiVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = qiuKuiContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(qiuKuiVideo.getId());
            bVar.f17652b = qiuKuiVideo.getTitle();
            String url = qiuKuiVideo.getCoverbase64() == null ? "" : qiuKuiVideo.getCoverbase64().getUrl();
            C5964j.m2153e(url, "imageUrl");
            String str = "BL210526:" + url;
            C5964j.m2154d(str, "pack(imageUrl)");
            bVar.f17653c = str;
            bVar.f17656f = qiuKuiVideo.getKw();
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-6  reason: not valid java name */
    public static final void m12671search$lambda8$lambda6(QiuKuiContentDetailWorker qiuKuiContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(qiuKuiContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        qiuKuiContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12672search$lambda8$lambda7(QiuKuiContentDetailWorker qiuKuiContentDetailWorker, Throwable th) {
        C5964j.m2153e(qiuKuiContentDetailWorker, "this$0");
        qiuKuiContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(QiuKuiApi.f6088a);
        QiuKuiApi iVar = QiuKuiApi.C1104a.f6090b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        String x = XJUtil.m3454x(16);
        StringBuilder sb = new StringBuilder();
        outline.m3602s0(sb, C1527f.f7568a, "/api/videoplay/", id, "?&uuid=");
        sb.append(x);
        sb.append("&device=");
        sb.append("0");
        String sb2 = sb.toString();
        C5964j.m2154d(sb2, "buildDetailRequest(\n    …    \"0\"\n                )");
        disposable.mo1729c(iVar.m9663b(sb2).m3723h(C1100e.f6084a).m3723h(new AbstractC5961d() { // from class: tencent.bk.g
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = QiuKuiContentDetailWorker.m12666loadVideo$lambda1(QiuKuiContentDetailWorker.this, (QiuKuiVideo) obj);
                return cVar;
            }
        }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.bk.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                QiuKuiContentDetailWorker.m12667loadVideo$lambda2(QiuKuiContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.bk.f
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                QiuKuiContentDetailWorker.m12668loadVideo$lambda3(QiuKuiContentDetailWorker.this, (Throwable) obj);
            }
        }, C6840a.f25595b, C6840a.f25596c));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(QiuKuiApi.f6088a);
        QiuKuiApi iVar = QiuKuiApi.C1104a.f6090b;
        if (iVar != null) {
            getDisposable().mo1729c(iVar.m9660e(i, str).m3723h(C1096a.f6080a).m3723h(new AbstractC5961d() { // from class: tencent.bk.b
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = QiuKuiContentDetailWorker.m12670search$lambda8$lambda5(QiuKuiContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.bk.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiuKuiContentDetailWorker.m12671search$lambda8$lambda6(QiuKuiContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.bk.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiuKuiContentDetailWorker.m12672search$lambda8$lambda7(QiuKuiContentDetailWorker.this, (Throwable) obj);
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
