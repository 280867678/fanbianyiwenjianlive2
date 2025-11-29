package tencent.p211g1;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import tencent.p242h1.Migration;
import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p335k1.SupportSQLiteOpenHelper;
import tencent.p335k1.SupportSQLiteQuery;
import tencent.p366l1.FrameworkSQLiteOpenHelperFactory;
import tencent.p519q.ArchTaskExecutor;
import tencent.p583s1.outline;

/* renamed from: tencent.g1.h */
/* loaded from: classes.dex */
public abstract class RoomDatabase {
    @Deprecated

    /* renamed from: a */
    public volatile SupportSQLiteDatabase f9531a;

    /* renamed from: b */
    public Executor f9532b;

    /* renamed from: c */
    public SupportSQLiteOpenHelper f9533c;

    /* renamed from: e */
    public boolean f9535e;

    /* renamed from: f */
    public boolean f9536f;
    @Deprecated

    /* renamed from: g */
    public List<AbstractC2080b> f9537g;

    /* renamed from: h */
    public final ReentrantReadWriteLock f9538h = new ReentrantReadWriteLock();

    /* renamed from: i */
    public final ThreadLocal<Integer> f9539i = new ThreadLocal<>();

    /* renamed from: d */
    public final InvalidationTracker f9534d = mo8511a();

    /* renamed from: j */
    public final Map<Class<?>, Object> f9540j = new HashMap();

    /* compiled from: RoomDatabase.java */
    /* renamed from: tencent.g1.h$a */
    /* loaded from: classes.dex */
    public static class C2079a<T extends RoomDatabase> {

        /* renamed from: a */
        public final Class<T> f9541a;

        /* renamed from: b */
        public final String f9542b;

        /* renamed from: c */
        public final Context f9543c;

        /* renamed from: d */
        public Executor f9544d;

        /* renamed from: e */
        public Executor f9545e;

        /* renamed from: g */
        public boolean f9547g;

        /* renamed from: i */
        public Callable<InputStream> f9549i;

        /* renamed from: f */
        public boolean f9546f = true;

        /* renamed from: h */
        public final C2082d f9548h = new C2082d();

        public C2079a(Context context, Class<T> cls, String str) {
            this.f9543c = context;
            this.f9541a = cls;
            this.f9542b = str;
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: a */
        public T m8506a() {
            SupportSQLiteOpenHelper.AbstractC2814c cVar;
            Executor executor;
            EnumC2081c cVar2 = EnumC2081c.WRITE_AHEAD_LOGGING;
            Context context = this.f9543c;
            if (context == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            } else if (this.f9541a != null) {
                Executor executor2 = this.f9544d;
                if (executor2 == null && this.f9545e == null) {
                    Executor executor3 = ArchTaskExecutor.f17533d;
                    this.f9545e = executor3;
                    this.f9544d = executor3;
                } else if (executor2 != null && this.f9545e == null) {
                    this.f9545e = executor2;
                } else if (executor2 == null && (executor = this.f9545e) != null) {
                    this.f9544d = executor;
                }
                SupportSQLiteOpenHelper.AbstractC2814c cVar3 = new FrameworkSQLiteOpenHelperFactory();
                Callable<InputStream> callable = this.f9549i;
                if (callable == null) {
                    cVar = cVar3;
                } else if (this.f9542b == null) {
                    throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                } else if (1 + 0 == 1) {
                    cVar = new SQLiteCopyOpenHelperFactory(null, null, callable, cVar3);
                } else {
                    throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                }
                String str = this.f9542b;
                C2082d dVar = this.f9548h;
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                DatabaseConfiguration bVar = new DatabaseConfiguration(context, str, cVar, dVar, null, false, (activityManager == null || activityManager.isLowRamDevice()) ? EnumC2081c.TRUNCATE : cVar2, this.f9544d, this.f9545e, false, this.f9546f, this.f9547g, null, null, null, this.f9549i, null);
                Class<T> cls = this.f9541a;
                String name = cls.getPackage().getName();
                String canonicalName = cls.getCanonicalName();
                if (!name.isEmpty()) {
                    canonicalName = canonicalName.substring(name.length() + 1);
                }
                String str2 = canonicalName.replace('.', '_') + "_Impl";
                try {
                    T t = (T) Class.forName(name.isEmpty() ? str2 : name + "." + str2, true, cls.getClassLoader()).newInstance();
                    SupportSQLiteOpenHelper b = t.mo8510b(bVar);
                    t.f9533c = b;
                    SQLiteCopyOpenHelper lVar = (SQLiteCopyOpenHelper) t.m8507e(SQLiteCopyOpenHelper.class, b);
                    if (lVar != null) {
                        lVar.f9576g = bVar;
                    }
                    if (((AutoClosingRoomOpenHelper) t.m8507e(AutoClosingRoomOpenHelper.class, t.f9533c)) == null) {
                        boolean z = bVar.f9508f == cVar2;
                        t.f9533c.setWriteAheadLoggingEnabled(z);
                        t.f9537g = null;
                        t.f9532b = bVar.f9509g;
                        new ArrayDeque();
                        t.f9535e = false;
                        t.f9536f = z;
                        Map<Class<?>, List<Class<?>>> c = t.mo8509c();
                        BitSet bitSet = new BitSet();
                        for (Map.Entry<Class<?>, List<Class<?>>> entry : c.entrySet()) {
                            Class<?> key = entry.getKey();
                            for (Class<?> cls2 : entry.getValue()) {
                                int size = bVar.f9507e.size() - 1;
                                while (true) {
                                    if (size < 0) {
                                        size = -1;
                                        break;
                                    } else if (cls2.isAssignableFrom(bVar.f9507e.get(size).getClass())) {
                                        bitSet.set(size);
                                        break;
                                    } else {
                                        size--;
                                    }
                                }
                                if (size >= 0) {
                                    t.f9540j.put(cls2, bVar.f9507e.get(size));
                                } else {
                                    throw new IllegalArgumentException("A required type converter (" + cls2 + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                                }
                            }
                        }
                        for (int size2 = bVar.f9507e.size() - 1; size2 >= 0; size2--) {
                            if (!bitSet.get(size2)) {
                                throw new IllegalArgumentException("Unexpected type converter " + bVar.f9507e.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                        }
                        return t;
                    }
                    Objects.requireNonNull(t.f9534d);
                    throw null;
                } catch (ClassNotFoundException unused) {
                    StringBuilder T = outline.m3646T("cannot find implementation for ");
                    T.append(cls.getCanonicalName());
                    T.append(". ");
                    T.append(str2);
                    T.append(" does not exist");
                    throw new RuntimeException(T.toString());
                } catch (IllegalAccessException unused2) {
                    StringBuilder T2 = outline.m3646T("Cannot access the constructor");
                    T2.append(cls.getCanonicalName());
                    throw new RuntimeException(T2.toString());
                } catch (InstantiationException unused3) {
                    StringBuilder T3 = outline.m3646T("Failed to create an instance of ");
                    T3.append(cls.getCanonicalName());
                    throw new RuntimeException(T3.toString());
                }
            } else {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
        }
    }

    /* compiled from: RoomDatabase.java */
    /* renamed from: tencent.g1.h$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2080b {
    }

    /* compiled from: RoomDatabase.java */
    /* renamed from: tencent.g1.h$c */
    /* loaded from: classes.dex */
    public enum EnumC2081c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING
    }

    /* compiled from: RoomDatabase.java */
    /* renamed from: tencent.g1.h$d */
    /* loaded from: classes.dex */
    public static class C2082d {

        /* renamed from: a */
        public HashMap<Integer, TreeMap<Integer, Migration>> f9554a = new HashMap<>();
    }

    public RoomDatabase() {
        Collections.synchronizedMap(new HashMap());
    }

    /* renamed from: a */
    public abstract InvalidationTracker mo8511a();

    /* renamed from: b */
    public abstract SupportSQLiteOpenHelper mo8510b(DatabaseConfiguration bVar);

    /* renamed from: c */
    public Map<Class<?>, List<Class<?>>> mo8509c() {
        return Collections.emptyMap();
    }

    /* renamed from: d */
    public Cursor m8508d(SupportSQLiteQuery eVar, CancellationSignal cancellationSignal) {
        if (!this.f9535e) {
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
            }
        }
        if (!this.f9533c.getWritableDatabase().mo7277D() && this.f9539i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        } else if (cancellationSignal != null) {
            return this.f9533c.getWritableDatabase().mo7278C(eVar, cancellationSignal);
        } else {
            return this.f9533c.getWritableDatabase().mo7267r(eVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final <T> T m8507e(Class<T> cls, SupportSQLiteOpenHelper cVar) {
        if (cls.isInstance(cVar)) {
            return cVar;
        }
        if (cVar instanceof DelegatingOpenHelper) {
            return (T) m8507e(cls, ((DelegatingOpenHelper) cVar).mo8498b());
        }
        return null;
    }
}
