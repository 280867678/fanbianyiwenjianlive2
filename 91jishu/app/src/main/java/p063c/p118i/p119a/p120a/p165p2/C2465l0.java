package p063c.p118i.p119a.p120a.p165p2;

import java.util.Arrays;

/* renamed from: c.i.a.a.p2.l0 */
/* loaded from: classes.dex */
public final class C2465l0<V> {

    /* renamed from: a */
    private long[] f10453a;

    /* renamed from: b */
    private V[] f10454b;

    /* renamed from: c */
    private int f10455c;

    /* renamed from: d */
    private int f10456d;

    public C2465l0() {
        this(10);
    }

    public C2465l0(int i) {
        this.f10453a = new long[i];
        this.f10454b = (V[]) m17498f(i);
    }

    /* renamed from: b */
    private void m17502b(long j, V v) {
        int i = this.f10455c;
        int i2 = this.f10456d;
        V[] vArr = this.f10454b;
        int length = (i + i2) % vArr.length;
        this.f10453a[length] = j;
        vArr[length] = v;
        this.f10456d = i2 + 1;
    }

    /* renamed from: d */
    private void m17500d(long j) {
        int i = this.f10456d;
        if (i > 0) {
            if (j > this.f10453a[((this.f10455c + i) - 1) % this.f10454b.length]) {
                return;
            }
            m17501c();
        }
    }

    /* renamed from: e */
    private void m17499e() {
        int length = this.f10454b.length;
        if (this.f10456d < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        V[] vArr = (V[]) m17498f(i);
        int i2 = this.f10455c;
        int i3 = length - i2;
        System.arraycopy(this.f10453a, i2, jArr, 0, i3);
        System.arraycopy(this.f10454b, this.f10455c, vArr, 0, i3);
        int i4 = this.f10455c;
        if (i4 > 0) {
            System.arraycopy(this.f10453a, 0, jArr, i3, i4);
            System.arraycopy(this.f10454b, 0, vArr, i3, this.f10455c);
        }
        this.f10453a = jArr;
        this.f10454b = vArr;
        this.f10455c = 0;
    }

    /* renamed from: f */
    private static <V> V[] m17498f(int i) {
        return (V[]) new Object[i];
    }

    /* renamed from: h */
    private V m17496h(long j, boolean z) {
        V v = null;
        long j2 = Long.MAX_VALUE;
        while (this.f10456d > 0) {
            long j3 = j - this.f10453a[this.f10455c];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            v = m17493k();
            j2 = j3;
        }
        return v;
    }

    /* renamed from: k */
    private V m17493k() {
        C2445f.m17559f(this.f10456d > 0);
        V[] vArr = this.f10454b;
        int i = this.f10455c;
        V v = vArr[i];
        vArr[i] = null;
        this.f10455c = (i + 1) % vArr.length;
        this.f10456d--;
        return v;
    }

    /* renamed from: a */
    public synchronized void m17503a(long j, V v) {
        m17500d(j);
        m17499e();
        m17502b(j, v);
    }

    /* renamed from: c */
    public synchronized void m17501c() {
        this.f10455c = 0;
        this.f10456d = 0;
        Arrays.fill(this.f10454b, (Object) null);
    }

    /* renamed from: g */
    public synchronized V m17497g(long j) {
        return m17496h(j, false);
    }

    /* renamed from: i */
    public synchronized V m17495i() {
        return this.f10456d == 0 ? null : m17493k();
    }

    /* renamed from: j */
    public synchronized V m17494j(long j) {
        return m17496h(j, true);
    }

    /* renamed from: l */
    public synchronized int m17492l() {
        return this.f10456d;
    }
}
