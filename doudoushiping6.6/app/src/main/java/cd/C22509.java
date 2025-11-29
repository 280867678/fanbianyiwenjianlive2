package cd;

import java.util.concurrent.atomic.AtomicReference;
import rxc.annotations.Experimental;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̙̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22509 {

    /* renamed from: ̖̙̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    private static final C22509 f68337 = new C22509();
    private final AtomicReference<C22515> schedulersHook = new AtomicReference<>();

    /* renamed from: ̗̙̗̖̗̙  reason: not valid java name and contains not printable characters */
    public static C22509 m72908() {
        return f68337;
    }

    C22509() {
    }

    @Experimental
    public void reset() {
        this.schedulersHook.set(null);
    }

    /* renamed from: ̗̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    public C22515 m72909() {
        if (this.schedulersHook.get() == null) {
            this.schedulersHook.compareAndSet(null, C22515.m72915());
        }
        return this.schedulersHook.get();
    }

    /* renamed from: ̗ */
    public void m69346(C22515 r3) {
        if (!this.schedulersHook.compareAndSet(null, r3)) {
            throw new IllegalStateException(CryptoBox.decrypt("E806D70EF127E2F03E7476867C0E6119B0BDF7FB5BE0BB4D7BBDCE0446970210155380724D22AC20D5C4226A8169A2C6") + this.schedulersHook.get());
        }
    }
}
