package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.C18523d;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: io.reactivex.internal.operators.observable.j */
/* loaded from: classes3.dex */
public final class C18356j {
    private C18356j() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0017  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> void m16695a(io.reactivex.AbstractC17740ae<? extends T> r4, io.reactivex.AbstractC17742ag<? super T> r5) {
        /*
            java.util.concurrent.LinkedBlockingQueue r0 = new java.util.concurrent.LinkedBlockingQueue
            r0.<init>()
            io.reactivex.internal.observers.BlockingObserver r1 = new io.reactivex.internal.observers.BlockingObserver
            r1.<init>(r0)
            r5.onSubscribe(r1)
            r4.subscribe(r1)
        L10:
            boolean r2 = r1.isDisposed()
            if (r2 == 0) goto L17
            goto L3a
        L17:
            java.lang.Object r2 = r0.poll()
            if (r2 != 0) goto L2a
            java.lang.Object r2 = r0.take()     // Catch: java.lang.InterruptedException -> L22
            goto L2a
        L22:
            r4 = move-exception
            r1.dispose()
            r5.onError(r4)
            return
        L2a:
            boolean r3 = r1.isDisposed()
            if (r3 != 0) goto L3a
            java.lang.Object r3 = io.reactivex.internal.observers.BlockingObserver.TERMINATED
            if (r4 == r3) goto L3a
            boolean r2 = io.reactivex.internal.util.NotificationLite.acceptFull(r2, r5)
            if (r2 == 0) goto L10
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.C18356j.m16695a(io.reactivex.ae, io.reactivex.ag):void");
    }

    /* renamed from: a */
    public static <T> void m16696a(AbstractC17740ae<? extends T> aeVar) {
        C18523d dVar = new C18523d();
        LambdaObserver lambdaObserver = new LambdaObserver(Functions.m16971b(), dVar, dVar, Functions.m16971b());
        aeVar.subscribe(lambdaObserver);
        C18522c.m16571a(dVar, lambdaObserver);
        Throwable th = dVar.f58995a;
        if (th != null) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    /* renamed from: a */
    public static <T> void m16694a(AbstractC17740ae<? extends T> aeVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        m16695a(aeVar, new LambdaObserver(gVar, gVar2, aVar, Functions.m16971b()));
    }
}
