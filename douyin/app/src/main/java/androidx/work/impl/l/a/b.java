package androidx.work.impl.l.a;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.WorkInfo;
import androidx.work.a;
import androidx.work.impl.e;
import androidx.work.impl.m.c;
import androidx.work.impl.m.d;
import androidx.work.impl.n.r;
import androidx.work.j;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: GreedyScheduler.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b implements e, c, androidx.work.impl.b {
    private static final String w0 = j.a("GreedyScheduler");
    private final Context o0;
    private final androidx.work.impl.j p0;
    private final d q0;
    private a s0;
    private boolean t0;
    Boolean v0;
    private final Set<r> r0 = new HashSet();
    private final Object u0 = new Object();

    public b(@NonNull Context context, @NonNull a aVar, @NonNull androidx.work.impl.utils.t.a aVar2, @NonNull androidx.work.impl.j jVar) {
        this.o0 = context;
        this.p0 = jVar;
        this.q0 = new d(context, aVar2, this);
        this.s0 = new a(this, aVar.g());
    }

    private void c() {
        if (!this.t0) {
            this.p0.i().a(this);
            this.t0 = true;
        }
    }

    @VisibleForTesting
    public void a(@NonNull a aVar) {
        this.s0 = aVar;
    }

    @Override // androidx.work.impl.e
    public boolean a() {
        return false;
    }

    @Override // androidx.work.impl.m.c
    public void b(@NonNull List<String> list) {
        for (String str : list) {
            j.a().a(w0, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.p0.g(str);
        }
    }

    @Override // androidx.work.impl.e
    public void a(@NonNull r... rVarArr) {
        if (this.v0 == null) {
            this.v0 = Boolean.valueOf(TextUtils.equals(this.o0.getPackageName(), b()));
        }
        if (!this.v0.booleanValue()) {
            j.a().c(w0, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        c();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (r rVar : rVarArr) {
            long a2 = rVar.a();
            long currentTimeMillis = System.currentTimeMillis();
            if (rVar.f2309b == WorkInfo.State.ENQUEUED) {
                if (currentTimeMillis < a2) {
                    a aVar = this.s0;
                    if (aVar != null) {
                        aVar.a(rVar);
                    }
                } else if (!rVar.b()) {
                    j.a().a(w0, String.format("Starting work for %s", rVar.f2308a), new Throwable[0]);
                    this.p0.g(rVar.f2308a);
                } else if (Build.VERSION.SDK_INT >= 23 && rVar.j.h()) {
                    j.a().a(w0, String.format("Ignoring WorkSpec %s, Requires device idle.", rVar), new Throwable[0]);
                } else if (Build.VERSION.SDK_INT < 24 || !rVar.j.e()) {
                    hashSet.add(rVar);
                    hashSet2.add(rVar.f2308a);
                } else {
                    j.a().a(w0, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", rVar), new Throwable[0]);
                }
            }
        }
        synchronized (this.u0) {
            if (!hashSet.isEmpty()) {
                j.a().a(w0, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                this.r0.addAll(hashSet);
                this.q0.a(this.r0);
            }
        }
    }

    private void b(@NonNull String str) {
        synchronized (this.u0) {
            Iterator<r> it = this.r0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                r next = it.next();
                if (next.f2308a.equals(str)) {
                    j.a().a(w0, String.format("Stopping tracking for %s", str), new Throwable[0]);
                    this.r0.remove(next);
                    this.q0.a(this.r0);
                    break;
                }
            }
        }
    }

    @VisibleForTesting
    public b(@NonNull Context context, @NonNull androidx.work.impl.j jVar, @NonNull d dVar) {
        this.o0 = context;
        this.p0 = jVar;
        this.q0 = dVar;
    }

    @Nullable
    private String b() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread", false, b.class.getClassLoader());
            if (Build.VERSION.SDK_INT >= 18) {
                Method declaredMethod = cls.getDeclaredMethod("currentProcessName", new Class[0]);
                declaredMethod.setAccessible(true);
                obj = declaredMethod.invoke(null, new Object[0]);
            } else {
                Method declaredMethod2 = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = cls.getDeclaredMethod("getProcessName", new Class[0]);
                declaredMethod3.setAccessible(true);
                obj = declaredMethod3.invoke(declaredMethod2.invoke(null, new Object[0]), new Object[0]);
            }
            if (obj instanceof String) {
                return (String) obj;
            }
        } catch (Throwable th) {
            j.a().a(w0, "Unable to check ActivityThread for processName", th);
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) this.o0.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.isEmpty()) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    @Override // androidx.work.impl.e
    public void a(@NonNull String str) {
        if (this.v0 == null) {
            this.v0 = Boolean.valueOf(TextUtils.equals(this.o0.getPackageName(), b()));
        }
        if (!this.v0.booleanValue()) {
            j.a().c(w0, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        c();
        j.a().a(w0, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.s0;
        if (aVar != null) {
            aVar.a(str);
        }
        this.p0.i(str);
    }

    @Override // androidx.work.impl.m.c
    public void a(@NonNull List<String> list) {
        for (String str : list) {
            j.a().a(w0, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.p0.i(str);
        }
    }

    @Override // androidx.work.impl.b
    public void a(@NonNull String str, boolean z) {
        b(str);
    }
}
