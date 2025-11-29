package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.room.migration.Migration;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import androidx.sqlite.p009db.SupportSQLiteQuery;
import androidx.sqlite.p009db.framework.FrameworkSQLiteOpenHelperFactory;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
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
    @Deprecated

    /* renamed from: a */
    public volatile SupportSQLiteDatabase f5629a;

    /* renamed from: b */
    public Executor f5630b;

    /* renamed from: c */
    public Executor f5631c;

    /* renamed from: d */
    public SupportSQLiteOpenHelper f5632d;

    /* renamed from: f */
    public boolean f5634f;

    /* renamed from: g */
    public boolean f5635g;
    @Nullable
    @Deprecated

    /* renamed from: h */
    public List<Callback> f5636h;
    @Nullable

    /* renamed from: j */
    public AutoCloser f5638j;

    /* renamed from: i */
    public final ReentrantReadWriteLock f5637i = new ReentrantReadWriteLock();

    /* renamed from: k */
    public final ThreadLocal<Integer> f5639k = new ThreadLocal<>();

    /* renamed from: l */
    public final Map<String, Object> f5640l = Collections.synchronizedMap(new HashMap());

    /* renamed from: e */
    public final InvalidationTracker f5633e = mo11334c();

    /* renamed from: m */
    public final Map<Class<?>, Object> f5641m = new HashMap();

    /* loaded from: classes.dex */
    public static class Builder<T extends RoomDatabase> {

        /* renamed from: a */
        public final Class<T> f5642a;

        /* renamed from: b */
        public final String f5643b;

        /* renamed from: c */
        public final Context f5644c;

        /* renamed from: d */
        public ArrayList<Callback> f5645d;

        /* renamed from: e */
        public PrepackagedDatabaseCallback f5646e;

        /* renamed from: f */
        public QueryCallback f5647f;

        /* renamed from: g */
        public Executor f5648g;

        /* renamed from: h */
        public List<Object> f5649h;

        /* renamed from: i */
        public Executor f5650i;

        /* renamed from: j */
        public Executor f5651j;

        /* renamed from: k */
        public SupportSQLiteOpenHelper.Factory f5652k;

        /* renamed from: l */
        public boolean f5653l;

        /* renamed from: n */
        public boolean f5655n;

        /* renamed from: p */
        public boolean f5657p;

        /* renamed from: r */
        public TimeUnit f5659r;

        /* renamed from: t */
        public Set<Integer> f5661t;

        /* renamed from: u */
        public Set<Integer> f5662u;

        /* renamed from: v */
        public String f5663v;

        /* renamed from: w */
        public File f5664w;

        /* renamed from: x */
        public Callable<InputStream> f5665x;

        /* renamed from: q */
        public long f5658q = -1;

        /* renamed from: m */
        public JournalMode f5654m = JournalMode.AUTOMATIC;

        /* renamed from: o */
        public boolean f5656o = true;

        /* renamed from: s */
        public final MigrationContainer f5660s = new MigrationContainer();

        public Builder(@NonNull Context context, @NonNull Class<T> cls, @Nullable String str) {
            this.f5644c = context;
            this.f5642a = cls;
            this.f5643b = str;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        /* renamed from: a */
        public Builder<T> m36865a(@NonNull Callable<InputStream> callable) {
            this.f5665x = callable;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public Builder<T> m36864b() {
            this.f5656o = false;
            this.f5657p = true;
            return this;
        }

        @NonNull
        @SuppressLint({"RestrictedApi"})
        /* renamed from: a */
        public T m36866a() {
            Executor executor;
            if (this.f5644c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            } else if (this.f5642a != null) {
                if (this.f5650i == null && this.f5651j == null) {
                    Executor b = ArchTaskExecutor.m41566b();
                    this.f5651j = b;
                    this.f5650i = b;
                } else {
                    Executor executor2 = this.f5650i;
                    if (executor2 != null && this.f5651j == null) {
                        this.f5651j = executor2;
                    } else if (this.f5650i == null && (executor = this.f5651j) != null) {
                        this.f5650i = executor;
                    }
                }
                Set<Integer> set = this.f5662u;
                if (!(set == null || this.f5661t == null)) {
                    for (Integer num : set) {
                        if (this.f5661t.contains(num)) {
                            throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                        }
                    }
                }
                AutoClosingRoomOpenHelperFactory autoClosingRoomOpenHelperFactory = this.f5652k;
                if (autoClosingRoomOpenHelperFactory == null) {
                    autoClosingRoomOpenHelperFactory = new FrameworkSQLiteOpenHelperFactory();
                }
                long j = this.f5658q;
                if (j > 0) {
                    if (this.f5643b != null) {
                        autoClosingRoomOpenHelperFactory = new AutoClosingRoomOpenHelperFactory(autoClosingRoomOpenHelperFactory, new AutoCloser(j, this.f5659r, this.f5651j));
                    } else {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                }
                if (!(this.f5663v == null && this.f5664w == null && this.f5665x == null)) {
                    if (this.f5643b != null) {
                        int i = 0;
                        int i2 = (this.f5663v == null ? 0 : 1) + (this.f5664w == null ? 0 : 1);
                        if (this.f5665x != null) {
                            i = 1;
                        }
                        if (i2 + i == 1) {
                            autoClosingRoomOpenHelperFactory = new SQLiteCopyOpenHelperFactory(this.f5663v, this.f5664w, this.f5665x, autoClosingRoomOpenHelperFactory);
                        } else {
                            throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                }
                QueryCallback queryCallback = this.f5647f;
                QueryInterceptorOpenHelperFactory queryInterceptorOpenHelperFactory = queryCallback != null ? new QueryInterceptorOpenHelperFactory(autoClosingRoomOpenHelperFactory, queryCallback, this.f5648g) : autoClosingRoomOpenHelperFactory;
                Context context = this.f5644c;
                DatabaseConfiguration databaseConfiguration = new DatabaseConfiguration(context, this.f5643b, queryInterceptorOpenHelperFactory, this.f5660s, this.f5645d, this.f5653l, this.f5654m.m36859a(context), this.f5650i, this.f5651j, this.f5655n, this.f5656o, this.f5657p, this.f5661t, this.f5663v, this.f5664w, this.f5665x, this.f5646e, this.f5649h);
                T t = (T) Room.m36882a(this.f5642a, "_Impl");
                t.m36875b(databaseConfiguration);
                return t;
            } else {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Callback {
        /* renamed from: a */
        public void m36863a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        /* renamed from: b */
        public void m36862b(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        /* renamed from: c */
        public void m36861c(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class PrepackagedDatabaseCallback {
        /* renamed from: a */
        public void m36856a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }

    /* loaded from: classes.dex */
    public interface QueryCallback {
        /* renamed from: a */
        void m36855a(@NonNull String str, @NonNull List<Object> list);
    }

    /* renamed from: k */
    public static boolean m36868k() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @NonNull
    /* renamed from: a */
    public abstract SupportSQLiteOpenHelper mo11339a(DatabaseConfiguration databaseConfiguration);

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: a */
    public final <T> T m36877a(Class<T> cls, SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        if (cls.isInstance(supportSQLiteOpenHelper)) {
            return supportSQLiteOpenHelper;
        }
        if (supportSQLiteOpenHelper instanceof DelegatingOpenHelper) {
            return (T) m36877a(cls, ((DelegatingOpenHelper) supportSQLiteOpenHelper).mo36838a());
        }
        return null;
    }

    @CallSuper
    /* renamed from: b */
    public void m36875b(@NonNull DatabaseConfiguration databaseConfiguration) {
        this.f5632d = mo11339a(databaseConfiguration);
        SQLiteCopyOpenHelper sQLiteCopyOpenHelper = (SQLiteCopyOpenHelper) m36877a(SQLiteCopyOpenHelper.class, this.f5632d);
        if (sQLiteCopyOpenHelper != null) {
            sQLiteCopyOpenHelper.m36837a(databaseConfiguration);
        }
        AutoClosingRoomOpenHelper autoClosingRoomOpenHelper = (AutoClosingRoomOpenHelper) m36877a(AutoClosingRoomOpenHelper.class, this.f5632d);
        if (autoClosingRoomOpenHelper != null) {
            this.f5638j = autoClosingRoomOpenHelper.m36941b();
            this.f5633e.m36923a(this.f5638j);
        }
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 16) {
            if (databaseConfiguration.f5549i == JournalMode.WRITE_AHEAD_LOGGING) {
                z = true;
            }
            this.f5632d.setWriteAheadLoggingEnabled(z);
        }
        this.f5636h = databaseConfiguration.f5545e;
        this.f5630b = databaseConfiguration.f5550j;
        this.f5631c = new TransactionExecutor(databaseConfiguration.f5551k);
        this.f5634f = databaseConfiguration.f5548h;
        this.f5635g = z;
        if (databaseConfiguration.f5552l) {
            this.f5633e.m36924a(databaseConfiguration.f5542b, databaseConfiguration.f5543c);
        }
        Map<Class<?>, List<Class<?>>> h = mo11328h();
        BitSet bitSet = new BitSet();
        for (Map.Entry<Class<?>, List<Class<?>>> entry : h.entrySet()) {
            Class<?> key = entry.getKey();
            for (Class<?> cls : entry.getValue()) {
                int size = databaseConfiguration.f5547g.size() - 1;
                while (true) {
                    if (size < 0) {
                        size = -1;
                        break;
                    } else if (cls.isAssignableFrom(databaseConfiguration.f5547g.get(size).getClass())) {
                        bitSet.set(size);
                        break;
                    } else {
                        size--;
                    }
                }
                if (size >= 0) {
                    this.f5641m.put(cls, databaseConfiguration.f5547g.get(size));
                } else {
                    throw new IllegalArgumentException("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                }
            }
        }
        for (int size2 = databaseConfiguration.f5547g.size() - 1; size2 >= 0; size2--) {
            if (!bitSet.get(size2)) {
                throw new IllegalArgumentException("Unexpected type converter " + databaseConfiguration.f5547g.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
        }
    }

    @NonNull
    /* renamed from: c */
    public abstract InvalidationTracker mo11334c();

    /* renamed from: d */
    public Lock m36874d() {
        return this.f5637i.readLock();
    }

    @NonNull
    /* renamed from: e */
    public InvalidationTracker m36873e() {
        return this.f5633e;
    }

    @NonNull
    /* renamed from: f */
    public SupportSQLiteOpenHelper m36872f() {
        return this.f5632d;
    }

    @NonNull
    /* renamed from: g */
    public Executor m36871g() {
        return this.f5630b;
    }

    @NonNull
    /* renamed from: h */
    public Map<Class<?>, List<Class<?>>> mo11328h() {
        return Collections.emptyMap();
    }

    @NonNull
    /* renamed from: i */
    public Executor m36870i() {
        return this.f5631c;
    }

    /* renamed from: j */
    public boolean m36869j() {
        return this.f5632d.getWritableDatabase().mo36745N();
    }

    /* renamed from: l */
    public boolean m36867l() {
        AutoCloser autoCloser = this.f5638j;
        if (autoCloser != null) {
            return autoCloser.m36942e();
        }
        SupportSQLiteDatabase supportSQLiteDatabase = this.f5629a;
        return supportSQLiteDatabase != null && supportSQLiteDatabase.isOpen();
    }

    /* loaded from: classes.dex */
    public static class MigrationContainer {

        /* renamed from: a */
        public HashMap<Integer, TreeMap<Integer, Migration>> f5670a = new HashMap<>();

        @Nullable
        /* renamed from: a */
        public List<Migration> m36858a(int i, int i2) {
            if (i == i2) {
                return Collections.emptyList();
            }
            return m36857a(new ArrayList(), i2 > i, i, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.util.List<androidx.room.migration.Migration> m36857a(java.util.List<androidx.room.migration.Migration> r7, boolean r8, int r9, int r10) {
            /*
                r6 = this;
            L0:
                if (r8 == 0) goto L5
                if (r9 >= r10) goto L5a
                goto L7
            L5:
                if (r9 <= r10) goto L5a
            L7:
                java.util.HashMap<java.lang.Integer, java.util.TreeMap<java.lang.Integer, androidx.room.migration.Migration>> r0 = r6.f5670a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
                java.lang.Object r0 = r0.get(r1)
                java.util.TreeMap r0 = (java.util.TreeMap) r0
                r1 = 0
                if (r0 != 0) goto L17
                return r1
            L17:
                if (r8 == 0) goto L1e
                java.util.NavigableSet r2 = r0.descendingKeySet()
                goto L22
            L1e:
                java.util.Set r2 = r0.keySet()
            L22:
                java.util.Iterator r2 = r2.iterator()
            L26:
                boolean r3 = r2.hasNext()
                r4 = 1
                r5 = 0
                if (r3 == 0) goto L56
                java.lang.Object r3 = r2.next()
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r3 = r3.intValue()
                if (r8 == 0) goto L40
                if (r3 > r10) goto L45
                if (r3 <= r9) goto L45
            L3e:
                r5 = 1
                goto L45
            L40:
                if (r3 < r10) goto L45
                if (r3 >= r9) goto L45
                goto L3e
            L45:
                if (r5 == 0) goto L26
                java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
                java.lang.Object r9 = r0.get(r9)
                androidx.room.migration.Migration r9 = (androidx.room.migration.Migration) r9
                r7.add(r9)
                r9 = r3
                goto L57
            L56:
                r4 = 0
            L57:
                if (r4 != 0) goto L0
                return r1
            L5a:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.MigrationContainer.m36857a(java.util.List, boolean, int, int):java.util.List");
        }
    }

    /* renamed from: a */
    public void m36881a() {
        if (!this.f5634f && m36868k()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    /* loaded from: classes.dex */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        @SuppressLint({"NewApi"})
        /* renamed from: a */
        public JournalMode m36859a(Context context) {
            ActivityManager activityManager;
            if (this != AUTOMATIC) {
                return this;
            }
            if (Build.VERSION.SDK_INT < 16 || (activityManager = (ActivityManager) context.getSystemService(ServiceManagerNative.ACTIVITY)) == null || m36860a(activityManager)) {
                return TRUNCATE;
            }
            return WRITE_AHEAD_LOGGING;
        }

        /* renamed from: a */
        public static boolean m36860a(@NonNull ActivityManager activityManager) {
            if (Build.VERSION.SDK_INT >= 19) {
                return activityManager.isLowRamDevice();
            }
            return false;
        }
    }

    @NonNull
    /* renamed from: a */
    public Cursor m36879a(@NonNull SupportSQLiteQuery supportSQLiteQuery) {
        return m36878a(supportSQLiteQuery, (CancellationSignal) null);
    }

    @NonNull
    /* renamed from: a */
    public Cursor m36878a(@NonNull SupportSQLiteQuery supportSQLiteQuery, @Nullable CancellationSignal cancellationSignal) {
        m36881a();
        m36876b();
        if (cancellationSignal == null || Build.VERSION.SDK_INT < 16) {
            return this.f5632d.getWritableDatabase().mo36742a(supportSQLiteQuery);
        }
        return this.f5632d.getWritableDatabase().mo36741a(supportSQLiteQuery, cancellationSignal);
    }

    /* renamed from: a */
    public void m36880a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        this.f5633e.m36915b(supportSQLiteDatabase);
    }

    /* renamed from: b */
    public void m36876b() {
        if (!m36869j() && this.f5639k.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }
}
