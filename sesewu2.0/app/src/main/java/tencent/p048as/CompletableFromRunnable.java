package tencent.p048as;

import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.Completable;
import tencent.p578rr.CompletableObserver;
import tencent.p640tr.Disposable;
import tencent.p640tr.ReferenceDisposable;

/* renamed from: tencent.as.b */
/* loaded from: classes.dex */
public final class CompletableFromRunnable extends Completable {

    /* renamed from: a */
    public final Runnable f5643a;

    public CompletableFromRunnable(Runnable runnable) {
        this.f5643a = runnable;
    }

    @Override // tencent.p578rr.Completable
    /* renamed from: c */
    public void mo3730c(CompletableObserver bVar) {
        Disposable c = C4209e.m5276c();
        bVar.mo26c(c);
        try {
            this.f5643a.run();
            if (!((ReferenceDisposable) c).mo20i()) {
                bVar.mo27b();
            }
        } catch (Throwable th) {
            C4209e.m5271h(th);
            if (!((ReferenceDisposable) c).mo20i()) {
                bVar.mo28a(th);
            } else {
                RxJavaPlugins.m7678m(th);
            }
        }
    }
}
