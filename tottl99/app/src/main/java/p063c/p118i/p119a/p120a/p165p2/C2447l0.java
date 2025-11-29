package p063c.p118i.p119a.p120a.p165p2;

import java.util.Arrays;

/* renamed from: c.i.a.a.p2.l0 */
/* loaded from: classes.dex */
public final class C2447l0<V> {

    /* renamed from: a */
    private long[] f10447a;

    /* renamed from: b */
    private V[] f10448b;

    /* renamed from: c */
    private int f10449c;

    /* renamed from: d */
    private int f10450d;

    public C2447l0() {
        this(10);
    }

    public C2447l0(int i) {
        this.f10447a = new long[i];
        this.f10448b = (V[]) m11849f(i);
    }

    /* renamed from: b */
    private void m11846b(long j, V v) {
        int i = this.f10449c;
        int i2 = this.f10450d;
        V[] vArr = this.f10448b;
        int length = (i + i2) % vArr.length;
        this.f10447a[length] = j;
        vArr[length] = v;
        this.f10450d = i2 + 1;
    }

    /* renamed from: d */
    private void m11847d(long j) {
        int i = this.f10450d;
        if (i > 0) {
            if (j > this.f10447a[((this.f10449c + i) - 1) % this.f10448b.length]) {
                return;
            }
            mo8946c();
        }
    }

    /* renamed from: e */
    private void m11848e() {
        int length = this.f10448b.length;
        if (this.f10450d < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        V[] vArr = (V[]) m11849f(i);
        int i2 = this.f10449c;
        int i3 = length - i2;
        System.arraycopy(this.f10447a, i2, jArr, 0, i3);
        System.arraycopy(this.f10448b, this.f10449c, vArr, 0, i3);
        int i4 = this.f10449c;
        if (i4 > 0) {
            System.arraycopy(this.f10447a, 0, jArr, i3, i4);
            System.arraycopy(this.f10448b, 0, vArr, i3, this.f10449c);
        }
        this.f10447a = jArr;
        this.f10448b = vArr;
        this.f10449c = 0;
    }

    /* renamed from: f */
    private static <V> V[] m11849f(int i) {
        return (V[]) new Object[i];
    }

    /* renamed from: h */
    private V m11850h(long j, boolean z) {
        V v = null;
        long j2 = Long.MAX_VALUE;
        while (this.f10450d > 0) {
            long j3 = j - this.f10447a[this.f10449c];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            v = m11851k();
            j2 = j3;
        }
        return v;
    }

    /* renamed from: k */
    private V m11851k() {
        C2427f.m11767f(this.f10450d > 0);
        V[] vArr = this.f10448b;
        int i = this.f10449c;
        V v = vArr[i];
        vArr[i] = null;
        this.f10449c = (i + 1) % vArr.length;
        this.f10450d--;
        return v;
    }

    /* renamed from: a */
    public synchronized void mo8945a(long j, V v) {
        m11847d(j);
        m11848e();
        m11846b(j, v);
    }

    /* renamed from: c */
    public synchronized void mo8946c() {
        this.f10449c = 0;
        this.f10450d = 0;
        Arrays.fill(this.f10448b, (Object) null);
    }

    /* renamed from: g */
    public synchronized V mo8947g(long j) {
        return m11850h(j, false);
    }

    /* renamed from: i */
    public synchronized V mo8948i() {
        return this.f10450d == 0 ? null : m11851k();
    }

    /* renamed from: j */
    public synchronized V mo8949j(long j) {
        return m11850h(j, true);
    }

    /* renamed from: l */
    public synchronized int mo8950l() {
        return this.f10450d;
    }
}
