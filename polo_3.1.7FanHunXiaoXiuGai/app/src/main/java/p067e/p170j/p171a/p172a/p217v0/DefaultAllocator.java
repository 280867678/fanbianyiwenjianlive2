package p067e.p170j.p171a.p172a.p217v0;

import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.v0.m */
/* loaded from: classes.dex */
public final class DefaultAllocator implements Allocator {

    /* renamed from: a */
    public final boolean f16303a;

    /* renamed from: b */
    public final int f16304b;

    /* renamed from: c */
    public final byte[] f16305c;

    /* renamed from: d */
    public final Allocation[] f16306d;

    /* renamed from: e */
    public int f16307e;

    /* renamed from: f */
    public int f16308f;

    /* renamed from: g */
    public int f16309g;

    /* renamed from: h */
    public Allocation[] f16310h;

    public DefaultAllocator(boolean z, int i) {
        this(z, i, 0);
    }

    /* renamed from: a */
    public synchronized void m6456a(int i) {
        boolean z = i < this.f16307e;
        this.f16307e = i;
        if (z) {
            mo6453b();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.Allocator
    /* renamed from: b */
    public synchronized void mo6453b() {
        int i = 0;
        int max = Math.max(0, C4643i0.m6284a(this.f16307e, this.f16304b) - this.f16308f);
        if (max < this.f16309g) {
            if (this.f16305c != null) {
                int i2 = this.f16309g - 1;
                while (i <= i2) {
                    Allocation cVar = this.f16310h[i];
                    if (cVar.f16280a == this.f16305c) {
                        i++;
                    } else {
                        Allocation cVar2 = this.f16310h[i2];
                        if (cVar2.f16280a != this.f16305c) {
                            i2--;
                        } else {
                            i++;
                            this.f16310h[i] = cVar2;
                            i2--;
                            this.f16310h[i2] = cVar;
                        }
                    }
                }
                max = Math.max(max, i);
                if (max >= this.f16309g) {
                    return;
                }
            }
            Arrays.fill(this.f16310h, max, this.f16309g, (Object) null);
            this.f16309g = max;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.Allocator
    /* renamed from: c */
    public int mo6452c() {
        return this.f16304b;
    }

    /* renamed from: d */
    public synchronized int m6451d() {
        return this.f16308f * this.f16304b;
    }

    /* renamed from: e */
    public synchronized void m6450e() {
        if (this.f16303a) {
            m6456a(0);
        }
    }

    public DefaultAllocator(boolean z, int i, int i2) {
        Assertions.m6343a(i > 0);
        Assertions.m6343a(i2 >= 0);
        this.f16303a = z;
        this.f16304b = i;
        this.f16309g = i2;
        this.f16310h = new Allocation[i2 + 100];
        if (i2 > 0) {
            this.f16305c = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f16310h[i3] = new Allocation(this.f16305c, i3 * i);
            }
        } else {
            this.f16305c = null;
        }
        this.f16306d = new Allocation[1];
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.Allocator
    /* renamed from: a */
    public synchronized Allocation mo6457a() {
        Allocation cVar;
        this.f16308f++;
        if (this.f16309g > 0) {
            Allocation[] cVarArr = this.f16310h;
            int i = this.f16309g - 1;
            this.f16309g = i;
            cVar = cVarArr[i];
            this.f16310h[this.f16309g] = null;
        } else {
            cVar = new Allocation(new byte[this.f16304b], 0);
        }
        return cVar;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.Allocator
    /* renamed from: a */
    public synchronized void mo6455a(Allocation cVar) {
        this.f16306d[0] = cVar;
        mo6454a(this.f16306d);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.Allocator
    /* renamed from: a */
    public synchronized void mo6454a(Allocation[] cVarArr) {
        if (this.f16309g + cVarArr.length >= this.f16310h.length) {
            this.f16310h = (Allocation[]) Arrays.copyOf(this.f16310h, Math.max(this.f16310h.length * 2, this.f16309g + cVarArr.length));
        }
        for (Allocation cVar : cVarArr) {
            Allocation[] cVarArr2 = this.f16310h;
            int i = this.f16309g;
            this.f16309g = i + 1;
            cVarArr2[i] = cVar;
        }
        this.f16308f -= cVarArr.length;
        notifyAll();
    }
}
