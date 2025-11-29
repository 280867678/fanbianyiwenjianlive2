package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.work.Configuration;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkerWrapper;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.d */
/* loaded from: classes.dex */
public class Processor implements ExecutionListener, ForegroundProcessor {

    /* renamed from: a */
    private static final String f9757a = Logger.m34417a("Processor");

    /* renamed from: b */
    private static final String f9758b = "ProcessorForegroundLck";

    /* renamed from: d */
    private Context f9760d;

    /* renamed from: e */
    private Configuration f9761e;

    /* renamed from: f */
    private AbstractC1391a f9762f;

    /* renamed from: g */
    private WorkDatabase f9763g;

    /* renamed from: j */
    private List<Scheduler> f9766j;

    /* renamed from: i */
    private Map<String, WorkerWrapper> f9765i = new HashMap();

    /* renamed from: h */
    private Map<String, WorkerWrapper> f9764h = new HashMap();

    /* renamed from: k */
    private Set<String> f9767k = new HashSet();

    /* renamed from: l */
    private final List<ExecutionListener> f9768l = new ArrayList();
    @Nullable

    /* renamed from: c */
    private PowerManager.WakeLock f9759c = null;

    /* renamed from: m */
    private final Object f9769m = new Object();

    public Processor(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<Scheduler> list) {
        this.f9760d = context;
        this.f9761e = aVar;
        this.f9762f = aVar2;
        this.f9763g = workDatabase;
        this.f9766j = list;
    }

    /* renamed from: a */
    public boolean m34630a(@NonNull String str) {
        return m34629a(str, (WorkerParameters.C1295a) null);
    }

    /* renamed from: a */
    public boolean m34629a(@NonNull String str, @Nullable WorkerParameters.C1295a aVar) {
        synchronized (this.f9769m) {
            if (m34621g(str)) {
                Logger.m34419a().mo34415b(f9757a, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                return false;
            }
            WorkerWrapper a = new WorkerWrapper.C1374a(this.f9760d, this.f9761e, this.f9762f, this, this.f9763g, str).m34533a(this.f9766j).m34534a(aVar).m34536a();
            ListenableFuture<Boolean> a2 = a.m34551a();
            a2.mo26392a(new RunnableC1355a(this, str, a2), this.f9762f.mo34481a());
            this.f9765i.put(str, a);
            this.f9762f.mo34479b().execute(a);
            Logger.m34419a().mo34415b(f9757a, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
            return true;
        }
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    /* renamed from: a */
    public void mo34610a(@NonNull String str, @NonNull ForegroundInfo fVar) {
        synchronized (this.f9769m) {
            Logger.m34419a().mo34414c(f9757a, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
            WorkerWrapper remove = this.f9765i.remove(str);
            if (remove != null) {
                if (this.f9759c == null) {
                    this.f9759c = WakeLocks.m34441a(this.f9760d, f9758b);
                    this.f9759c.acquire();
                }
                this.f9764h.put(str, remove);
                ContextCompat.m39736a(this.f9760d, SystemForegroundDispatcher.m34606a(this.f9760d, str, fVar));
            }
        }
    }

    /* renamed from: b */
    public boolean m34625b(@NonNull String str) {
        boolean a;
        synchronized (this.f9769m) {
            Logger.m34419a().mo34415b(f9757a, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            a = m34628a(str, this.f9764h.remove(str));
        }
        return a;
    }

    /* renamed from: c */
    public boolean m34624c(@NonNull String str) {
        boolean a;
        synchronized (this.f9769m) {
            Logger.m34419a().mo34415b(f9757a, String.format("Processor stopping background work %s", str), new Throwable[0]);
            a = m34628a(str, this.f9765i.remove(str));
        }
        return a;
    }

    /* renamed from: d */
    public boolean m34623d(@NonNull String str) {
        boolean a;
        synchronized (this.f9769m) {
            boolean z = true;
            Logger.m34419a().mo34415b(f9757a, String.format("Processor cancelling %s", str), new Throwable[0]);
            this.f9767k.add(str);
            WorkerWrapper remove = this.f9764h.remove(str);
            if (remove == null) {
                z = false;
            }
            if (remove == null) {
                remove = this.f9765i.remove(str);
            }
            a = m34628a(str, remove);
            if (z) {
                m34627b();
            }
        }
        return a;
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    /* renamed from: e */
    public void mo34609e(@NonNull String str) {
        synchronized (this.f9769m) {
            this.f9764h.remove(str);
            m34627b();
        }
    }

    /* renamed from: f */
    public boolean m34622f(@NonNull String str) {
        boolean contains;
        synchronized (this.f9769m) {
            contains = this.f9767k.contains(str);
        }
        return contains;
    }

    /* renamed from: a */
    public boolean m34632a() {
        boolean z;
        synchronized (this.f9769m) {
            if (this.f9765i.isEmpty() && this.f9764h.isEmpty()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: g */
    public boolean m34621g(@NonNull String str) {
        boolean z;
        synchronized (this.f9769m) {
            if (!this.f9765i.containsKey(str) && !this.f9764h.containsKey(str)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: h */
    public boolean m34620h(@NonNull String str) {
        boolean containsKey;
        synchronized (this.f9769m) {
            containsKey = this.f9764h.containsKey(str);
        }
        return containsKey;
    }

    /* renamed from: a */
    public void m34631a(@NonNull ExecutionListener bVar) {
        synchronized (this.f9769m) {
            this.f9768l.add(bVar);
        }
    }

    /* renamed from: b */
    public void m34626b(@NonNull ExecutionListener bVar) {
        synchronized (this.f9769m) {
            this.f9768l.remove(bVar);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo34603a(@NonNull String str, boolean z) {
        synchronized (this.f9769m) {
            this.f9765i.remove(str);
            Logger.m34419a().mo34415b(f9757a, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z)), new Throwable[0]);
            for (ExecutionListener bVar : this.f9768l) {
                bVar.mo34603a(str, z);
            }
        }
    }

    /* renamed from: b */
    private void m34627b() {
        synchronized (this.f9769m) {
            if (!(!this.f9764h.isEmpty())) {
                SystemForegroundService c = SystemForegroundService.m34612c();
                if (c != null) {
                    Logger.m34419a().mo34415b(f9757a, "No more foreground work. Stopping SystemForegroundService", new Throwable[0]);
                    c.m34613b();
                } else {
                    Logger.m34419a().mo34415b(f9757a, "No more foreground work. SystemForegroundService is already stopped", new Throwable[0]);
                }
                if (this.f9759c != null) {
                    this.f9759c.release();
                    this.f9759c = null;
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m34628a(@NonNull String str, @Nullable WorkerWrapper kVar) {
        if (kVar != null) {
            kVar.m34545c();
            Logger.m34419a().mo34415b(f9757a, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
            return true;
        }
        Logger.m34419a().mo34415b(f9757a, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Processor.java */
    /* renamed from: androidx.work.impl.d$a */
    /* loaded from: classes.dex */
    public static class RunnableC1355a implements Runnable {
        @NonNull

        /* renamed from: a */
        private ExecutionListener f9770a;
        @NonNull

        /* renamed from: b */
        private String f9771b;
        @NonNull

        /* renamed from: c */
        private ListenableFuture<Boolean> f9772c;

        RunnableC1355a(@NonNull ExecutionListener bVar, @NonNull String str, @NonNull ListenableFuture<Boolean> aVar) {
            this.f9770a = bVar;
            this.f9771b = str;
            this.f9772c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                z = this.f9772c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z = true;
            }
            this.f9770a.mo34603a(this.f9771b, z);
        }
    }
}
