package androidx.room;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.p004a.p005a.p007b.SafeIterableMap;
import androidx.p013b.ArrayMap;
import androidx.p013b.ArraySet;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.p043h.p044a.SupportSQLiteStatement;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* renamed from: androidx.room.d */
/* loaded from: classes.dex */
public class InvalidationTracker {
    @VisibleForTesting

    /* renamed from: a */
    static final String f6864a = "DELETE FROM room_table_modification_log WHERE version NOT IN( SELECT MAX(version) FROM room_table_modification_log GROUP BY table_id)";
    @VisibleForTesting

    /* renamed from: b */
    static final String f6865b = "SELECT * FROM room_table_modification_log WHERE version  > ? ORDER BY version ASC;";

    /* renamed from: l */
    private static final String[] f6866l = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: m */
    private static final String f6867m = "room_table_modification_log";

    /* renamed from: n */
    private static final String f6868n = "version";

    /* renamed from: o */
    private static final String f6869o = "table_id";

    /* renamed from: p */
    private static final String f6870p = "CREATE TEMP TABLE room_table_modification_log(version INTEGER PRIMARY KEY AUTOINCREMENT, table_id INTEGER)";
    @NonNull
    @VisibleForTesting

    /* renamed from: d */
    long[] f6872d;

    /* renamed from: g */
    final RoomDatabase f6875g;

    /* renamed from: i */
    volatile SupportSQLiteStatement f6877i;

    /* renamed from: q */
    private String[] f6880q;

    /* renamed from: s */
    private C0923a f6882s;

    /* renamed from: e */
    Object[] f6873e = new Object[1];

    /* renamed from: f */
    long f6874f = 0;

    /* renamed from: h */
    AtomicBoolean f6876h = new AtomicBoolean(false);

    /* renamed from: r */
    private volatile boolean f6881r = false;
    @VisibleForTesting

    /* renamed from: j */
    final SafeIterableMap<AbstractC0924b, C0925c> f6878j = new SafeIterableMap<>();
    @VisibleForTesting

    /* renamed from: k */
    Runnable f6879k = new Runnable() { // from class: androidx.room.d.1
        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public void run() {
            Lock closeLock = InvalidationTracker.this.f6875g.getCloseLock();
            boolean z = false;
            try {
                try {
                    closeLock.lock();
                } finally {
                    closeLock.unlock();
                }
            } catch (SQLiteException | IllegalStateException e) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
            }
            if (InvalidationTracker.this.m31917a()) {
                if (InvalidationTracker.this.f6876h.compareAndSet(true, false)) {
                    if (!InvalidationTracker.this.f6875g.inTransaction()) {
                        InvalidationTracker.this.f6877i.mo33547b();
                        InvalidationTracker.this.f6873e[0] = Long.valueOf(InvalidationTracker.this.f6874f);
                        if (InvalidationTracker.this.f6875g.mWriteAheadLoggingEnabled) {
                            SupportSQLiteDatabase b = InvalidationTracker.this.f6875g.getOpenHelper().mo33570b();
                            try {
                                b.mo33610a();
                                z = m31905a();
                                b.mo33587d();
                                b.mo33591c();
                            } catch (Throwable th) {
                                b.mo33591c();
                                throw th;
                            }
                        } else {
                            z = m31905a();
                        }
                        if (z) {
                            synchronized (InvalidationTracker.this.f6878j) {
                                Iterator<Map.Entry<AbstractC0924b, C0925c>> it = InvalidationTracker.this.f6878j.iterator();
                                while (it.hasNext()) {
                                    it.next().getValue().m31900a(InvalidationTracker.this.f6872d);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        private boolean m31905a() {
            Cursor query = InvalidationTracker.this.f6875g.query(InvalidationTracker.f6865b, InvalidationTracker.this.f6873e);
            boolean z = false;
            while (query.moveToNext()) {
                try {
                    long j = query.getLong(0);
                    InvalidationTracker.this.f6872d[query.getInt(1)] = j;
                    InvalidationTracker.this.f6874f = j;
                    z = true;
                } finally {
                    query.close();
                }
            }
            return z;
        }
    };
    @NonNull
    @VisibleForTesting

    /* renamed from: c */
    ArrayMap<String, Integer> f6871c = new ArrayMap<>();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public InvalidationTracker(RoomDatabase roomDatabase, String... strArr) {
        this.f6875g = roomDatabase;
        this.f6882s = new C0923a(strArr.length);
        int length = strArr.length;
        this.f6880q = new String[length];
        for (int i = 0; i < length; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.US);
            this.f6871c.put(lowerCase, Integer.valueOf(i));
            this.f6880q[i] = lowerCase;
        }
        this.f6872d = new long[strArr.length];
        Arrays.fill(this.f6872d, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m31916a(SupportSQLiteDatabase cVar) {
        synchronized (this) {
            if (this.f6881r) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            cVar.mo33610a();
            cVar.mo33588c("PRAGMA temp_store = MEMORY;");
            cVar.mo33588c("PRAGMA recursive_triggers='ON';");
            cVar.mo33588c(f6870p);
            cVar.mo33587d();
            cVar.mo33591c();
            m31911b(cVar);
            this.f6877i = cVar.mo33604a(f6864a);
            this.f6881r = true;
        }
    }

    /* renamed from: a */
    private static void m31913a(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    /* renamed from: a */
    private void m31915a(SupportSQLiteDatabase cVar, int i) {
        String[] strArr;
        String str = this.f6880q[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f6866l) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            m31913a(sb, str, str2);
            cVar.mo33588c(sb.toString());
        }
    }

    /* renamed from: b */
    private void m31910b(SupportSQLiteDatabase cVar, int i) {
        String[] strArr;
        String str = this.f6880q[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f6866l) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            m31913a(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN INSERT OR REPLACE INTO ");
            sb.append(f6867m);
            sb.append(" VALUES(null, ");
            sb.append(i);
            sb.append("); END");
            cVar.mo33588c(sb.toString());
        }
    }

    @WorkerThread
    /* renamed from: a */
    public void m31914a(@NonNull AbstractC0924b bVar) {
        C0925c a;
        String[] strArr = bVar.mTables;
        int[] iArr = new int[strArr.length];
        int length = strArr.length;
        long[] jArr = new long[strArr.length];
        for (int i = 0; i < length; i++) {
            Integer num = this.f6871c.get(strArr[i].toLowerCase(Locale.US));
            if (num != null) {
                iArr[i] = num.intValue();
                jArr[i] = this.f6874f;
            } else {
                throw new IllegalArgumentException("There is no table with name " + strArr[i]);
            }
        }
        C0925c cVar = new C0925c(bVar, iArr, strArr, jArr);
        synchronized (this.f6878j) {
            a = this.f6878j.mo38931a(bVar, cVar);
        }
        if (a == null && this.f6882s.m31903a(iArr)) {
            m31906d();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void m31909b(AbstractC0924b bVar) {
        m31914a(new C0926d(this, bVar));
    }

    @WorkerThread
    /* renamed from: c */
    public void m31907c(@NonNull AbstractC0924b bVar) {
        C0925c b;
        synchronized (this.f6878j) {
            b = this.f6878j.mo38929b(bVar);
        }
        if (b != null && this.f6882s.m31901b(b.f6892a)) {
            m31906d();
        }
    }

    /* renamed from: a */
    boolean m31917a() {
        if (!this.f6875g.isOpen()) {
            return false;
        }
        if (!this.f6881r) {
            this.f6875g.getOpenHelper().mo33570b();
        }
        if (this.f6881r) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* renamed from: b */
    public void m31912b() {
        if (this.f6876h.compareAndSet(false, true)) {
            this.f6875g.getQueryExecutor().execute(this.f6879k);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @WorkerThread
    /* renamed from: c */
    public void m31908c() {
        m31906d();
        this.f6879k.run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m31911b(SupportSQLiteDatabase cVar) {
        if (!cVar.mo33586e()) {
            while (true) {
                try {
                    Lock closeLock = this.f6875g.getCloseLock();
                    closeLock.lock();
                    try {
                        int[] a = this.f6882s.m31904a();
                        if (a != null) {
                            int length = a.length;
                            cVar.mo33610a();
                            for (int i = 0; i < length; i++) {
                                switch (a[i]) {
                                    case 1:
                                        m31910b(cVar, i);
                                        break;
                                    case 2:
                                        m31915a(cVar, i);
                                        break;
                                }
                            }
                            cVar.mo33587d();
                            cVar.mo33591c();
                            this.f6882s.m31902b();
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

    /* renamed from: d */
    void m31906d() {
        if (this.f6875g.isOpen()) {
            m31911b(this.f6875g.getOpenHelper().mo33570b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InvalidationTracker.java */
    /* renamed from: androidx.room.d$c */
    /* loaded from: classes.dex */
    public static class C0925c {

        /* renamed from: a */
        final int[] f6892a;

        /* renamed from: b */
        final AbstractC0924b f6893b;

        /* renamed from: c */
        private final String[] f6894c;

        /* renamed from: d */
        private final long[] f6895d;

        /* renamed from: e */
        private final Set<String> f6896e;

        C0925c(AbstractC0924b bVar, int[] iArr, String[] strArr, long[] jArr) {
            this.f6893b = bVar;
            this.f6892a = iArr;
            this.f6894c = strArr;
            this.f6895d = jArr;
            if (iArr.length == 1) {
                ArraySet bVar2 = new ArraySet();
                bVar2.add(this.f6894c[0]);
                this.f6896e = Collections.unmodifiableSet(bVar2);
                return;
            }
            this.f6896e = null;
        }

        /* renamed from: a */
        void m31900a(long[] jArr) {
            int length = this.f6892a.length;
            Set<String> set = null;
            for (int i = 0; i < length; i++) {
                long j = jArr[this.f6892a[i]];
                long[] jArr2 = this.f6895d;
                if (jArr2[i] < j) {
                    jArr2[i] = j;
                    if (length == 1) {
                        set = this.f6896e;
                    } else {
                        if (set == null) {
                            set = new ArraySet<>(length);
                        }
                        set.add(this.f6894c[i]);
                    }
                }
            }
            if (set != null) {
                this.f6893b.onInvalidated(set);
            }
        }
    }

    /* compiled from: InvalidationTracker.java */
    /* renamed from: androidx.room.d$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0924b {
        final String[] mTables;

        public abstract void onInvalidated(@NonNull Set<String> set);

        /* JADX INFO: Access modifiers changed from: protected */
        public AbstractC0924b(@NonNull String str, String... strArr) {
            this.mTables = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            this.mTables[strArr.length] = str;
        }

        public AbstractC0924b(@NonNull String[] strArr) {
            this.mTables = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InvalidationTracker.java */
    /* renamed from: androidx.room.d$a */
    /* loaded from: classes.dex */
    public static class C0923a {

        /* renamed from: a */
        static final int f6884a = 0;

        /* renamed from: b */
        static final int f6885b = 1;

        /* renamed from: c */
        static final int f6886c = 2;

        /* renamed from: d */
        final long[] f6887d;

        /* renamed from: e */
        final boolean[] f6888e;

        /* renamed from: f */
        final int[] f6889f;

        /* renamed from: g */
        boolean f6890g;

        /* renamed from: h */
        boolean f6891h;

        C0923a(int i) {
            this.f6887d = new long[i];
            this.f6888e = new boolean[i];
            this.f6889f = new int[i];
            Arrays.fill(this.f6887d, 0L);
            Arrays.fill(this.f6888e, false);
        }

        /* renamed from: a */
        boolean m31903a(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.f6887d[i];
                    this.f6887d[i] = 1 + j;
                    if (j == 0) {
                        this.f6890g = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        /* renamed from: b */
        boolean m31901b(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.f6887d[i];
                    this.f6887d[i] = j - 1;
                    if (j == 1) {
                        this.f6890g = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        @Nullable
        /* renamed from: a */
        int[] m31904a() {
            synchronized (this) {
                if (this.f6890g && !this.f6891h) {
                    int length = this.f6887d.length;
                    int i = 0;
                    while (true) {
                        int i2 = 1;
                        if (i < length) {
                            boolean z = this.f6887d[i] > 0;
                            if (z != this.f6888e[i]) {
                                int[] iArr = this.f6889f;
                                if (!z) {
                                    i2 = 2;
                                }
                                iArr[i] = i2;
                            } else {
                                this.f6889f[i] = 0;
                            }
                            this.f6888e[i] = z;
                            i++;
                        } else {
                            this.f6891h = true;
                            this.f6890g = false;
                            return this.f6889f;
                        }
                    }
                }
                return null;
            }
        }

        /* renamed from: b */
        void m31902b() {
            synchronized (this) {
                this.f6891h = false;
            }
        }
    }

    /* compiled from: InvalidationTracker.java */
    /* renamed from: androidx.room.d$d */
    /* loaded from: classes.dex */
    static class C0926d extends AbstractC0924b {

        /* renamed from: a */
        final InvalidationTracker f6897a;

        /* renamed from: b */
        final WeakReference<AbstractC0924b> f6898b;

        C0926d(InvalidationTracker dVar, AbstractC0924b bVar) {
            super(bVar.mTables);
            this.f6897a = dVar;
            this.f6898b = new WeakReference<>(bVar);
        }

        @Override // androidx.room.InvalidationTracker.AbstractC0924b
        public void onInvalidated(@NonNull Set<String> set) {
            AbstractC0924b bVar = this.f6898b.get();
            if (bVar == null) {
                this.f6897a.m31907c(this);
            } else {
                bVar.onInvalidated(set);
            }
        }
    }
}
