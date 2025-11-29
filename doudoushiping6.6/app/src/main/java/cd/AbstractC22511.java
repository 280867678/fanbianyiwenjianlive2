package cd;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;
import rxc.Subscription;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̙̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22511 implements Subscription {
    private final AtomicBoolean unsubscribed = new AtomicBoolean();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̗̙̗̗̖̖  reason: not valid java name and contains not printable characters */
    public abstract void m72911();

    /* renamed from: ̗̙̗̗̖̗  reason: not valid java name and contains not printable characters */
    public static void m72910() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException(CryptoBox.decrypt("77A290BD174B6B91D63D1FD67F6A58E7F29AE5CCD481429335A1BD35AF647D7CAF35C0A2CD8C572E8488A79B9865B9FBE55D08FBE7169B0C") + Thread.currentThread().getName());
        }
    }

    @Override // rxc.Subscription
    public final boolean isUnsubscribed() {
        return this.unsubscribed.get();
    }

    @Override // rxc.Subscription
    public final void unsubscribe() {
        if (!this.unsubscribed.compareAndSet(false, true)) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m72911();
        } else {
            C22514.m72913().createWorker().schedule(new C22510(this));
        }
    }
}
