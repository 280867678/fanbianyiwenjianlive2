package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.upstream.k */
/* loaded from: classes4.dex */
public final class C6787k implements AbstractC6750b {

    /* renamed from: a */
    private static final int f22358a = 100;

    /* renamed from: b */
    private final boolean f22359b;

    /* renamed from: c */
    private final int f22360c;

    /* renamed from: d */
    private final byte[] f22361d;

    /* renamed from: e */
    private final C6745a[] f22362e;

    /* renamed from: f */
    private int f22363f;

    /* renamed from: g */
    private int f22364g;

    /* renamed from: h */
    private int f22365h;

    /* renamed from: i */
    private C6745a[] f22366i;

    public C6787k(boolean z, int i) {
        this(z, i, 0);
    }

    public C6787k(boolean z, int i, int i2) {
        C6808a.m47824a(i > 0);
        C6808a.m47824a(i2 >= 0);
        this.f22359b = z;
        this.f22360c = i;
        this.f22365h = i2;
        this.f22366i = new C6745a[i2 + 100];
        if (i2 > 0) {
            this.f22361d = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f22366i[i3] = new C6745a(this.f22361d, i3 * i);
            }
        } else {
            this.f22361d = null;
        }
        this.f22362e = new C6745a[1];
    }

    /* renamed from: e */
    public synchronized void m47894e() {
        if (this.f22359b) {
            m47900a(0);
        }
    }

    /* renamed from: a */
    public synchronized void m47900a(int i) {
        boolean z = i < this.f22363f;
        this.f22363f = i;
        if (z) {
            mo47897b();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6750b
    /* renamed from: a */
    public synchronized C6745a mo47901a() {
        C6745a aVar;
        this.f22364g++;
        if (this.f22365h > 0) {
            C6745a[] aVarArr = this.f22366i;
            int i = this.f22365h - 1;
            this.f22365h = i;
            aVar = aVarArr[i];
            this.f22366i[this.f22365h] = null;
        } else {
            aVar = new C6745a(new byte[this.f22360c], 0);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6750b
    /* renamed from: a */
    public synchronized void mo47899a(C6745a aVar) {
        this.f22362e[0] = aVar;
        mo47898a(this.f22362e);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6750b
    /* renamed from: a */
    public synchronized void mo47898a(C6745a[] aVarArr) {
        boolean z;
        if (this.f22365h + aVarArr.length >= this.f22366i.length) {
            this.f22366i = (C6745a[]) Arrays.copyOf(this.f22366i, Math.max(this.f22366i.length * 2, this.f22365h + aVarArr.length));
        }
        for (C6745a aVar : aVarArr) {
            if (!(aVar.f22203a == this.f22361d || aVar.f22203a.length == this.f22360c)) {
                z = false;
                C6808a.m47824a(z);
                C6745a[] aVarArr2 = this.f22366i;
                int i = this.f22365h;
                this.f22365h = i + 1;
                aVarArr2[i] = aVar;
            }
            z = true;
            C6808a.m47824a(z);
            C6745a[] aVarArr22 = this.f22366i;
            int i2 = this.f22365h;
            this.f22365h = i2 + 1;
            aVarArr22[i2] = aVar;
        }
        this.f22364g -= aVarArr.length;
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6750b
    /* renamed from: b */
    public synchronized void mo47897b() {
        int i = 0;
        int max = Math.max(0, C6812ad.m47798a(this.f22363f, this.f22360c) - this.f22364g);
        if (max < this.f22365h) {
            if (this.f22361d != null) {
                int i2 = this.f22365h - 1;
                while (i <= i2) {
                    C6745a aVar = this.f22366i[i];
                    if (aVar.f22203a == this.f22361d) {
                        i++;
                    } else {
                        C6745a aVar2 = this.f22366i[i2];
                        if (aVar2.f22203a != this.f22361d) {
                            i2--;
                        } else {
                            i++;
                            this.f22366i[i] = aVar2;
                            i2--;
                            this.f22366i[i2] = aVar;
                        }
                    }
                }
                max = Math.max(max, i);
                if (max >= this.f22365h) {
                    return;
                }
            }
            Arrays.fill(this.f22366i, max, this.f22365h, (Object) null);
            this.f22365h = max;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6750b
    /* renamed from: c */
    public synchronized int mo47896c() {
        return this.f22364g * this.f22360c;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6750b
    /* renamed from: d */
    public int mo47895d() {
        return this.f22360c;
    }
}
