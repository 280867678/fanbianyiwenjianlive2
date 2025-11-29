package cd;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import rxc.Scheduler;
import rxc.annotations.Experimental;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̙̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22514 {
    private static final AtomicReference<C22514> INSTANCE = new AtomicReference<>();

    /* renamed from: ̙̖̙̙̙̖̗  reason: not valid java name and contains not printable characters */
    private final Scheduler f68343;

    /* renamed from: ̗̖̗̗̖̗  reason: not valid java name and contains not printable characters */
    private static C22514 m72914() {
        C22514 r0;
        do {
            C22514 r02 = INSTANCE.get();
            if (r02 != null) {
                return r02;
            }
            r0 = new C22514();
        } while (!INSTANCE.compareAndSet(null, r0));
        return r0;
    }

    private C22514() {
        Scheduler scheduler = C22509.m72908().m72909().m72916();
        if (scheduler != null) {
            this.f68343 = scheduler;
        } else {
            this.f68343 = new C22519(Looper.getMainLooper());
        }
    }

    /* renamed from: ̗̖̗̗̖̖  reason: not valid java name and contains not printable characters */
    public static Scheduler m72913() {
        return m72914().f68343;
    }

    /* renamed from: ̗ */
    public static Scheduler m69342(Looper looper) {
        if (looper != null) {
            return new C22519(looper);
        }
        throw new NullPointerException(CryptoBox.decrypt("AE73D43FC71BF36B4CFC160188B477B5"));
    }

    @Experimental
    public static void reset() {
        INSTANCE.set(null);
    }
}
