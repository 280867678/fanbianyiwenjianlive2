package tencent.p593sb;

import android.util.Log;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p081bu.Retrofit;
import tencent.p111cs.ObservableRetryWhen;
import tencent.p111cs.ObservableUnsubscribeOn;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.OkHttpClient;
import tencent.p362ks.Schedulers;
import tencent.p376lb.C3072d;
import tencent.p407mb.HttpService;
import tencent.p438nb.C3429d;
import tencent.p438nb.C3430f;
import tencent.p438nb.DownInfo;
import tencent.p438nb.DownState;
import tencent.p438nb.HttpDownManager;
import tencent.p469ob.DownloadInterceptor;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.CompletableObserver;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p593sb.C5270d;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.Disposable;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.sb.a */
/* loaded from: classes.dex */
public class NotificationHelper implements CompletableObserver {

    /* renamed from: a */
    public final /* synthetic */ DownInfo f20200a;
    public final /* synthetic */ C5270d this$0;

    public NotificationHelper(C5270d dVar, DownInfo aVar) {
        this.this$0 = dVar;
        this.f20200a = aVar;
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: a */
    public void mo28a(Throwable th) {
        HttpService aVar;
        Log.d(this.this$0.f20210g, "apk not download before,download it ");
        AnimatorSetCompat.m2317s0("正在下载" + this.f20200a.f14761h + "，请在通知栏查看进度...");
        C3429d b = C3429d.m6784b();
        DownInfo aVar2 = this.f20200a;
        C5270d dVar = this.this$0;
        Objects.requireNonNull(dVar);
        C5269c cVar = new C5269c(dVar, aVar2);
        Objects.requireNonNull(b);
        if (aVar2.f14762i == DownState.DOWN) {
            cVar.mo3531b(new Exception("正在下载中"));
            return;
        }
        C3430f fVar = new C3430f(aVar2, cVar);
        b.f14775c.put(aVar2.f14756c, cVar);
        b.f14774b.put(aVar2.f14756c, fVar);
        aVar2.f14762i = DownState.START;
        if (b.f14773a.contains(aVar2)) {
            aVar = aVar2.f14760g;
        } else {
            DownloadInterceptor aVar3 = new DownloadInterceptor(fVar);
            OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
            bVar.m7673c(6, TimeUnit.SECONDS);
            bVar.m7675a(aVar3);
            Retrofit.C1167b bVar2 = new Retrofit.C1167b();
            bVar2.m9603c(new OkHttpClient(bVar));
            bVar2.f6255d.add(GsonConverterFactory.m9020c());
            bVar2.f6256e.add(RxJava2CallAdapterFactory.m9304b());
            bVar2.m9605a(aVar2.f14757d);
            aVar = (HttpService) bVar2.m9604b().m9610b(HttpService.class);
            aVar2.f14760g = aVar;
            b.f14773a.add(aVar2);
        }
        StringBuilder T = outline.m3646T("bytes=");
        T.append(aVar2.f14759f);
        T.append("-");
        Observable<AbstractC2797k0> a = aVar.m7054a(T.toString(), aVar2.f14756c);
        AbstractC5237j jVar = Schedulers.f12965b;
        new ObservableRetryWhen(new ObservableUnsubscribeOn(a.m3719l(jVar), jVar), new C3072d()).m3723h(new HttpDownManager(b, aVar2)).m3722i(AndroidSchedulers.m3436a()).mo3717f(fVar);
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        Log.d(this.this$0.f20210g, "apk download before no need download");
        C5270d.AbstractC5271a aVar = this.this$0.f20209f;
        if (aVar != null) {
            aVar.mo3523n(this.f20200a, Boolean.TRUE);
        }
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: c */
    public void mo26c(Disposable bVar) {
    }
}
