package tencent.p269hs;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p671ur.ProtocolViolationException;
import tencent.p828zt.AbstractC7295c;

/* renamed from: tencent.hs.f */
/* loaded from: classes.dex */
public enum SubscriptionHelper implements AbstractC7295c {
    CANCELLED;

    /* renamed from: a */
    public static boolean m8224a(AtomicReference<AbstractC7295c> atomicReference) {
        AbstractC7295c andSet;
        AbstractC7295c cVar = atomicReference.get();
        SubscriptionHelper fVar = CANCELLED;
        if (cVar == fVar || (andSet = atomicReference.getAndSet(fVar)) == fVar) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    /* renamed from: b */
    public static boolean m8223b(AtomicReference<AbstractC7295c> atomicReference, AbstractC7295c cVar) {
        Objects.requireNonNull(cVar, "s is null");
        if (atomicReference.compareAndSet(null, cVar)) {
            return true;
        }
        cVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        RxJavaPlugins.m7678m(new ProtocolViolationException("Subscription already set!"));
        return false;
    }

    /* renamed from: g */
    public static boolean m8222g(long j) {
        if (j > 0) {
            return true;
        }
        RxJavaPlugins.m7678m(new IllegalArgumentException(outline.m3665A("n > 0 required but it was ", j)));
        return false;
    }

    /* renamed from: h */
    public static boolean m8221h(AbstractC7295c cVar, AbstractC7295c cVar2) {
        if (cVar2 == null) {
            RxJavaPlugins.m7678m(new NullPointerException("next is null"));
            return false;
        } else if (cVar == null) {
            return true;
        } else {
            cVar2.cancel();
            RxJavaPlugins.m7678m(new ProtocolViolationException("Subscription already set!"));
            return false;
        }
    }

    @Override // tencent.p828zt.AbstractC7295c
    public void cancel() {
    }

    @Override // tencent.p828zt.AbstractC7295c
    /* renamed from: f */
    public void mo14f(long j) {
    }
}
