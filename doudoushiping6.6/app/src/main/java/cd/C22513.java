package cd;

import android.os.Handler;
import rxc.Scheduler;
import rxc.internal.operators.CryptoBox;

@Deprecated
/* renamed from: cd.̖̗̙̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22513 extends C22519 {
    @Override // cd.C22519, rxc.Scheduler
    public /* bridge */ /* synthetic */ Scheduler.Worker createWorker() {
        return super.createWorker();
    }

    @Deprecated
    /* renamed from: ̗ */
    public static C22513 m69343(Handler handler) {
        if (handler != null) {
            return new C22513(handler);
        }
        throw new NullPointerException(CryptoBox.decrypt("E7851FFCA966176DF82487A5C95425A0"));
    }

    private C22513(Handler handler) {
        super(handler);
    }
}
