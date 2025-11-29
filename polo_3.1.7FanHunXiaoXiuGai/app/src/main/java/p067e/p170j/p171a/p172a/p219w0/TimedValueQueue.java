package p067e.p170j.p171a.p172a.p219w0;

import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import java.util.Arrays;

/* renamed from: e.j.a.a.w0.e0 */
/* loaded from: classes.dex */
public final class TimedValueQueue<V> {

    /* renamed from: a */
    public long[] f16404a;

    /* renamed from: b */
    public V[] f16405b;

    /* renamed from: c */
    public int f16406c;

    /* renamed from: d */
    public int f16407d;

    public TimedValueQueue() {
        this(10);
    }

    /* renamed from: a */
    public synchronized void m6336a(long j, V v) {
        m6337a(j);
        m6334b();
        m6332b(j, v);
    }

    @Nullable
    /* renamed from: b */
    public synchronized V m6333b(long j) {
        return m6335a(j, false);
    }

    @Nullable
    /* renamed from: c */
    public synchronized V m6331c(long j) {
        return m6335a(j, true);
    }

    public TimedValueQueue(int i) {
        this.f16404a = new long[i];
        this.f16405b = (V[]) m6338a(i);
    }

    /* renamed from: b */
    public final void m6334b() {
        int length = this.f16405b.length;
        if (this.f16407d >= length) {
            int i = length * 2;
            long[] jArr = new long[i];
            V[] vArr = (V[]) m6338a(i);
            int i2 = this.f16406c;
            int i3 = length - i2;
            System.arraycopy(this.f16404a, i2, jArr, 0, i3);
            System.arraycopy(this.f16405b, this.f16406c, vArr, 0, i3);
            int i4 = this.f16406c;
            if (i4 > 0) {
                System.arraycopy(this.f16404a, 0, jArr, i3, i4);
                System.arraycopy(this.f16405b, 0, vArr, i3, this.f16406c);
            }
            this.f16404a = jArr;
            this.f16405b = vArr;
            this.f16406c = 0;
        }
    }

    /* renamed from: a */
    public synchronized void m6339a() {
        this.f16406c = 0;
        this.f16407d = 0;
        Arrays.fill(this.f16405b, (Object) null);
    }

    @Nullable
    /* renamed from: a */
    public final V m6335a(long j, boolean z) {
        long j2 = RecyclerView.FOREVER_NS;
        V v = null;
        while (this.f16407d > 0) {
            long j3 = j - this.f16404a[this.f16406c];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            V[] vArr = this.f16405b;
            int i = this.f16406c;
            v = vArr[i];
            vArr[i] = null;
            this.f16406c = (i + 1) % vArr.length;
            this.f16407d--;
            j2 = j3;
        }
        return v;
    }

    /* renamed from: a */
    public final void m6337a(long j) {
        int i = this.f16407d;
        if (i > 0) {
            if (j <= this.f16404a[((this.f16406c + i) - 1) % this.f16405b.length]) {
                m6339a();
            }
        }
    }

    /* renamed from: b */
    public final void m6332b(long j, V v) {
        int i = this.f16406c;
        int i2 = this.f16407d;
        V[] vArr = this.f16405b;
        int length = (i + i2) % vArr.length;
        this.f16404a[length] = j;
        vArr[length] = v;
        this.f16407d = i2 + 1;
    }

    /* renamed from: a */
    public static <V> V[] m6338a(int i) {
        return (V[]) new Object[i];
    }
}
