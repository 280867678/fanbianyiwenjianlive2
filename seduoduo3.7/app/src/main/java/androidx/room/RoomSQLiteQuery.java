package androidx.room;

import androidx.annotation.VisibleForTesting;
import androidx.sqlite.p009db.SupportSQLiteProgram;
import androidx.sqlite.p009db.SupportSQLiteQuery;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class RoomSQLiteQuery implements SupportSQLiteQuery, SupportSQLiteProgram {
    @VisibleForTesting

    /* renamed from: a */
    public static final TreeMap<Integer, RoomSQLiteQuery> f5678a = new TreeMap<>();

    /* renamed from: b */
    public volatile String f5679b;
    @VisibleForTesting

    /* renamed from: c */
    public final long[] f5680c;
    @VisibleForTesting

    /* renamed from: d */
    public final double[] f5681d;
    @VisibleForTesting

    /* renamed from: e */
    public final String[] f5682e;
    @VisibleForTesting

    /* renamed from: f */
    public final byte[][] f5683f;

    /* renamed from: g */
    public final int[] f5684g;
    @VisibleForTesting

    /* renamed from: h */
    public final int f5685h;
    @VisibleForTesting

    /* renamed from: i */
    public int f5686i;

    /* renamed from: androidx.room.RoomSQLiteQuery$1 */
    /* loaded from: classes.dex */
    public class C05871 implements SupportSQLiteProgram {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f5687a;

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: a */
        public void mo36731a(int i, long j) {
            this.f5687a.mo36731a(i, j);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: d */
        public void mo36728d(int i) {
            this.f5687a.mo36728d(i);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: a */
        public void mo36732a(int i, double d) {
            this.f5687a.mo36732a(i, d);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: a */
        public void mo36730a(int i, String str) {
            this.f5687a.mo36730a(i, str);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: a */
        public void mo36729a(int i, byte[] bArr) {
            this.f5687a.mo36729a(i, bArr);
        }
    }

    public RoomSQLiteQuery(int i) {
        this.f5685h = i;
        int i2 = i + 1;
        this.f5684g = new int[i2];
        this.f5680c = new long[i2];
        this.f5681d = new double[i2];
        this.f5682e = new String[i2];
        this.f5683f = new byte[i2];
    }

    /* renamed from: a */
    public static RoomSQLiteQuery m36847a(String str, int i) {
        synchronized (f5678a) {
            Map.Entry<Integer, RoomSQLiteQuery> ceilingEntry = f5678a.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry != null) {
                f5678a.remove(ceilingEntry.getKey());
                RoomSQLiteQuery value = ceilingEntry.getValue();
                value.m36845b(str, i);
                return value;
            }
            RoomSQLiteQuery roomSQLiteQuery = new RoomSQLiteQuery(i);
            roomSQLiteQuery.m36845b(str, i);
            return roomSQLiteQuery;
        }
    }

    /* renamed from: b */
    public void m36845b(String str, int i) {
        this.f5679b = str;
        this.f5686i = i;
    }

    /* renamed from: c */
    public void m36844c() {
        synchronized (f5678a) {
            f5678a.put(Integer.valueOf(this.f5685h), this);
            m36846b();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: d */
    public void mo36728d(int i) {
        this.f5684g[i] = 1;
    }

    /* renamed from: b */
    public static void m36846b() {
        if (f5678a.size() > 15) {
            int size = f5678a.size() - 10;
            Iterator<Integer> it = f5678a.descendingKeySet().iterator();
            while (true) {
                size--;
                if (size > 0) {
                    it.next();
                    it.remove();
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteQuery
    /* renamed from: a */
    public String mo36753a() {
        return this.f5679b;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteQuery
    /* renamed from: a */
    public void mo36752a(SupportSQLiteProgram supportSQLiteProgram) {
        for (int i = 1; i <= this.f5686i; i++) {
            int i2 = this.f5684g[i];
            if (i2 == 1) {
                supportSQLiteProgram.mo36728d(i);
            } else if (i2 == 2) {
                supportSQLiteProgram.mo36731a(i, this.f5680c[i]);
            } else if (i2 == 3) {
                supportSQLiteProgram.mo36732a(i, this.f5681d[i]);
            } else if (i2 == 4) {
                supportSQLiteProgram.mo36730a(i, this.f5682e[i]);
            } else if (i2 == 5) {
                supportSQLiteProgram.mo36729a(i, this.f5683f[i]);
            }
        }
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36731a(int i, long j) {
        this.f5684g[i] = 2;
        this.f5680c[i] = j;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36732a(int i, double d) {
        this.f5684g[i] = 3;
        this.f5681d[i] = d;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36730a(int i, String str) {
        this.f5684g[i] = 4;
        this.f5682e[i] = str;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36729a(int i, byte[] bArr) {
        this.f5684g[i] = 5;
        this.f5683f[i] = bArr;
    }
}
