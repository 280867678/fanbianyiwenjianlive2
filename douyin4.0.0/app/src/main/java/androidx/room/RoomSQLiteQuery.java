package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.p046h.p047a.SupportSQLiteProgram;
import androidx.p046h.p047a.SupportSQLiteQuery;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.m */
/* loaded from: classes.dex */
public class RoomSQLiteQuery implements SupportSQLiteProgram, SupportSQLiteQuery {
    @VisibleForTesting

    /* renamed from: a */
    static final int f8271a = 15;
    @VisibleForTesting

    /* renamed from: b */
    static final int f8272b = 10;
    @VisibleForTesting

    /* renamed from: i */
    static final TreeMap<Integer, RoomSQLiteQuery> f8273i = new TreeMap<>();

    /* renamed from: l */
    private static final int f8274l = 1;

    /* renamed from: m */
    private static final int f8275m = 2;

    /* renamed from: n */
    private static final int f8276n = 3;

    /* renamed from: o */
    private static final int f8277o = 4;

    /* renamed from: p */
    private static final int f8278p = 5;
    @VisibleForTesting

    /* renamed from: c */
    final long[] f8279c;
    @VisibleForTesting

    /* renamed from: d */
    final double[] f8280d;
    @VisibleForTesting

    /* renamed from: e */
    final String[] f8281e;
    @VisibleForTesting

    /* renamed from: f */
    final byte[][] f8282f;
    @VisibleForTesting

    /* renamed from: g */
    final int f8283g;
    @VisibleForTesting

    /* renamed from: h */
    int f8284h;

    /* renamed from: j */
    private volatile String f8285j;

    /* renamed from: k */
    private final int[] f8286k;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: a */
    public static RoomSQLiteQuery m35881a(SupportSQLiteQuery fVar) {
        RoomSQLiteQuery a = m35879a(fVar.mo35878b(), fVar.mo35876c());
        fVar.mo35882a(new SupportSQLiteProgram() { // from class: androidx.room.m.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // androidx.p046h.p047a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo35874a(int i) {
                RoomSQLiteQuery.this.mo35874a(i);
            }

            @Override // androidx.p046h.p047a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo35872a(int i, long j) {
                RoomSQLiteQuery.this.mo35872a(i, j);
            }

            @Override // androidx.p046h.p047a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo35873a(int i, double d) {
                RoomSQLiteQuery.this.mo35873a(i, d);
            }

            @Override // androidx.p046h.p047a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo35871a(int i, String str) {
                RoomSQLiteQuery.this.mo35871a(i, str);
            }

            @Override // androidx.p046h.p047a.SupportSQLiteProgram
            /* renamed from: a */
            public void mo35870a(int i, byte[] bArr) {
                RoomSQLiteQuery.this.mo35870a(i, bArr);
            }

            @Override // androidx.p046h.p047a.SupportSQLiteProgram
            /* renamed from: d */
            public void mo35869d() {
                RoomSQLiteQuery.this.mo35869d();
            }
        });
        return a;
    }

    /* renamed from: a */
    public static RoomSQLiteQuery m35879a(String str, int i) {
        synchronized (f8273i) {
            Map.Entry<Integer, RoomSQLiteQuery> ceilingEntry = f8273i.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry != null) {
                f8273i.remove(ceilingEntry.getKey());
                RoomSQLiteQuery value = ceilingEntry.getValue();
                value.m35877b(str, i);
                return value;
            }
            RoomSQLiteQuery mVar = new RoomSQLiteQuery(i);
            mVar.m35877b(str, i);
            return mVar;
        }
    }

    private RoomSQLiteQuery(int i) {
        this.f8283g = i;
        int i2 = i + 1;
        this.f8286k = new int[i2];
        this.f8279c = new long[i2];
        this.f8280d = new double[i2];
        this.f8281e = new String[i2];
        this.f8282f = new byte[i2];
    }

    /* renamed from: b */
    void m35877b(String str, int i) {
        this.f8285j = str;
        this.f8284h = i;
    }

    /* renamed from: a */
    public void m35883a() {
        synchronized (f8273i) {
            f8273i.put(Integer.valueOf(this.f8283g), this);
            m35875e();
        }
    }

    /* renamed from: e */
    private static void m35875e() {
        if (f8273i.size() > 15) {
            int size = f8273i.size() - 10;
            Iterator<Integer> it = f8273i.descendingKeySet().iterator();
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

    @Override // androidx.p046h.p047a.SupportSQLiteQuery
    /* renamed from: b */
    public String mo35878b() {
        return this.f8285j;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteQuery
    /* renamed from: c */
    public int mo35876c() {
        return this.f8284h;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteQuery
    /* renamed from: a */
    public void mo35882a(SupportSQLiteProgram eVar) {
        for (int i = 1; i <= this.f8284h; i++) {
            switch (this.f8286k[i]) {
                case 1:
                    eVar.mo35874a(i);
                    break;
                case 2:
                    eVar.mo35872a(i, this.f8279c[i]);
                    break;
                case 3:
                    eVar.mo35873a(i, this.f8280d[i]);
                    break;
                case 4:
                    eVar.mo35871a(i, this.f8281e[i]);
                    break;
                case 5:
                    eVar.mo35870a(i, this.f8282f[i]);
                    break;
            }
        }
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35874a(int i) {
        this.f8286k[i] = 1;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35872a(int i, long j) {
        this.f8286k[i] = 2;
        this.f8279c[i] = j;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35873a(int i, double d) {
        this.f8286k[i] = 3;
        this.f8280d[i] = d;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35871a(int i, String str) {
        this.f8286k[i] = 4;
        this.f8281e[i] = str;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35870a(int i, byte[] bArr) {
        this.f8286k[i] = 5;
        this.f8282f[i] = bArr;
    }

    /* renamed from: a */
    public void m35880a(RoomSQLiteQuery mVar) {
        int c = mVar.mo35876c() + 1;
        System.arraycopy(mVar.f8286k, 0, this.f8286k, 0, c);
        System.arraycopy(mVar.f8279c, 0, this.f8279c, 0, c);
        System.arraycopy(mVar.f8281e, 0, this.f8281e, 0, c);
        System.arraycopy(mVar.f8282f, 0, this.f8282f, 0, c);
        System.arraycopy(mVar.f8280d, 0, this.f8280d, 0, c);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: d */
    public void mo35869d() {
        Arrays.fill(this.f8286k, 1);
        Arrays.fill(this.f8281e, (Object) null);
        Arrays.fill(this.f8282f, (Object) null);
        this.f8285j = null;
    }
}
