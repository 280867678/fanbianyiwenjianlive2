package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e;
import androidx.work.impl.f;
import androidx.work.impl.j;
import androidx.work.impl.n.s;
import androidx.work.l;
import java.util.LinkedList;
import java.util.UUID;

/* compiled from: CancelWorkRunnable.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class a implements Runnable {
    private final androidx.work.impl.c o0 = new androidx.work.impl.c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CancelWorkRunnable.java */
    /* renamed from: androidx.work.impl.utils.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0071a extends a {
        final /* synthetic */ j p0;
        final /* synthetic */ UUID q0;

        C0071a(j jVar, UUID uuid) {
            this.p0 = jVar;
            this.q0 = uuid;
        }

        /* JADX WARN: Finally extract failed */
        @Override // androidx.work.impl.utils.a
        @WorkerThread
        void b() {
            WorkDatabase k = this.p0.k();
            k.beginTransaction();
            try {
                a(this.p0, this.q0.toString());
                k.setTransactionSuccessful();
                k.endTransaction();
                a(this.p0);
            } catch (Throwable th) {
                k.endTransaction();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CancelWorkRunnable.java */
    /* loaded from: classes.dex */
    public class b extends a {
        final /* synthetic */ j p0;
        final /* synthetic */ String q0;

        b(j jVar, String str) {
            this.p0 = jVar;
            this.q0 = str;
        }

        /* JADX WARN: Finally extract failed */
        @Override // androidx.work.impl.utils.a
        @WorkerThread
        void b() {
            WorkDatabase k = this.p0.k();
            k.beginTransaction();
            try {
                for (String str : k.g().j(this.q0)) {
                    a(this.p0, str);
                }
                k.setTransactionSuccessful();
                k.endTransaction();
                a(this.p0);
            } catch (Throwable th) {
                k.endTransaction();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CancelWorkRunnable.java */
    /* loaded from: classes.dex */
    public class c extends a {
        final /* synthetic */ j p0;
        final /* synthetic */ String q0;
        final /* synthetic */ boolean r0;

        c(j jVar, String str, boolean z) {
            this.p0 = jVar;
            this.q0 = str;
            this.r0 = z;
        }

        /* JADX WARN: Finally extract failed */
        @Override // androidx.work.impl.utils.a
        @WorkerThread
        void b() {
            WorkDatabase k = this.p0.k();
            k.beginTransaction();
            try {
                for (String str : k.g().d(this.q0)) {
                    a(this.p0, str);
                }
                k.setTransactionSuccessful();
                k.endTransaction();
                if (this.r0) {
                    a(this.p0);
                }
            } catch (Throwable th) {
                k.endTransaction();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CancelWorkRunnable.java */
    /* loaded from: classes.dex */
    public class d extends a {
        final /* synthetic */ j p0;

        d(j jVar) {
            this.p0 = jVar;
        }

        @Override // androidx.work.impl.utils.a
        @WorkerThread
        void b() {
            WorkDatabase k = this.p0.k();
            k.beginTransaction();
            try {
                for (String str : k.g().e()) {
                    a(this.p0, str);
                }
                new f(this.p0.k()).a(System.currentTimeMillis());
                k.setTransactionSuccessful();
            } finally {
                k.endTransaction();
            }
        }
    }

    public static a b(@NonNull j jVar) {
        return new d(jVar);
    }

    public l a() {
        return this.o0;
    }

    abstract void b();

    @Override // java.lang.Runnable
    public void run() {
        try {
            b();
            this.o0.a(l.f2406a);
        } catch (Throwable th) {
            this.o0.a(new l.b.a(th));
        }
    }

    void a(j jVar, String str) {
        a(jVar.k(), str);
        jVar.i().f(str);
        for (e eVar : jVar.j()) {
            eVar.a(str);
        }
    }

    void a(j jVar) {
        f.a(jVar.g(), jVar.k(), jVar.j());
    }

    private void a(WorkDatabase workDatabase, String str) {
        s g = workDatabase.g();
        androidx.work.impl.n.b a2 = workDatabase.a();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State f = g.f(str2);
            if (!(f == WorkInfo.State.SUCCEEDED || f == WorkInfo.State.FAILED)) {
                g.a(WorkInfo.State.CANCELLED, str2);
            }
            linkedList.addAll(a2.a(str2));
        }
    }

    public static a a(@NonNull UUID uuid, @NonNull j jVar) {
        return new C0071a(jVar, uuid);
    }

    public static a a(@NonNull String str, @NonNull j jVar) {
        return new b(jVar, str);
    }

    public static a a(@NonNull String str, @NonNull j jVar, boolean z) {
        return new c(jVar, str, z);
    }
}
