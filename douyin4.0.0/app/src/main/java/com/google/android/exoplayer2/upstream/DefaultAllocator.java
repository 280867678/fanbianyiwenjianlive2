package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.upstream.j */
/* loaded from: classes.dex */
public final class DefaultAllocator implements Allocator {

    /* renamed from: a */
    private static final int f20235a = 100;

    /* renamed from: b */
    private final boolean f20236b;

    /* renamed from: c */
    private final int f20237c;

    /* renamed from: d */
    private final byte[] f20238d;

    /* renamed from: e */
    private final Allocation[] f20239e;

    /* renamed from: f */
    private int f20240f;

    /* renamed from: g */
    private int f20241g;

    /* renamed from: h */
    private int f20242h;

    /* renamed from: i */
    private Allocation[] f20243i;

    public DefaultAllocator(boolean z, int i) {
        this(z, i, 0);
    }

    public DefaultAllocator(boolean z, int i, int i2) {
        Assertions.m22987a(i > 0);
        Assertions.m22987a(i2 >= 0);
        this.f20236b = z;
        this.f20237c = i;
        this.f20242h = i2;
        this.f20243i = new Allocation[i2 + 100];
        if (i2 > 0) {
            this.f20238d = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f20243i[i3] = new Allocation(this.f20238d, i3 * i);
            }
        } else {
            this.f20238d = null;
        }
        this.f20239e = new Allocation[1];
    }

    /* renamed from: e */
    public synchronized void m23052e() {
        if (this.f20236b) {
            m23058a(0);
        }
    }

    /* renamed from: a */
    public synchronized void m23058a(int i) {
        boolean z = i < this.f20240f;
        this.f20240f = i;
        if (z) {
            mo23055b();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized Allocation mo23059a() {
        Allocation aVar;
        this.f20241g++;
        if (this.f20242h > 0) {
            Allocation[] aVarArr = this.f20243i;
            int i = this.f20242h - 1;
            this.f20242h = i;
            aVar = aVarArr[i];
            this.f20243i[this.f20242h] = null;
        } else {
            aVar = new Allocation(new byte[this.f20237c], 0);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized void mo23057a(Allocation aVar) {
        this.f20239e[0] = aVar;
        mo23056a(this.f20239e);
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized void mo23056a(Allocation[] aVarArr) {
        if (this.f20242h + aVarArr.length >= this.f20243i.length) {
            this.f20243i = (Allocation[]) Arrays.copyOf(this.f20243i, Math.max(this.f20243i.length * 2, this.f20242h + aVarArr.length));
        }
        for (Allocation aVar : aVarArr) {
            if (!(aVar.f20089a == this.f20238d || aVar.f20089a.length == this.f20237c)) {
                throw new IllegalArgumentException("Unexpected allocation: " + System.identityHashCode(aVar.f20089a) + ", " + System.identityHashCode(this.f20238d) + ", " + aVar.f20089a.length + ", " + this.f20237c);
            }
            Allocation[] aVarArr2 = this.f20243i;
            int i = this.f20242h;
            this.f20242h = i + 1;
            aVarArr2[i] = aVar;
        }
        this.f20241g -= aVarArr.length;
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: b */
    public synchronized void mo23055b() {
        int i = 0;
        int max = Math.max(0, C2855ab.m22975a(this.f20240f, this.f20237c) - this.f20241g);
        if (max < this.f20242h) {
            if (this.f20238d != null) {
                int i2 = this.f20242h - 1;
                while (i <= i2) {
                    Allocation aVar = this.f20243i[i];
                    if (aVar.f20089a == this.f20238d) {
                        i++;
                    } else {
                        Allocation aVar2 = this.f20243i[i2];
                        if (aVar2.f20089a != this.f20238d) {
                            i2--;
                        } else {
                            i++;
                            this.f20243i[i] = aVar2;
                            i2--;
                            this.f20243i[i2] = aVar;
                        }
                    }
                }
                max = Math.max(max, i);
                if (max >= this.f20242h) {
                    return;
                }
            }
            Arrays.fill(this.f20243i, max, this.f20242h, (Object) null);
            this.f20242h = max;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: c */
    public synchronized int mo23054c() {
        return this.f20241g * this.f20237c;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: d */
    public int mo23053d() {
        return this.f20237c;
    }
}
