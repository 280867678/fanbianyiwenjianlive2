package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.upstream.j */
/* loaded from: classes.dex */
public final class DefaultAllocator implements Allocator {

    /* renamed from: a */
    private static final int f18209a = 100;

    /* renamed from: b */
    private final boolean f18210b;

    /* renamed from: c */
    private final int f18211c;

    /* renamed from: d */
    private final byte[] f18212d;

    /* renamed from: e */
    private final Allocation[] f18213e;

    /* renamed from: f */
    private int f18214f;

    /* renamed from: g */
    private int f18215g;

    /* renamed from: h */
    private int f18216h;

    /* renamed from: i */
    private Allocation[] f18217i;

    public DefaultAllocator(boolean z, int i) {
        this(z, i, 0);
    }

    public DefaultAllocator(boolean z, int i, int i2) {
        Assertions.m20402a(i > 0);
        Assertions.m20402a(i2 >= 0);
        this.f18210b = z;
        this.f18211c = i;
        this.f18216h = i2;
        this.f18217i = new Allocation[i2 + 100];
        if (i2 > 0) {
            this.f18212d = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f18217i[i3] = new Allocation(this.f18212d, i3 * i);
            }
        } else {
            this.f18212d = null;
        }
        this.f18213e = new Allocation[1];
    }

    /* renamed from: e */
    public synchronized void m20467e() {
        if (this.f18210b) {
            m20473a(0);
        }
    }

    /* renamed from: a */
    public synchronized void m20473a(int i) {
        boolean z = i < this.f18214f;
        this.f18214f = i;
        if (z) {
            mo20470b();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized Allocation mo20474a() {
        Allocation aVar;
        this.f18215g++;
        if (this.f18216h > 0) {
            Allocation[] aVarArr = this.f18217i;
            int i = this.f18216h - 1;
            this.f18216h = i;
            aVar = aVarArr[i];
            this.f18217i[this.f18216h] = null;
        } else {
            aVar = new Allocation(new byte[this.f18211c], 0);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized void mo20472a(Allocation aVar) {
        this.f18213e[0] = aVar;
        mo20471a(this.f18213e);
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized void mo20471a(Allocation[] aVarArr) {
        if (this.f18216h + aVarArr.length >= this.f18217i.length) {
            this.f18217i = (Allocation[]) Arrays.copyOf(this.f18217i, Math.max(this.f18217i.length * 2, this.f18216h + aVarArr.length));
        }
        for (Allocation aVar : aVarArr) {
            if (!(aVar.f18063a == this.f18212d || aVar.f18063a.length == this.f18211c)) {
                throw new IllegalArgumentException("Unexpected allocation: " + System.identityHashCode(aVar.f18063a) + ", " + System.identityHashCode(this.f18212d) + ", " + aVar.f18063a.length + ", " + this.f18211c);
            }
            Allocation[] aVarArr2 = this.f18217i;
            int i = this.f18216h;
            this.f18216h = i + 1;
            aVarArr2[i] = aVar;
        }
        this.f18215g -= aVarArr.length;
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: b */
    public synchronized void mo20470b() {
        int i = 0;
        int max = Math.max(0, C2493ab.m20390a(this.f18214f, this.f18211c) - this.f18215g);
        if (max < this.f18216h) {
            if (this.f18212d != null) {
                int i2 = this.f18216h - 1;
                while (i <= i2) {
                    Allocation aVar = this.f18217i[i];
                    if (aVar.f18063a == this.f18212d) {
                        i++;
                    } else {
                        Allocation aVar2 = this.f18217i[i2];
                        if (aVar2.f18063a != this.f18212d) {
                            i2--;
                        } else {
                            i++;
                            this.f18217i[i] = aVar2;
                            i2--;
                            this.f18217i[i2] = aVar;
                        }
                    }
                }
                max = Math.max(max, i);
                if (max >= this.f18216h) {
                    return;
                }
            }
            Arrays.fill(this.f18217i, max, this.f18216h, (Object) null);
            this.f18216h = max;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: c */
    public synchronized int mo20469c() {
        return this.f18215g * this.f18211c;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: d */
    public int mo20468d() {
        return this.f18211c;
    }
}
