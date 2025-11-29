package com.qq.ssw.v2.nidongde.smt.api;

import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideoDetailResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p127dc.C1532h0;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p461o3.C3658h;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p542qm.EnumC4689a;
import tencent.p554r3.IVideo;
import tencent.p583s1.outline;
import tencent.p603sl.C5334b;
import tencent.p603sl.C5338f;
import tencent.p603sl.SMTApi;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: SMTContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.SMTContentDetailWorker */
/* loaded from: classes.dex */
public final class SMTContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SMTContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final VideoDetails m12696loadVideo$lambda0(SMTContentDetailWorker sMTContentDetailWorker, KSResponse kSResponse) {
        C5964j.m2153e(sMTContentDetailWorker, "this$0");
        C5964j.m2153e(kSResponse, "it");
        SMTVideo detail = ((SMTVideoDetailResponse) kSResponse.getData()).getDetail();
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = sMTContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(detail.getId());
        bVar.f17652b = detail.getTitle();
        bVar.f17654d = detail.getPlay_url();
        bVar.f17656f = String.valueOf(detail.getId());
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final void m12697loadVideo$lambda1(SMTContentDetailWorker sMTContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(sMTContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        sMTContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12698loadVideo$lambda2(SMTContentDetailWorker sMTContentDetailWorker, Throwable th) {
        C5964j.m2153e(sMTContentDetailWorker, "this$0");
        sMTContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-4  reason: not valid java name */
    public static final List m12699search$lambda4(KSResponse kSResponse) {
        C5964j.m2153e(kSResponse, "it");
        List<SMTVideo> list = ((SMTVideosResponse) kSResponse.getData()).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SMTVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-5  reason: not valid java name */
    public static final VideoHome m12700search$lambda5(List list) {
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SMTVideo sMTVideo = (SMTVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = EnumC4689a.SMT.serviceName;
            bVar.f17651a = String.valueOf(sMTVideo.getId());
            bVar.f17652b = sMTVideo.getTitle();
            bVar.f17653c = C5964j.m2149i("KS_IMG:", sMTVideo.getCover_thumb_full());
            bVar.f17656f = String.valueOf(sMTVideo.getId());
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-6  reason: not valid java name */
    public static final void m12701search$lambda6(SMTContentDetailWorker sMTContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(sMTContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        sMTContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-7  reason: not valid java name */
    public static final void m12702search$lambda7(SMTContentDetailWorker sMTContentDetailWorker, Throwable th) {
        C5964j.m2153e(sMTContentDetailWorker, "this$0");
        sMTContentDetailWorker.searchError();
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
        SMTApi.C5340a aVar2 = SMTApi.f20345a;
        Objects.requireNonNull(aVar2);
        if (SMTApi.C5340a.f20347b == null) {
            fetchVideoDetailError();
            return;
        }
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        C5964j.m2153e(id, "id");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bundle_id", C1532h0.f7590g);
        jSONObject.put("new_player", C1532h0.f7589f);
        jSONObject.put("oauth_type", "android");
        jSONObject.put("oauth_id", C1532h0.f7587d);
        jSONObject.put("version", C1532h0.f7586c);
        jSONObject.put("token", C1532h0.f7588e);
        jSONObject.put("app_flag", "av");
        jSONObject.put("id", id);
        String encode = EncryptUtil.encode(jSONObject.toString());
        C5964j.m2154d(encode, "data");
        KSRequest kSRequest = new KSRequest(encode, System.currentTimeMillis(), true);
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        SMTApi hVar = SMTApi.C5340a.f20347b;
        C5964j.m2155c(hVar);
        disposable.mo1729c(hVar.m3497e(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(new AbstractC5961d() { // from class: tencent.sl.g
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = SMTContentDetailWorker.m12696loadVideo$lambda0(SMTContentDetailWorker.this, (KSResponse) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.sl.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                SMTContentDetailWorker.m12697loadVideo$lambda1(SMTContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.sl.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                SMTContentDetailWorker.m12698loadVideo$lambda2(SMTContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        SMTApi.C5340a aVar = SMTApi.f20345a;
        Objects.requireNonNull(aVar);
        if (SMTApi.C5340a.f20347b == null) {
            searchError();
            return;
        }
        C5964j.m2153e(str, "id");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bundle_id", C1532h0.f7590g);
        jSONObject.put("new_player", C1532h0.f7589f);
        jSONObject.put("oauth_type", "android");
        jSONObject.put("oauth_id", C1532h0.f7587d);
        jSONObject.put("version", C1532h0.f7586c);
        jSONObject.put("token", C1532h0.f7588e);
        jSONObject.put("app_flag", "av");
        jSONObject.put("id", str);
        String encode = EncryptUtil.encode(jSONObject.toString());
        C5964j.m2154d(encode, "data");
        KSRequest kSRequest = new KSRequest(encode, System.currentTimeMillis(), true);
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar);
        SMTApi hVar = SMTApi.C5340a.f20347b;
        C5964j.m2155c(hVar);
        disposable.mo1729c(hVar.m3494h(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C5338f.f20343a).m3712c(C5334b.f20339a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.sl.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                SMTContentDetailWorker.m12701search$lambda6(SMTContentDetailWorker.this, (VideoHome) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.sl.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                SMTContentDetailWorker.m12702search$lambda7(SMTContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public boolean supportLoadMoreRecommendVideos() {
        return false;
    }
}
