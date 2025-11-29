package androidx.work.impl.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.d;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.c;
import androidx.work.impl.e;
import androidx.work.impl.f;
import androidx.work.impl.g;
import androidx.work.impl.n.r;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.j;
import androidx.work.l;
import java.util.List;

/* compiled from: EnqueueRunnable.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b implements Runnable {
    private static final String q0 = j.a("EnqueueRunnable");
    private final g o0;
    private final c p0 = new c();

    public b(@NonNull g gVar) {
        this.o0 = gVar;
    }

    @VisibleForTesting
    public boolean a() {
        WorkDatabase k = this.o0.j().k();
        k.beginTransaction();
        try {
            boolean b2 = b(this.o0);
            k.setTransactionSuccessful();
            return b2;
        } finally {
            k.endTransaction();
        }
    }

    public l b() {
        return this.p0;
    }

    @VisibleForTesting
    public void c() {
        androidx.work.impl.j j = this.o0.j();
        f.a(j.g(), j.k(), j.j());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.o0.k()) {
                if (a()) {
                    e.a(this.o0.j().f(), RescheduleReceiver.class, true);
                    c();
                }
                this.p0.a(l.f2406a);
                return;
            }
            throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.o0));
        } catch (Throwable th) {
            this.p0.a(new l.b.a(th));
        }
    }

    private static boolean b(@NonNull g gVar) {
        List<g> h = gVar.h();
        boolean z = false;
        if (h != null) {
            boolean z2 = false;
            for (g gVar2 : h) {
                if (!gVar2.l()) {
                    z2 |= b(gVar2);
                } else {
                    j.a().e(q0, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.f())), new Throwable[0]);
                }
            }
            z = z2;
        }
        return a(gVar) | z;
    }

    private static boolean a(@NonNull g gVar) {
        boolean a2 = a(gVar.j(), gVar.i(), (String[]) g.a(gVar).toArray(new String[0]), gVar.g(), gVar.e());
        gVar.m();
        return a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e1 A[LOOP:7: B:120:0x01db->B:122:0x01e1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(androidx.work.impl.j r19, @androidx.annotation.NonNull java.util.List<? extends androidx.work.s> r20, java.lang.String[] r21, java.lang.String r22, androidx.work.ExistingWorkPolicy r23) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.b.a(androidx.work.impl.j, java.util.List, java.lang.String[], java.lang.String, androidx.work.ExistingWorkPolicy):boolean");
    }

    private static void a(r rVar) {
        androidx.work.b bVar = rVar.j;
        if (bVar.f() || bVar.i()) {
            String str = rVar.f2310c;
            d.a aVar = new d.a();
            aVar.a(rVar.e).a(ConstraintTrackingWorker.z0, str);
            rVar.f2310c = ConstraintTrackingWorker.class.getName();
            rVar.e = aVar.a();
        }
    }

    private static boolean a(@NonNull androidx.work.impl.j jVar, @NonNull String str) {
        try {
            Class<?> cls = Class.forName(str);
            for (e eVar : jVar.j()) {
                if (cls.isAssignableFrom(eVar.getClass())) {
                    return true;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return false;
    }
}
