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
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.b */
/* loaded from: classes.dex */
public class EnqueueRunnable implements Runnable {

    /* renamed from: a */
    private static final String f8477a = Logger.m30898a("EnqueueRunnable");

    /* renamed from: b */
    private final WorkContinuationImpl f8478b;

    /* renamed from: c */
    private final OperationImpl f8479c = new OperationImpl();

    public EnqueueRunnable(@NonNull WorkContinuationImpl fVar) {
        this.f8478b = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.f8478b.m30666m()) {
                if (m30573b()) {
                    PackageManagerHelper.m30557a(this.f8478b.m30675d().m30656g(), RescheduleReceiver.class, true);
                    m30571c();
                }
                this.f8479c.m30817a(Operation.f8096a);
                return;
            }
            throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f8478b));
        } catch (Throwable th) {
            this.f8479c.m30817a(new Operation.AbstractC1120a.C1121a(th));
        }
    }

    /* renamed from: a */
    public Operation m30578a() {
        return this.f8479c;
    }

    @VisibleForTesting
    /* renamed from: b */
    public boolean m30573b() {
        WorkDatabase h = this.f8478b.m30675d().m30654h();
        h.beginTransaction();
        try {
            boolean a = m30576a(this.f8478b);
            h.setTransactionSuccessful();
            return a;
        } finally {
            h.endTransaction();
        }
    }

    @VisibleForTesting
    /* renamed from: c */
    public void m30571c() {
        WorkManagerImpl d = this.f8478b.m30675d();
        Schedulers.m30678a(d.m30652i(), d.m30654h(), d.m30651j());
    }

    /* renamed from: a */
    private static boolean m30576a(@NonNull WorkContinuationImpl fVar) {
        List<WorkContinuationImpl> l = fVar.m30667l();
        boolean z = false;
        if (l != null) {
            boolean z2 = false;
            for (WorkContinuationImpl fVar2 : l) {
                if (!fVar2.m30669j()) {
                    z2 |= m30576a(fVar2);
                } else {
                    Logger.m30900a().mo30894d(f8477a, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", fVar2.m30671h())), new Throwable[0]);
                }
            }
            z = z2;
        }
        return m30572b(fVar) | z;
    }

    /* renamed from: b */
    private static boolean m30572b(@NonNull WorkContinuationImpl fVar) {
        boolean a = m30574a(fVar.m30675d(), fVar.m30672g(), (String[]) WorkContinuationImpl.m30677a(fVar).toArray(new String[0]), fVar.m30674e(), fVar.m30673f());
        fVar.m30668k();
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m30574a(androidx.work.impl.WorkManagerImpl r19, @androidx.annotation.NonNull java.util.List<? extends androidx.work.WorkRequest> r20, java.lang.String[] r21, java.lang.String r22, androidx.work.ExistingWorkPolicy r23) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.EnqueueRunnable.m30574a(androidx.work.impl.h, java.util.List, java.lang.String[], java.lang.String, androidx.work.ExistingWorkPolicy):boolean");
    }

    /* renamed from: a */
    private static void m30577a(WorkSpec jVar) {
        Constraints bVar = jVar.f8181k;
        if (bVar.m30962d() || bVar.m30960e()) {
            String str = jVar.f8174d;
            Data.C1116a aVar = new Data.C1116a();
            aVar.m30917a(jVar.f8176f).m30911a(ConstraintTrackingWorker.f8529a, str);
            jVar.f8174d = ConstraintTrackingWorker.class.getName();
            jVar.f8176f = aVar.m30918a();
        }
    }

    /* renamed from: a */
    private static boolean m30575a(@NonNull WorkManagerImpl hVar, @NonNull String str) {
        try {
            Class<?> cls = Class.forName(str);
            for (Scheduler dVar : hVar.m30651j()) {
                if (cls.isAssignableFrom(dVar.getClass())) {
                    return true;
                }
            }
            return false;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
