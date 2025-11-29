package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.room.InvalidationTracker;
import androidx.sqlite.p009db.SimpleSQLiteQuery;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteStatement;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public class InvalidationTracker {

    /* renamed from: a */
    public static final String[] f5571a = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: c */
    public final String[] f5573c;
    @NonNull

    /* renamed from: d */
    public Map<String, Set<String>> f5574d;

    /* renamed from: f */
    public final RoomDatabase f5576f;

    /* renamed from: i */
    public volatile SupportSQLiteStatement f5579i;

    /* renamed from: j */
    public ObservedTableTracker f5580j;

    /* renamed from: k */
    public final InvalidationLiveDataContainer f5581k;

    /* renamed from: m */
    public MultiInstanceInvalidationClient f5583m;
    @Nullable

    /* renamed from: e */
    public AutoCloser f5575e = null;

    /* renamed from: g */
    public AtomicBoolean f5577g = new AtomicBoolean(false);

    /* renamed from: h */
    public volatile boolean f5578h = false;
    @SuppressLint({"RestrictedApi"})
    @VisibleForTesting

    /* renamed from: l */
    public final SafeIterableMap<Observer, ObserverWrapper> f5582l = new SafeIterableMap<>();
    @VisibleForTesting

    /* renamed from: n */
    public Runnable f5584n = new Runnable() { // from class: androidx.room.InvalidationTracker.1
        /* JADX WARN: Finally extract failed */
        /* renamed from: a */
        public final Set<Integer> m36909a() {
            HashSet hashSet = new HashSet();
            Cursor a = InvalidationTracker.this.f5576f.m36879a(new SimpleSQLiteQuery("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (a.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(a.getInt(0)));
                } catch (Throwable th) {
                    a.close();
                    throw th;
                }
            }
            a.close();
            if (!hashSet.isEmpty()) {
                InvalidationTracker.this.f5579i.mo36727G();
            }
            return hashSet;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
            if (r0 != null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
            r0.m36945b();
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
            if (r0 == null) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
            if (r1 == null) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00a5, code lost:
            if (r1.isEmpty() != false) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00a7, code lost:
            r0 = r5.this$0.f5582l;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ac, code lost:
            r2 = r5.this$0.f5582l.iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00b8, code lost:
            if (r2.hasNext() == false) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ba, code lost:
            r2.next().getValue().m36903a(r1);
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.InvalidationTracker.RunnableC05771.run():void");
        }
    };
    @NonNull

    /* renamed from: b */
    public final HashMap<String, Integer> f5572b = new HashMap<>();

    /* loaded from: classes.dex */
    public static abstract class Observer {

        /* renamed from: a */
        public final String[] f5590a;

        public Observer(@NonNull String[] strArr) {
            this.f5590a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        /* renamed from: a */
        public abstract void mo36830a(@NonNull Set<String> set);

        /* renamed from: a */
        public boolean mo36900a() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    static class WeakObserver extends Observer {

        /* renamed from: b */
        public final InvalidationTracker f5595b;

        /* renamed from: c */
        public final WeakReference<Observer> f5596c;

        public WeakObserver(InvalidationTracker invalidationTracker, Observer observer) {
            super(observer.f5590a);
            this.f5595b = invalidationTracker;
            this.f5596c = new WeakReference<>(observer);
        }

        @Override // androidx.room.InvalidationTracker.Observer
        /* renamed from: a */
        public void mo36830a(@NonNull Set<String> set) {
            Observer observer = this.f5596c.get();
            if (observer == null) {
                this.f5595b.m36911c(this);
            } else {
                observer.mo36830a(set);
            }
        }
    }

    public InvalidationTracker(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f5576f = roomDatabase;
        this.f5580j = new ObservedTableTracker(strArr.length);
        this.f5574d = map2;
        this.f5581k = new InvalidationLiveDataContainer(this.f5576f);
        int length = strArr.length;
        this.f5573c = new String[length];
        for (int i = 0; i < length; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.US);
            this.f5572b.put(lowerCase, Integer.valueOf(i));
            String str = map.get(strArr[i]);
            if (str != null) {
                this.f5573c[i] = str.toLowerCase(Locale.US);
            } else {
                this.f5573c[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String lowerCase2 = entry.getValue().toLowerCase(Locale.US);
            if (this.f5572b.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(Locale.US);
                HashMap<String, Integer> hashMap = this.f5572b;
                hashMap.put(lowerCase3, hashMap.get(lowerCase2));
            }
        }
    }

    /* renamed from: a */
    public void m36923a(AutoCloser autoCloser) {
        this.f5575e = autoCloser;
        this.f5575e.m36946a(new Runnable() { // from class: a.a.b
            @Override // java.lang.Runnable
            public final void run() {
                InvalidationTracker.this.m36917b();
            }
        });
    }

    /* renamed from: b */
    public void m36915b(SupportSQLiteDatabase supportSQLiteDatabase) {
        synchronized (this) {
            if (this.f5578h) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            supportSQLiteDatabase.mo36740c("PRAGMA temp_store = MEMORY;");
            supportSQLiteDatabase.mo36740c("PRAGMA recursive_triggers='ON';");
            supportSQLiteDatabase.mo36740c("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            m36910c(supportSQLiteDatabase);
            this.f5579i = supportSQLiteDatabase.mo36739d("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
            this.f5578h = true;
        }
    }

    @SuppressLint({"RestrictedApi"})
    @WorkerThread
    /* renamed from: c */
    public void m36911c(@NonNull Observer observer) {
        ObserverWrapper remove;
        synchronized (this.f5582l) {
            remove = this.f5582l.remove(observer);
        }
        if (remove != null && this.f5580j.m36905b(remove.f5591a)) {
            m36912c();
        }
    }

    /* renamed from: a */
    public void m36924a(Context context, String str) {
        this.f5583m = new MultiInstanceInvalidationClient(context, str, this, this.f5576f.m36871g());
    }

    /* renamed from: a */
    public static void m36919a(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ObservedTableTracker {

        /* renamed from: a */
        public final long[] f5585a;

        /* renamed from: b */
        public final boolean[] f5586b;

        /* renamed from: c */
        public final int[] f5587c;

        /* renamed from: d */
        public boolean f5588d;

        /* renamed from: e */
        public boolean f5589e;

        public ObservedTableTracker(int i) {
            this.f5585a = new long[i];
            this.f5586b = new boolean[i];
            this.f5587c = new int[i];
            Arrays.fill(this.f5585a, 0L);
            Arrays.fill(this.f5586b, false);
        }

        /* renamed from: a */
        public boolean m36907a(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.f5585a[i];
                    this.f5585a[i] = 1 + j;
                    if (j == 0) {
                        this.f5588d = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        /* renamed from: b */
        public boolean m36905b(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.f5585a[i];
                    this.f5585a[i] = j - 1;
                    if (j == 1) {
                        this.f5588d = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        /* renamed from: c */
        public void m36904c() {
            synchronized (this) {
                Arrays.fill(this.f5586b, false);
                this.f5588d = true;
            }
        }

        @Nullable
        /* renamed from: a */
        public int[] m36908a() {
            synchronized (this) {
                if (this.f5588d && !this.f5589e) {
                    int length = this.f5585a.length;
                    int i = 0;
                    while (true) {
                        int i2 = 1;
                        if (i < length) {
                            boolean z = this.f5585a[i] > 0;
                            if (z != this.f5586b[i]) {
                                int[] iArr = this.f5587c;
                                if (!z) {
                                    i2 = 2;
                                }
                                iArr[i] = i2;
                            } else {
                                this.f5587c[i] = 0;
                            }
                            this.f5586b[i] = z;
                            i++;
                        } else {
                            this.f5589e = true;
                            this.f5588d = false;
                            return this.f5587c;
                        }
                    }
                }
                return null;
            }
        }

        /* renamed from: b */
        public void m36906b() {
            synchronized (this) {
                this.f5589e = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ObserverWrapper {

        /* renamed from: a */
        public final int[] f5591a;

        /* renamed from: b */
        public final String[] f5592b;

        /* renamed from: c */
        public final Observer f5593c;

        /* renamed from: d */
        public final Set<String> f5594d;

        public ObserverWrapper(Observer observer, int[] iArr, String[] strArr) {
            this.f5593c = observer;
            this.f5591a = iArr;
            this.f5592b = strArr;
            if (iArr.length == 1) {
                HashSet hashSet = new HashSet();
                hashSet.add(this.f5592b[0]);
                this.f5594d = Collections.unmodifiableSet(hashSet);
                return;
            }
            this.f5594d = null;
        }

        /* renamed from: a */
        public void m36903a(Set<Integer> set) {
            int length = this.f5591a.length;
            Set<String> set2 = null;
            for (int i = 0; i < length; i++) {
                if (set.contains(Integer.valueOf(this.f5591a[i]))) {
                    if (length == 1) {
                        set2 = this.f5594d;
                    } else {
                        if (set2 == null) {
                            set2 = new HashSet<>(length);
                        }
                        set2.add(this.f5592b[i]);
                    }
                }
            }
            if (set2 != null) {
                this.f5593c.mo36830a(set2);
            }
        }

        /* renamed from: a */
        public void m36902a(String[] strArr) {
            Set<String> set = null;
            if (this.f5592b.length == 1) {
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (strArr[i].equalsIgnoreCase(this.f5592b[0])) {
                        set = this.f5594d;
                        break;
                    } else {
                        i++;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str : strArr) {
                    String[] strArr2 = this.f5592b;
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
                this.f5593c.mo36830a(set);
            }
        }
    }

    /* renamed from: c */
    public void m36910c(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (!supportSQLiteDatabase.mo36745N()) {
            while (true) {
                try {
                    Lock d = this.f5576f.m36874d();
                    d.lock();
                    try {
                        int[] a = this.f5580j.m36908a();
                        if (a != null) {
                            int length = a.length;
                            m36921a(supportSQLiteDatabase);
                            for (int i = 0; i < length; i++) {
                                int i2 = a[i];
                                if (i2 == 1) {
                                    m36920a(supportSQLiteDatabase, i);
                                } else if (i2 == 2) {
                                    m36914b(supportSQLiteDatabase, i);
                                }
                            }
                            supportSQLiteDatabase.mo36748K();
                            supportSQLiteDatabase.mo36746M();
                            this.f5580j.m36906b();
                        } else {
                            return;
                        }
                    } finally {
                        d.unlock();
                    }
                } catch (SQLiteException | IllegalStateException e) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m36920a(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        String[] strArr;
        supportSQLiteDatabase.mo36740c("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f5573c[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f5571a) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            m36919a(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append("room_table_modification_log");
            sb.append(" SET ");
            sb.append("invalidated");
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append("table_id");
            sb.append(" = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            supportSQLiteDatabase.mo36740c(sb.toString());
        }
    }

    /* renamed from: b */
    public void m36917b() {
        synchronized (this) {
            this.f5578h = false;
            this.f5580j.m36904c();
        }
    }

    /* renamed from: b */
    public final void m36914b(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        String[] strArr;
        String str = this.f5573c[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f5571a) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            m36919a(sb, str, str2);
            supportSQLiteDatabase.mo36740c(sb.toString());
        }
    }

    /* renamed from: b */
    public final String[] m36913b(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f5574d.containsKey(lowerCase)) {
                hashSet.addAll(this.f5574d.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* renamed from: c */
    public void m36912c() {
        if (this.f5576f.m36867l()) {
            m36910c(this.f5576f.m36872f().getWritableDatabase());
        }
    }

    @SuppressLint({"RestrictedApi"})
    @WorkerThread
    /* renamed from: a */
    public void m36922a(@NonNull Observer observer) {
        ObserverWrapper b;
        String[] b2 = m36913b(observer.f5590a);
        int[] iArr = new int[b2.length];
        int length = b2.length;
        for (int i = 0; i < length; i++) {
            Integer num = this.f5572b.get(b2[i].toLowerCase(Locale.US));
            if (num != null) {
                iArr[i] = num.intValue();
            } else {
                throw new IllegalArgumentException("There is no table with name " + b2[i]);
            }
        }
        ObserverWrapper observerWrapper = new ObserverWrapper(observer, iArr, b2);
        synchronized (this.f5582l) {
            b = this.f5582l.mo41555b(observer, observerWrapper);
        }
        if (b == null && this.f5580j.m36907a(iArr)) {
            m36912c();
        }
    }

    /* renamed from: b */
    public void m36916b(Observer observer) {
        m36922a(new WeakObserver(this, observer));
    }

    /* renamed from: a */
    public static void m36921a(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (Build.VERSION.SDK_INT < 16 || !supportSQLiteDatabase.mo36744O()) {
            supportSQLiteDatabase.mo36750I();
        } else {
            supportSQLiteDatabase.mo36747L();
        }
    }

    /* renamed from: a */
    public boolean m36925a() {
        if (!this.f5576f.m36867l()) {
            return false;
        }
        if (!this.f5578h) {
            this.f5576f.m36872f().getWritableDatabase();
        }
        if (this.f5578h) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* renamed from: a */
    public void m36918a(String... strArr) {
        synchronized (this.f5582l) {
            Iterator<Map.Entry<Observer, ObserverWrapper>> it = this.f5582l.iterator();
            while (it.hasNext()) {
                Map.Entry<Observer, ObserverWrapper> next = it.next();
                if (!next.getKey().mo36900a()) {
                    next.getValue().m36902a(strArr);
                }
            }
        }
    }
}
