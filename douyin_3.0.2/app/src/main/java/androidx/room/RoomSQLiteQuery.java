package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.p043h.p044a.SupportSQLiteProgram;
import androidx.p043h.p044a.SupportSQLiteQuery;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.room.h */
/* loaded from: classes.dex */
public class RoomSQLiteQuery implements SupportSQLiteProgram, SupportSQLiteQuery {
    @VisibleForTesting

    /* renamed from: a */
    static final int f6913a = 15;
    @VisibleForTesting

    /* renamed from: b */
    static final int f6914b = 10;
    @VisibleForTesting

    /* renamed from: i */
    static final TreeMap<Integer, RoomSQLiteQuery> f6915i = new TreeMap<>();

    /* renamed from: l */
    private static final int f6916l = 1;

    /* renamed from: m */
    private static final int f6917m = 2;

    /* renamed from: n */
    private static final int f6918n = 3;

    /* renamed from: o */
    private static final int f6919o = 4;

    /* renamed from: p */
    private static final int f6920p = 5;
    @VisibleForTesting

    /* renamed from: c */
    final long[] f6921c;
    @VisibleForTesting

    /* renamed from: d */
    final double[] f6922d;
    @VisibleForTesting

    /* renamed from: e */
    final String[] f6923e;
    @VisibleForTesting

    /* renamed from: f */
    final byte[][] f6924f;
    @VisibleForTesting

    /* renamed from: g */
    final int f6925g;
    @VisibleForTesting

    /* renamed from: h */
    int f6926h;

    /* renamed from: j */
    private volatile String f6927j;

    /* renamed from: k */
    private final int[] f6928k;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: a */
    public static RoomSQLiteQuery m31884a(SupportSQLiteQuery fVar) {
        RoomSQLiteQuery a = m31882a(fVar.mo31881b(), fVar.mo31879c());
        fVar.mo31885a(new SupportSQLiteProgram() { // from class: androidx.room.h.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // androidx.p043h.p044a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo31877a(int i) {
                RoomSQLiteQuery.this.mo31877a(i);
            }

            @Override // androidx.p043h.p044a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo31875a(int i, long j) {
                RoomSQLiteQuery.this.mo31875a(i, j);
            }

            @Override // androidx.p043h.p044a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo31876a(int i, double d) {
                RoomSQLiteQuery.this.mo31876a(i, d);
            }

            @Override // androidx.p043h.p044a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo31874a(int i, String str) {
                RoomSQLiteQuery.this.mo31874a(i, str);
            }

            @Override // androidx.p043h.p044a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo31873a(int i, byte[] bArr) {
                RoomSQLiteQuery.this.mo31873a(i, bArr);
            }

            @Override // androidx.p043h.p044a.SupportSQLiteProgram
            /* renamed from: d */
            public void mo31872d() {
                RoomSQLiteQuery.this.mo31872d();
            }
        });
        return a;
    }

    /* renamed from: a */
    public static RoomSQLiteQuery m31882a(String str, int i) {
        synchronized (f6915i) {
            Map.Entry<Integer, RoomSQLiteQuery> ceilingEntry = f6915i.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry != null) {
                f6915i.remove(ceilingEntry.getKey());
                RoomSQLiteQuery value = ceilingEntry.getValue();
                value.m31880b(str, i);
                return value;
            }
            RoomSQLiteQuery hVar = new RoomSQLiteQuery(i);
            hVar.m31880b(str, i);
            return hVar;
        }
    }

    private RoomSQLiteQuery(int i) {
        this.f6925g = i;
        int i2 = i + 1;
        this.f6928k = new int[i2];
        this.f6921c = new long[i2];
        this.f6922d = new double[i2];
        this.f6923e = new String[i2];
        this.f6924f = new byte[i2];
    }

    /* renamed from: b */
    void m31880b(String str, int i) {
        this.f6927j = str;
        this.f6926h = i;
    }

    /* renamed from: a */
    public void m31886a() {
        synchronized (f6915i) {
            f6915i.put(Integer.valueOf(this.f6925g), this);
            m31878e();
        }
    }

    /* renamed from: e */
    private static void m31878e() {
        if (f6915i.size() > 15) {
            int size = f6915i.size() - 10;
            Iterator<Integer> it = f6915i.descendingKeySet().iterator();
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

    @Override // androidx.p043h.p044a.SupportSQLiteQuery
    /* renamed from: b */
    public String mo31881b() {
        return this.f6927j;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteQuery
    /* renamed from: c */
    public int mo31879c() {
        return this.f6926h;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteQuery
    /* renamed from: a */
    public void mo31885a(SupportSQLiteProgram eVar) {
        for (int i = 1; i <= this.f6926h; i++) {
            switch (this.f6928k[i]) {
                case 1:
                    eVar.mo31877a(i);
                    break;
                case 2:
                    eVar.mo31875a(i, this.f6921c[i]);
                    break;
                case 3:
                    eVar.mo31876a(i, this.f6922d[i]);
                    break;
                case 4:
                    eVar.mo31874a(i, this.f6923e[i]);
                    break;
                case 5:
                    eVar.mo31873a(i, this.f6924f[i]);
                    break;
            }
        }
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31877a(int i) {
        this.f6928k[i] = 1;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31875a(int i, long j) {
        this.f6928k[i] = 2;
        this.f6921c[i] = j;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31876a(int i, double d) {
        this.f6928k[i] = 3;
        this.f6922d[i] = d;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31874a(int i, String str) {
        this.f6928k[i] = 4;
        this.f6923e[i] = str;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31873a(int i, byte[] bArr) {
        this.f6928k[i] = 5;
        this.f6924f[i] = bArr;
    }

    /* renamed from: a */
    public void m31883a(RoomSQLiteQuery hVar) {
        int c = hVar.mo31879c() + 1;
        System.arraycopy(hVar.f6928k, 0, this.f6928k, 0, c);
        System.arraycopy(hVar.f6921c, 0, this.f6921c, 0, c);
        System.arraycopy(hVar.f6923e, 0, this.f6923e, 0, c);
        System.arraycopy(hVar.f6924f, 0, this.f6924f, 0, c);
        System.arraycopy(hVar.f6922d, 0, this.f6922d, 0, c);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: d */
    public void mo31872d() {
        Arrays.fill(this.f6928k, 1);
        Arrays.fill(this.f6923e, (Object) null);
        Arrays.fill(this.f6924f, (Object) null);
        this.f6927j = null;
    }
}
