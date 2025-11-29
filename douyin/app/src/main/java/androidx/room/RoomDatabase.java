package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import b.k.a.c;
import b.k.a.d;
import b.k.a.f;
import b.k.a.h;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public abstract class RoomDatabase {
    private static final String DB_IMPL_SUFFIX = "_Impl";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;
    @Nullable
    private y0 mAutoCloser;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    protected List<b> mCallbacks;
    @Deprecated
    protected volatile b.k.a.c mDatabase;
    private b.k.a.d mOpenHelper;
    private Executor mQueryExecutor;
    private Executor mTransactionExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    private final Map<String, Object> mBackingFieldMap = Collections.synchronizedMap(new HashMap());
    private final i1 mInvalidationTracker = createInvalidationTracker();
    private final Map<Class<?>, Object> mTypeConverters = new HashMap();

    /* loaded from: classes.dex */
    public static class a<T extends RoomDatabase> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f1795a;

        /* renamed from: b  reason: collision with root package name */
        private final String f1796b;

        /* renamed from: c  reason: collision with root package name */
        private final Context f1797c;

        /* renamed from: d  reason: collision with root package name */
        private ArrayList<b> f1798d;
        private d e;
        private e f;
        private Executor g;
        private List<Object> h;
        private Executor i;
        private Executor j;
        private d.c k;
        private boolean l;
        private boolean n;
        private boolean p;
        private TimeUnit r;
        private Set<Integer> t;
        private Set<Integer> u;
        private String v;
        private File w;
        private Callable<InputStream> x;
        private long q = -1;
        private JournalMode m = JournalMode.AUTOMATIC;
        private boolean o = true;
        private final c s = new c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(@NonNull Context context, @NonNull Class<T> cls, @Nullable String str) {
            this.f1797c = context;
            this.f1795a = cls;
            this.f1796b = str;
        }

        @NonNull
        public a<T> a(@NonNull String str) {
            this.v = str;
            return this;
        }

        @NonNull
        public a<T> b(@NonNull Executor executor) {
            this.j = executor;
            return this;
        }

        @NonNull
        public a<T> c() {
            this.n = this.f1796b != null;
            return this;
        }

        @NonNull
        public a<T> d() {
            this.o = false;
            this.p = true;
            return this;
        }

        @NonNull
        public a<T> e() {
            this.o = true;
            this.p = true;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public a<T> a(@NonNull String str, @NonNull d dVar) {
            this.e = dVar;
            this.v = str;
            return this;
        }

        @NonNull
        @SuppressLint({"RestrictedApi"})
        public T b() {
            Executor executor;
            if (this.f1797c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            } else if (this.f1795a != null) {
                if (this.i == null && this.j == null) {
                    Executor b2 = b.a.a.b.a.b();
                    this.j = b2;
                    this.i = b2;
                } else {
                    Executor executor2 = this.i;
                    if (executor2 != null && this.j == null) {
                        this.j = executor2;
                    } else if (this.i == null && (executor = this.j) != null) {
                        this.i = executor;
                    }
                }
                Set<Integer> set = this.u;
                if (!(set == null || this.t == null)) {
                    for (Integer num : set) {
                        if (this.t.contains(num)) {
                            throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                        }
                    }
                }
                a1 a1Var = this.k;
                if (a1Var == null) {
                    a1Var = new b.k.a.i.c();
                }
                long j = this.q;
                if (j > 0) {
                    if (this.f1796b != null) {
                        a1Var = new a1(a1Var, new y0(j, this.r, this.j));
                    } else {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                }
                if (!(this.v == null && this.w == null && this.x == null)) {
                    if (this.f1796b != null) {
                        int i = 0;
                        int i2 = (this.v == null ? 0 : 1) + (this.w == null ? 0 : 1);
                        if (this.x != null) {
                            i = 1;
                        }
                        if (i2 + i == 1) {
                            a1Var = new x1(this.v, this.w, this.x, a1Var);
                        } else {
                            throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                }
                e eVar = this.f;
                m1 m1Var = eVar != null ? new m1(a1Var, eVar, this.g) : a1Var;
                Context context = this.f1797c;
                b1 b1Var = new b1(context, this.f1796b, m1Var, this.s, this.f1798d, this.l, this.m.a(context), this.i, this.j, this.n, this.o, this.p, this.t, this.v, this.w, this.x, this.e, this.h);
                T t = (T) ((RoomDatabase) q1.a(this.f1795a, RoomDatabase.DB_IMPL_SUFFIX));
                t.init(b1Var);
                return t;
            } else {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
        }

        @NonNull
        public a<T> a(@NonNull File file) {
            this.w = file;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle", "StreamFiles"})
        public a<T> a(@NonNull File file, @NonNull d dVar) {
            this.e = dVar;
            this.w = file;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public a<T> a(@NonNull Callable<InputStream> callable) {
            this.x = callable;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle", "LambdaLast"})
        public a<T> a(@NonNull Callable<InputStream> callable, @NonNull d dVar) {
            this.e = dVar;
            this.x = callable;
            return this;
        }

        @NonNull
        public a<T> a(@Nullable d.c cVar) {
            this.k = cVar;
            return this;
        }

        @NonNull
        public a<T> a(@NonNull androidx.room.a2.c... cVarArr) {
            if (this.u == null) {
                this.u = new HashSet();
            }
            for (androidx.room.a2.c cVar : cVarArr) {
                this.u.add(Integer.valueOf(cVar.startVersion));
                this.u.add(Integer.valueOf(cVar.endVersion));
            }
            this.s.a(cVarArr);
            return this;
        }

        @NonNull
        public a<T> a() {
            this.l = true;
            return this;
        }

        @NonNull
        public a<T> a(@NonNull JournalMode journalMode) {
            this.m = journalMode;
            return this;
        }

        @NonNull
        public a<T> a(@NonNull Executor executor) {
            this.i = executor;
            return this;
        }

        @NonNull
        public a<T> a(int... iArr) {
            if (this.t == null) {
                this.t = new HashSet(iArr.length);
            }
            for (int i : iArr) {
                this.t.add(Integer.valueOf(i));
            }
            return this;
        }

        @NonNull
        public a<T> a(@NonNull b bVar) {
            if (this.f1798d == null) {
                this.f1798d = new ArrayList<>();
            }
            this.f1798d.add(bVar);
            return this;
        }

        @NonNull
        public a<T> a(@NonNull e eVar, @NonNull Executor executor) {
            this.f = eVar;
            this.g = executor;
            return this;
        }

        @NonNull
        public a<T> a(@NonNull Object obj) {
            if (this.h == null) {
                this.h = new ArrayList();
            }
            this.h.add(obj);
            return this;
        }

        @NonNull
        @ExperimentalRoomApi
        public a<T> a(@IntRange(from = 0) long j, @NonNull TimeUnit timeUnit) {
            if (j >= 0) {
                this.q = j;
                this.r = timeUnit;
                return this;
            }
            throw new IllegalArgumentException("autoCloseTimeout must be >= 0");
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public void a(@NonNull b.k.a.c cVar) {
        }

        public void b(@NonNull b.k.a.c cVar) {
        }

        public void c(@NonNull b.k.a.c cVar) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d {
        public void a(@NonNull b.k.a.c cVar) {
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(@NonNull String str, @NonNull List<Object> list);
    }

    private void internalBeginTransaction() {
        assertNotMainThread();
        b.k.a.c A = this.mOpenHelper.A();
        this.mInvalidationTracker.b(A);
        if (Build.VERSION.SDK_INT < 16 || !A.P()) {
            A.C();
        } else {
            A.K();
        }
    }

    private void internalEndTransaction() {
        this.mOpenHelper.A().N();
        if (!inTransaction()) {
            this.mInvalidationTracker.c();
        }
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private <T> T unwrapOpenHelper(Class<T> cls, b.k.a.d dVar) {
        if (cls.isInstance(dVar)) {
            return dVar;
        }
        if (dVar instanceof c1) {
            return (T) unwrapOpenHelper(cls, ((c1) dVar).getDelegate());
        }
        return null;
    }

    public /* synthetic */ Object a(b.k.a.c cVar) {
        internalBeginTransaction();
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void assertNotMainThread() {
        if (!this.mAllowMainThreadQueries && isMainThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.mSuspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public /* synthetic */ Object b(b.k.a.c cVar) {
        internalEndTransaction();
        return null;
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        y0 y0Var = this.mAutoCloser;
        if (y0Var == null) {
            internalBeginTransaction();
        } else {
            y0Var.a(new b.a.a.d.a() { // from class: androidx.room.o0
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return RoomDatabase.this.a((c) obj);
                }
            });
        }
    }

    @WorkerThread
    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCloseLock.writeLock();
            writeLock.lock();
            try {
                this.mInvalidationTracker.e();
                this.mOpenHelper.close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public h compileStatement(@NonNull String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.mOpenHelper.A().c(str);
    }

    @NonNull
    protected abstract i1 createInvalidationTracker();

    @NonNull
    protected abstract b.k.a.d createOpenHelper(b1 b1Var);

    @Deprecated
    public void endTransaction() {
        y0 y0Var = this.mAutoCloser;
        if (y0Var == null) {
            internalEndTransaction();
        } else {
            y0Var.a(new b.a.a.d.a() { // from class: androidx.room.p0
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return RoomDatabase.this.b((c) obj);
                }
            });
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Lock getCloseLock() {
        return this.mCloseLock.readLock();
    }

    @NonNull
    public i1 getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    @NonNull
    public b.k.a.d getOpenHelper() {
        return this.mOpenHelper;
    }

    @NonNull
    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return Collections.emptyMap();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    @NonNull
    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    @Nullable
    public <T> T getTypeConverter(@NonNull Class<T> cls) {
        return (T) this.mTypeConverters.get(cls);
    }

    public boolean inTransaction() {
        return this.mOpenHelper.A().O();
    }

    @CallSuper
    public void init(@NonNull b1 b1Var) {
        this.mOpenHelper = createOpenHelper(b1Var);
        w1 w1Var = (w1) unwrapOpenHelper(w1.class, this.mOpenHelper);
        if (w1Var != null) {
            w1Var.a(b1Var);
        }
        z0 z0Var = (z0) unwrapOpenHelper(z0.class, this.mOpenHelper);
        if (z0Var != null) {
            this.mAutoCloser = z0Var.a();
            this.mInvalidationTracker.a(this.mAutoCloser);
        }
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 16) {
            if (b1Var.i == JournalMode.WRITE_AHEAD_LOGGING) {
                z = true;
            }
            this.mOpenHelper.a(z);
        }
        this.mCallbacks = b1Var.e;
        this.mQueryExecutor = b1Var.j;
        this.mTransactionExecutor = new z1(b1Var.k);
        this.mAllowMainThreadQueries = b1Var.h;
        this.mWriteAheadLoggingEnabled = z;
        if (b1Var.l) {
            this.mInvalidationTracker.a(b1Var.f1804b, b1Var.f1805c);
        }
        Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
        BitSet bitSet = new BitSet();
        for (Map.Entry<Class<?>, List<Class<?>>> entry : requiredTypeConverters.entrySet()) {
            Class<?> key = entry.getKey();
            for (Class<?> cls : entry.getValue()) {
                int size = b1Var.g.size() - 1;
                while (true) {
                    if (size < 0) {
                        size = -1;
                        break;
                    } else if (cls.isAssignableFrom(b1Var.g.get(size).getClass())) {
                        bitSet.set(size);
                        break;
                    } else {
                        size--;
                    }
                }
                if (size >= 0) {
                    this.mTypeConverters.put(cls, b1Var.g.get(size));
                } else {
                    throw new IllegalArgumentException("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                }
            }
        }
        for (int size2 = b1Var.g.size() - 1; size2 >= 0; size2--) {
            if (!bitSet.get(size2)) {
                throw new IllegalArgumentException("Unexpected type converter " + b1Var.g.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void internalInitInvalidationTracker(@NonNull b.k.a.c cVar) {
        this.mInvalidationTracker.a(cVar);
    }

    public boolean isOpen() {
        y0 y0Var = this.mAutoCloser;
        if (y0Var != null) {
            return y0Var.f();
        }
        b.k.a.c cVar = this.mDatabase;
        return cVar != null && cVar.isOpen();
    }

    @NonNull
    public Cursor query(@NonNull String str, @Nullable Object[] objArr) {
        return this.mOpenHelper.A().a(new b.k.a.b(str, objArr));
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

    @Deprecated
    public void setTransactionSuccessful() {
        this.mOpenHelper.A().I();
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private HashMap<Integer, TreeMap<Integer, androidx.room.a2.c>> f1799a = new HashMap<>();

        public void a(@NonNull androidx.room.a2.c... cVarArr) {
            for (androidx.room.a2.c cVar : cVarArr) {
                a(cVar);
            }
        }

        private void a(androidx.room.a2.c cVar) {
            int i = cVar.startVersion;
            int i2 = cVar.endVersion;
            TreeMap<Integer, androidx.room.a2.c> treeMap = this.f1799a.get(Integer.valueOf(i));
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                this.f1799a.put(Integer.valueOf(i), treeMap);
            }
            androidx.room.a2.c cVar2 = treeMap.get(Integer.valueOf(i2));
            if (cVar2 != null) {
                Log.w("ROOM", "Overriding migration " + cVar2 + " with " + cVar);
            }
            treeMap.put(Integer.valueOf(i2), cVar);
        }

        @Nullable
        public List<androidx.room.a2.c> a(int i, int i2) {
            if (i == i2) {
                return Collections.emptyList();
            }
            return a(new ArrayList(), i2 > i, i, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.util.List<androidx.room.a2.c> a(java.util.List<androidx.room.a2.c> r7, boolean r8, int r9, int r10) {
            /*
                r6 = this;
            L_0x0000:
                if (r8 == 0) goto L_0x0005
                if (r9 >= r10) goto L_0x005a
                goto L_0x0007
            L_0x0005:
                if (r9 <= r10) goto L_0x005a
            L_0x0007:
                java.util.HashMap<java.lang.Integer, java.util.TreeMap<java.lang.Integer, androidx.room.a2.c>> r0 = r6.f1799a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
                java.lang.Object r0 = r0.get(r1)
                java.util.TreeMap r0 = (java.util.TreeMap) r0
                r1 = 0
                if (r0 != 0) goto L_0x0017
                return r1
            L_0x0017:
                if (r8 == 0) goto L_0x001e
                java.util.NavigableSet r2 = r0.descendingKeySet()
                goto L_0x0022
            L_0x001e:
                java.util.Set r2 = r0.keySet()
            L_0x0022:
                java.util.Iterator r2 = r2.iterator()
            L_0x0026:
                boolean r3 = r2.hasNext()
                r4 = 1
                r5 = 0
                if (r3 == 0) goto L_0x0056
                java.lang.Object r3 = r2.next()
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r3 = r3.intValue()
                if (r8 == 0) goto L_0x0040
                if (r3 > r10) goto L_0x0045
                if (r3 <= r9) goto L_0x0045
            L_0x003e:
                r5 = 1
                goto L_0x0045
            L_0x0040:
                if (r3 < r10) goto L_0x0045
                if (r3 >= r9) goto L_0x0045
                goto L_0x003e
            L_0x0045:
                if (r5 == 0) goto L_0x0026
                java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
                java.lang.Object r9 = r0.get(r9)
                androidx.room.a2.c r9 = (androidx.room.a2.c) r9
                r7.add(r9)
                r9 = r3
                goto L_0x0057
            L_0x0056:
                r4 = 0
            L_0x0057:
                if (r4 != 0) goto L_0x0000
                return r1
            L_0x005a:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.c.a(java.util.List, boolean, int, int):java.util.List");
        }
    }

    @NonNull
    public Cursor query(@NonNull f fVar) {
        return query(fVar, (CancellationSignal) null);
    }

    @NonNull
    public Cursor query(@NonNull f fVar, @Nullable CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal == null || Build.VERSION.SDK_INT < 16) {
            return this.mOpenHelper.A().a(fVar);
        }
        return this.mOpenHelper.A().a(fVar, cancellationSignal);
    }

    /* loaded from: classes.dex */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        @SuppressLint({"NewApi"})
        JournalMode a(Context context) {
            ActivityManager activityManager;
            if (this != AUTOMATIC) {
                return this;
            }
            if (Build.VERSION.SDK_INT < 16 || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || a(activityManager)) {
                return TRUNCATE;
            }
            return WRITE_AHEAD_LOGGING;
        }

        private static boolean a(@NonNull ActivityManager activityManager) {
            if (Build.VERSION.SDK_INT >= 19) {
                return activityManager.isLowRamDevice();
            }
            return false;
        }
    }

    public <V> V runInTransaction(@NonNull Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V call = callable.call();
                setTransactionSuccessful();
                endTransaction();
                return call;
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception e3) {
                androidx.room.c2.f.a(e3);
                endTransaction();
                return null;
            }
        } catch (Throwable th) {
            endTransaction();
            throw th;
        }
    }
}
