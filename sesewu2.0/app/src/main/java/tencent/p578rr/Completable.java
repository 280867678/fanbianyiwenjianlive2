package tencent.p578rr;

import java.util.Objects;
import tencent.p048as.CompletableObserveOn;
import tencent.p048as.CompletableSubscribeOn;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;

/* renamed from: tencent.rr.a */
/* loaded from: classes.dex */
public abstract class Completable implements CompletableSource {
    /* renamed from: a */
    public final Completable m3732a(AbstractC5237j jVar) {
        Objects.requireNonNull(jVar, "scheduler is null");
        return new CompletableObserveOn(this, jVar);
    }

    /* renamed from: b */
    public final void m3731b(CompletableObserver bVar) {
        try {
            mo3730c(bVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C4209e.m5271h(th);
            RxJavaPlugins.m7678m(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: c */
    public abstract void mo3730c(CompletableObserver bVar);

    /* renamed from: d */
    public final Completable m3729d(AbstractC5237j jVar) {
        Objects.requireNonNull(jVar, "scheduler is null");
        return new CompletableSubscribeOn(this, jVar);
    }
}
