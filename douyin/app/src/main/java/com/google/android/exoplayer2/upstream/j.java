package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.util.Arrays;

/* compiled from: DefaultAllocator.java */
/* loaded from: classes.dex */
public final class j implements b {
    private static final int i = 100;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f5569a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5570b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f5571c;

    /* renamed from: d  reason: collision with root package name */
    private final a[] f5572d;
    private int e;
    private int f;
    private int g;
    private a[] h;

    public j(boolean z, int i2) {
        this(z, i2, 0);
    }

    public synchronized void a(int i2) {
        boolean z = i2 < this.e;
        this.e = i2;
        if (z) {
            b();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.b
    public synchronized void b() {
        int i2 = 0;
        int max = Math.max(0, b0.a(this.e, this.f5570b) - this.f);
        if (max < this.g) {
            if (this.f5571c != null) {
                int i3 = this.g - 1;
                while (i2 <= i3) {
                    a aVar = this.h[i2];
                    if (aVar.f5521a == this.f5571c) {
                        i2++;
                    } else {
                        a aVar2 = this.h[i3];
                        if (aVar2.f5521a != this.f5571c) {
                            i3--;
                        } else {
                            i2++;
                            this.h[i2] = aVar2;
                            i3--;
                            this.h[i3] = aVar;
                        }
                    }
                }
                max = Math.max(max, i2);
                if (max >= this.g) {
                    return;
                }
            }
            Arrays.fill(this.h, max, this.g, (Object) null);
            this.g = max;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.b
    public synchronized int c() {
        return this.f * this.f5570b;
    }

    @Override // com.google.android.exoplayer2.upstream.b
    public int d() {
        return this.f5570b;
    }

    public synchronized void e() {
        if (this.f5569a) {
            a(0);
        }
    }

    public j(boolean z, int i2, int i3) {
        a.a(i2 > 0);
        a.a(i3 >= 0);
        this.f5569a = z;
        this.f5570b = i2;
        this.g = i3;
        this.h = new a[i3 + 100];
        if (i3 > 0) {
            this.f5571c = new byte[i3 * i2];
            for (int i4 = 0; i4 < i3; i4++) {
                this.h[i4] = new a(this.f5571c, i4 * i2);
            }
        } else {
            this.f5571c = null;
        }
        this.f5572d = new a[1];
    }

    @Override // com.google.android.exoplayer2.upstream.b
    public synchronized a a() {
        a aVar;
        this.f++;
        if (this.g > 0) {
            a[] aVarArr = this.h;
            int i2 = this.g - 1;
            this.g = i2;
            aVar = aVarArr[i2];
            this.h[this.g] = null;
        } else {
            aVar = new a(new byte[this.f5570b], 0);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.b
    public synchronized void a(a aVar) {
        this.f5572d[0] = aVar;
        a(this.f5572d);
    }

    @Override // com.google.android.exoplayer2.upstream.b
    public synchronized void a(a[] aVarArr) {
        if (this.g + aVarArr.length >= this.h.length) {
            this.h = (a[]) Arrays.copyOf(this.h, Math.max(this.h.length * 2, this.g + aVarArr.length));
        }
        for (a aVar : aVarArr) {
            if (!(aVar.f5521a == this.f5571c || aVar.f5521a.length == this.f5570b)) {
                throw new IllegalArgumentException("Unexpected allocation: " + System.identityHashCode(aVar.f5521a) + ", " + System.identityHashCode(this.f5571c) + ", " + aVar.f5521a.length + ", " + this.f5570b);
            }
            a[] aVarArr2 = this.h;
            int i2 = this.g;
            this.g = i2 + 1;
            aVarArr2[i2] = aVar;
        }
        this.f -= aVarArr.length;
        notifyAll();
    }
}
