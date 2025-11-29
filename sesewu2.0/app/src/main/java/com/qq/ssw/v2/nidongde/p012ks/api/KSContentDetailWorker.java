package com.qq.ssw.v2.nidongde.p012ks.api;

import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideosResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p049at.C0969e;
import tencent.p127dc.C1543n;
import tencent.p226gg.C2155f;
import tencent.p226gg.C2156g;
import tencent.p226gg.KSApi;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.C3658h;
import tencent.p474og.KSHandler;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p554r3.IVideo;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: KSContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.KSContentDetailWorker */
/* loaded from: classes.dex */
public final class KSContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KSContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final KSVideo m12597loadVideo$lambda0(KSResponse kSResponse) {
        C5964j.m2153e(kSResponse, "it");
        return (KSVideo) kSResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12598loadVideo$lambda1(KSContentDetailWorker kSContentDetailWorker, KSVideo kSVideo) {
        C5964j.m2153e(kSContentDetailWorker, "this$0");
        C5964j.m2153e(kSVideo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = kSContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(kSVideo.getId());
        bVar.f17652b = kSVideo.getTitle();
        bVar.f17654d = kSVideo.getPlayURL();
        bVar.f17656f = kSVideo.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12599loadVideo$lambda2(KSContentDetailWorker kSContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(kSContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        kSContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12600loadVideo$lambda3(KSContentDetailWorker kSContentDetailWorker, Throwable th) {
        C5964j.m2153e(kSContentDetailWorker, "this$0");
        kSContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-4  reason: not valid java name */
    public static final List m12601search$lambda8$lambda4(KSResponse kSResponse) {
        C5964j.m2153e(kSResponse, "it");
        return ((KSVideosResponse) kSResponse.getData()).getList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-5  reason: not valid java name */
    public static final VideoHome m12602search$lambda8$lambda5(KSContentDetailWorker kSContentDetailWorker, List list) {
        C5964j.m2153e(kSContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            KSVideo kSVideo = (KSVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = kSContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(kSVideo.getId());
            bVar.f17652b = kSVideo.getTitle();
            bVar.f17653c = C5964j.m2149i("KS_IMG:", kSVideo.getThumbImg());
            bVar.f17656f = kSVideo.getKw();
            bVar.f17654d = kSVideo.getVideoUrl();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-6  reason: not valid java name */
    public static final void m12603search$lambda8$lambda6(KSContentDetailWorker kSContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(kSContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        kSContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-8$lambda-7  reason: not valid java name */
    public static final void m12604search$lambda8$lambda7(KSContentDetailWorker kSContentDetailWorker, Throwable th) {
        C5964j.m2153e(kSContentDetailWorker, "this$0");
        kSContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener() {
        if (AbstractApplicationC3661k.f15456o == null) {
            AbstractApplicationC3661k.f15456o = new C3658h();
        }
        return AbstractApplicationC3661k.f15456o;
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        String url = aVar.getUrl();
        C5964j.m2154d(url, "video.url");
        if (url.length() > 0) {
            VideoDetails cVar = new VideoDetails();
            cVar.f17659b = (Video) aVar;
            cVar.f17658a = true;
            fetchVideoDetailSuccess(cVar);
            return;
        }
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        C5964j.m2153e(id, "id");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bundle_id", C1543n.f7655e);
        jSONObject.put("new_player", C1543n.f7656f);
        jSONObject.put("oauth_type", "android");
        jSONObject.put("oauth_id", C1543n.f7652b);
        jSONObject.put("theme", "kslive");
        jSONObject.put("version", C1543n.f7653c);
        jSONObject.put("token", "");
        for (String str : C1543n.f7659i) {
            C5964j.m2154d(str, "crack_header");
            List p = C0969e.m9836p(str, new String[]{","}, false, 0, 6);
            jSONObject.put((String) p.get(0), p.get(1));
        }
        jSONObject.put("id", id);
        String encode = EncryptUtil.encode(jSONObject.toString());
        C5964j.m2154d(encode, "data");
        KSRequest kSRequest = new KSRequest(encode, 0L, false, 6, null);
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(KSApi.f9886a);
        KSApi iVar = KSApi.C2158a.f9888b;
        C5964j.m2155c(iVar);
        disposable.mo1729c(iVar.m8425d(C5964j.m2149i(C1543n.f7660j, "/api.php/api/mv/long"), kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C2156g.f9884a).m3712c(new AbstractC5961d() { // from class: tencent.gg.c
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar2;
                cVar2 = KSContentDetailWorker.m12598loadVideo$lambda1(KSContentDetailWorker.this, (KSVideo) obj);
                return cVar2;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.gg.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                KSContentDetailWorker.m12599loadVideo$lambda2(KSContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.gg.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                KSContentDetailWorker.m12600loadVideo$lambda3(KSContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        Single b;
        C5964j.m2153e(str, "keyWord");
        KSRequest d = KSHandler.m5329d(str, i);
        Objects.requireNonNull(KSApi.f9886a);
        KSApi iVar = KSApi.C2158a.f9888b;
        if (iVar != null) {
            CompositeDisposable disposable = getDisposable();
            b = iVar.m8427b(d.getTimestamp(), d.getData(), d.getSign(), (r12 & 8) != 0 ? "v1" : null);
            disposable.mo1729c(b.m3712c(C2155f.f9883a).m3712c(new AbstractC5961d() { // from class: tencent.gg.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = KSContentDetailWorker.m12602search$lambda8$lambda5(KSContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.gg.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KSContentDetailWorker.m12603search$lambda8$lambda6(KSContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.gg.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KSContentDetailWorker.m12604search$lambda8$lambda7(KSContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
