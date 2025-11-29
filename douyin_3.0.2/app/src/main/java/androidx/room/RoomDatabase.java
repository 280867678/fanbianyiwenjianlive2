package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.core.app.ActivityManagerCompat;
import androidx.p004a.p005a.p006a.ArchTaskExecutor;
import androidx.p013b.SparseArrayCompat;
import androidx.p043h.p044a.SimpleSQLiteQuery;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.p043h.p044a.SupportSQLiteOpenHelper;
import androidx.p043h.p044a.SupportSQLiteQuery;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.p043h.p044a.p045a.FrameworkSQLiteOpenHelperFactory;
import androidx.room.p055a.Migration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public abstract class RoomDatabase {
    private static final String DB_IMPL_SUFFIX = "_Impl";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;
    @Nullable
    protected List<AbstractC0915b> mCallbacks;
    protected volatile SupportSQLiteDatabase mDatabase;
    private SupportSQLiteOpenHelper mOpenHelper;
    private Executor mQueryExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantLock mCloseLock = new ReentrantLock();
    private final InvalidationTracker mInvalidationTracker = createInvalidationTracker();

    /* renamed from: androidx.room.RoomDatabase$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0915b {
        /* renamed from: a */
        public void m31942a(@NonNull SupportSQLiteDatabase cVar) {
        }

        /* renamed from: b */
        public void mo30878b(@NonNull SupportSQLiteDatabase cVar) {
        }
    }

    @WorkerThread
    public abstract void clearAllTables();

    @NonNull
    protected abstract InvalidationTracker createInvalidationTracker();

    @NonNull
    protected abstract SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration aVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public Lock getCloseLock() {
        return this.mCloseLock;
    }

    @CallSuper
    public void init(@NonNull DatabaseConfiguration aVar) {
        this.mOpenHelper = createOpenHelper(aVar);
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 16) {
            if (aVar.f6830g == JournalMode.WRITE_AHEAD_LOGGING) {
                z = true;
            }
            this.mOpenHelper.mo33571a(z);
        }
        this.mCallbacks = aVar.f6828e;
        this.mQueryExecutor = aVar.f6831h;
        this.mAllowMainThreadQueries = aVar.f6829f;
        this.mWriteAheadLoggingEnabled = z;
    }

    @NonNull
    public SupportSQLiteOpenHelper getOpenHelper() {
        return this.mOpenHelper;
    }

    public boolean isOpen() {
        SupportSQLiteDatabase cVar = this.mDatabase;
        return cVar != null && cVar.mo33579l();
    }

    public void close() {
        if (isOpen()) {
            try {
                this.mCloseLock.lock();
                this.mOpenHelper.mo33568d();
            } finally {
                this.mCloseLock.unlock();
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void assertNotMainThread() {
        if (!this.mAllowMainThreadQueries && isMainThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public Cursor query(String str, @Nullable Object[] objArr) {
        return this.mOpenHelper.mo33570b().mo33606a(new SimpleSQLiteQuery(str, objArr));
    }

    public Cursor query(SupportSQLiteQuery fVar) {
        assertNotMainThread();
        return this.mOpenHelper.mo33570b().mo33606a(fVar);
    }

    public SupportSQLiteStatement compileStatement(@NonNull String str) {
        assertNotMainThread();
        return this.mOpenHelper.mo33570b().mo33604a(str);
    }

    public void beginTransaction() {
        assertNotMainThread();
        SupportSQLiteDatabase b = this.mOpenHelper.mo33570b();
        this.mInvalidationTracker.m31911b(b);
        b.mo33610a();
    }

    public void endTransaction() {
        this.mOpenHelper.mo33570b().mo33591c();
        if (!inTransaction()) {
            this.mInvalidationTracker.m31912b();
        }
    }

    @NonNull
    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    public void setTransactionSuccessful() {
        this.mOpenHelper.mo33570b().mo33587d();
    }

    public void runInTransaction(@NonNull Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public <V> V runInTransaction(@NonNull Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V call = callable.call();
                setTransactionSuccessful();
                return call;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new RuntimeException("Exception in transaction", e2);
            }
        } finally {
            endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void internalInitInvalidationTracker(@NonNull SupportSQLiteDatabase cVar) {
        this.mInvalidationTracker.m31916a(cVar);
    }

    @NonNull
    public InvalidationTracker getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    public boolean inTransaction() {
        return this.mOpenHelper.mo33570b().mo33586e();
    }

    /* loaded from: classes.dex */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        @SuppressLint({"NewApi"})
        /* renamed from: a */
        JournalMode m31952a(Context context) {
            ActivityManager activityManager;
            if (this != AUTOMATIC) {
                return this;
            }
            if (Build.VERSION.SDK_INT < 16 || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || ActivityManagerCompat.m36177a(activityManager)) {
                return TRUNCATE;
            }
            return WRITE_AHEAD_LOGGING;
        }
    }

    /* renamed from: androidx.room.RoomDatabase$a */
    /* loaded from: classes.dex */
    public static class C0914a<T extends RoomDatabase> {

        /* renamed from: a */
        private final Class<T> f6811a;

        /* renamed from: b */
        private final String f6812b;

        /* renamed from: c */
        private final Context f6813c;

        /* renamed from: d */
        private ArrayList<AbstractC0915b> f6814d;

        /* renamed from: e */
        private Executor f6815e;

        /* renamed from: f */
        private SupportSQLiteOpenHelper.AbstractC0648c f6816f;

        /* renamed from: g */
        private boolean f6817g;

        /* renamed from: h */
        private JournalMode f6818h = JournalMode.AUTOMATIC;

        /* renamed from: i */
        private boolean f6819i = true;

        /* renamed from: j */
        private final C0916c f6820j = new C0916c();

        /* renamed from: k */
        private Set<Integer> f6821k;

        /* renamed from: l */
        private Set<Integer> f6822l;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0914a(@NonNull Context context, @NonNull Class<T> cls, @Nullable String str) {
            this.f6813c = context;
            this.f6811a = cls;
            this.f6812b = str;
        }

        @NonNull
        /* renamed from: a */
        public C0914a<T> m31950a(@Nullable SupportSQLiteOpenHelper.AbstractC0648c cVar) {
            this.f6816f = cVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0914a<T> m31945a(@NonNull Migration... aVarArr) {
            if (this.f6822l == null) {
                this.f6822l = new HashSet();
            }
            for (Migration aVar : aVarArr) {
                this.f6822l.add(Integer.valueOf(aVar.startVersion));
                this.f6822l.add(Integer.valueOf(aVar.endVersion));
            }
            this.f6820j.m31938a(aVarArr);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0914a<T> m31951a() {
            this.f6817g = true;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0914a<T> m31949a(@NonNull JournalMode journalMode) {
            this.f6818h = journalMode;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0914a<T> m31947a(@NonNull Executor executor) {
            this.f6815e = executor;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0914a<T> m31944b() {
            this.f6819i = false;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0914a<T> m31946a(int... iArr) {
            if (this.f6821k == null) {
                this.f6821k = new HashSet(iArr.length);
            }
            for (int i : iArr) {
                this.f6821k.add(Integer.valueOf(i));
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0914a<T> m31948a(@NonNull AbstractC0915b bVar) {
            if (this.f6814d == null) {
                this.f6814d = new ArrayList<>();
            }
            this.f6814d.add(bVar);
            return this;
        }

        @NonNull
        /* renamed from: c */
        public T m31943c() {
            if (this.f6813c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            } else if (this.f6811a != null) {
                if (this.f6815e == null) {
                    this.f6815e = ArchTaskExecutor.m38940c();
                }
                Set<Integer> set = this.f6822l;
                if (!(set == null || this.f6821k == null)) {
                    for (Integer num : set) {
                        if (this.f6821k.contains(num)) {
                            throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                        }
                    }
                }
                if (this.f6816f == null) {
                    this.f6816f = new FrameworkSQLiteOpenHelperFactory();
                }
                Context context = this.f6813c;
                DatabaseConfiguration aVar = new DatabaseConfiguration(context, this.f6812b, this.f6816f, this.f6820j, this.f6814d, this.f6817g, this.f6818h.m31952a(context), this.f6815e, this.f6819i, this.f6821k);
                T t = (T) ((RoomDatabase) Room.m31897a(this.f6811a, RoomDatabase.DB_IMPL_SUFFIX));
                t.init(aVar);
                return t;
            } else {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
        }
    }

    /* renamed from: androidx.room.RoomDatabase$c */
    /* loaded from: classes.dex */
    public static class C0916c {

        /* renamed from: a */
        private SparseArrayCompat<SparseArrayCompat<Migration>> f6823a = new SparseArrayCompat<>();

        /* renamed from: a */
        public void m31938a(@NonNull Migration... aVarArr) {
            for (Migration aVar : aVarArr) {
                m31940a(aVar);
            }
        }

        /* renamed from: a */
        private void m31940a(Migration aVar) {
            int i = aVar.startVersion;
            int i2 = aVar.endVersion;
            SparseArrayCompat<Migration> a = this.f6823a.m37274a(i);
            if (a == null) {
                a = new SparseArrayCompat<>();
                this.f6823a.m37259d(i, a);
            }
            Migration a2 = a.m37274a(i2);
            if (a2 != null) {
                Log.w("ROOM", "Overriding migration " + a2 + " with " + aVar);
            }
            a.m37252g(i2, aVar);
        }

        @Nullable
        /* renamed from: a */
        public List<Migration> m31941a(int i, int i2) {
            if (i == i2) {
                return Collections.emptyList();
            }
            return m31939a(new ArrayList(), i2 > i, i, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0019 A[SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.util.List<androidx.room.p055a.Migration> m31939a(java.util.List<androidx.room.p055a.Migration> r11, boolean r12, int r13, int r14) {
            /*
                r10 = this;
                r0 = -1
                r1 = 1
                if (r12 == 0) goto L_0x0006
                r2 = -1
                goto L_0x0007
            L_0x0006:
                r2 = 1
            L_0x0007:
                if (r12 == 0) goto L_0x000c
                if (r13 >= r14) goto L_0x004f
                goto L_0x000e
            L_0x000c:
                if (r13 <= r14) goto L_0x004f
            L_0x000e:
                androidx.b.j<androidx.b.j<androidx.room.a.a>> r3 = r10.f6823a
                java.lang.Object r3 = r3.m37274a(r13)
                androidx.b.j r3 = (androidx.p013b.SparseArrayCompat) r3
                r4 = 0
                if (r3 != 0) goto L_0x001a
                return r4
            L_0x001a:
                int r5 = r3.m37268b()
                r6 = 0
                if (r12 == 0) goto L_0x0025
                int r5 = r5 + (-1)
                r7 = -1
                goto L_0x0027
            L_0x0025:
                r7 = r5
                r5 = 0
            L_0x0027:
                if (r5 == r7) goto L_0x004c
                int r8 = r3.m37257e(r5)
                if (r12 == 0) goto L_0x0037
                if (r8 > r14) goto L_0x0035
                if (r8 <= r13) goto L_0x0035
                r9 = 1
                goto L_0x003e
            L_0x0035:
                r9 = 0
                goto L_0x003e
            L_0x0037:
                if (r8 < r14) goto L_0x003d
                if (r8 >= r13) goto L_0x003d
                r9 = 1
                goto L_0x003e
            L_0x003d:
                r9 = 0
            L_0x003e:
                if (r9 == 0) goto L_0x004a
                java.lang.Object r13 = r3.m37255f(r5)
                r11.add(r13)
                r13 = r8
                r6 = 1
                goto L_0x004c
            L_0x004a:
                int r5 = r5 + r2
                goto L_0x0027
            L_0x004c:
                if (r6 != 0) goto L_0x0007
                return r4
            L_0x004f:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.C0916c.m31939a(java.util.List, boolean, int, int):java.util.List");
        }
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
