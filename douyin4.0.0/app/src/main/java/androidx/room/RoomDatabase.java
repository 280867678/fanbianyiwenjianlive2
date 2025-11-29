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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.p004a.p005a.p006a.ArchTaskExecutor;
import androidx.p046h.p047a.SimpleSQLiteQuery;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import androidx.p046h.p047a.SupportSQLiteQuery;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.p046h.p047a.p048a.FrameworkSQLiteOpenHelperFactory;
import androidx.room.p057a.Migration;
import androidx.room.p059c.SneakyThrow;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public abstract class RoomDatabase {
    private static final String DB_IMPL_SUFFIX = "_Impl";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;
    @Nullable
    @Deprecated
    protected List<AbstractC1059b> mCallbacks;
    @Deprecated
    protected volatile SupportSQLiteDatabase mDatabase;
    private SupportSQLiteOpenHelper mOpenHelper;
    private Executor mQueryExecutor;
    private Executor mTransactionExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    private final Map<String, Object> mBackingFieldMap = new ConcurrentHashMap();
    private final InvalidationTracker mInvalidationTracker = createInvalidationTracker();

    /* renamed from: androidx.room.RoomDatabase$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1059b {
        /* renamed from: a */
        public void m35982a(@NonNull SupportSQLiteDatabase cVar) {
        }

        /* renamed from: b */
        public void mo34852b(@NonNull SupportSQLiteDatabase cVar) {
        }

        /* renamed from: c */
        public void m35981c(@NonNull SupportSQLiteDatabase cVar) {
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
        return this.mCloseLock.readLock();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    @CallSuper
    public void init(@NonNull DatabaseConfiguration aVar) {
        this.mOpenHelper = createOpenHelper(aVar);
        SupportSQLiteOpenHelper dVar = this.mOpenHelper;
        if (dVar instanceof SQLiteCopyOpenHelper) {
            ((SQLiteCopyOpenHelper) dVar).m35863a(aVar);
        }
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 16) {
            if (aVar.f8135g == JournalMode.WRITE_AHEAD_LOGGING) {
                z = true;
            }
            this.mOpenHelper.mo35861a(z);
        }
        this.mCallbacks = aVar.f8133e;
        this.mQueryExecutor = aVar.f8136h;
        this.mTransactionExecutor = new TransactionExecutor(aVar.f8137i);
        this.mAllowMainThreadQueries = aVar.f8134f;
        this.mWriteAheadLoggingEnabled = z;
        if (aVar.f8138j) {
            this.mInvalidationTracker.m35924a(aVar.f8130b, aVar.f8131c);
        }
    }

    @NonNull
    public SupportSQLiteOpenHelper getOpenHelper() {
        return this.mOpenHelper;
    }

    public boolean isOpen() {
        SupportSQLiteDatabase cVar = this.mDatabase;
        return cVar != null && cVar.mo37255l();
    }

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCloseLock.writeLock();
            try {
                writeLock.lock();
                this.mInvalidationTracker.m35925a();
                this.mOpenHelper.close();
            } finally {
                writeLock.unlock();
            }
        }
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

    @NonNull
    public Cursor query(@NonNull String str, @Nullable Object[] objArr) {
        return this.mOpenHelper.mo35860b().mo37282a(new SimpleSQLiteQuery(str, objArr));
    }

    @NonNull
    public Cursor query(@NonNull SupportSQLiteQuery fVar) {
        return query(fVar, (CancellationSignal) null);
    }

    @NonNull
    public Cursor query(@NonNull SupportSQLiteQuery fVar, @Nullable CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal == null || Build.VERSION.SDK_INT < 16) {
            return this.mOpenHelper.mo35860b().mo37282a(fVar);
        }
        return this.mOpenHelper.mo35860b().mo37281a(fVar, cancellationSignal);
    }

    public SupportSQLiteStatement compileStatement(@NonNull String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.mOpenHelper.mo35860b().mo37280a(str);
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        SupportSQLiteDatabase b = this.mOpenHelper.mo35860b();
        this.mInvalidationTracker.m35915b(b);
        b.mo37286a();
    }

    @Deprecated
    public void endTransaction() {
        this.mOpenHelper.mo35860b().mo37267c();
        if (!inTransaction()) {
            this.mInvalidationTracker.m35911c();
        }
    }

    @NonNull
    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    @NonNull
    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    @Deprecated
    public void setTransactionSuccessful() {
        this.mOpenHelper.mo35860b().mo37263d();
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
                endTransaction();
                return call;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                SneakyThrow.m35951a(e2);
                endTransaction();
                return null;
            }
        } catch (Throwable th) {
            endTransaction();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void internalInitInvalidationTracker(@NonNull SupportSQLiteDatabase cVar) {
        this.mInvalidationTracker.m35923a(cVar);
    }

    @NonNull
    public InvalidationTracker getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    public boolean inTransaction() {
        return this.mOpenHelper.mo35860b().mo37262e();
    }

    /* loaded from: classes.dex */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        @SuppressLint({"NewApi"})
        /* renamed from: a */
        JournalMode m35997a(Context context) {
            ActivityManager activityManager;
            if (this != AUTOMATIC) {
                return this;
            }
            if (Build.VERSION.SDK_INT < 16 || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || m35998a(activityManager)) {
                return TRUNCATE;
            }
            return WRITE_AHEAD_LOGGING;
        }

        /* renamed from: a */
        private static boolean m35998a(@NonNull ActivityManager activityManager) {
            if (Build.VERSION.SDK_INT >= 19) {
                return activityManager.isLowRamDevice();
            }
            return false;
        }
    }

    /* renamed from: androidx.room.RoomDatabase$a */
    /* loaded from: classes.dex */
    public static class C1058a<T extends RoomDatabase> {

        /* renamed from: a */
        private final Class<T> f8111a;

        /* renamed from: b */
        private final String f8112b;

        /* renamed from: c */
        private final Context f8113c;

        /* renamed from: d */
        private ArrayList<AbstractC1059b> f8114d;

        /* renamed from: e */
        private Executor f8115e;

        /* renamed from: f */
        private Executor f8116f;

        /* renamed from: g */
        private SupportSQLiteOpenHelper.AbstractC0783c f8117g;

        /* renamed from: h */
        private boolean f8118h;

        /* renamed from: j */
        private boolean f8120j;

        /* renamed from: l */
        private boolean f8122l;

        /* renamed from: n */
        private Set<Integer> f8124n;

        /* renamed from: o */
        private Set<Integer> f8125o;

        /* renamed from: p */
        private String f8126p;

        /* renamed from: q */
        private File f8127q;

        /* renamed from: i */
        private JournalMode f8119i = JournalMode.AUTOMATIC;

        /* renamed from: k */
        private boolean f8121k = true;

        /* renamed from: m */
        private final C1060c f8123m = new C1060c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public C1058a(@NonNull Context context, @NonNull Class<T> cls, @Nullable String str) {
            this.f8113c = context;
            this.f8111a = cls;
            this.f8112b = str;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35991a(@NonNull String str) {
            this.f8126p = str;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35992a(@NonNull File file) {
            this.f8127q = file;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35995a(@Nullable SupportSQLiteOpenHelper.AbstractC0783c cVar) {
            this.f8117g = cVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35988a(@NonNull Migration... aVarArr) {
            if (this.f8125o == null) {
                this.f8125o = new HashSet();
            }
            for (Migration aVar : aVarArr) {
                this.f8125o.add(Integer.valueOf(aVar.startVersion));
                this.f8125o.add(Integer.valueOf(aVar.endVersion));
            }
            this.f8123m.m35977a(aVarArr);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35996a() {
            this.f8118h = true;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35994a(@NonNull JournalMode journalMode) {
            this.f8119i = journalMode;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35990a(@NonNull Executor executor) {
            this.f8115e = executor;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C1058a<T> m35986b(@NonNull Executor executor) {
            this.f8116f = executor;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C1058a<T> m35987b() {
            this.f8120j = this.f8112b != null;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C1058a<T> m35985c() {
            this.f8121k = false;
            this.f8122l = true;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C1058a<T> m35984d() {
            this.f8121k = true;
            this.f8122l = true;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35989a(int... iArr) {
            if (this.f8124n == null) {
                this.f8124n = new HashSet(iArr.length);
            }
            for (int i : iArr) {
                this.f8124n.add(Integer.valueOf(i));
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1058a<T> m35993a(@NonNull AbstractC1059b bVar) {
            if (this.f8114d == null) {
                this.f8114d = new ArrayList<>();
            }
            this.f8114d.add(bVar);
            return this;
        }

        @NonNull
        @SuppressLint({"RestrictedApi"})
        /* renamed from: e */
        public T m35983e() {
            Executor executor;
            if (this.f8113c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            } else if (this.f8111a != null) {
                if (this.f8115e == null && this.f8116f == null) {
                    Executor c = ArchTaskExecutor.m43874c();
                    this.f8116f = c;
                    this.f8115e = c;
                } else {
                    Executor executor2 = this.f8115e;
                    if (executor2 != null && this.f8116f == null) {
                        this.f8116f = executor2;
                    } else if (this.f8115e == null && (executor = this.f8116f) != null) {
                        this.f8115e = executor;
                    }
                }
                Set<Integer> set = this.f8125o;
                if (!(set == null || this.f8124n == null)) {
                    for (Integer num : set) {
                        if (this.f8124n.contains(num)) {
                            throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                        }
                    }
                }
                if (this.f8117g == null) {
                    this.f8117g = new FrameworkSQLiteOpenHelperFactory();
                }
                if (!(this.f8126p == null && this.f8127q == null)) {
                    if (this.f8112b == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    } else if (this.f8126p == null || this.f8127q == null) {
                        this.f8117g = new SQLiteCopyOpenHelperFactory(this.f8126p, this.f8127q, this.f8117g);
                    } else {
                        throw new IllegalArgumentException("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                    }
                }
                Context context = this.f8113c;
                DatabaseConfiguration aVar = new DatabaseConfiguration(context, this.f8112b, this.f8117g, this.f8123m, this.f8114d, this.f8118h, this.f8119i.m35997a(context), this.f8115e, this.f8116f, this.f8120j, this.f8121k, this.f8122l, this.f8124n, this.f8126p, this.f8127q);
                T t = (T) ((RoomDatabase) Room.m35895a(this.f8111a, RoomDatabase.DB_IMPL_SUFFIX));
                t.init(aVar);
                return t;
            } else {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
        }
    }

    /* renamed from: androidx.room.RoomDatabase$c */
    /* loaded from: classes.dex */
    public static class C1060c {

        /* renamed from: a */
        private HashMap<Integer, TreeMap<Integer, Migration>> f8128a = new HashMap<>();

        /* renamed from: a */
        public void m35977a(@NonNull Migration... aVarArr) {
            for (Migration aVar : aVarArr) {
                m35979a(aVar);
            }
        }

        /* renamed from: a */
        private void m35979a(Migration aVar) {
            int i = aVar.startVersion;
            int i2 = aVar.endVersion;
            TreeMap<Integer, Migration> treeMap = this.f8128a.get(Integer.valueOf(i));
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                this.f8128a.put(Integer.valueOf(i), treeMap);
            }
            Migration aVar2 = treeMap.get(Integer.valueOf(i2));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i2), aVar);
        }

        @Nullable
        /* renamed from: a */
        public List<Migration> m35980a(int i, int i2) {
            if (i == i2) {
                return Collections.emptyList();
            }
            return m35978a(new ArrayList(), i2 > i, i, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.util.List<androidx.room.p057a.Migration> m35978a(java.util.List<androidx.room.p057a.Migration> r7, boolean r8, int r9, int r10) {
            /*
                r6 = this;
            L_0x0000:
                if (r8 == 0) goto L_0x0005
                if (r9 >= r10) goto L_0x0058
                goto L_0x0007
            L_0x0005:
                if (r9 <= r10) goto L_0x0058
            L_0x0007:
                java.util.HashMap<java.lang.Integer, java.util.TreeMap<java.lang.Integer, androidx.room.a.a>> r0 = r6.f8128a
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
                if (r3 == 0) goto L_0x0054
                java.lang.Object r3 = r2.next()
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r3 = r3.intValue()
                if (r8 == 0) goto L_0x0040
                if (r3 > r10) goto L_0x0045
                if (r3 <= r9) goto L_0x0045
                r5 = 1
                goto L_0x0045
            L_0x0040:
                if (r3 < r10) goto L_0x0045
                if (r3 >= r9) goto L_0x0045
                r5 = 1
            L_0x0045:
                if (r5 == 0) goto L_0x0026
                java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
                java.lang.Object r9 = r0.get(r9)
                r7.add(r9)
                r9 = r3
                goto L_0x0055
            L_0x0054:
                r4 = 0
            L_0x0055:
                if (r4 != 0) goto L_0x0000
                return r1
            L_0x0058:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.C1060c.m35978a(java.util.List, boolean, int, int):java.util.List");
        }
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
