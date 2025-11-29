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
import androidx.work.impl.p066b.DependencyDao;
import androidx.work.impl.p066b.WorkSpecDao;
import java.util.LinkedList;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.a */
/* loaded from: classes.dex */
public abstract class CancelWorkRunnable implements Runnable {

    /* renamed from: a */
    private final OperationImpl f9917a = new OperationImpl();

    /* renamed from: b */
    abstract void mo34518b();

    /* renamed from: a */
    public Operation m34526a() {
        return this.f9917a;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo34518b();
            this.f9917a.m34633a(Operation.f10051a);
        } catch (Throwable th) {
            this.f9917a.m34633a(new Operation.AbstractC1414a.C1415a(th));
        }
    }

    /* renamed from: a */
    void m34523a(WorkManagerImpl jVar, String str) {
        m34525a(jVar.m34562h(), str);
        jVar.m34557k().m34623d(str);
        for (Scheduler eVar : jVar.m34558j()) {
            eVar.mo34618a(str);
        }
    }

    /* renamed from: a */
    void m34524a(WorkManagerImpl jVar) {
        Schedulers.m34614a(jVar.m34560i(), jVar.m34562h(), jVar.m34558j());
    }

    /* renamed from: a */
    private void m34525a(WorkDatabase workDatabase, String str) {
        WorkSpecDao d = workDatabase.mo34846d();
        DependencyDao e = workDatabase.mo34844e();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State f = d.mo34716f(str2);
            if (!(f == WorkInfo.State.SUCCEEDED || f == WorkInfo.State.FAILED)) {
                d.mo34738a(WorkInfo.State.CANCELLED, str2);
            }
            linkedList.addAll(e.mo34782c(str2));
        }
    }

    /* renamed from: a */
    public static CancelWorkRunnable m34520a(@NonNull final UUID uuid, @NonNull final WorkManagerImpl jVar) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.a.1
            /* JADX WARN: Finally extract failed */
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            @WorkerThread
            /* renamed from: b */
            void mo34518b() {
                WorkDatabase h = WorkManagerImpl.this.m34562h();
                h.beginTransaction();
                try {
                    m34523a(WorkManagerImpl.this, uuid.toString());
                    h.setTransactionSuccessful();
                    h.endTransaction();
                    m34524a(WorkManagerImpl.this);
                } catch (Throwable th) {
                    h.endTransaction();
                    throw th;
                }
            }
        };
    }

    /* renamed from: a */
    public static CancelWorkRunnable m34522a(@NonNull final String str, @NonNull final WorkManagerImpl jVar) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.a.2
            /* JADX WARN: Finally extract failed */
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            @WorkerThread
            /* renamed from: b */
            void mo34518b() {
                WorkDatabase h = WorkManagerImpl.this.m34562h();
                h.beginTransaction();
                try {
                    for (String str2 : h.mo34846d().mo34708m(str)) {
                        m34523a(WorkManagerImpl.this, str2);
                    }
                    h.setTransactionSuccessful();
                    h.endTransaction();
                    m34524a(WorkManagerImpl.this);
                } catch (Throwable th) {
                    h.endTransaction();
                    throw th;
                }
            }
        };
    }

    /* renamed from: a */
    public static CancelWorkRunnable m34521a(@NonNull final String str, @NonNull final WorkManagerImpl jVar, final boolean z) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.a.3
            /* JADX WARN: Finally extract failed */
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            @WorkerThread
            /* renamed from: b */
            void mo34518b() {
                WorkDatabase h = WorkManagerImpl.this.m34562h();
                h.beginTransaction();
                try {
                    for (String str2 : h.mo34846d().mo34707n(str)) {
                        m34523a(WorkManagerImpl.this, str2);
                    }
                    h.setTransactionSuccessful();
                    h.endTransaction();
                    if (z) {
                        m34524a(WorkManagerImpl.this);
                    }
                } catch (Throwable th) {
                    h.endTransaction();
                    throw th;
                }
            }
        };
    }

    /* renamed from: b */
    public static CancelWorkRunnable m34519b(@NonNull final WorkManagerImpl jVar) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.a.4
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            @WorkerThread
            /* renamed from: b */
            void mo34518b() {
                WorkDatabase h = WorkManagerImpl.this.m34562h();
                h.beginTransaction();
                try {
                    for (String str : h.mo34846d().mo34730b()) {
                        m34523a(WorkManagerImpl.this, str);
                    }
                    new PreferenceUtils(WorkManagerImpl.this.m34562h()).m34467a(System.currentTimeMillis());
                    h.setTransactionSuccessful();
                } finally {
                    h.endTransaction();
                }
            }
        };
    }
}
