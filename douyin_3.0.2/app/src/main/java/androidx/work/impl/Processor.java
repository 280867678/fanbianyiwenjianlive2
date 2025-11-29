package androidx.work.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkerWrapper;
import androidx.work.impl.utils.p067b.AbstractC1201a;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.c */
/* loaded from: classes.dex */
public class Processor implements ExecutionListener {

    /* renamed from: a */
    private static final String f8336a = Logger.m30898a("Processor");

    /* renamed from: b */
    private Context f8337b;

    /* renamed from: c */
    private Configuration f8338c;

    /* renamed from: d */
    private AbstractC1201a f8339d;

    /* renamed from: e */
    private WorkDatabase f8340e;

    /* renamed from: g */
    private List<Scheduler> f8342g;

    /* renamed from: f */
    private Map<String, WorkerWrapper> f8341f = new HashMap();

    /* renamed from: h */
    private Set<String> f8343h = new HashSet();

    /* renamed from: i */
    private final List<ExecutionListener> f8344i = new ArrayList();

    /* renamed from: j */
    private final Object f8345j = new Object();

    public Processor(Context context, Configuration aVar, AbstractC1201a aVar2, WorkDatabase workDatabase, List<Scheduler> list) {
        this.f8337b = context;
        this.f8338c = aVar;
        this.f8339d = aVar2;
        this.f8340e = workDatabase;
        this.f8342g = list;
    }

    /* renamed from: a */
    public boolean m30690a(String str) {
        return m30689a(str, (WorkerParameters.C1112a) null);
    }

    /* renamed from: a */
    public boolean m30689a(String str, WorkerParameters.C1112a aVar) {
        synchronized (this.f8345j) {
            if (this.f8341f.containsKey(str)) {
                Logger.m30900a().mo30896b(f8336a, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                return false;
            }
            WorkerWrapper a = new WorkerWrapper.C1184a(this.f8337b, this.f8338c, this.f8339d, this.f8340e, str).m30621a(this.f8342g).m30622a(aVar).m30624a();
            ListenableFuture<Boolean> a2 = a.m30640a();
            a2.mo23807a(new RunnableC1173a(this, str, a2), this.f8339d.mo30570a());
            this.f8341f.put(str, a);
            this.f8339d.mo30566c().execute(a);
            Logger.m30900a().mo30896b(f8336a, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
            return true;
        }
    }

    /* renamed from: b */
    public boolean m30686b(String str) {
        synchronized (this.f8345j) {
            Logger.m30900a().mo30896b(f8336a, String.format("Processor stopping %s", str), new Throwable[0]);
            WorkerWrapper remove = this.f8341f.remove(str);
            if (remove != null) {
                remove.m30636a(false);
                Logger.m30900a().mo30896b(f8336a, String.format("WorkerWrapper stopped for %s", str), new Throwable[0]);
                return true;
            }
            Logger.m30900a().mo30896b(f8336a, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
    }

    /* renamed from: c */
    public boolean m30685c(String str) {
        synchronized (this.f8345j) {
            Logger.m30900a().mo30896b(f8336a, String.format("Processor cancelling %s", str), new Throwable[0]);
            this.f8343h.add(str);
            WorkerWrapper remove = this.f8341f.remove(str);
            if (remove != null) {
                remove.m30636a(true);
                Logger.m30900a().mo30896b(f8336a, String.format("WorkerWrapper cancelled for %s", str), new Throwable[0]);
                return true;
            }
            Logger.m30900a().mo30896b(f8336a, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
    }

    /* renamed from: d */
    public boolean m30684d(String str) {
        boolean contains;
        synchronized (this.f8345j) {
            contains = this.f8343h.contains(str);
        }
        return contains;
    }

    /* renamed from: a */
    public boolean m30692a() {
        boolean z;
        synchronized (this.f8345j) {
            z = !this.f8341f.isEmpty();
        }
        return z;
    }

    /* renamed from: e */
    public boolean m30683e(@NonNull String str) {
        boolean containsKey;
        synchronized (this.f8345j) {
            containsKey = this.f8341f.containsKey(str);
        }
        return containsKey;
    }

    /* renamed from: a */
    public void m30691a(ExecutionListener aVar) {
        synchronized (this.f8345j) {
            this.f8344i.add(aVar);
        }
    }

    /* renamed from: b */
    public void m30687b(ExecutionListener aVar) {
        synchronized (this.f8345j) {
            this.f8344i.remove(aVar);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo30688a(@NonNull String str, boolean z) {
        synchronized (this.f8345j) {
            this.f8341f.remove(str);
            Logger.m30900a().mo30896b(f8336a, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z)), new Throwable[0]);
            for (ExecutionListener aVar : this.f8344i) {
                aVar.mo30688a(str, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Processor.java */
    /* renamed from: androidx.work.impl.c$a */
    /* loaded from: classes.dex */
    public static class RunnableC1173a implements Runnable {
        @NonNull

        /* renamed from: a */
        private ExecutionListener f8346a;
        @NonNull

        /* renamed from: b */
        private String f8347b;
        @NonNull

        /* renamed from: c */
        private ListenableFuture<Boolean> f8348c;

        RunnableC1173a(@NonNull ExecutionListener aVar, @NonNull String str, @NonNull ListenableFuture<Boolean> aVar2) {
            this.f8346a = aVar;
            this.f8347b = str;
            this.f8348c = aVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                z = this.f8348c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z = true;
            }
            this.f8346a.mo30688a(this.f8347b, z);
        }
    }
}
