package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.c;
import androidx.work.WorkerParameters;
import androidx.work.f;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.impl.foreground.b;
import androidx.work.impl.k;
import androidx.work.impl.utils.n;
import androidx.work.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* compiled from: Processor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class d implements b, androidx.work.impl.foreground.a {
    private static final String A0 = "ProcessorForegroundLck";
    private static final String z0 = j.a("Processor");
    private Context p0;
    private androidx.work.a q0;
    private androidx.work.impl.utils.t.a r0;
    private WorkDatabase s0;
    private List<e> v0;
    private Map<String, k> u0 = new HashMap();
    private Map<String, k> t0 = new HashMap();
    private Set<String> w0 = new HashSet();
    private final List<b> x0 = new ArrayList();
    @Nullable
    private PowerManager.WakeLock o0 = null;
    private final Object y0 = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Processor.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        @NonNull
        private b o0;
        @NonNull
        private String p0;
        @NonNull
        private c.c.b.a.a.a<Boolean> q0;

        a(@NonNull b bVar, @NonNull String str, @NonNull c.c.b.a.a.a<Boolean> aVar) {
            this.o0 = bVar;
            this.p0 = str;
            this.q0 = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                z = this.q0.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z = true;
            }
            this.o0.a(this.p0, z);
        }
    }

    public d(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<e> list) {
        this.p0 = context;
        this.q0 = aVar;
        this.r0 = aVar2;
        this.s0 = workDatabase;
        this.v0 = list;
    }

    public boolean a(@NonNull String str, @Nullable WorkerParameters.a aVar) {
        synchronized (this.y0) {
            if (c(str)) {
                j.a().a(z0, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                return false;
            }
            k a2 = new k.c(this.p0, this.q0, this.r0, this, this.s0, str).a(this.v0).a(aVar).a();
            c.c.b.a.a.a<Boolean> a3 = a2.a();
            a3.a(new a(this, str, a3), this.r0.a());
            this.u0.put(str, a2);
            this.r0.b().execute(a2);
            j.a().a(z0, String.format("%s: processing %s", d.class.getSimpleName(), str), new Throwable[0]);
            return true;
        }
    }

    public boolean b(@NonNull String str) {
        boolean contains;
        synchronized (this.y0) {
            contains = this.w0.contains(str);
        }
        return contains;
    }

    public boolean c(@NonNull String str) {
        boolean z;
        synchronized (this.y0) {
            if (!this.u0.containsKey(str) && !this.t0.containsKey(str)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    public boolean d(@NonNull String str) {
        boolean containsKey;
        synchronized (this.y0) {
            containsKey = this.t0.containsKey(str);
        }
        return containsKey;
    }

    public boolean e(@NonNull String str) {
        return a(str, (WorkerParameters.a) null);
    }

    public boolean f(@NonNull String str) {
        boolean a2;
        synchronized (this.y0) {
            boolean z = true;
            j.a().a(z0, String.format("Processor cancelling %s", str), new Throwable[0]);
            this.w0.add(str);
            k remove = this.t0.remove(str);
            if (remove == null) {
                z = false;
            }
            if (remove == null) {
                remove = this.u0.remove(str);
            }
            a2 = a(str, remove);
            if (z) {
                b();
            }
        }
        return a2;
    }

    public boolean g(@NonNull String str) {
        boolean a2;
        synchronized (this.y0) {
            j.a().a(z0, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            a2 = a(str, this.t0.remove(str));
        }
        return a2;
    }

    public boolean h(@NonNull String str) {
        boolean a2;
        synchronized (this.y0) {
            j.a().a(z0, String.format("Processor stopping background work %s", str), new Throwable[0]);
            a2 = a(str, this.u0.remove(str));
        }
        return a2;
    }

    public void b(@NonNull b bVar) {
        synchronized (this.y0) {
            this.x0.remove(bVar);
        }
    }

    private void b() {
        synchronized (this.y0) {
            if (!(!this.t0.isEmpty())) {
                SystemForegroundService c2 = SystemForegroundService.c();
                if (c2 != null) {
                    j.a().a(z0, "No more foreground work. Stopping SystemForegroundService", new Throwable[0]);
                    c2.b();
                } else {
                    j.a().a(z0, "No more foreground work. SystemForegroundService is already stopped", new Throwable[0]);
                }
                if (this.o0 != null) {
                    this.o0.release();
                    this.o0 = null;
                }
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void a(@NonNull String str, @NonNull f fVar) {
        synchronized (this.y0) {
            j.a().c(z0, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
            k remove = this.u0.remove(str);
            if (remove != null) {
                if (this.o0 == null) {
                    this.o0 = n.a(this.p0, A0);
                    this.o0.acquire();
                }
                this.t0.put(str, remove);
                c.a(this.p0, b.b(this.p0, str, fVar));
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void a(@NonNull String str) {
        synchronized (this.y0) {
            this.t0.remove(str);
            b();
        }
    }

    public boolean a() {
        boolean z;
        synchronized (this.y0) {
            if (this.u0.isEmpty() && this.t0.isEmpty()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    public void a(@NonNull b bVar) {
        synchronized (this.y0) {
            this.x0.add(bVar);
        }
    }

    @Override // androidx.work.impl.b
    public void a(@NonNull String str, boolean z) {
        synchronized (this.y0) {
            this.u0.remove(str);
            j.a().a(z0, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z)), new Throwable[0]);
            for (b bVar : this.x0) {
                bVar.a(str, z);
            }
        }
    }

    private static boolean a(@NonNull String str, @Nullable k kVar) {
        if (kVar != null) {
            kVar.b();
            j.a().a(z0, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
            return true;
        }
        j.a().a(z0, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
        return false;
    }
}
