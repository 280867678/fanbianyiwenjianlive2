package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import b.k.a.h;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* compiled from: InvalidationTracker.java */
/* loaded from: classes.dex */
public class i1 {
    private static final String[] n = {"UPDATE", "DELETE", "INSERT"};
    private static final String o = "room_table_modification_log";
    private static final String p = "table_id";
    private static final String q = "invalidated";
    private static final String r = "CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
    @VisibleForTesting
    static final String s = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ";
    @VisibleForTesting
    static final String t = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final HashMap<String, Integer> f1860a;

    /* renamed from: b  reason: collision with root package name */
    final String[] f1861b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private Map<String, Set<String>> f1862c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    y0 f1863d;
    final RoomDatabase e;
    AtomicBoolean f;
    private volatile boolean g;
    volatile h h;
    private b i;
    private final h1 j;
    @SuppressLint({"RestrictedApi"})
    @VisibleForTesting
    final b.a.a.c.b<c, d> k;
    private j1 l;
    @VisibleForTesting
    Runnable m;

    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Finally extract failed */
        private Set<Integer> a() {
            HashSet hashSet = new HashSet();
            Cursor query = i1.this.e.query(new b.k.a.b(i1.t));
            while (query.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(query.getInt(0)));
                } catch (Throwable th) {
                    query.close();
                    throw th;
                }
            }
            query.close();
            if (!hashSet.isEmpty()) {
                i1.this.h.v();
            }
            return hashSet;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
            if (r0 != null) goto L_0x0085;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
            r0.b();
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
            if (r0 == null) goto L_0x009f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
            if (r1 == null) goto L_0x00cf;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00a5, code lost:
            if (r1.isEmpty() != false) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00a7, code lost:
            r0 = r5.o0.k;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ac, code lost:
            r2 = r5.o0.k.iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00b8, code lost:
            if (r2.hasNext() == false) goto L_0x00ca;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ba, code lost:
            r2.next().getValue().a(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ca, code lost:
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00cf, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
            return;
         */
        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 221
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.i1.a.run():void");
        }
    }

    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    static class e extends c {

        /* renamed from: b  reason: collision with root package name */
        final i1 f1873b;

        /* renamed from: c  reason: collision with root package name */
        final WeakReference<c> f1874c;

        e(i1 i1Var, c cVar) {
            super(cVar.f1868a);
            this.f1873b = i1Var;
            this.f1874c = new WeakReference<>(cVar);
        }

        @Override // androidx.room.i1.c
        public void a(@NonNull Set<String> set) {
            c cVar = this.f1874c.get();
            if (cVar == null) {
                this.f1873b.c(this);
            } else {
                cVar.a(set);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public i1(RoomDatabase roomDatabase, String... strArr) {
        this(roomDatabase, new HashMap(), Collections.emptyMap(), strArr);
    }

    private String[] c(String[] strArr) {
        String[] b2 = b(strArr);
        for (String str : b2) {
            if (!this.f1860a.containsKey(str.toLowerCase(Locale.US))) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        return b2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(y0 y0Var) {
        this.f1863d = y0Var;
        this.f1863d.a(new Runnable() { // from class: androidx.room.b
            @Override // java.lang.Runnable
            public final void run() {
                i1.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        synchronized (this) {
            this.g = false;
            this.i.c();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @WorkerThread
    public void d() {
        y0 y0Var = this.f1863d;
        if (y0Var != null) {
            y0Var.e();
        }
        f();
        this.m.run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        j1 j1Var = this.l;
        if (j1Var != null) {
            j1Var.a();
            this.l = null;
        }
    }

    void f() {
        if (this.e.isOpen()) {
            b(this.e.getOpenHelper().A());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public i1(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f1863d = null;
        this.f = new AtomicBoolean(false);
        this.g = false;
        this.k = new b.a.a.c.b<>();
        this.m = new a();
        this.e = roomDatabase;
        this.i = new b(strArr.length);
        this.f1860a = new HashMap<>();
        this.f1862c = map2;
        this.j = new h1(this.e);
        int length = strArr.length;
        this.f1861b = new String[length];
        for (int i = 0; i < length; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.US);
            this.f1860a.put(lowerCase, Integer.valueOf(i));
            String str = map.get(strArr[i]);
            if (str != null) {
                this.f1861b[i] = str.toLowerCase(Locale.US);
            } else {
                this.f1861b[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String lowerCase2 = entry.getValue().toLowerCase(Locale.US);
            if (this.f1860a.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(Locale.US);
                HashMap<String, Integer> hashMap = this.f1860a;
                hashMap.put(lowerCase3, hashMap.get(lowerCase2));
            }
        }
    }

    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final String[] f1868a;

        protected c(@NonNull String str, String... strArr) {
            this.f1868a = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            this.f1868a[strArr.length] = str;
        }

        public abstract void a(@NonNull Set<String> set);

        boolean a() {
            return false;
        }

        public c(@NonNull String[] strArr) {
            this.f1868a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b.k.a.c cVar) {
        synchronized (this) {
            if (this.g) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            cVar.b("PRAGMA temp_store = MEMORY;");
            cVar.b("PRAGMA recursive_triggers='ON';");
            cVar.b(r);
            b(cVar);
            this.h = cVar.c(s);
            this.g = true;
        }
    }

    private void b(b.k.a.c cVar, int i) {
        String[] strArr;
        String str = this.f1861b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : n) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            a(sb, str, str2);
            cVar.b(sb.toString());
        }
    }

    private static void c(b.k.a.c cVar) {
        if (Build.VERSION.SDK_INT < 16 || !cVar.P()) {
            cVar.C();
        } else {
            cVar.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    public static class b {
        static final int f = 0;
        static final int g = 1;
        static final int h = 2;

        /* renamed from: a  reason: collision with root package name */
        final long[] f1864a;

        /* renamed from: b  reason: collision with root package name */
        final boolean[] f1865b;

        /* renamed from: c  reason: collision with root package name */
        final int[] f1866c;

        /* renamed from: d  reason: collision with root package name */
        boolean f1867d;
        boolean e;

        b(int i) {
            this.f1864a = new long[i];
            this.f1865b = new boolean[i];
            this.f1866c = new int[i];
            Arrays.fill(this.f1864a, 0L);
            Arrays.fill(this.f1865b, false);
        }

        boolean a(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.f1864a[i];
                    this.f1864a[i] = 1 + j;
                    if (j == 0) {
                        this.f1867d = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        boolean b(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.f1864a[i];
                    this.f1864a[i] = j - 1;
                    if (j == 1) {
                        this.f1867d = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        void c() {
            synchronized (this) {
                Arrays.fill(this.f1865b, false);
                this.f1867d = true;
            }
        }

        @Nullable
        int[] a() {
            synchronized (this) {
                if (this.f1867d && !this.e) {
                    int length = this.f1864a.length;
                    int i = 0;
                    while (true) {
                        int i2 = 1;
                        if (i < length) {
                            boolean z = this.f1864a[i] > 0;
                            if (z != this.f1865b[i]) {
                                int[] iArr = this.f1866c;
                                if (!z) {
                                    i2 = 2;
                                }
                                iArr[i] = i2;
                            } else {
                                this.f1866c[i] = 0;
                            }
                            this.f1865b[i] = z;
                            i++;
                        } else {
                            this.e = true;
                            this.f1867d = false;
                            return this.f1866c;
                        }
                    }
                }
                return null;
            }
        }

        void b() {
            synchronized (this) {
                this.e = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final int[] f1869a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f1870b;

        /* renamed from: c  reason: collision with root package name */
        final c f1871c;

        /* renamed from: d  reason: collision with root package name */
        private final Set<String> f1872d;

        d(c cVar, int[] iArr, String[] strArr) {
            this.f1871c = cVar;
            this.f1869a = iArr;
            this.f1870b = strArr;
            if (iArr.length == 1) {
                HashSet hashSet = new HashSet();
                hashSet.add(this.f1870b[0]);
                this.f1872d = Collections.unmodifiableSet(hashSet);
                return;
            }
            this.f1872d = null;
        }

        void a(Set<Integer> set) {
            int length = this.f1869a.length;
            Set<String> set2 = null;
            for (int i = 0; i < length; i++) {
                if (set.contains(Integer.valueOf(this.f1869a[i]))) {
                    if (length == 1) {
                        set2 = this.f1872d;
                    } else {
                        if (set2 == null) {
                            set2 = new HashSet<>(length);
                        }
                        set2.add(this.f1870b[i]);
                    }
                }
            }
            if (set2 != null) {
                this.f1871c.a(set2);
            }
        }

        void a(String[] strArr) {
            Set<String> set = null;
            if (this.f1870b.length == 1) {
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (strArr[i].equalsIgnoreCase(this.f1870b[0])) {
                        set = this.f1872d;
                        break;
                    } else {
                        i++;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str : strArr) {
                    String[] strArr2 = this.f1870b;
                    int length2 = strArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            String str2 = strArr2[i2];
                            if (str2.equalsIgnoreCase(str)) {
                                hashSet.add(str2);
                                break;
                            }
                            i2++;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.f1871c.a(set);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    @WorkerThread
    public void c(@NonNull c cVar) {
        d remove;
        synchronized (this.k) {
            remove = this.k.remove(cVar);
        }
        if (remove != null && this.i.b(remove.f1869a)) {
            f();
        }
    }

    private String[] b(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f1862c.containsKey(lowerCase)) {
                hashSet.addAll(this.f1862c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Context context, String str) {
        this.l = new j1(context, str, this, this.e.getQueryExecutor());
    }

    public void c() {
        if (this.f.compareAndSet(false, true)) {
            y0 y0Var = this.f1863d;
            if (y0Var != null) {
                y0Var.e();
            }
            this.e.getQueryExecutor().execute(this.m);
        }
    }

    private static void a(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void b(c cVar) {
        a(new e(this, cVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(b.k.a.c cVar) {
        if (!cVar.O()) {
            while (true) {
                try {
                    Lock closeLock = this.e.getCloseLock();
                    closeLock.lock();
                    try {
                        int[] a2 = this.i.a();
                        if (a2 != null) {
                            int length = a2.length;
                            c(cVar);
                            for (int i = 0; i < length; i++) {
                                int i2 = a2[i];
                                if (i2 == 1) {
                                    a(cVar, i);
                                } else if (i2 == 2) {
                                    b(cVar, i);
                                }
                            }
                            cVar.I();
                            cVar.N();
                            this.i.b();
                        } else {
                            return;
                        }
                    } finally {
                        closeLock.unlock();
                    }
                } catch (SQLiteException | IllegalStateException e2) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                    return;
                }
            }
        }
    }

    private void a(b.k.a.c cVar, int i) {
        String[] strArr;
        cVar.b("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f1861b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : n) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            a(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append(o);
            sb.append(" SET ");
            sb.append(q);
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append(p);
            sb.append(" = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append(q);
            sb.append(" = 0");
            sb.append("; END");
            cVar.b(sb.toString());
        }
    }

    @SuppressLint({"RestrictedApi"})
    @WorkerThread
    public void a(@NonNull c cVar) {
        d b2;
        String[] b3 = b(cVar.f1868a);
        int[] iArr = new int[b3.length];
        int length = b3.length;
        for (int i = 0; i < length; i++) {
            Integer num = this.f1860a.get(b3[i].toLowerCase(Locale.US));
            if (num != null) {
                iArr[i] = num.intValue();
            } else {
                throw new IllegalArgumentException("There is no table with name " + b3[i]);
            }
        }
        d dVar = new d(cVar, iArr, b3);
        synchronized (this.k) {
            b2 = this.k.b(cVar, dVar);
        }
        if (b2 == null && this.i.a(iArr)) {
            f();
        }
    }

    boolean a() {
        if (!this.e.isOpen()) {
            return false;
        }
        if (!this.g) {
            this.e.getOpenHelper().A();
        }
        if (this.g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting(otherwise = 3)
    public void a(String... strArr) {
        synchronized (this.k) {
            Iterator<Map.Entry<c, d>> it = this.k.iterator();
            while (it.hasNext()) {
                Map.Entry<c, d> next = it.next();
                if (!next.getKey().a()) {
                    next.getValue().a(strArr);
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public <T> LiveData<T> a(String[] strArr, Callable<T> callable) {
        return a(strArr, false, (Callable) callable);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public <T> LiveData<T> a(String[] strArr, boolean z, Callable<T> callable) {
        return this.j.a(c(strArr), z, callable);
    }
}
