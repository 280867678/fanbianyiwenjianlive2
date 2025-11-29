package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.p004a.p005a.p007b.SafeIterableMap;
import androidx.p046h.p047a.SimpleSQLiteQuery;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteStatement;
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

/* renamed from: androidx.room.g */
/* loaded from: classes.dex */
public class InvalidationTracker {
    @VisibleForTesting

    /* renamed from: a */
    static final String f8200a = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ";
    @VisibleForTesting

    /* renamed from: b */
    static final String f8201b = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;";

    /* renamed from: j */
    private static final String[] f8202j = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: k */
    private static final String f8203k = "room_table_modification_log";

    /* renamed from: l */
    private static final String f8204l = "table_id";

    /* renamed from: m */
    private static final String f8205m = "invalidated";

    /* renamed from: n */
    private static final String f8206n = "CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
    @NonNull

    /* renamed from: c */
    final HashMap<String, Integer> f8207c;

    /* renamed from: d */
    final String[] f8208d;

    /* renamed from: e */
    final RoomDatabase f8209e;

    /* renamed from: f */
    AtomicBoolean f8210f;

    /* renamed from: g */
    volatile SupportSQLiteStatement f8211g;
    @SuppressLint({"RestrictedApi"})
    @VisibleForTesting

    /* renamed from: h */
    final SafeIterableMap<AbstractC1072b, C1073c> f8212h;
    @VisibleForTesting

    /* renamed from: i */
    Runnable f8213i;
    @NonNull

    /* renamed from: o */
    private Map<String, Set<String>> f8214o;

    /* renamed from: p */
    private volatile boolean f8215p;

    /* renamed from: q */
    private C1071a f8216q;

    /* renamed from: r */
    private final InvalidationLiveDataContainer f8217r;

    /* renamed from: s */
    private MultiInstanceInvalidationClient f8218s;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public InvalidationTracker(RoomDatabase roomDatabase, String... strArr) {
        this(roomDatabase, new HashMap(), Collections.emptyMap(), strArr);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public InvalidationTracker(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f8210f = new AtomicBoolean(false);
        this.f8215p = false;
        this.f8212h = new SafeIterableMap<>();
        this.f8213i = new Runnable() { // from class: androidx.room.g.1
            /* JADX WARN: Finally extract failed */
            @Override // java.lang.Runnable
            public void run() {
                Lock closeLock = InvalidationTracker.this.f8209e.getCloseLock();
                Set<Integer> set = null;
                try {
                    try {
                        closeLock.lock();
                    } finally {
                        closeLock.unlock();
                    }
                } catch (SQLiteException | IllegalStateException e) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                }
                if (InvalidationTracker.this.m35916b()) {
                    if (InvalidationTracker.this.f8210f.compareAndSet(true, false)) {
                        if (!InvalidationTracker.this.f8209e.inTransaction()) {
                            if (InvalidationTracker.this.f8209e.mWriteAheadLoggingEnabled) {
                                SupportSQLiteDatabase b = InvalidationTracker.this.f8209e.getOpenHelper().mo35860b();
                                b.mo37286a();
                                try {
                                    set = m35906a();
                                    b.mo37263d();
                                    b.mo37267c();
                                } catch (Throwable th) {
                                    b.mo37267c();
                                    throw th;
                                }
                            } else {
                                set = m35906a();
                            }
                            if (set != null && !set.isEmpty()) {
                                synchronized (InvalidationTracker.this.f8212h) {
                                    Iterator<Map.Entry<AbstractC1072b, C1073c>> it = InvalidationTracker.this.f8212h.iterator();
                                    while (it.hasNext()) {
                                        it.next().getValue().m35901a(set);
                                    }
                                }
                            }
                        }
                    }
                }
            }

            /* JADX WARN: Finally extract failed */
            /* renamed from: a */
            private Set<Integer> m35906a() {
                HashSet hashSet = new HashSet();
                Cursor query = InvalidationTracker.this.f8209e.query(new SimpleSQLiteQuery(InvalidationTracker.f8201b));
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
                    InvalidationTracker.this.f8211g.mo37228b();
                }
                return hashSet;
            }
        };
        this.f8209e = roomDatabase;
        this.f8216q = new C1071a(strArr.length);
        this.f8207c = new HashMap<>();
        this.f8214o = map2;
        this.f8217r = new InvalidationLiveDataContainer(this.f8209e);
        int length = strArr.length;
        this.f8208d = new String[length];
        for (int i = 0; i < length; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.US);
            this.f8207c.put(lowerCase, Integer.valueOf(i));
            String str = map.get(strArr[i]);
            if (str != null) {
                this.f8208d[i] = str.toLowerCase(Locale.US);
            } else {
                this.f8208d[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String lowerCase2 = entry.getValue().toLowerCase(Locale.US);
            if (this.f8207c.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(Locale.US);
                HashMap<String, Integer> hashMap = this.f8207c;
                hashMap.put(lowerCase3, hashMap.get(lowerCase2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35923a(SupportSQLiteDatabase cVar) {
        synchronized (this) {
            if (this.f8215p) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            cVar.mo37264c("PRAGMA temp_store = MEMORY;");
            cVar.mo37264c("PRAGMA recursive_triggers='ON';");
            cVar.mo37264c(f8206n);
            m35915b(cVar);
            this.f8211g = cVar.mo37280a(f8200a);
            this.f8215p = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35924a(Context context, String str) {
        this.f8218s = new MultiInstanceInvalidationClient(context, str, this, this.f8209e.getQueryExecutor());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35925a() {
        MultiInstanceInvalidationClient hVar = this.f8218s;
        if (hVar != null) {
            hVar.m35899a();
            this.f8218s = null;
        }
    }

    /* renamed from: a */
    private static void m35920a(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    /* renamed from: a */
    private void m35922a(SupportSQLiteDatabase cVar, int i) {
        String[] strArr;
        String str = this.f8208d[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f8202j) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            m35920a(sb, str, str2);
            cVar.mo37264c(sb.toString());
        }
    }

    /* renamed from: b */
    private void m35914b(SupportSQLiteDatabase cVar, int i) {
        String[] strArr;
        cVar.mo37264c("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f8208d[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f8202j) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            m35920a(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append(f8203k);
            sb.append(" SET ");
            sb.append(f8205m);
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append(f8204l);
            sb.append(" = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append(f8205m);
            sb.append(" = 0");
            sb.append("; END");
            cVar.mo37264c(sb.toString());
        }
    }

    @SuppressLint({"RestrictedApi"})
    @WorkerThread
    /* renamed from: a */
    public void m35921a(@NonNull AbstractC1072b bVar) {
        C1073c a;
        String[] c = m35909c(bVar.mTables);
        int[] iArr = new int[c.length];
        int length = c.length;
        for (int i = 0; i < length; i++) {
            Integer num = this.f8207c.get(c[i].toLowerCase(Locale.US));
            if (num != null) {
                iArr[i] = num.intValue();
            } else {
                throw new IllegalArgumentException("There is no table with name " + c[i]);
            }
        }
        C1073c cVar = new C1073c(bVar, iArr, c);
        synchronized (this.f8212h) {
            a = this.f8212h.mo43864a(bVar, cVar);
        }
        if (a == null && this.f8216q.m35904a(iArr)) {
            m35907e();
        }
    }

    /* renamed from: b */
    private String[] m35912b(String[] strArr) {
        String[] c = m35909c(strArr);
        for (String str : c) {
            if (!this.f8207c.containsKey(str.toLowerCase(Locale.US))) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        return c;
    }

    /* renamed from: c */
    private String[] m35909c(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f8214o.containsKey(lowerCase)) {
                hashSet.addAll(this.f8214o.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public void m35913b(AbstractC1072b bVar) {
        m35921a(new C1074d(this, bVar));
    }

    @SuppressLint({"RestrictedApi"})
    @WorkerThread
    /* renamed from: c */
    public void m35910c(@NonNull AbstractC1072b bVar) {
        C1073c b;
        synchronized (this.f8212h) {
            b = this.f8212h.mo43862b(bVar);
        }
        if (b != null && this.f8216q.m35902b(b.f8228a)) {
            m35907e();
        }
    }

    /* renamed from: b */
    boolean m35916b() {
        if (!this.f8209e.isOpen()) {
            return false;
        }
        if (!this.f8215p) {
            this.f8209e.getOpenHelper().mo35860b();
        }
        if (this.f8215p) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* renamed from: c */
    public void m35911c() {
        if (this.f8210f.compareAndSet(false, true)) {
            this.f8209e.getQueryExecutor().execute(this.f8213i);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @WorkerThread
    /* renamed from: d */
    public void m35908d() {
        m35907e();
        this.f8213i.run();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting(otherwise = 3)
    /* renamed from: a */
    public void m35919a(String... strArr) {
        synchronized (this.f8212h) {
            Iterator<Map.Entry<AbstractC1072b, C1073c>> it = this.f8212h.iterator();
            while (it.hasNext()) {
                Map.Entry<AbstractC1072b, C1073c> next = it.next();
                if (!next.getKey().isRemote()) {
                    next.getValue().m35900a(strArr);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m35915b(SupportSQLiteDatabase cVar) {
        if (!cVar.mo37262e()) {
            while (true) {
                try {
                    Lock closeLock = this.f8209e.getCloseLock();
                    closeLock.lock();
                    try {
                        int[] a = this.f8216q.m35905a();
                        if (a != null) {
                            int length = a.length;
                            cVar.mo37286a();
                            for (int i = 0; i < length; i++) {
                                switch (a[i]) {
                                    case 1:
                                        m35914b(cVar, i);
                                        break;
                                    case 2:
                                        m35922a(cVar, i);
                                        break;
                                }
                            }
                            cVar.mo37263d();
                            cVar.mo37267c();
                            this.f8216q.m35903b();
                        } else {
                            return;
                        }
                    } finally {
                        closeLock.unlock();
                    }
                } catch (SQLiteException | IllegalStateException e) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    void m35907e() {
        if (this.f8209e.isOpen()) {
            m35915b(this.f8209e.getOpenHelper().mo35860b());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    /* renamed from: a */
    public <T> LiveData<T> m35918a(String[] strArr, Callable<T> callable) {
        return m35917a(strArr, false, (Callable) callable);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public <T> LiveData<T> m35917a(String[] strArr, boolean z, Callable<T> callable) {
        return this.f8217r.m35927a(m35912b(strArr), z, callable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InvalidationTracker.java */
    /* renamed from: androidx.room.g$c */
    /* loaded from: classes.dex */
    public static class C1073c {

        /* renamed from: a */
        final int[] f8228a;

        /* renamed from: b */
        final AbstractC1072b f8229b;

        /* renamed from: c */
        private final String[] f8230c;

        /* renamed from: d */
        private final Set<String> f8231d;

        C1073c(AbstractC1072b bVar, int[] iArr, String[] strArr) {
            this.f8229b = bVar;
            this.f8228a = iArr;
            this.f8230c = strArr;
            if (iArr.length == 1) {
                HashSet hashSet = new HashSet();
                hashSet.add(this.f8230c[0]);
                this.f8231d = Collections.unmodifiableSet(hashSet);
                return;
            }
            this.f8231d = null;
        }

        /* renamed from: a */
        void m35901a(Set<Integer> set) {
            int length = this.f8228a.length;
            Set<String> set2 = null;
            for (int i = 0; i < length; i++) {
                if (set.contains(Integer.valueOf(this.f8228a[i]))) {
                    if (length == 1) {
                        set2 = this.f8231d;
                    } else {
                        if (set2 == null) {
                            set2 = new HashSet<>(length);
                        }
                        set2.add(this.f8230c[i]);
                    }
                }
            }
            if (set2 != null) {
                this.f8229b.onInvalidated(set2);
            }
        }

        /* renamed from: a */
        void m35900a(String[] strArr) {
            Set<String> set = null;
            if (this.f8230c.length == 1) {
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (strArr[i].equalsIgnoreCase(this.f8230c[0])) {
                        set = this.f8231d;
                        break;
                    } else {
                        i++;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str : strArr) {
                    String[] strArr2 = this.f8230c;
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
                this.f8229b.onInvalidated(set);
            }
        }
    }

    /* compiled from: InvalidationTracker.java */
    /* renamed from: androidx.room.g$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1072b {
        final String[] mTables;

        boolean isRemote() {
            return false;
        }

        public abstract void onInvalidated(@NonNull Set<String> set);

        /* JADX INFO: Access modifiers changed from: protected */
        public AbstractC1072b(@NonNull String str, String... strArr) {
            this.mTables = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            this.mTables[strArr.length] = str;
        }

        public AbstractC1072b(@NonNull String[] strArr) {
            this.mTables = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InvalidationTracker.java */
    /* renamed from: androidx.room.g$a */
    /* loaded from: classes.dex */
    public static class C1071a {

        /* renamed from: a */
        static final int f8220a = 0;

        /* renamed from: b */
        static final int f8221b = 1;

        /* renamed from: c */
        static final int f8222c = 2;

        /* renamed from: d */
        final long[] f8223d;

        /* renamed from: e */
        final boolean[] f8224e;

        /* renamed from: f */
        final int[] f8225f;

        /* renamed from: g */
        boolean f8226g;

        /* renamed from: h */
        boolean f8227h;

        C1071a(int i) {
            this.f8223d = new long[i];
            this.f8224e = new boolean[i];
            this.f8225f = new int[i];
            Arrays.fill(this.f8223d, 0L);
            Arrays.fill(this.f8224e, false);
        }

        /* renamed from: a */
        boolean m35904a(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.f8223d[i];
                    this.f8223d[i] = 1 + j;
                    if (j == 0) {
                        this.f8226g = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        /* renamed from: b */
        boolean m35902b(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.f8223d[i];
                    this.f8223d[i] = j - 1;
                    if (j == 1) {
                        this.f8226g = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        @Nullable
        /* renamed from: a */
        int[] m35905a() {
            synchronized (this) {
                if (this.f8226g && !this.f8227h) {
                    int length = this.f8223d.length;
                    int i = 0;
                    while (true) {
                        int i2 = 1;
                        if (i < length) {
                            boolean z = this.f8223d[i] > 0;
                            if (z != this.f8224e[i]) {
                                int[] iArr = this.f8225f;
                                if (!z) {
                                    i2 = 2;
                                }
                                iArr[i] = i2;
                            } else {
                                this.f8225f[i] = 0;
                            }
                            this.f8224e[i] = z;
                            i++;
                        } else {
                            this.f8227h = true;
                            this.f8226g = false;
                            return this.f8225f;
                        }
                    }
                }
                return null;
            }
        }

        /* renamed from: b */
        void m35903b() {
            synchronized (this) {
                this.f8227h = false;
            }
        }
    }

    /* compiled from: InvalidationTracker.java */
    /* renamed from: androidx.room.g$d */
    /* loaded from: classes.dex */
    static class C1074d extends AbstractC1072b {

        /* renamed from: a */
        final InvalidationTracker f8232a;

        /* renamed from: b */
        final WeakReference<AbstractC1072b> f8233b;

        C1074d(InvalidationTracker gVar, AbstractC1072b bVar) {
            super(bVar.mTables);
            this.f8232a = gVar;
            this.f8233b = new WeakReference<>(bVar);
        }

        @Override // androidx.room.InvalidationTracker.AbstractC1072b
        public void onInvalidated(@NonNull Set<String> set) {
            AbstractC1072b bVar = this.f8233b.get();
            if (bVar == null) {
                this.f8232a.m35910c(this);
            } else {
                bVar.onInvalidated(set);
            }
        }
    }
}
