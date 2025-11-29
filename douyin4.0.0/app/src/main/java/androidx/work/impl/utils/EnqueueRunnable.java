package androidx.work.impl.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.b */
/* loaded from: classes.dex */
public class EnqueueRunnable implements Runnable {

    /* renamed from: a */
    private static final String f9956a = Logger.m34417a("EnqueueRunnable");

    /* renamed from: b */
    private final WorkContinuationImpl f9957b;

    /* renamed from: c */
    private final OperationImpl f9958c = new OperationImpl();

    public EnqueueRunnable(@NonNull WorkContinuationImpl gVar) {
        this.f9957b = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.f9957b.m34581m()) {
                if (m34484b()) {
                    PackageManagerHelper.m34470a(this.f9957b.m34590d().m34564g(), RescheduleReceiver.class, true);
                    m34482c();
                }
                this.f9958c.m34633a(Operation.f10051a);
                return;
            }
            throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f9957b));
        } catch (Throwable th) {
            this.f9958c.m34633a(new Operation.AbstractC1414a.C1415a(th));
        }
    }

    /* renamed from: a */
    public Operation m34489a() {
        return this.f9958c;
    }

    @VisibleForTesting
    /* renamed from: b */
    public boolean m34484b() {
        WorkDatabase h = this.f9957b.m34590d().m34562h();
        h.beginTransaction();
        try {
            boolean a = m34487a(this.f9957b);
            h.setTransactionSuccessful();
            return a;
        } finally {
            h.endTransaction();
        }
    }

    @VisibleForTesting
    /* renamed from: c */
    public void m34482c() {
        WorkManagerImpl d = this.f9957b.m34590d();
        Schedulers.m34614a(d.m34560i(), d.m34562h(), d.m34558j());
    }

    /* renamed from: a */
    private static boolean m34487a(@NonNull WorkContinuationImpl gVar) {
        List<WorkContinuationImpl> l = gVar.m34582l();
        boolean z = false;
        if (l != null) {
            boolean z2 = false;
            for (WorkContinuationImpl gVar2 : l) {
                if (!gVar2.m34584j()) {
                    z2 |= m34487a(gVar2);
                } else {
                    Logger.m34419a().mo34413d(f9956a, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.m34586h())), new Throwable[0]);
                }
            }
            z = z2;
        }
        return m34483b(gVar) | z;
    }

    /* renamed from: b */
    private static boolean m34483b(@NonNull WorkContinuationImpl gVar) {
        boolean a = m34485a(gVar.m34590d(), gVar.m34587g(), (String[]) WorkContinuationImpl.m34592a(gVar).toArray(new String[0]), gVar.m34589e(), gVar.m34588f());
        gVar.m34583k();
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0160  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m34485a(androidx.work.impl.WorkManagerImpl r18, @androidx.annotation.NonNull java.util.List<? extends androidx.work.WorkRequest> r19, java.lang.String[] r20, java.lang.String r21, androidx.work.ExistingWorkPolicy r22) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.EnqueueRunnable.m34485a(androidx.work.impl.j, java.util.List, java.lang.String[], java.lang.String, androidx.work.ExistingWorkPolicy):boolean");
    }

    /* renamed from: a */
    private static void m34488a(WorkSpec rVar) {
        Constraints bVar = rVar.f9596k;
        if (bVar.m34934d() || bVar.m34932e()) {
            String str = rVar.f9589d;
            Data.C1300a aVar = new Data.C1300a();
            aVar.m34884a(rVar.f9591f).m34877a(ConstraintTrackingWorker.f10035a, str);
            rVar.f9589d = ConstraintTrackingWorker.class.getName();
            rVar.f9591f = aVar.m34885a();
        }
    }

    /* renamed from: a */
    private static boolean m34486a(@NonNull WorkManagerImpl jVar, @NonNull String str) {
        try {
            Class<?> cls = Class.forName(str);
            for (Scheduler eVar : jVar.m34558j()) {
                if (cls.isAssignableFrom(eVar.getClass())) {
                    return true;
                }
            }
            return false;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
