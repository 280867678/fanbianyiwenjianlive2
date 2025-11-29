package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p064b.DependencyDao;
import androidx.work.impl.p064b.WorkSpecDao;
import java.util.LinkedList;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.a */
/* loaded from: classes.dex */
public abstract class CancelWorkRunnable implements Runnable {

    /* renamed from: a */
    private final OperationImpl f8438a = new OperationImpl();

    /* renamed from: b */
    abstract void mo30607b();

    /* renamed from: a */
    public Operation m30615a() {
        return this.f8438a;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo30607b();
            this.f8438a.m30817a(Operation.f8096a);
        } catch (Throwable th) {
            this.f8438a.m30817a(new Operation.AbstractC1120a.C1121a(th));
        }
    }

    /* renamed from: a */
    void m30612a(WorkManagerImpl hVar, String str) {
        m30614a(hVar.m30654h(), str);
        hVar.m30650k().m30685c(str);
        for (Scheduler dVar : hVar.m30651j()) {
            dVar.mo30682a(str);
        }
    }

    /* renamed from: a */
    void m30613a(WorkManagerImpl hVar) {
        Schedulers.m30678a(hVar.m30652i(), hVar.m30654h(), hVar.m30651j());
    }

    /* renamed from: a */
    private void m30614a(WorkDatabase workDatabase, String str) {
        WorkSpecDao d = workDatabase.mo30872d();
        DependencyDao e = workDatabase.mo30870e();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State f = d.mo30770f(str2);
            if (!(f == WorkInfo.State.SUCCEEDED || f == WorkInfo.State.FAILED)) {
                d.mo30790a(WorkInfo.State.CANCELLED, str2);
            }
            linkedList.addAll(e.mo30812c(str2));
        }
    }

    /* renamed from: a */
    public static CancelWorkRunnable m30609a(@NonNull final UUID uuid, @NonNull final WorkManagerImpl hVar) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.a.1
            /* JADX WARN: Finally extract failed */
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            @WorkerThread
            /* renamed from: b */
            void mo30607b() {
                WorkDatabase h = WorkManagerImpl.this.m30654h();
                h.beginTransaction();
                try {
                    m30612a(WorkManagerImpl.this, uuid.toString());
                    h.setTransactionSuccessful();
                    h.endTransaction();
                    m30613a(WorkManagerImpl.this);
                } catch (Throwable th) {
                    h.endTransaction();
                    throw th;
                }
            }
        };
    }

    /* renamed from: a */
    public static CancelWorkRunnable m30611a(@NonNull final String str, @NonNull final WorkManagerImpl hVar) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.a.2
            /* JADX WARN: Finally extract failed */
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            @WorkerThread
            /* renamed from: b */
            void mo30607b() {
                WorkDatabase h = WorkManagerImpl.this.m30654h();
                h.beginTransaction();
                try {
                    for (String str2 : h.mo30872d().mo30763m(str)) {
                        m30612a(WorkManagerImpl.this, str2);
                    }
                    h.setTransactionSuccessful();
                    h.endTransaction();
                    m30613a(WorkManagerImpl.this);
                } catch (Throwable th) {
                    h.endTransaction();
                    throw th;
                }
            }
        };
    }

    /* renamed from: a */
    public static CancelWorkRunnable m30610a(@NonNull final String str, @NonNull final WorkManagerImpl hVar, final boolean z) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.a.3
            /* JADX WARN: Finally extract failed */
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            @WorkerThread
            /* renamed from: b */
            void mo30607b() {
                WorkDatabase h = WorkManagerImpl.this.m30654h();
                h.beginTransaction();
                try {
                    for (String str2 : h.mo30872d().mo30762n(str)) {
                        m30612a(WorkManagerImpl.this, str2);
                    }
                    h.setTransactionSuccessful();
                    h.endTransaction();
                    if (z) {
                        m30613a(WorkManagerImpl.this);
                    }
                } catch (Throwable th) {
                    h.endTransaction();
                    throw th;
                }
            }
        };
    }

    /* renamed from: b */
    public static CancelWorkRunnable m30608b(@NonNull final WorkManagerImpl hVar) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.a.4
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            @WorkerThread
            /* renamed from: b */
            void mo30607b() {
                WorkDatabase h = WorkManagerImpl.this.m30654h();
                h.beginTransaction();
                try {
                    for (String str : h.mo30872d().mo30782b()) {
                        m30612a(WorkManagerImpl.this, str);
                    }
                    h.setTransactionSuccessful();
                    new Preferences(WorkManagerImpl.this.m30656g()).m30554a(System.currentTimeMillis());
                } finally {
                    h.endTransaction();
                }
            }
        };
    }
}
