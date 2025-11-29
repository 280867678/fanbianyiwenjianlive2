package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DefaultAllocator implements Allocator {

    /* renamed from: a */
    public final boolean f19127a;

    /* renamed from: b */
    public final int f19128b;
    @Nullable

    /* renamed from: c */
    public final byte[] f19129c;

    /* renamed from: d */
    public final Allocation[] f19130d;

    /* renamed from: e */
    public int f19131e;

    /* renamed from: f */
    public int f19132f;

    /* renamed from: g */
    public int f19133g;

    /* renamed from: h */
    public Allocation[] f19134h;

    public DefaultAllocator(boolean z, int i) {
        this(z, i, 0);
    }

    /* renamed from: a */
    public synchronized void m25996a(int i) {
        boolean z = i < this.f19131e;
        this.f19131e = i;
        if (z) {
            mo25993b();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: b */
    public synchronized void mo25993b() {
        int i = 0;
        int max = Math.max(0, Util.m25362a(this.f19131e, this.f19128b) - this.f19132f);
        if (max < this.f19133g) {
            if (this.f19129c != null) {
                int i2 = this.f19133g - 1;
                while (i <= i2) {
                    Allocation allocation = this.f19134h[i];
                    Assertions.m25717a(allocation);
                    Allocation allocation2 = allocation;
                    if (allocation2.f19074a == this.f19129c) {
                        i++;
                    } else {
                        Allocation allocation3 = this.f19134h[i2];
                        Assertions.m25717a(allocation3);
                        Allocation allocation4 = allocation3;
                        if (allocation4.f19074a != this.f19129c) {
                            i2--;
                        } else {
                            i++;
                            this.f19134h[i] = allocation4;
                            i2--;
                            this.f19134h[i2] = allocation2;
                        }
                    }
                }
                max = Math.max(max, i);
                if (max >= this.f19133g) {
                    return;
                }
            }
            Arrays.fill(this.f19134h, max, this.f19133g, (Object) null);
            this.f19133g = max;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: c */
    public int mo25992c() {
        return this.f19128b;
    }

    /* renamed from: d */
    public synchronized int m25991d() {
        return this.f19132f * this.f19128b;
    }

    /* renamed from: e */
    public synchronized void m25990e() {
        if (this.f19127a) {
            m25996a(0);
        }
    }

    public DefaultAllocator(boolean z, int i, int i2) {
        Assertions.m25714a(i > 0);
        Assertions.m25714a(i2 >= 0);
        this.f19127a = z;
        this.f19128b = i;
        this.f19133g = i2;
        this.f19134h = new Allocation[i2 + 100];
        if (i2 > 0) {
            this.f19129c = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f19134h[i3] = new Allocation(this.f19129c, i3 * i);
            }
        } else {
            this.f19129c = null;
        }
        this.f19130d = new Allocation[1];
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized Allocation mo25997a() {
        Allocation allocation;
        this.f19132f++;
        if (this.f19133g > 0) {
            Allocation[] allocationArr = this.f19134h;
            int i = this.f19133g - 1;
            this.f19133g = i;
            Allocation allocation2 = allocationArr[i];
            Assertions.m25717a(allocation2);
            allocation = allocation2;
            this.f19134h[this.f19133g] = null;
        } else {
            allocation = new Allocation(new byte[this.f19128b], 0);
        }
        return allocation;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized void mo25995a(Allocation allocation) {
        this.f19130d[0] = allocation;
        mo25994a(this.f19130d);
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* renamed from: a */
    public synchronized void mo25994a(Allocation[] allocationArr) {
        if (this.f19133g + allocationArr.length >= this.f19134h.length) {
            this.f19134h = (Allocation[]) Arrays.copyOf(this.f19134h, Math.max(this.f19134h.length * 2, this.f19133g + allocationArr.length));
        }
        for (Allocation allocation : allocationArr) {
            Allocation[] allocationArr2 = this.f19134h;
            int i = this.f19133g;
            this.f19133g = i + 1;
            allocationArr2[i] = allocation;
        }
        this.f19132f -= allocationArr.length;
        notifyAll();
    }
}
