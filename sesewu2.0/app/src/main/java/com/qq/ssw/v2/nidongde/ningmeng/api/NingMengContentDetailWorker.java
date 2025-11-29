package com.qq.ssw.v2.nidongde.ningmeng.api;

import android.util.Base64;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRelevantVideoRequest;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMVideoDetailRequest;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetail;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetailInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p362ks.Schedulers;
import tencent.p415mj.C3260a;
import tencent.p415mj.C3264e;
import tencent.p415mj.NingMengApi;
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

/* compiled from: NingMengContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.NingMengContentDetailWorker */
/* loaded from: classes.dex */
public final class NingMengContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NingMengContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final NingMengVideoDetailInfo m12649loadVideo$lambda0(NMResponse nMResponse) {
        C5964j.m2153e(nMResponse, "it");
        return ((NingMengVideoDetail) nMResponse.getData()).getVideoInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12650loadVideo$lambda1(NingMengContentDetailWorker ningMengContentDetailWorker, NingMengVideoDetailInfo ningMengVideoDetailInfo) {
        C5964j.m2153e(ningMengContentDetailWorker, "this$0");
        C5964j.m2153e(ningMengVideoDetailInfo, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = ningMengContentDetailWorker.getServiceClassName();
        bVar.f17651a = ningMengVideoDetailInfo.getVId();
        bVar.f17652b = ningMengVideoDetailInfo.getVTitle();
        String str = "";
        try {
            byte[] decode = Base64.decode(ningMengVideoDetailInfo.getPlayUrl(), 0);
            SecretKeySpec secretKeySpec = new SecretKeySpec("F3Fsdf1CMU5ysX8A".getBytes("UTF-8"), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec("A-16-Byte-String".getBytes("UTF-8"));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            str = Pattern.compile("\\s*|\t|\r|\n").matcher(new String(cipher.doFinal(decode), "UTF-8")).replaceAll(str);
        } catch (Exception unused) {
        }
        bVar.f17654d = str;
        bVar.f17656f = ningMengVideoDetailInfo.getVId();
        bVar.m4735a(C4211b.m5263h(new Tuples("User-Agent", "okhttp/3.12.0")));
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12651loadVideo$lambda2(NingMengContentDetailWorker ningMengContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(ningMengContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        ningMengContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12652loadVideo$lambda3(NingMengContentDetailWorker ningMengContentDetailWorker, Throwable th) {
        C5964j.m2153e(ningMengContentDetailWorker, "this$0");
        ningMengContentDetailWorker.fetchVideoDetailError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-5  reason: not valid java name */
    public static final List m12653search$lambda9$lambda5(NMResponse nMResponse) {
        C5964j.m2153e(nMResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) nMResponse.getData()) {
            if (((NingMengVideo) obj).getId() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-6  reason: not valid java name */
    public static final VideoHome m12654search$lambda9$lambda6(NingMengContentDetailWorker ningMengContentDetailWorker, List list) {
        C5964j.m2153e(ningMengContentDetailWorker, "this$0");
        C5964j.m2153e(list, "it");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NingMengVideo ningMengVideo = (NingMengVideo) it.next();
            Video bVar = new Video();
            bVar.f17655e = ningMengContentDetailWorker.getServiceClassName();
            bVar.f17651a = String.valueOf(ningMengVideo.getId());
            bVar.f17652b = ningMengVideo.getTitle();
            bVar.f17653c = ningMengVideo.getCover();
            bVar.f17656f = "";
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-7  reason: not valid java name */
    public static final void m12655search$lambda9$lambda7(NingMengContentDetailWorker ningMengContentDetailWorker, VideoHome dVar) {
        C5964j.m2153e(ningMengContentDetailWorker, "this$0");
        C5964j.m2154d(dVar, "it");
        ningMengContentDetailWorker.searchSuccess(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: search$lambda-9$lambda-8  reason: not valid java name */
    public static final void m12656search$lambda9$lambda8(NingMengContentDetailWorker ningMengContentDetailWorker, Throwable th) {
        C5964j.m2153e(ningMengContentDetailWorker, "this$0");
        ningMengContentDetailWorker.searchError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        NingMengApi.C3268a aVar2 = NingMengApi.f13895a;
        Objects.requireNonNull(aVar2);
        if (NingMengApi.C3268a.f13897b == null) {
            fetchVideoDetailError();
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(aVar2);
        NingMengApi iVar = NingMengApi.C3268a.f13897b;
        C5964j.m2155c(iVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        disposable.mo1729c(iVar.m7016c(new NMVideoDetailRequest(id)).m3712c(C3264e.f13891a).m3712c(new AbstractC5961d() { // from class: tencent.mj.f
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = NingMengContentDetailWorker.m12650loadVideo$lambda1(NingMengContentDetailWorker.this, (NingMengVideoDetailInfo) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.mj.h
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                NingMengContentDetailWorker.m12651loadVideo$lambda2(NingMengContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.mj.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                NingMengContentDetailWorker.m12652loadVideo$lambda3(NingMengContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        Objects.requireNonNull(NingMengApi.f13895a);
        NingMengApi iVar = NingMengApi.C3268a.f13897b;
        if (iVar != null) {
            getDisposable().mo1729c(iVar.m7013f(new NMRelevantVideoRequest(str, i, 6)).m3712c(C3260a.f13887a).m3712c(new AbstractC5961d() { // from class: tencent.mj.g
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    VideoHome dVar;
                    dVar = NingMengContentDetailWorker.m12654search$lambda9$lambda6(NingMengContentDetailWorker.this, (List) obj);
                    return dVar;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.mj.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NingMengContentDetailWorker.m12655search$lambda9$lambda7(NingMengContentDetailWorker.this, (VideoHome) obj);
                }
            }, new AbstractC5960c() { // from class: tencent.mj.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NingMengContentDetailWorker.m12656search$lambda9$lambda8(NingMengContentDetailWorker.this, (Throwable) obj);
                }
            }));
        }
    }
}
