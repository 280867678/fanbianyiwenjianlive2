package tencent.p712w6;

import java.util.Arrays;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w6.n */
/* loaded from: classes.dex */
public final class DefaultAllocator {

    /* renamed from: a */
    public final boolean f23494a;

    /* renamed from: b */
    public final int f23495b;

    /* renamed from: c */
    public final Allocation[] f23496c;

    /* renamed from: d */
    public int f23497d;

    /* renamed from: e */
    public int f23498e;

    /* renamed from: f */
    public int f23499f;

    /* renamed from: g */
    public Allocation[] f23500g;

    public DefaultAllocator(boolean z, int i) {
        C5817h0.m2460f(i > 0);
        C5817h0.m2460f(true);
        this.f23494a = z;
        this.f23495b = i;
        this.f23499f = 0;
        this.f23500g = new Allocation[100];
        this.f23496c = new Allocation[1];
    }

    /* renamed from: a */
    public synchronized void m1878a(Allocation[] cVarArr) {
        int i = this.f23499f;
        int length = cVarArr.length + i;
        Allocation[] cVarArr2 = this.f23500g;
        if (length >= cVarArr2.length) {
            this.f23500g = (Allocation[]) Arrays.copyOf(cVarArr2, Math.max(cVarArr2.length * 2, i + cVarArr.length));
        }
        for (Allocation cVar : cVarArr) {
            Allocation[] cVarArr3 = this.f23500g;
            int i2 = this.f23499f;
            this.f23499f = i2 + 1;
            cVarArr3[i2] = cVar;
        }
        this.f23498e -= cVarArr.length;
        notifyAll();
    }

    /* renamed from: b */
    public synchronized void m1877b(int i) {
        boolean z = i < this.f23497d;
        this.f23497d = i;
        if (z) {
            m1876c();
        }
    }

    /* renamed from: c */
    public synchronized void m1876c() {
        int max = Math.max(0, C6958m0.m622g(this.f23497d, this.f23495b) - this.f23498e);
        int i = this.f23499f;
        if (max < i) {
            Arrays.fill(this.f23500g, max, i, (Object) null);
            this.f23499f = max;
        }
    }
}
