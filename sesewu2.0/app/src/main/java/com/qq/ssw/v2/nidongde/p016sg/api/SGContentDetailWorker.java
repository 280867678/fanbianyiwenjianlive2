package com.qq.ssw.v2.nidongde.p016sg.api;

import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoDetail;
import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoDetailResponse;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1517b0;
import tencent.p127dc.C1529g;
import tencent.p127dc.C1530g0;
import tencent.p127dc.C1550q0;
import tencent.p127dc.C1562w0;
import tencent.p127dc.RandomKeywords;
import tencent.p231gl.SGApi;
import tencent.p362ks.Schedulers;
import tencent.p417ml.SGHandler;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p542qm.EnumC4689a;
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

/* compiled from: SGContentDetailWorker.kt */
/* renamed from: com.qq.ssw.v2.nidongde.sg.api.SGContentDetailWorker */
/* loaded from: classes.dex */
public final class SGContentDetailWorker extends AbsContentDetailWorker {
    private AbsContentDetailWorker searchWorker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SGContentDetailWorker(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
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
    public static final VideoDetails m12689loadVideo$lambda0(SGContentDetailWorker sGContentDetailWorker, SGVideoDetailResponse sGVideoDetailResponse) {
        C5964j.m2153e(sGContentDetailWorker, "this$0");
        C5964j.m2153e(sGVideoDetailResponse, "it");
        SGVideoDetail rescont = sGVideoDetailResponse.getRescont();
        int component1 = rescont.component1();
        String component2 = rescont.component2();
        String component3 = rescont.component3();
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = sGContentDetailWorker.getServiceClassName();
        bVar.f17651a = String.valueOf(component1);
        bVar.f17652b = component2;
        bVar.f17654d = component3;
        bVar.f17656f = RandomKeywords.m9084c();
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-1  reason: not valid java name */
    public static final void m12690loadVideo$lambda1(SGContentDetailWorker sGContentDetailWorker, VideoDetails cVar) {
        C5964j.m2153e(sGContentDetailWorker, "this$0");
        C5964j.m2154d(cVar, "it");
        sGContentDetailWorker.fetchVideoDetailSuccess(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadVideo$lambda-2  reason: not valid java name */
    public static final void m12691loadVideo$lambda2(SGContentDetailWorker sGContentDetailWorker, Throwable th) {
        C5964j.m2153e(sGContentDetailWorker, "this$0");
        sGContentDetailWorker.fetchVideoDetailError();
    }

    @Override // tencent.p635tm.AbsContentDetailWorker
    public void loadVideo(IVideo aVar) {
        String str;
        C5964j.m2153e(aVar, "video");
        if (!C5964j.m2157a(aVar.mo4439u(), getServiceClassName())) {
            AbsContentDetailWorker aVar2 = this.searchWorker;
            if (aVar2 != null) {
                aVar2.loadVideo(aVar);
                return;
            }
            return;
        }
        String url = aVar.getUrl();
        C5964j.m2154d(url, "video.url");
        if (url.length() > 0) {
            VideoDetails cVar = new VideoDetails();
            cVar.f17659b = (Video) aVar;
            cVar.f17658a = true;
            fetchVideoDetailSuccess(cVar);
            return;
        }
        CompositeDisposable disposable = getDisposable();
        Objects.requireNonNull(SGApi.f9929a);
        if (SGApi.C2182a.f9931b == null) {
            Retrofit.C1167b value = SGApi.C2182a.f9932c.getValue();
            C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
            Retrofit.C1167b bVar = value;
            bVar.m9605a("http://127.0.0.1");
            SGApi.C2182a.f9931b = (SGApi) bVar.m9604b().m9610b(SGApi.class);
        }
        SGApi dVar = SGApi.C2182a.f9931b;
        C5964j.m2155c(dVar);
        SGHandler iVar = SGHandler.f13909a;
        String id = aVar.getId();
        C5964j.m2154d(id, "video.id");
        C5964j.m2153e(id, "path");
        StringBuilder sb = new StringBuilder();
        int ordinal = SGHandler.f13910b.ordinal();
        if (ordinal == 28) {
            str = C1550q0.f7690a;
            C5964j.m2154d(str, "API_URL");
        } else if (ordinal == 30) {
            str = C1517b0.f7527a;
            C5964j.m2154d(str, "API_URL");
        } else if (ordinal != 33) {
            str = C1530g0.f7579a;
            C5964j.m2154d(str, "API_URL");
        } else {
            str = C1562w0.f7771a;
            C5964j.m2154d(str, "API_URL");
        }
        outline.m3602s0(sb, str, "/api/videoplay/", id, "?uuid=");
        sb.append((Object) XJUtil.m3454x(16));
        sb.append("&device=0");
        disposable.mo1729c(dVar.m8400b(sb.toString()).m3712c(new AbstractC5961d() { // from class: tencent.gl.a
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                VideoDetails cVar2;
                cVar2 = SGContentDetailWorker.m12689loadVideo$lambda0(SGContentDetailWorker.this, (SGVideoDetailResponse) obj);
                return cVar2;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.gl.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                SGContentDetailWorker.m12690loadVideo$lambda1(SGContentDetailWorker.this, (VideoDetails) obj);
            }
        }, new AbstractC5960c() { // from class: tencent.gl.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                SGContentDetailWorker.m12691loadVideo$lambda2(SGContentDetailWorker.this, (Throwable) obj);
            }
        }));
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
