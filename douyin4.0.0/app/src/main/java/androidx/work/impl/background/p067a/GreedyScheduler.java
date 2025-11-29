package androidx.work.impl.background.p067a;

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
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p063a.WorkConstraintsCallback;
import androidx.work.impl.p063a.WorkConstraintsTracker;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.a.b */
/* loaded from: classes.dex */
public class GreedyScheduler implements WorkConstraintsCallback, ExecutionListener, Scheduler {

    /* renamed from: c */
    private static final String f9665c = Logger.m34417a("GreedyScheduler");

    /* renamed from: b */
    Boolean f9666b;

    /* renamed from: d */
    private final Context f9667d;

    /* renamed from: e */
    private final WorkManagerImpl f9668e;

    /* renamed from: f */
    private final WorkConstraintsTracker f9669f;

    /* renamed from: h */
    private DelayedWorkTracker f9671h;

    /* renamed from: i */
    private boolean f9672i;

    /* renamed from: g */
    private final Set<WorkSpec> f9670g = new HashSet();

    /* renamed from: j */
    private final Object f9673j = new Object();

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public boolean mo34619a() {
        return false;
    }

    public GreedyScheduler(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2, @NonNull WorkManagerImpl jVar) {
        this.f9667d = context;
        this.f9668e = jVar;
        this.f9669f = new WorkConstraintsTracker(context, aVar2, this);
        this.f9671h = new DelayedWorkTracker(this, aVar.m34961e());
    }

    @VisibleForTesting
    public GreedyScheduler(@NonNull Context context, @NonNull WorkManagerImpl jVar, @NonNull WorkConstraintsTracker dVar) {
        this.f9667d = context;
        this.f9668e = jVar;
        this.f9669f = dVar;
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m34688a(@NonNull DelayedWorkTracker aVar) {
        this.f9671h = aVar;
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo34617a(@NonNull WorkSpec... rVarArr) {
        if (this.f9666b == null) {
            this.f9666b = Boolean.valueOf(TextUtils.equals(this.f9667d.getPackageName(), m34685c()));
        }
        if (!this.f9666b.booleanValue()) {
            Logger.m34419a().mo34414c(f9665c, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        m34687b();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (WorkSpec rVar : rVarArr) {
            long c = rVar.m34746c();
            long currentTimeMillis = System.currentTimeMillis();
            if (rVar.f9588c == WorkInfo.State.ENQUEUED) {
                if (currentTimeMillis < c) {
                    DelayedWorkTracker aVar = this.f9671h;
                    if (aVar != null) {
                        aVar.m34690a(rVar);
                    }
                } else if (!rVar.m34745d()) {
                    Logger.m34419a().mo34415b(f9665c, String.format("Starting work for %s", rVar.f9587b), new Throwable[0]);
                    this.f9668e.m34563g(rVar.f9587b);
                } else if (Build.VERSION.SDK_INT >= 23 && rVar.f9596k.m34936c()) {
                    Logger.m34419a().mo34415b(f9665c, String.format("Ignoring WorkSpec %s, Requires device idle.", rVar), new Throwable[0]);
                } else if (Build.VERSION.SDK_INT < 24 || !rVar.f9596k.m34928i()) {
                    hashSet.add(rVar);
                    hashSet2.add(rVar.f9587b);
                } else {
                    Logger.m34419a().mo34415b(f9665c, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", rVar), new Throwable[0]);
                }
            }
        }
        synchronized (this.f9673j) {
            if (!hashSet.isEmpty()) {
                Logger.m34419a().mo34415b(f9665c, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                this.f9670g.addAll(hashSet);
                this.f9669f.m34789a(this.f9670g);
            }
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo34618a(@NonNull String str) {
        if (this.f9666b == null) {
            this.f9666b = Boolean.valueOf(TextUtils.equals(this.f9667d.getPackageName(), m34685c()));
        }
        if (!this.f9666b.booleanValue()) {
            Logger.m34419a().mo34414c(f9665c, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        m34687b();
        Logger.m34419a().mo34415b(f9665c, String.format("Cancelling work ID %s", str), new Throwable[0]);
        DelayedWorkTracker aVar = this.f9671h;
        if (aVar != null) {
            aVar.m34689a(str);
        }
        this.f9668e.m34561h(str);
    }

    @Override // androidx.work.impl.p063a.WorkConstraintsCallback
    /* renamed from: a */
    public void mo34432a(@NonNull List<String> list) {
        for (String str : list) {
            Logger.m34419a().mo34415b(f9665c, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f9668e.m34563g(str);
        }
    }

    @Override // androidx.work.impl.p063a.WorkConstraintsCallback
    /* renamed from: b */
    public void mo34431b(@NonNull List<String> list) {
        for (String str : list) {
            Logger.m34419a().mo34415b(f9665c, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f9668e.m34561h(str);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo34603a(@NonNull String str, boolean z) {
        m34686b(str);
    }

    /* renamed from: b */
    private void m34686b(@NonNull String str) {
        synchronized (this.f9673j) {
            Iterator<WorkSpec> it = this.f9670g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WorkSpec next = it.next();
                if (next.f9587b.equals(str)) {
                    Logger.m34419a().mo34415b(f9665c, String.format("Stopping tracking for %s", str), new Throwable[0]);
                    this.f9670g.remove(next);
                    this.f9669f.m34789a(this.f9670g);
                    break;
                }
            }
        }
    }

    /* renamed from: b */
    private void m34687b() {
        if (!this.f9672i) {
            this.f9668e.m34557k().m34631a(this);
            this.f9672i = true;
        }
    }

    @Nullable
    /* renamed from: c */
    private String m34685c() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread", false, GreedyScheduler.class.getClassLoader());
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
            Logger.m34419a().mo34415b(f9665c, "Unable to check ActivityThread for processName", th);
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) this.f9667d.getSystemService("activity");
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.isEmpty())) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return null;
    }
}
