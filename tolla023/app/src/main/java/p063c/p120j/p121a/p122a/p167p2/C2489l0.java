package p063c.p120j.p121a.p122a.p167p2;

import java.util.Arrays;

/* renamed from: c.j.a.a.p2.l0 */
/* loaded from: classes.dex */
public final class C2489l0<V> {

    /* renamed from: a */
    private long[] f10481a;

    /* renamed from: b */
    private V[] f10482b;

    /* renamed from: c */
    private int f10483c;

    /* renamed from: d */
    private int f10484d;

    public C2489l0() {
        this(10);
    }

    public C2489l0(int i) {
        this.f10481a = new long[i];
        this.f10482b = (V[]) m18505f(i);
    }

    /* renamed from: b */
    private void m18509b(long j, V v) {
        int i = this.f10483c;
        int i2 = this.f10484d;
        V[] vArr = this.f10482b;
        int length = (i + i2) % vArr.length;
        this.f10481a[length] = j;
        vArr[length] = v;
        this.f10484d = i2 + 1;
    }

    /* renamed from: d */
    private void m18507d(long j) {
        int i = this.f10484d;
        if (i > 0) {
            if (j > this.f10481a[((this.f10483c + i) - 1) % this.f10482b.length]) {
                return;
            }
            m18508c();
        }
    }

    /* renamed from: e */
    private void m18506e() {
        int length = this.f10482b.length;
        if (this.f10484d < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        V[] vArr = (V[]) m18505f(i);
        int i2 = this.f10483c;
        int i3 = length - i2;
        System.arraycopy(this.f10481a, i2, jArr, 0, i3);
        System.arraycopy(this.f10482b, this.f10483c, vArr, 0, i3);
        int i4 = this.f10483c;
        if (i4 > 0) {
            System.arraycopy(this.f10481a, 0, jArr, i3, i4);
            System.arraycopy(this.f10482b, 0, vArr, i3, this.f10483c);
        }
        this.f10481a = jArr;
        this.f10482b = vArr;
        this.f10483c = 0;
    }

    /* renamed from: f */
    private static <V> V[] m18505f(int i) {
        return (V[]) new Object[i];
    }

    /* renamed from: h */
    private V m18503h(long j, boolean z) {
        V v = null;
        long j2 = Long.MAX_VALUE;
        while (this.f10484d > 0) {
            long j3 = j - this.f10481a[this.f10483c];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            v = m18500k();
            j2 = j3;
        }
        return v;
    }

    /* renamed from: k */
    private V m18500k() {
        C2469f.m18566f(this.f10484d > 0);
        V[] vArr = this.f10482b;
        int i = this.f10483c;
        V v = vArr[i];
        vArr[i] = null;
        this.f10483c = (i + 1) % vArr.length;
        this.f10484d--;
        return v;
    }

    /* renamed from: a */
    public synchronized void m18510a(long j, V v) {
        m18507d(j);
        m18506e();
        m18509b(j, v);
    }

    /* renamed from: c */
    public synchronized void m18508c() {
        this.f10483c = 0;
        this.f10484d = 0;
        Arrays.fill(this.f10482b, (Object) null);
    }

    /* renamed from: g */
    public synchronized V m18504g(long j) {
        return m18503h(j, false);
    }

    /* renamed from: i */
    public synchronized V m18502i() {
        return this.f10484d == 0 ? null : m18500k();
    }

    /* renamed from: j */
    public synchronized V m18501j(long j) {
        return m18503h(j, true);
    }

    /* renamed from: l */
    public synchronized int m18499l() {
        return this.f10484d;
    }
}
