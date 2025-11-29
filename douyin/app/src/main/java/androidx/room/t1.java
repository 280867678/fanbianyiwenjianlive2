package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import b.k.a.e;
import b.k.a.f;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: RoomSQLiteQuery.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class t1 implements f, e {
    private static final int A0 = 2;
    private static final int B0 = 3;
    private static final int C0 = 4;
    private static final int D0 = 5;
    @VisibleForTesting
    static final int w0 = 15;
    @VisibleForTesting
    static final int x0 = 10;
    @VisibleForTesting
    static final TreeMap<Integer, t1> y0 = new TreeMap<>();
    private static final int z0 = 1;
    private volatile String o0;
    @VisibleForTesting
    final long[] p0;
    @VisibleForTesting
    final double[] q0;
    @VisibleForTesting
    final String[] r0;
    @VisibleForTesting
    final byte[][] s0;
    private final int[] t0;
    @VisibleForTesting
    final int u0;
    @VisibleForTesting
    int v0;

    /* compiled from: RoomSQLiteQuery.java */
    /* loaded from: classes.dex */
    class a implements e {
        a() {
        }

        @Override // b.k.a.e
        public void a(int i, long j) {
            t1.this.a(i, j);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // b.k.a.e
        public void d(int i) {
            t1.this.d(i);
        }

        @Override // b.k.a.e
        public void x() {
            t1.this.x();
        }

        @Override // b.k.a.e
        public void a(int i, double d2) {
            t1.this.a(i, d2);
        }

        @Override // b.k.a.e
        public void a(int i, String str) {
            t1.this.a(i, str);
        }

        @Override // b.k.a.e
        public void a(int i, byte[] bArr) {
            t1.this.a(i, bArr);
        }
    }

    private t1(int i) {
        this.u0 = i;
        int i2 = i + 1;
        this.t0 = new int[i2];
        this.p0 = new long[i2];
        this.q0 = new double[i2];
        this.r0 = new String[i2];
        this.s0 = new byte[i2];
    }

    public static t1 a(f fVar) {
        t1 b2 = b(fVar.c(), fVar.a());
        fVar.a(new a());
        return b2;
    }

    public static t1 b(String str, int i) {
        synchronized (y0) {
            Map.Entry<Integer, t1> ceilingEntry = y0.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry != null) {
                y0.remove(ceilingEntry.getKey());
                t1 value = ceilingEntry.getValue();
                value.a(str, i);
                return value;
            }
            t1 t1Var = new t1(i);
            t1Var.a(str, i);
            return t1Var;
        }
    }

    private static void e() {
        if (y0.size() > 15) {
            int size = y0.size() - 10;
            Iterator<Integer> it = y0.descendingKeySet().iterator();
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

    @Override // b.k.a.f
    public String c() {
        return this.o0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public void d() {
        synchronized (y0) {
            y0.put(Integer.valueOf(this.u0), this);
            e();
        }
    }

    @Override // b.k.a.e
    public void x() {
        Arrays.fill(this.t0, 1);
        Arrays.fill(this.r0, (Object) null);
        Arrays.fill(this.s0, (Object) null);
        this.o0 = null;
    }

    void a(String str, int i) {
        this.o0 = str;
        this.v0 = i;
    }

    @Override // b.k.a.e
    public void d(int i) {
        this.t0[i] = 1;
    }

    @Override // b.k.a.f
    public int a() {
        return this.v0;
    }

    @Override // b.k.a.f
    public void a(e eVar) {
        for (int i = 1; i <= this.v0; i++) {
            int i2 = this.t0[i];
            if (i2 == 1) {
                eVar.d(i);
            } else if (i2 == 2) {
                eVar.a(i, this.p0[i]);
            } else if (i2 == 3) {
                eVar.a(i, this.q0[i]);
            } else if (i2 == 4) {
                eVar.a(i, this.r0[i]);
            } else if (i2 == 5) {
                eVar.a(i, this.s0[i]);
            }
        }
    }

    @Override // b.k.a.e
    public void a(int i, long j) {
        this.t0[i] = 2;
        this.p0[i] = j;
    }

    @Override // b.k.a.e
    public void a(int i, double d2) {
        this.t0[i] = 3;
        this.q0[i] = d2;
    }

    @Override // b.k.a.e
    public void a(int i, String str) {
        this.t0[i] = 4;
        this.r0[i] = str;
    }

    @Override // b.k.a.e
    public void a(int i, byte[] bArr) {
        this.t0[i] = 5;
        this.s0[i] = bArr;
    }

    public void a(t1 t1Var) {
        int a2 = t1Var.a() + 1;
        System.arraycopy(t1Var.t0, 0, this.t0, 0, a2);
        System.arraycopy(t1Var.p0, 0, this.p0, 0, a2);
        System.arraycopy(t1Var.r0, 0, this.r0, 0, a2);
        System.arraycopy(t1Var.s0, 0, this.s0, 0, a2);
        System.arraycopy(t1Var.q0, 0, this.q0, 0, a2);
    }
}
