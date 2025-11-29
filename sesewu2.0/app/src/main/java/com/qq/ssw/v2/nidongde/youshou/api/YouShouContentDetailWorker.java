package com.qq.ssw.v2.nidongde.youshou.api;

import android.net.Uri;

import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoDetail;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoDetailContent;
import java.util.Objects;
import tencent.p266hp.C2340c;
import tencent.p266hp.YouShouApi;
import tencent.p362ks.Schedulers;
import tencent.p421mp.YouShouGenerateRequestTokenUtil;
import tencent.p421mp.YouShouVideoExtractor;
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

/* compiled from: YouShouContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.YouShouContentDetailWorker */
/* loaded from: classes.dex */
public final class YouShouContentDetailWorker extends AbsContentDetailWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouShouContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final YouShouVideoDetailContent m12767loadVideo$lambda0(YouShouResponse youShouResponse) {
        C5964j.m2153e(youShouResponse, "it");
        return ((YouShouVideoDetail) youShouResponse.getData()).getVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12768loadVideo$lambda1(YouShouContentDetailWorker youShouContentDetailWorker, YouShouVideoDetailContent youShouVideoDetailContent) {
        C5964j.m2153e(youShouContentDetailWorker, "this$0");
        C5964j.m2153e(youShouVideoDetailContent, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = youShouContentDetailWorker.getServiceClassName();
        bVar.f17651a = youShouVideoDetailContent.getId();
        bVar.f17652b = youShouVideoDetailContent.getTitle();
        bVar.f17654d = Uri.parse(YouShouVideoExtractor.m6995a(youShouVideoDetailContent.getQuality_m())).getPath();
        bVar.f17656f = "";
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12769loadVideo$lambda2(YouShouContentDetailWorker youShouContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(youShouContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        youShouContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12770loadVideo$lambda3(YouShouContentDetailWorker youShouContentDetailWorker, Throwable th) {
        C5964j.m2153e(youShouContentDetailWorker, "this$0");
        youShouContentDetailWorker.fetchVideoDetailError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(YouShouApi.f10406a);
        YouShouApi eVar = YouShouApi.C2342a.f10408b;
        C5964j.m2155c(eVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        String a = YouShouGenerateRequestTokenUtil.m6996a();
        C5964j.m2154d(a, "generateRequestToken()");
        disposable.mo1729c(eVar.m8238b(a, id).m3712c(C2340c.f10404a).m3712c(new AbstractC5961d() { // from class: tencent.hp.b
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = YouShouContentDetailWorker.m12768loadVideo$lambda1(YouShouContentDetailWorker.this, (YouShouVideoDetailContent) obj);
                return cVar;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.hp.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YouShouContentDetailWorker.m12769loadVideo$lambda2(YouShouContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.hp.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YouShouContentDetailWorker.m12770loadVideo$lambda3(YouShouContentDetailWorker.this, (Throwable) obj);
            }
        }));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        searchError();
    }
}
