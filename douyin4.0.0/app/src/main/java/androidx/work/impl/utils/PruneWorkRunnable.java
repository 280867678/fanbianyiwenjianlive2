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
    private final WorkManagerImpl f9981a;

    /* renamed from: b */
    private final OperationImpl f9982b = new OperationImpl();

    public PruneWorkRunnable(WorkManagerImpl jVar) {
        this.f9981a = jVar;
    }

    /* renamed from: a */
    public Operation m34460a() {
        return this.f9982b;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f9981a.m34562h().mo34846d().mo34715g();
            this.f9982b.m34633a(Operation.f10051a);
        } catch (Throwable th) {
            this.f9982b.m34633a(new Operation.AbstractC1414a.C1415a(th));
        }
    }
}
