package tencent.p824zp;

import android.util.Log;
import com.qq.ssw.v2.splash.SplashActivityV2;
import tencent.p578rr.CompletableObserver;
import tencent.p640tr.Disposable;

/* compiled from: SplashActivityV2.java */
/* renamed from: tencent.zp.c */
/* loaded from: classes.dex */
public class C7286c implements CompletableObserver {
    public final /* synthetic */ SplashActivityV2 this$0;

    public C7286c(SplashActivityV2 splashActivityV2) {
        this.this$0 = splashActivityV2;
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: a */
    public void mo28a(Throwable th) {
        String str = SplashActivityV2.f3119w;
        Log.d(SplashActivityV2.f3119w, "host check error");
        SplashActivityV2.m11359z(this.this$0);
        this.this$0.f3122p.setVisibility(8);
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        String str = SplashActivityV2.f3119w;
        Log.d(SplashActivityV2.f3119w, "host check complete");
        SplashActivityV2.m11359z(this.this$0);
        this.this$0.f3122p.setVisibility(8);
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: c */
    public void mo26c(Disposable bVar) {
    }
}
