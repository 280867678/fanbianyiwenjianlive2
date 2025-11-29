package tencent.p774y6;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.y6.k0 */
/* loaded from: classes.dex */
public final class TimedValueQueue<V> {

    /* renamed from: a */
    public long[] f26333a = new long[10];

    /* renamed from: b */
    public V[] f26334b = (V[]) new Object[10];

    /* renamed from: c */
    public int f26335c;

    /* renamed from: d */
    public int f26336d;

    /* renamed from: a */
    public synchronized void m664a(long j, V v) {
        int i = this.f26336d;
        if (i > 0) {
            if (j <= this.f26333a[((this.f26335c + i) - 1) % this.f26334b.length]) {
                m663b();
            }
        }
        m662c();
        int i2 = this.f26335c;
        int i3 = this.f26336d;
        V[] vArr = this.f26334b;
        int length = (i2 + i3) % vArr.length;
        this.f26333a[length] = j;
        vArr[length] = v;
        this.f26336d = i3 + 1;
    }

    /* renamed from: b */
    public synchronized void m663b() {
        this.f26335c = 0;
        this.f26336d = 0;
        Arrays.fill(this.f26334b, (Object) null);
    }

    /* renamed from: c */
    public final void m662c() {
        int length = this.f26334b.length;
        if (this.f26336d >= length) {
            int i = length * 2;
            long[] jArr = new long[i];
            V[] vArr = (V[]) new Object[i];
            int i2 = this.f26335c;
            int i3 = length - i2;
            System.arraycopy(this.f26333a, i2, jArr, 0, i3);
            System.arraycopy(this.f26334b, this.f26335c, vArr, 0, i3);
            int i4 = this.f26335c;
            if (i4 > 0) {
                System.arraycopy(this.f26333a, 0, jArr, i3, i4);
                System.arraycopy(this.f26334b, 0, vArr, i3, this.f26335c);
            }
            this.f26333a = jArr;
            this.f26334b = vArr;
            this.f26335c = 0;
        }
    }

    /* renamed from: d */
    public final V m661d(long j, boolean z) {
        V v = null;
        long j2 = RecyclerView.FOREVER_NS;
        while (this.f26336d > 0) {
            long j3 = j - this.f26333a[this.f26335c];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            v = m659f();
            j2 = j3;
        }
        return v;
    }

    /* renamed from: e */
    public synchronized V m660e(long j) {
        return m661d(j, true);
    }

    /* renamed from: f */
    public final V m659f() {
        C5817h0.m2426r(this.f26336d > 0);
        V[] vArr = this.f26334b;
        int i = this.f26335c;
        V v = vArr[i];
        vArr[i] = null;
        this.f26335c = (i + 1) % vArr.length;
        this.f26336d--;
        return v;
    }
}
