package com.google.android.exoplayer2.offline;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.b;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.b0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class DownloadManager {
    public static final int p = 1;
    public static final int q = 5;
    private static final String r = "DownloadManager";
    private static final boolean s = false;

    /* renamed from: a  reason: collision with root package name */
    private final e f4992a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4993b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4994c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.android.exoplayer2.offline.a f4995d;
    private final b.a[] e;
    private final ArrayList<Task> f;
    private final ArrayList<Task> g;
    private final Handler h;
    private final HandlerThread i;
    private final Handler j;
    private final CopyOnWriteArraySet<d> k;
    private int l;
    private boolean m;
    private boolean n;
    private boolean o;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Task implements Runnable {
        public static final int w0 = 5;
        public static final int x0 = 6;
        public static final int y0 = 7;
        private final int o0;
        private final DownloadManager p0;
        private final com.google.android.exoplayer2.offline.b q0;
        private final int r0;
        private volatile int s0;
        private volatile com.google.android.exoplayer2.offline.d t0;
        private Thread u0;
        private Throwable v0;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface InternalState {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Task.this.a(5, 3);
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ Throwable o0;

            b(Throwable th) {
                this.o0 = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!Task.this.a(1, this.o0 != null ? 4 : 2, this.o0) && !Task.this.a(6, 3) && !Task.this.a(7, 0)) {
                    throw new IllegalStateException();
                }
            }
        }

        /* synthetic */ Task(int i, DownloadManager downloadManager, com.google.android.exoplayer2.offline.b bVar, int i2, a aVar) {
            this(i, downloadManager, bVar, i2);
        }

        private void h() {
            if (this.t0 != null) {
                this.t0.cancel();
            }
            this.u0.interrupt();
        }

        private int i() {
            int i = this.s0;
            if (i == 5) {
                return 0;
            }
            if (i == 6 || i == 7) {
                return 1;
            }
            return this.s0;
        }

        private String j() {
            int i = this.s0;
            return (i == 5 || i == 6) ? "CANCELING" : i != 7 ? TaskState.a(this.s0) : "STOPPING";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k() {
            if (a(0, 1)) {
                this.u0 = new Thread(this);
                this.u0.start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l() {
            if (a(1, 7)) {
                DownloadManager.b("Stopping", this);
                this.u0.interrupt();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            DownloadManager.b("Task is started", this);
            try {
                this.t0 = this.q0.a(this.p0.f4992a);
                if (this.q0.f5011d) {
                    this.t0.remove();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!Thread.interrupted()) {
                        try {
                            this.t0.c();
                            break;
                        } catch (IOException e) {
                            long b2 = this.t0.b();
                            if (b2 != j) {
                                DownloadManager.b("Reset error count. downloadedBytes = " + b2, this);
                                j = b2;
                                i = 0;
                            }
                            if (this.s0 != 1 || (i = i + 1) > this.r0) {
                                throw e;
                            }
                            DownloadManager.b("Download error. Retry " + i, this);
                            Thread.sleep((long) a(i));
                        }
                    }
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.p0.h.post(new b(th));
        }

        public String toString() {
            return super.toString();
        }

        private Task(int i, DownloadManager downloadManager, com.google.android.exoplayer2.offline.b bVar, int i2) {
            this.o0 = i;
            this.p0 = downloadManager;
            this.q0 = bVar;
            this.s0 = 0;
            this.r0 = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean f() {
            return this.s0 == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            if (a(0, 5)) {
                this.p0.h.post(new a());
            } else if (a(1, 6)) {
                h();
            }
        }

        public TaskState b() {
            return new TaskState(this.o0, this.q0, i(), a(), c(), this.v0, null);
        }

        public long c() {
            if (this.t0 != null) {
                return this.t0.b();
            }
            return 0L;
        }

        public boolean d() {
            return this.s0 == 5 || this.s0 == 1 || this.s0 == 7 || this.s0 == 6;
        }

        public boolean e() {
            return this.s0 == 4 || this.s0 == 2 || this.s0 == 3;
        }

        public float a() {
            if (this.t0 != null) {
                return this.t0.a();
            }
            return -1.0f;
        }

        private static String a(byte[] bArr) {
            if (bArr.length > 100) {
                return "<data is too long>";
            }
            return '\'' + b0.a(bArr) + '\'';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2) {
            return a(i, i2, (Throwable) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2, Throwable th) {
            boolean z = false;
            if (this.s0 != i) {
                return false;
            }
            this.s0 = i2;
            this.v0 = th;
            if (this.s0 != i()) {
                z = true;
            }
            if (!z) {
                this.p0.b(this);
            }
            return true;
        }

        private int a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }

    /* loaded from: classes.dex */
    public static final class TaskState {
        public static final int g = 0;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 3;
        public static final int k = 4;

        /* renamed from: a  reason: collision with root package name */
        public final int f4996a;

        /* renamed from: b  reason: collision with root package name */
        public final com.google.android.exoplayer2.offline.b f4997b;

        /* renamed from: c  reason: collision with root package name */
        public final int f4998c;

        /* renamed from: d  reason: collision with root package name */
        public final float f4999d;
        public final long e;
        public final Throwable f;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface State {
        }

        /* synthetic */ TaskState(int i2, com.google.android.exoplayer2.offline.b bVar, int i3, float f, long j2, Throwable th, a aVar) {
            this(i2, bVar, i3, f, j2, th);
        }

        public static String a(int i2) {
            if (i2 == 0) {
                return "QUEUED";
            }
            if (i2 == 1) {
                return "STARTED";
            }
            if (i2 == 2) {
                return "COMPLETED";
            }
            if (i2 == 3) {
                return "CANCELED";
            }
            if (i2 == 4) {
                return "FAILED";
            }
            throw new IllegalStateException();
        }

        private TaskState(int i2, com.google.android.exoplayer2.offline.b bVar, int i3, float f, long j2, Throwable th) {
            this.f4996a = i2;
            this.f4997b = bVar;
            this.f4998c = i3;
            this.f4999d = f;
            this.e = j2;
            this.f = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ ConditionVariable o0;

        a(ConditionVariable conditionVariable) {
            this.o0 = conditionVariable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.open();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* loaded from: classes.dex */
        class a implements Runnable {
            final /* synthetic */ com.google.android.exoplayer2.offline.b[] o0;

            a(com.google.android.exoplayer2.offline.b[] bVarArr) {
                this.o0 = bVarArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!DownloadManager.this.n) {
                    ArrayList arrayList = new ArrayList(DownloadManager.this.f);
                    DownloadManager.this.f.clear();
                    for (com.google.android.exoplayer2.offline.b bVar : this.o0) {
                        DownloadManager.this.b(bVar);
                    }
                    DownloadManager.b("Tasks are created.");
                    DownloadManager.this.m = true;
                    Iterator it = DownloadManager.this.k.iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).b(DownloadManager.this);
                    }
                    if (!arrayList.isEmpty()) {
                        DownloadManager.this.f.addAll(arrayList);
                        DownloadManager.this.l();
                    }
                    DownloadManager.this.k();
                    for (int i = 0; i < DownloadManager.this.f.size(); i++) {
                        Task task = (Task) DownloadManager.this.f.get(i);
                        if (task.s0 == 0) {
                            DownloadManager.this.a(task);
                        }
                    }
                }
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.android.exoplayer2.offline.b[] bVarArr;
            try {
                bVarArr = DownloadManager.this.f4995d.a(DownloadManager.this.e);
                DownloadManager.b("Action file is loaded.");
            } catch (Throwable th) {
                Log.e(DownloadManager.r, "Action file loading failed.", th);
                bVarArr = new com.google.android.exoplayer2.offline.b[0];
            }
            DownloadManager.this.h.post(new a(bVarArr));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        final /* synthetic */ com.google.android.exoplayer2.offline.b[] o0;

        c(com.google.android.exoplayer2.offline.b[] bVarArr) {
            this.o0 = bVarArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DownloadManager.this.f4995d.a(this.o0);
                DownloadManager.b("Actions persisted.");
            } catch (IOException e) {
                Log.e(DownloadManager.r, "Persisting actions failed.", e);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(DownloadManager downloadManager);

        void a(DownloadManager downloadManager, TaskState taskState);

        void b(DownloadManager downloadManager);
    }

    public DownloadManager(Cache cache, h.a aVar, File file, b.a... aVarArr) {
        this(new e(cache, aVar), file, aVarArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
    }

    private void j() {
        if (d()) {
            b("Notify idle state");
            Iterator<d> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        com.google.android.exoplayer2.offline.b bVar;
        boolean z;
        if (this.m && !this.n) {
            boolean z2 = this.o || this.g.size() == this.f4993b;
            for (int i = 0; i < this.f.size(); i++) {
                Task task = this.f.get(i);
                if (task.f() && ((z = (bVar = task.q0).f5011d) || !z2)) {
                    int i2 = 0;
                    boolean z3 = true;
                    while (true) {
                        if (i2 >= i) {
                            break;
                        }
                        Task task2 = this.f.get(i2);
                        if (task2.q0.a(bVar)) {
                            if (z) {
                                b(task + " clashes with " + task2);
                                task2.g();
                                z3 = false;
                            } else if (task2.q0.f5011d) {
                                z2 = true;
                                z3 = false;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (z3) {
                        task.k();
                        if (!z) {
                            this.g.add(task);
                            z2 = this.g.size() == this.f4993b;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (!this.n) {
            com.google.android.exoplayer2.offline.b[] bVarArr = new com.google.android.exoplayer2.offline.b[this.f.size()];
            for (int i = 0; i < this.f.size(); i++) {
                bVarArr[i] = this.f.get(i).q0;
            }
            this.j.post(new c(bVarArr));
        }
    }

    public DownloadManager(e eVar, File file, b.a... aVarArr) {
        this(eVar, 1, 5, file, aVarArr);
    }

    private void i() {
        this.j.post(new b());
    }

    public int c() {
        com.google.android.exoplayer2.util.a.b(!this.n);
        return this.f.size();
    }

    public boolean d() {
        com.google.android.exoplayer2.util.a.b(!this.n);
        if (!this.m) {
            return false;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.get(i).d()) {
                return false;
            }
        }
        return true;
    }

    public boolean e() {
        com.google.android.exoplayer2.util.a.b(!this.n);
        return this.m;
    }

    public void f() {
        if (!this.n) {
            this.n = true;
            for (int i = 0; i < this.f.size(); i++) {
                this.f.get(i).l();
            }
            ConditionVariable conditionVariable = new ConditionVariable();
            this.j.post(new a(conditionVariable));
            conditionVariable.block();
            this.i.quit();
            b("Released");
        }
    }

    public void g() {
        com.google.android.exoplayer2.util.a.b(!this.n);
        if (this.o) {
            this.o = false;
            k();
            b("Downloads are started");
        }
    }

    public void h() {
        com.google.android.exoplayer2.util.a.b(!this.n);
        if (!this.o) {
            this.o = true;
            for (int i = 0; i < this.g.size(); i++) {
                this.g.get(i).l();
            }
            b("Downloads are stopping");
        }
    }

    public DownloadManager(e eVar, int i, int i2, File file, b.a... aVarArr) {
        com.google.android.exoplayer2.util.a.a(aVarArr.length > 0, "At least one Deserializer is required.");
        this.f4992a = eVar;
        this.f4993b = i;
        this.f4994c = i2;
        this.f4995d = new com.google.android.exoplayer2.offline.a(file);
        this.e = aVarArr;
        this.o = true;
        this.f = new ArrayList<>();
        this.g = new ArrayList<>();
        Looper myLooper = Looper.myLooper();
        this.h = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper);
        this.i = new HandlerThread("DownloadManager file i/o");
        this.i.start();
        this.j = new Handler(this.i.getLooper());
        this.k = new CopyOnWriteArraySet<>();
        i();
        b("Created");
    }

    public void b(d dVar) {
        this.k.remove(dVar);
    }

    public int b() {
        int i = 0;
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (!this.f.get(i2).q0.f5011d) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task b(com.google.android.exoplayer2.offline.b bVar) {
        int i = this.l;
        this.l = i + 1;
        Task task = new Task(i, this, bVar, this.f4994c, null);
        this.f.add(task);
        b("Task is added", task);
        return task;
    }

    public void a(d dVar) {
        this.k.add(dVar);
    }

    public int a(byte[] bArr) throws IOException {
        com.google.android.exoplayer2.util.a.b(!this.n);
        return a(com.google.android.exoplayer2.offline.b.a(this.e, new ByteArrayInputStream(bArr)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Task task) {
        if (!this.n) {
            boolean z = !task.d();
            if (z) {
                this.g.remove(task);
            }
            a(task);
            if (task.e()) {
                this.f.remove(task);
                l();
            }
            if (z) {
                k();
                j();
            }
        }
    }

    public int a(com.google.android.exoplayer2.offline.b bVar) {
        com.google.android.exoplayer2.util.a.b(!this.n);
        Task b2 = b(bVar);
        if (this.m) {
            l();
            k();
            if (b2.s0 == 0) {
                a(b2);
            }
        }
        return b2.o0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, Task task) {
        b(str + ": " + task);
    }

    @Nullable
    public TaskState a(int i) {
        com.google.android.exoplayer2.util.a.b(!this.n);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            Task task = this.f.get(i2);
            if (task.o0 == i) {
                return task.b();
            }
        }
        return null;
    }

    public TaskState[] a() {
        com.google.android.exoplayer2.util.a.b(!this.n);
        TaskState[] taskStateArr = new TaskState[this.f.size()];
        for (int i = 0; i < taskStateArr.length; i++) {
            taskStateArr[i] = this.f.get(i).b();
        }
        return taskStateArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Task task) {
        b("Task state is changed", task);
        TaskState b2 = task.b();
        Iterator<d> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().a(this, b2);
        }
    }
}
