package e.j.a.a.w0;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import java.util.Arrays;

/* compiled from: TimedValueQueue.java */
/* loaded from: classes.dex */
public final class e0<V> {

    /* renamed from: a  reason: collision with root package name */
    public long[] f10841a;

    /* renamed from: b  reason: collision with root package name */
    public V[] f10842b;

    /* renamed from: c  reason: collision with root package name */
    public int f10843c;

    /* renamed from: d  reason: collision with root package name */
    public int f10844d;

    public e0() {
        this(10);
    }

    public synchronized void a(long j, V v) {
        a(j);
        b();
        b(j, v);
    }

    @Nullable
    public synchronized V b(long j) {
        return a(j, false);
    }

    @Nullable
    public synchronized V c(long j) {
        return a(j, true);
    }

    public e0(int i2) {
        this.f10841a = new long[i2];
        this.f10842b = (V[]) a(i2);
    }

    public final void b() {
        int length = this.f10842b.length;
        if (this.f10844d >= length) {
            int i2 = length * 2;
            long[] jArr = new long[i2];
            V[] vArr = (V[]) a(i2);
            int i3 = this.f10843c;
            int i4 = length - i3;
            System.arraycopy(this.f10841a, i3, jArr, 0, i4);
            System.arraycopy(this.f10842b, this.f10843c, vArr, 0, i4);
            int i5 = this.f10843c;
            if (i5 > 0) {
                System.arraycopy(this.f10841a, 0, jArr, i4, i5);
                System.arraycopy(this.f10842b, 0, vArr, i4, this.f10843c);
            }
            this.f10841a = jArr;
            this.f10842b = vArr;
            this.f10843c = 0;
        }
    }

    public synchronized void a() {
        this.f10843c = 0;
        this.f10844d = 0;
        Arrays.fill(this.f10842b, (Object) null);
    }

    @Nullable
    public final V a(long j, boolean z) {
        long j2 = RecyclerView.FOREVER_NS;
        V v = null;
        while (this.f10844d > 0) {
            long j3 = j - this.f10841a[this.f10843c];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            V[] vArr = this.f10842b;
            int i2 = this.f10843c;
            v = vArr[i2];
            vArr[i2] = null;
            this.f10843c = (i2 + 1) % vArr.length;
            this.f10844d--;
            j2 = j3;
        }
        return v;
    }

    public final void a(long j) {
        int i2 = this.f10844d;
        if (i2 > 0) {
            if (j <= this.f10841a[((this.f10843c + i2) - 1) % this.f10842b.length]) {
                a();
            }
        }
    }

    public final void b(long j, V v) {
        int i2 = this.f10843c;
        int i3 = this.f10844d;
        V[] vArr = this.f10842b;
        int length = (i2 + i3) % vArr.length;
        this.f10841a[length] = j;
        vArr[length] = v;
        this.f10844d = i3 + 1;
    }

    public static <V> V[] a(int i2) {
        return (V[]) new Object[i2];
    }
}
