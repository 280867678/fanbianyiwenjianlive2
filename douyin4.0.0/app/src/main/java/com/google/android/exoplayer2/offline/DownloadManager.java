package com.google.android.exoplayer2.offline;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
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

    /* renamed from: a */
    public static final int f17564a = 1;

    /* renamed from: b */
    public static final int f17565b = 5;

    /* renamed from: c */
    private static final String f17566c = "DownloadManager";

    /* renamed from: d */
    private static final boolean f17567d = false;

    /* renamed from: e */
    private final DownloaderConstructorHelper f17568e;

    /* renamed from: f */
    private final int f17569f;

    /* renamed from: g */
    private final int f17570g;

    /* renamed from: h */
    private final ActionFile f17571h;

    /* renamed from: i */
    private final DownloadAction.AbstractC2618a[] f17572i;

    /* renamed from: j */
    private final ArrayList<Task> f17573j;

    /* renamed from: k */
    private final ArrayList<Task> f17574k;

    /* renamed from: l */
    private final Handler f17575l;

    /* renamed from: m */
    private final HandlerThread f17576m;

    /* renamed from: n */
    private final Handler f17577n;

    /* renamed from: o */
    private final CopyOnWriteArraySet<AbstractC2613a> f17578o;

    /* renamed from: p */
    private int f17579p;

    /* renamed from: q */
    private boolean f17580q;

    /* renamed from: r */
    private boolean f17581r;

    /* renamed from: s */
    private boolean f17582s;

    /* renamed from: com.google.android.exoplayer2.offline.DownloadManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC2613a {
        /* renamed from: a */
        void mo24926a(DownloadManager downloadManager);

        /* renamed from: a */
        void mo24925a(DownloadManager downloadManager, TaskState taskState);

        /* renamed from: b */
        void mo24924b(DownloadManager downloadManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m24988b(String str) {
    }

    public DownloadManager(Cache cache, DataSource.AbstractC2848a aVar, File file, DownloadAction.AbstractC2618a... aVarArr) {
        this(new DownloaderConstructorHelper(cache, aVar), file, aVarArr);
    }

    public DownloadManager(DownloaderConstructorHelper eVar, File file, DownloadAction.AbstractC2618a... aVarArr) {
        this(eVar, 1, 5, file, aVarArr);
    }

    public DownloadManager(DownloaderConstructorHelper eVar, int i, int i2, File file, DownloadAction.AbstractC2618a... aVarArr) {
        Assertions.m22986a(aVarArr.length > 0, "At least one Deserializer is required.");
        this.f17568e = eVar;
        this.f17569f = i;
        this.f17570g = i2;
        this.f17571h = new ActionFile(file);
        this.f17572i = aVarArr;
        this.f17582s = true;
        this.f17573j = new ArrayList<>();
        this.f17574k = new ArrayList<>();
        Looper myLooper = Looper.myLooper();
        this.f17575l = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper);
        this.f17576m = new HandlerThread("DownloadManager file i/o");
        this.f17576m.start();
        this.f17577n = new Handler(this.f17576m.getLooper());
        this.f17578o = new CopyOnWriteArraySet<>();
        m24971k();
        m24988b("Created");
    }

    /* renamed from: a */
    public void m25003a(AbstractC2613a aVar) {
        this.f17578o.add(aVar);
    }

    /* renamed from: b */
    public void m24992b(AbstractC2613a aVar) {
        this.f17578o.remove(aVar);
    }

    /* renamed from: a */
    public void m25006a() {
        Assertions.m22985b(!this.f17581r);
        if (this.f17582s) {
            this.f17582s = false;
            m24974i();
            m24988b("Downloads are started");
        }
    }

    /* renamed from: b */
    public void m24994b() {
        Assertions.m22985b(!this.f17581r);
        if (!this.f17582s) {
            this.f17582s = true;
            for (int i = 0; i < this.f17574k.size(); i++) {
                this.f17574k.get(i).m24946k();
            }
            m24988b("Downloads are stopping");
        }
    }

    /* renamed from: a */
    public int m24995a(byte[] bArr) throws IOException {
        Assertions.m22985b(!this.f17581r);
        return m24998a(DownloadAction.m24912a(this.f17572i, new ByteArrayInputStream(bArr)));
    }

    /* renamed from: a */
    public int m24998a(DownloadAction bVar) {
        Assertions.m22985b(!this.f17581r);
        Task b = m24989b(bVar);
        if (this.f17580q) {
            m24970l();
            m24974i();
            if (b.f17597h == 0) {
                m24993b(b);
            }
        }
        return b.f17593d;
    }

    /* renamed from: c */
    public int m24986c() {
        Assertions.m22985b(!this.f17581r);
        return this.f17573j.size();
    }

    /* renamed from: d */
    public int m24984d() {
        int i = 0;
        for (int i2 = 0; i2 < this.f17573j.size(); i2++) {
            if (!this.f17573j.get(i2).f17595f.f17652d) {
                i++;
            }
        }
        return i;
    }

    @Nullable
    /* renamed from: a */
    public TaskState m25005a(int i) {
        Assertions.m22985b(!this.f17581r);
        for (int i2 = 0; i2 < this.f17573j.size(); i2++) {
            Task task = this.f17573j.get(i2);
            if (task.f17593d == i) {
                return task.m24969a();
            }
        }
        return null;
    }

    /* renamed from: e */
    public TaskState[] m24982e() {
        Assertions.m22985b(!this.f17581r);
        TaskState[] taskStateArr = new TaskState[this.f17573j.size()];
        for (int i = 0; i < taskStateArr.length; i++) {
            taskStateArr[i] = this.f17573j.get(i).m24969a();
        }
        return taskStateArr;
    }

    /* renamed from: f */
    public boolean m24980f() {
        Assertions.m22985b(!this.f17581r);
        return this.f17580q;
    }

    /* renamed from: g */
    public boolean m24978g() {
        Assertions.m22985b(!this.f17581r);
        if (!this.f17580q) {
            return false;
        }
        for (int i = 0; i < this.f17573j.size(); i++) {
            if (this.f17573j.get(i).m24959c()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public void m24976h() {
        if (!this.f17581r) {
            this.f17581r = true;
            for (int i = 0; i < this.f17573j.size(); i++) {
                this.f17573j.get(i).m24946k();
            }
            final ConditionVariable conditionVariable = new ConditionVariable();
            this.f17577n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.1
                @Override // java.lang.Runnable
                public void run() {
                    conditionVariable.open();
                }
            });
            conditionVariable.block();
            this.f17576m.quit();
            m24988b("Released");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Task m24989b(DownloadAction bVar) {
        int i = this.f17579p;
        this.f17579p = i + 1;
        Task task = new Task(i, this, bVar, this.f17570g);
        this.f17573j.add(task);
        m24987b("Task is added", task);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m24974i() {
        DownloadAction bVar;
        boolean z;
        if (this.f17580q && !this.f17581r) {
            boolean z2 = this.f17582s || this.f17574k.size() == this.f17569f;
            for (int i = 0; i < this.f17573j.size(); i++) {
                Task task = this.f17573j.get(i);
                if (task.m24948i() && ((z = (bVar = task.f17595f).f17652d) || !z2)) {
                    int i2 = 0;
                    boolean z3 = true;
                    while (true) {
                        if (i2 >= i) {
                            break;
                        }
                        Task task2 = this.f17573j.get(i2);
                        if (task2.f17595f.mo24904a(bVar)) {
                            if (z) {
                                m24988b(task + " clashes with " + task2);
                                task2.m24947j();
                                z3 = false;
                            } else if (task2.f17595f.f17652d) {
                                z2 = true;
                                z3 = false;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (z3) {
                        task.m24949h();
                        if (!z) {
                            this.f17574k.add(task);
                            z2 = this.f17574k.size() == this.f17569f;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    private void m24972j() {
        if (m24978g()) {
            m24988b("Notify idle state");
            Iterator<AbstractC2613a> it = this.f17578o.iterator();
            while (it.hasNext()) {
                it.next().mo24924b(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25004a(Task task) {
        if (!this.f17581r) {
            boolean z = !task.m24959c();
            if (z) {
                this.f17574k.remove(task);
            }
            m24993b(task);
            if (task.m24961b()) {
                this.f17573j.remove(task);
                m24970l();
            }
            if (z) {
                m24974i();
                m24972j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m24993b(Task task) {
        m24987b("Task state is changed", task);
        TaskState a = task.m24969a();
        Iterator<AbstractC2613a> it = this.f17578o.iterator();
        while (it.hasNext()) {
            it.next().mo24925a(this, a);
        }
    }

    /* renamed from: k */
    private void m24971k() {
        this.f17577n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.2
            @Override // java.lang.Runnable
            public void run() {
                final DownloadAction[] bVarArr;
                try {
                    bVarArr = DownloadManager.this.f17571h.m24916a(DownloadManager.this.f17572i);
                    DownloadManager.m24988b("Action file is loaded.");
                } catch (Throwable th) {
                    Log.e(DownloadManager.f17566c, "Action file loading failed.", th);
                    bVarArr = new DownloadAction[0];
                }
                DownloadManager.this.f17575l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!DownloadManager.this.f17581r) {
                            ArrayList arrayList = new ArrayList(DownloadManager.this.f17573j);
                            DownloadManager.this.f17573j.clear();
                            for (DownloadAction bVar : bVarArr) {
                                DownloadManager.this.m24989b(bVar);
                            }
                            DownloadManager.m24988b("Tasks are created.");
                            DownloadManager.this.f17580q = true;
                            Iterator it = DownloadManager.this.f17578o.iterator();
                            while (it.hasNext()) {
                                ((AbstractC2613a) it.next()).mo24926a(DownloadManager.this);
                            }
                            if (!arrayList.isEmpty()) {
                                DownloadManager.this.f17573j.addAll(arrayList);
                                DownloadManager.this.m24970l();
                            }
                            DownloadManager.this.m24974i();
                            for (int i = 0; i < DownloadManager.this.f17573j.size(); i++) {
                                Task task = (Task) DownloadManager.this.f17573j.get(i);
                                if (task.f17597h == 0) {
                                    DownloadManager.this.m24993b(task);
                                }
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m24970l() {
        if (!this.f17581r) {
            final DownloadAction[] bVarArr = new DownloadAction[this.f17573j.size()];
            for (int i = 0; i < this.f17573j.size(); i++) {
                bVarArr[i] = this.f17573j.get(i).f17595f;
            }
            this.f17577n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DownloadManager.this.f17571h.m24915a(bVarArr);
                        DownloadManager.m24988b("Actions persisted.");
                    } catch (IOException e) {
                        Log.e(DownloadManager.f17566c, "Persisting actions failed.", e);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m24987b(String str, Task task) {
        m24988b(str + ": " + task);
    }

    /* loaded from: classes.dex */
    public static final class TaskState {

        /* renamed from: a */
        public static final int f17604a = 0;

        /* renamed from: b */
        public static final int f17605b = 1;

        /* renamed from: c */
        public static final int f17606c = 2;

        /* renamed from: d */
        public static final int f17607d = 3;

        /* renamed from: e */
        public static final int f17608e = 4;

        /* renamed from: f */
        public final int f17609f;

        /* renamed from: g */
        public final DownloadAction f17610g;

        /* renamed from: h */
        public final int f17611h;

        /* renamed from: i */
        public final float f17612i;

        /* renamed from: j */
        public final long f17613j;

        /* renamed from: k */
        public final Throwable f17614k;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface State {
        }

        /* renamed from: a */
        public static String m24944a(int i) {
            switch (i) {
                case 0:
                    return "QUEUED";
                case 1:
                    return "STARTED";
                case 2:
                    return "COMPLETED";
                case 3:
                    return "CANCELED";
                case 4:
                    return "FAILED";
                default:
                    throw new IllegalStateException();
            }
        }

        private TaskState(int i, DownloadAction bVar, int i2, float f, long j, Throwable th) {
            this.f17609f = i;
            this.f17610g = bVar;
            this.f17611h = i2;
            this.f17612i = f;
            this.f17613j = j;
            this.f17614k = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Task implements Runnable {

        /* renamed from: a */
        public static final int f17590a = 5;

        /* renamed from: b */
        public static final int f17591b = 6;

        /* renamed from: c */
        public static final int f17592c = 7;

        /* renamed from: d */
        private final int f17593d;

        /* renamed from: e */
        private final DownloadManager f17594e;

        /* renamed from: f */
        private final DownloadAction f17595f;

        /* renamed from: g */
        private final int f17596g;

        /* renamed from: h */
        private volatile int f17597h;

        /* renamed from: i */
        private volatile Downloader f17598i;

        /* renamed from: j */
        private Thread f17599j;

        /* renamed from: k */
        private Throwable f17600k;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface InternalState {
        }

        private Task(int i, DownloadManager downloadManager, DownloadAction bVar, int i2) {
            this.f17593d = i;
            this.f17594e = downloadManager;
            this.f17595f = bVar;
            this.f17597h = 0;
            this.f17596g = i2;
        }

        /* renamed from: a */
        public TaskState m24969a() {
            return new TaskState(this.f17593d, this.f17595f, m24951g(), m24957d(), m24955e(), this.f17600k);
        }

        /* renamed from: b */
        public boolean m24961b() {
            return this.f17597h == 4 || this.f17597h == 2 || this.f17597h == 3;
        }

        /* renamed from: c */
        public boolean m24959c() {
            return this.f17597h == 5 || this.f17597h == 1 || this.f17597h == 7 || this.f17597h == 6;
        }

        /* renamed from: d */
        public float m24957d() {
            if (this.f17598i != null) {
                return this.f17598i.mo24894d();
            }
            return -1.0f;
        }

        /* renamed from: e */
        public long m24955e() {
            if (this.f17598i != null) {
                return this.f17598i.mo24895c();
            }
            return 0L;
        }

        public String toString() {
            return super.toString();
        }

        /* renamed from: a */
        private static String m24962a(byte[] bArr) {
            if (bArr.length > 100) {
                return "<data is too long>";
            }
            return '\'' + C2855ab.m22944a(bArr) + '\'';
        }

        /* renamed from: f */
        private String m24953f() {
            switch (this.f17597h) {
                case 5:
                case 6:
                    return "CANCELING";
                case 7:
                    return "STOPPING";
                default:
                    return TaskState.m24944a(this.f17597h);
            }
        }

        /* renamed from: g */
        private int m24951g() {
            switch (this.f17597h) {
                case 5:
                    return 0;
                case 6:
                case 7:
                    return 1;
                default:
                    return this.f17597h;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public void m24949h() {
            if (m24967a(0, 1)) {
                this.f17599j = new Thread(this);
                this.f17599j.start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public boolean m24948i() {
            return this.f17597h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public void m24947j() {
            if (m24967a(0, 5)) {
                this.f17594e.f17575l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.Task.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Task.this.m24967a(5, 3);
                    }
                });
            } else if (m24967a(1, 6)) {
                m24945l();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m24946k() {
            if (m24967a(1, 7)) {
                DownloadManager.m24987b("Stopping", this);
                this.f17599j.interrupt();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m24967a(int i, int i2) {
            return m24966a(i, i2, (Throwable) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m24966a(int i, int i2, Throwable th) {
            boolean z = false;
            if (this.f17597h != i) {
                return false;
            }
            this.f17597h = i2;
            this.f17600k = th;
            if (this.f17597h != m24951g()) {
                z = true;
            }
            if (!z) {
                this.f17594e.m25004a(this);
            }
            return true;
        }

        /* renamed from: l */
        private void m24945l() {
            if (this.f17598i != null) {
                this.f17598i.mo24896b();
            }
            this.f17599j.interrupt();
        }

        @Override // java.lang.Runnable
        public void run() {
            final Throwable th;
            DownloadManager.m24987b("Task is started", this);
            try {
                this.f17598i = this.f17595f.mo24129a(this.f17594e.f17568e);
                if (this.f17595f.f17652d) {
                    this.f17598i.mo24893e();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!Thread.interrupted()) {
                        try {
                            this.f17598i.mo24898a();
                            break;
                        } catch (IOException e) {
                            long c = this.f17598i.mo24895c();
                            if (c != j) {
                                DownloadManager.m24987b("Reset error count. downloadedBytes = " + c, this);
                                j = c;
                                i = 0;
                            }
                            if (this.f17597h != 1 || (i = i + 1) > this.f17596g) {
                                throw e;
                            }
                            DownloadManager.m24987b("Download error. Retry " + i, this);
                            Thread.sleep((long) m24968a(i));
                        }
                    }
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.f17594e.f17575l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.Task.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!Task.this.m24966a(1, th != null ? 4 : 2, th) && !Task.this.m24967a(6, 3) && !Task.this.m24967a(7, 0)) {
                        throw new IllegalStateException();
                    }
                }
            });
        }

        /* renamed from: a */
        private int m24968a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }
}
