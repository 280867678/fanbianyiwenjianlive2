package com.qq.ssw.v2.nidongde.maomi.api;

import com.qq.ssw.v2.nidongde.maomi.model.MMResponse;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideoDetailResponse;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDetailRequest;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Objects;
import tencent.p127dc.C1529g;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p538qi.C4644b;
import tencent.p538qi.MMApi;
import tencent.p542qm.EnumC4689a;
import tencent.p554r3.IVideo;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* compiled from: MMContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.api.MMContentDetailWorker */
/* loaded from: classes.dex */
public final class MMContentDetailWorker extends AbsContentDetailWorker {
    private AbsContentDetailWorker searchWorker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        super(str, aVar, aVar2, aVar3);
        outline.m3614m0(str, "serviceClassName", aVar, "disposable", aVar2, "videoDetailCB", aVar3, "searchCB");
        try {
            String a = C1529g.m9083a();
            C5964j.m2154d(a, "getSearchEngine()");
            this.searchWorker = inject(a, aVar, aVar2, aVar3);
        } catch (Exception unused) {
        }
    }

    private final AbsContentDetailWorker inject(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        Class<?> cls = Class.forName(EnumC4689a.m4488f(str).contendDetailWorkerName);
        C5964j.m2154d(cls, "forName(workerClassName)");
        Constructor<?> constructor = cls.getConstructor((Class[]) Arrays.copyOf(new Class[]{String.class, CompositeDisposable.class, RefreshCallback.class, RefreshCallback.class}, 4));
        C5964j.m2154d(constructor, "clazz.getConstructor(*paramsType)");
        Object newInstance = constructor.newInstance(Arrays.copyOf(new Object[]{str, aVar, aVar2, aVar3}, 4));
        Objects.requireNonNull(newInstance, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.videoplay.video_detail_worker.AbsContentDetailWorker");
        return (AbsContentDetailWorker) newInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-0  reason: not valid java name */
    public static final MMVideoDetailResponse m12633loadVideo$lambda0(MMResponse mMResponse) {
        C5964j.m2153e(mMResponse, "it");
        return (MMVideoDetailResponse) mMResponse.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final VideoDetails m12634loadVideo$lambda1(MMContentDetailWorker mMContentDetailWorker, MMVideoDetailResponse mMVideoDetailResponse) {
        C5964j.m2153e(mMContentDetailWorker, "this$0");
        C5964j.m2153e(mMVideoDetailResponse, "it");
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = mMContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(mMVideoDetailResponse.getId());
        bVar.f17652b = mMVideoDetailResponse.getName();
        bVar.f17654d = mMVideoDetailResponse.getUrl();
        bVar.f17656f = mMVideoDetailResponse.getKw();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12635loadVideo$lambda2(MMContentDetailWorker mMContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(mMContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        mMContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-3  reason: not valid java name */
    public static final void m12636loadVideo$lambda3(MMContentDetailWorker mMContentDetailWorker, Throwable th) {
        C5964j.m2153e(mMContentDetailWorker, "this$0");
        mMContentDetailWorker.fetchVideoDetailError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        C5964j.m2153e(aVar, "video");
        if (!C5964j.m2157a(aVar.mo4439u(), getServiceClassName())) {
            AbsContentDetailWorker aVar2 = this.searchWorker;
            if (aVar2 != null) {
                aVar2.loadVideo(aVar);
                return;
            }
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(MMApi.f18193a);
        MMApi eVar = MMApi.C4647a.f18195b;
        C5964j.m2155c(eVar);
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        String s = OkHttpUtils.m3776s(GsonUtil.m2229c(new MaoMiDetailRequest(id)));
        C5964j.m2154d(s, "encrypt(GsonUtil.toJson(…DetailRequest(video.id)))");
        disposable.mo1729c(eVar.m4512b(s).m3723h(C4644b.f18190a).m3723h(new AbstractC5961d() { // from class: tencent.qi.a
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar;
                cVar = MMContentDetailWorker.m12634loadVideo$lambda1(MMContentDetailWorker.this, (MMVideoDetailResponse) obj);
                return cVar;
            }
        }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.qi.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                MMContentDetailWorker.m12635loadVideo$lambda2(MMContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.qi.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                MMContentDetailWorker.m12636loadVideo$lambda3(MMContentDetailWorker.this, (Throwable) obj);
            }
        }, C6840a.f25595b, C6840a.f25596c));
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void search(int i, String str) {
        C5964j.m2153e(str, "keyWord");
        AbsContentDetailWorker aVar = this.searchWorker;
        if (aVar == null) {
            searchError();
            return;
        }
        C5964j.m2155c(aVar);
        aVar.search(i, str);
    }
}
