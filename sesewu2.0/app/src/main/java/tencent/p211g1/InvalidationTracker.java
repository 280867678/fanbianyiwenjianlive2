package tencent.p211g1;

import android.annotation.SuppressLint;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p335k1.SupportSQLiteStatement;
import tencent.p550r.SafeIterableMap;
import tencent.p583s1.outline;

/* renamed from: tencent.g1.g */
/* loaded from: classes.dex */
public class InvalidationTracker {

    /* renamed from: j */
    public static final String[] f9516j = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: b */
    public final String[] f9518b;

    /* renamed from: c */
    public Map<String, Set<String>> f9519c;

    /* renamed from: d */
    public final RoomDatabase f9520d;

    /* renamed from: g */
    public volatile SupportSQLiteStatement f9523g;

    /* renamed from: h */
    public C2078a f9524h;

    /* renamed from: e */
    public AtomicBoolean f9521e = new AtomicBoolean(false);

    /* renamed from: f */
    public volatile boolean f9522f = false;
    @SuppressLint({"RestrictedApi"})

    /* renamed from: i */
    public final SafeIterableMap<Object, Object> f9525i = new SafeIterableMap<>();

    /* renamed from: a */
    public final HashMap<String, Integer> f9517a = new HashMap<>();

    /* compiled from: InvalidationTracker.java */
    /* renamed from: tencent.g1.g$a */
    /* loaded from: classes.dex */
    public static class C2078a {

        /* renamed from: a */
        public final long[] f9526a;

        /* renamed from: b */
        public final boolean[] f9527b;

        /* renamed from: c */
        public final int[] f9528c;

        /* renamed from: d */
        public boolean f9529d;

        /* renamed from: e */
        public boolean f9530e;

        public C2078a(int i) {
            long[] jArr = new long[i];
            this.f9526a = jArr;
            boolean[] zArr = new boolean[i];
            this.f9527b = zArr;
            this.f9528c = new int[i];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        /* renamed from: a */
        public int[] m8512a() {
            synchronized (this) {
                if (this.f9529d && !this.f9530e) {
                    int length = this.f9526a.length;
                    int i = 0;
                    while (true) {
                        int i2 = 1;
                        if (i < length) {
                            boolean z = this.f9526a[i] > 0;
                            boolean[] zArr = this.f9527b;
                            if (z != zArr[i]) {
                                int[] iArr = this.f9528c;
                                if (!z) {
                                    i2 = 2;
                                }
                                iArr[i] = i2;
                            } else {
                                this.f9528c[i] = 0;
                            }
                            zArr[i] = z;
                            i++;
                        } else {
                            this.f9530e = true;
                            this.f9529d = false;
                            return this.f9528c;
                        }
                    }
                }
                return null;
            }
        }
    }

    public InvalidationTracker(RoomDatabase hVar, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f9520d = hVar;
        this.f9524h = new C2078a(strArr.length);
        this.f9519c = map2;
        Collections.newSetFromMap(new IdentityHashMap());
        int length = strArr.length;
        this.f9518b = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f9517a.put(lowerCase, Integer.valueOf(i));
            String str2 = map.get(strArr[i]);
            if (str2 != null) {
                this.f9518b[i] = str2.toLowerCase(locale);
            } else {
                this.f9518b[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            Locale locale2 = Locale.US;
            String lowerCase2 = entry.getValue().toLowerCase(locale2);
            if (this.f9517a.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(locale2);
                HashMap<String, Integer> hashMap = this.f9517a;
                hashMap.put(lowerCase3, hashMap.get(lowerCase2));
            }
        }
    }

    /* renamed from: a */
    public final void m8515a(SupportSQLiteDatabase bVar, int i) {
        String[] strArr;
        bVar.mo7269n("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f9518b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f9516j) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            outline.m3602s0(sb, str, "_", str2, "`");
            outline.m3602s0(sb, " AFTER ", str2, " ON `", str);
            outline.m3602s0(sb, "` BEGIN UPDATE ", "room_table_modification_log", " SET ", "invalidated");
            outline.m3602s0(sb, " = 1", " WHERE ", "table_id", " = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            bVar.mo7269n(sb.toString());
        }
    }

    /* renamed from: b */
    public final void m8514b(SupportSQLiteDatabase bVar, int i) {
        String[] strArr;
        String str = this.f9518b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f9516j) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            sb.append("`");
            bVar.mo7269n(sb.toString());
        }
    }

    /* renamed from: c */
    public void m8513c(SupportSQLiteDatabase bVar) {
        if (!bVar.mo7277D()) {
            while (true) {
                try {
                    ReentrantReadWriteLock.ReadLock readLock = this.f9520d.f9538h.readLock();
                    readLock.lock();
                    try {
                        int[] a = this.f9524h.m8512a();
                        if (a != null) {
                            int length = a.length;
                            if (bVar.mo7276M()) {
                                bVar.mo7274V();
                            } else {
                                bVar.mo7270g();
                            }
                            for (int i = 0; i < length; i++) {
                                int i2 = a[i];
                                if (i2 == 1) {
                                    m8515a(bVar, i);
                                } else if (i2 == 2) {
                                    m8514b(bVar, i);
                                }
                            }
                            bVar.mo7275R();
                            bVar.mo7272e();
                            C2078a aVar = this.f9524h;
                            synchronized (aVar) {
                                aVar.f9530e = false;
                            }
                        } else {
                            return;
                        }
                    } finally {
                        readLock.unlock();
                    }
                } catch (SQLiteException | IllegalStateException e) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                    return;
                }
            }
        }
    }
}
