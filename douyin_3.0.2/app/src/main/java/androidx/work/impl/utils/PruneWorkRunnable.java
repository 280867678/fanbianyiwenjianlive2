package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.Operation;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.WorkManagerImpl;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.g */
/* loaded from: classes.dex */
public class PruneWorkRunnable implements Runnable {

    /* renamed from: a */
    private final WorkManagerImpl f8510a;

    /* renamed from: b */
    private final OperationImpl f8511b = new OperationImpl();

    public PruneWorkRunnable(WorkManagerImpl hVar) {
        this.f8510a = hVar;
    }

    /* renamed from: a */
    public Operation m30547a() {
        return this.f8511b;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f8510a.m30654h().mo30872d().mo30771f();
            this.f8511b.m30817a(Operation.f8096a);
        } catch (Throwable th) {
            this.f8511b.m30817a(new Operation.AbstractC1120a.C1121a(th));
        }
    }
}
