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
import com.google.android.exoplayer2.util.C2493ab;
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
    public static final int f15538a = 1;

    /* renamed from: b */
    public static final int f15539b = 5;

    /* renamed from: c */
    private static final String f15540c = "DownloadManager";

    /* renamed from: d */
    private static final boolean f15541d = false;

    /* renamed from: e */
    private final DownloaderConstructorHelper f15542e;

    /* renamed from: f */
    private final int f15543f;

    /* renamed from: g */
    private final int f15544g;

    /* renamed from: h */
    private final ActionFile f15545h;

    /* renamed from: i */
    private final DownloadAction.AbstractC2256a[] f15546i;

    /* renamed from: j */
    private final ArrayList<Task> f15547j;

    /* renamed from: k */
    private final ArrayList<Task> f15548k;

    /* renamed from: l */
    private final Handler f15549l;

    /* renamed from: m */
    private final HandlerThread f15550m;

    /* renamed from: n */
    private final Handler f15551n;

    /* renamed from: o */
    private final CopyOnWriteArraySet<AbstractC2251a> f15552o;

    /* renamed from: p */
    private int f15553p;

    /* renamed from: q */
    private boolean f15554q;

    /* renamed from: r */
    private boolean f15555r;

    /* renamed from: s */
    private boolean f15556s;

    /* renamed from: com.google.android.exoplayer2.offline.DownloadManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC2251a {
        /* renamed from: a */
        void mo22341a(DownloadManager downloadManager);

        /* renamed from: a */
        void mo22340a(DownloadManager downloadManager, TaskState taskState);

        /* renamed from: b */
        void mo22339b(DownloadManager downloadManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m22403b(String str) {
    }

    public DownloadManager(Cache cache, DataSource.AbstractC2486a aVar, File file, DownloadAction.AbstractC2256a... aVarArr) {
        this(new DownloaderConstructorHelper(cache, aVar), file, aVarArr);
    }

    public DownloadManager(DownloaderConstructorHelper eVar, File file, DownloadAction.AbstractC2256a... aVarArr) {
        this(eVar, 1, 5, file, aVarArr);
    }

    public DownloadManager(DownloaderConstructorHelper eVar, int i, int i2, File file, DownloadAction.AbstractC2256a... aVarArr) {
        Assertions.m20401a(aVarArr.length > 0, "At least one Deserializer is required.");
        this.f15542e = eVar;
        this.f15543f = i;
        this.f15544g = i2;
        this.f15545h = new ActionFile(file);
        this.f15546i = aVarArr;
        this.f15556s = true;
        this.f15547j = new ArrayList<>();
        this.f15548k = new ArrayList<>();
        Looper myLooper = Looper.myLooper();
        this.f15549l = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper);
        this.f15550m = new HandlerThread("DownloadManager file i/o");
        this.f15550m.start();
        this.f15551n = new Handler(this.f15550m.getLooper());
        this.f15552o = new CopyOnWriteArraySet<>();
        m22386k();
        m22403b("Created");
    }

    /* renamed from: a */
    public void m22418a(AbstractC2251a aVar) {
        this.f15552o.add(aVar);
    }

    /* renamed from: b */
    public void m22407b(AbstractC2251a aVar) {
        this.f15552o.remove(aVar);
    }

    /* renamed from: a */
    public void m22421a() {
        Assertions.m20400b(!this.f15555r);
        if (this.f15556s) {
            this.f15556s = false;
            m22389i();
            m22403b("Downloads are started");
        }
    }

    /* renamed from: b */
    public void m22409b() {
        Assertions.m20400b(!this.f15555r);
        if (!this.f15556s) {
            this.f15556s = true;
            for (int i = 0; i < this.f15548k.size(); i++) {
                this.f15548k.get(i).m22361k();
            }
            m22403b("Downloads are stopping");
        }
    }

    /* renamed from: a */
    public int m22410a(byte[] bArr) throws IOException {
        Assertions.m20400b(!this.f15555r);
        return m22413a(DownloadAction.m22327a(this.f15546i, new ByteArrayInputStream(bArr)));
    }

    /* renamed from: a */
    public int m22413a(DownloadAction bVar) {
        Assertions.m20400b(!this.f15555r);
        Task b = m22404b(bVar);
        if (this.f15554q) {
            m22385l();
            m22389i();
            if (b.f15571h == 0) {
                m22408b(b);
            }
        }
        return b.f15567d;
    }

    /* renamed from: c */
    public int m22401c() {
        Assertions.m20400b(!this.f15555r);
        return this.f15547j.size();
    }

    /* renamed from: d */
    public int m22399d() {
        int i = 0;
        for (int i2 = 0; i2 < this.f15547j.size(); i2++) {
            if (!this.f15547j.get(i2).f15569f.f15626d) {
                i++;
            }
        }
        return i;
    }

    @Nullable
    /* renamed from: a */
    public TaskState m22420a(int i) {
        Assertions.m20400b(!this.f15555r);
        for (int i2 = 0; i2 < this.f15547j.size(); i2++) {
            Task task = this.f15547j.get(i2);
            if (task.f15567d == i) {
                return task.m22384a();
            }
        }
        return null;
    }

    /* renamed from: e */
    public TaskState[] m22397e() {
        Assertions.m20400b(!this.f15555r);
        TaskState[] taskStateArr = new TaskState[this.f15547j.size()];
        for (int i = 0; i < taskStateArr.length; i++) {
            taskStateArr[i] = this.f15547j.get(i).m22384a();
        }
        return taskStateArr;
    }

    /* renamed from: f */
    public boolean m22395f() {
        Assertions.m20400b(!this.f15555r);
        return this.f15554q;
    }

    /* renamed from: g */
    public boolean m22393g() {
        Assertions.m20400b(!this.f15555r);
        if (!this.f15554q) {
            return false;
        }
        for (int i = 0; i < this.f15547j.size(); i++) {
            if (this.f15547j.get(i).m22374c()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public void m22391h() {
        if (!this.f15555r) {
            this.f15555r = true;
            for (int i = 0; i < this.f15547j.size(); i++) {
                this.f15547j.get(i).m22361k();
            }
            final ConditionVariable conditionVariable = new ConditionVariable();
            this.f15551n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.1
                @Override // java.lang.Runnable
                public void run() {
                    conditionVariable.open();
                }
            });
            conditionVariable.block();
            this.f15550m.quit();
            m22403b("Released");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Task m22404b(DownloadAction bVar) {
        int i = this.f15553p;
        this.f15553p = i + 1;
        Task task = new Task(i, this, bVar, this.f15544g);
        this.f15547j.add(task);
        m22402b("Task is added", task);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m22389i() {
        DownloadAction bVar;
        boolean z;
        if (this.f15554q && !this.f15555r) {
            boolean z2 = this.f15556s || this.f15548k.size() == this.f15543f;
            for (int i = 0; i < this.f15547j.size(); i++) {
                Task task = this.f15547j.get(i);
                if (task.m22363i() && ((z = (bVar = task.f15569f).f15626d) || !z2)) {
                    int i2 = 0;
                    boolean z3 = true;
                    while (true) {
                        if (i2 >= i) {
                            break;
                        }
                        Task task2 = this.f15547j.get(i2);
                        if (task2.f15569f.mo22319a(bVar)) {
                            if (z) {
                                m22403b(task + " clashes with " + task2);
                                task2.m22362j();
                                z3 = false;
                            } else if (task2.f15569f.f15626d) {
                                z2 = true;
                                z3 = false;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (z3) {
                        task.m22364h();
                        if (!z) {
                            this.f15548k.add(task);
                            z2 = this.f15548k.size() == this.f15543f;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    private void m22387j() {
        if (m22393g()) {
            m22403b("Notify idle state");
            Iterator<AbstractC2251a> it = this.f15552o.iterator();
            while (it.hasNext()) {
                it.next().mo22339b(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22419a(Task task) {
        if (!this.f15555r) {
            boolean z = !task.m22374c();
            if (z) {
                this.f15548k.remove(task);
            }
            m22408b(task);
            if (task.m22376b()) {
                this.f15547j.remove(task);
                m22385l();
            }
            if (z) {
                m22389i();
                m22387j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m22408b(Task task) {
        m22402b("Task state is changed", task);
        TaskState a = task.m22384a();
        Iterator<AbstractC2251a> it = this.f15552o.iterator();
        while (it.hasNext()) {
            it.next().mo22340a(this, a);
        }
    }

    /* renamed from: k */
    private void m22386k() {
        this.f15551n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.2
            @Override // java.lang.Runnable
            public void run() {
                final DownloadAction[] bVarArr;
                try {
                    bVarArr = DownloadManager.this.f15545h.m22331a(DownloadManager.this.f15546i);
                    DownloadManager.m22403b("Action file is loaded.");
                } catch (Throwable th) {
                    Log.e(DownloadManager.f15540c, "Action file loading failed.", th);
                    bVarArr = new DownloadAction[0];
                }
                DownloadManager.this.f15549l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!DownloadManager.this.f15555r) {
                            ArrayList arrayList = new ArrayList(DownloadManager.this.f15547j);
                            DownloadManager.this.f15547j.clear();
                            for (DownloadAction bVar : bVarArr) {
                                DownloadManager.this.m22404b(bVar);
                            }
                            DownloadManager.m22403b("Tasks are created.");
                            DownloadManager.this.f15554q = true;
                            Iterator it = DownloadManager.this.f15552o.iterator();
                            while (it.hasNext()) {
                                ((AbstractC2251a) it.next()).mo22341a(DownloadManager.this);
                            }
                            if (!arrayList.isEmpty()) {
                                DownloadManager.this.f15547j.addAll(arrayList);
                                DownloadManager.this.m22385l();
                            }
                            DownloadManager.this.m22389i();
                            for (int i = 0; i < DownloadManager.this.f15547j.size(); i++) {
                                Task task = (Task) DownloadManager.this.f15547j.get(i);
                                if (task.f15571h == 0) {
                                    DownloadManager.this.m22408b(task);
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
    public void m22385l() {
        if (!this.f15555r) {
            final DownloadAction[] bVarArr = new DownloadAction[this.f15547j.size()];
            for (int i = 0; i < this.f15547j.size(); i++) {
                bVarArr[i] = this.f15547j.get(i).f15569f;
            }
            this.f15551n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DownloadManager.this.f15545h.m22330a(bVarArr);
                        DownloadManager.m22403b("Actions persisted.");
                    } catch (IOException e) {
                        Log.e(DownloadManager.f15540c, "Persisting actions failed.", e);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m22402b(String str, Task task) {
        m22403b(str + ": " + task);
    }

    /* loaded from: classes.dex */
    public static final class TaskState {

        /* renamed from: a */
        public static final int f15578a = 0;

        /* renamed from: b */
        public static final int f15579b = 1;

        /* renamed from: c */
        public static final int f15580c = 2;

        /* renamed from: d */
        public static final int f15581d = 3;

        /* renamed from: e */
        public static final int f15582e = 4;

        /* renamed from: f */
        public final int f15583f;

        /* renamed from: g */
        public final DownloadAction f15584g;

        /* renamed from: h */
        public final int f15585h;

        /* renamed from: i */
        public final float f15586i;

        /* renamed from: j */
        public final long f15587j;

        /* renamed from: k */
        public final Throwable f15588k;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface State {
        }

        /* renamed from: a */
        public static String m22359a(int i) {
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
            this.f15583f = i;
            this.f15584g = bVar;
            this.f15585h = i2;
            this.f15586i = f;
            this.f15587j = j;
            this.f15588k = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Task implements Runnable {

        /* renamed from: a */
        public static final int f15564a = 5;

        /* renamed from: b */
        public static final int f15565b = 6;

        /* renamed from: c */
        public static final int f15566c = 7;

        /* renamed from: d */
        private final int f15567d;

        /* renamed from: e */
        private final DownloadManager f15568e;

        /* renamed from: f */
        private final DownloadAction f15569f;

        /* renamed from: g */
        private final int f15570g;

        /* renamed from: h */
        private volatile int f15571h;

        /* renamed from: i */
        private volatile Downloader f15572i;

        /* renamed from: j */
        private Thread f15573j;

        /* renamed from: k */
        private Throwable f15574k;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface InternalState {
        }

        private Task(int i, DownloadManager downloadManager, DownloadAction bVar, int i2) {
            this.f15567d = i;
            this.f15568e = downloadManager;
            this.f15569f = bVar;
            this.f15571h = 0;
            this.f15570g = i2;
        }

        /* renamed from: a */
        public TaskState m22384a() {
            return new TaskState(this.f15567d, this.f15569f, m22366g(), m22372d(), m22370e(), this.f15574k);
        }

        /* renamed from: b */
        public boolean m22376b() {
            return this.f15571h == 4 || this.f15571h == 2 || this.f15571h == 3;
        }

        /* renamed from: c */
        public boolean m22374c() {
            return this.f15571h == 5 || this.f15571h == 1 || this.f15571h == 7 || this.f15571h == 6;
        }

        /* renamed from: d */
        public float m22372d() {
            if (this.f15572i != null) {
                return this.f15572i.mo22309d();
            }
            return -1.0f;
        }

        /* renamed from: e */
        public long m22370e() {
            if (this.f15572i != null) {
                return this.f15572i.mo22310c();
            }
            return 0L;
        }

        public String toString() {
            return super.toString();
        }

        /* renamed from: a */
        private static String m22377a(byte[] bArr) {
            if (bArr.length > 100) {
                return "<data is too long>";
            }
            return '\'' + C2493ab.m20359a(bArr) + '\'';
        }

        /* renamed from: f */
        private String m22368f() {
            switch (this.f15571h) {
                case 5:
                case 6:
                    return "CANCELING";
                case 7:
                    return "STOPPING";
                default:
                    return TaskState.m22359a(this.f15571h);
            }
        }

        /* renamed from: g */
        private int m22366g() {
            switch (this.f15571h) {
                case 5:
                    return 0;
                case 6:
                case 7:
                    return 1;
                default:
                    return this.f15571h;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public void m22364h() {
            if (m22382a(0, 1)) {
                this.f15573j = new Thread(this);
                this.f15573j.start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public boolean m22363i() {
            return this.f15571h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public void m22362j() {
            if (m22382a(0, 5)) {
                this.f15568e.f15549l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.Task.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Task.this.m22382a(5, 3);
                    }
                });
            } else if (m22382a(1, 6)) {
                m22360l();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m22361k() {
            if (m22382a(1, 7)) {
                DownloadManager.m22402b("Stopping", this);
                this.f15573j.interrupt();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m22382a(int i, int i2) {
            return m22381a(i, i2, (Throwable) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m22381a(int i, int i2, Throwable th) {
            boolean z = false;
            if (this.f15571h != i) {
                return false;
            }
            this.f15571h = i2;
            this.f15574k = th;
            if (this.f15571h != m22366g()) {
                z = true;
            }
            if (!z) {
                this.f15568e.m22419a(this);
            }
            return true;
        }

        /* renamed from: l */
        private void m22360l() {
            if (this.f15572i != null) {
                this.f15572i.mo22311b();
            }
            this.f15573j.interrupt();
        }

        @Override // java.lang.Runnable
        public void run() {
            final Throwable th;
            DownloadManager.m22402b("Task is started", this);
            try {
                this.f15572i = this.f15569f.mo21544a(this.f15568e.f15542e);
                if (this.f15569f.f15626d) {
                    this.f15572i.mo22308e();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!Thread.interrupted()) {
                        try {
                            this.f15572i.mo22313a();
                            break;
                        } catch (IOException e) {
                            long c = this.f15572i.mo22310c();
                            if (c != j) {
                                DownloadManager.m22402b("Reset error count. downloadedBytes = " + c, this);
                                j = c;
                                i = 0;
                            }
                            if (this.f15571h != 1 || (i = i + 1) > this.f15570g) {
                                throw e;
                            }
                            DownloadManager.m22402b("Download error. Retry " + i, this);
                            Thread.sleep((long) m22383a(i));
                        }
                    }
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.f15568e.f15549l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.DownloadManager.Task.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!Task.this.m22381a(1, th != null ? 4 : 2, th) && !Task.this.m22382a(6, 3) && !Task.this.m22382a(7, 0)) {
                        throw new IllegalStateException();
                    }
                }
            });
        }

        /* renamed from: a */
        private int m22383a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }
}
