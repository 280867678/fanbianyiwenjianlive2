package com.google.android.exoplayer2.source;

import android.util.Pair;
import com.google.android.exoplayer2.AbstractC5959af;

/* renamed from: com.google.android.exoplayer2.source.a */
/* loaded from: classes4.dex */
abstract class AbstractC6355a extends AbstractC5959af {

    /* renamed from: b */
    private final int f19907b;

    /* renamed from: c */
    private final AbstractC6591z f19908c;

    /* renamed from: d */
    private final boolean f19909d;

    /* renamed from: a */
    protected abstract int mo48985a(int i);

    /* renamed from: b */
    protected abstract int mo48983b(int i);

    /* renamed from: b */
    protected abstract int mo48982b(Object obj);

    /* renamed from: c */
    protected abstract AbstractC5959af mo48980c(int i);

    /* renamed from: d */
    protected abstract int mo48979d(int i);

    /* renamed from: e */
    protected abstract int mo48978e(int i);

    /* renamed from: f */
    protected abstract Object mo48977f(int i);

    public AbstractC6355a(boolean z, AbstractC6591z zVar) {
        this.f19909d = z;
        this.f19908c = zVar;
        this.f19907b = zVar.mo48765a();
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public int mo48987a(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f19909d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int b = mo48983b(i);
        int e = mo48978e(b);
        AbstractC5959af c = mo48980c(b);
        int i4 = i - e;
        if (i2 != 2) {
            i3 = i2;
        }
        int a = c.mo48987a(i4, i3, z);
        if (a != -1) {
            return e + a;
        }
        int a2 = m49630a(b, z);
        while (a2 != -1 && mo48980c(a2).m51031a()) {
            a2 = m49630a(a2, z);
        }
        if (a2 != -1) {
            return mo48978e(a2) + mo48980c(a2).mo48990b(z);
        }
        if (i2 == 2) {
            return mo48990b(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: b */
    public int mo48986b(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f19909d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int b = mo48983b(i);
        int e = mo48978e(b);
        AbstractC5959af c = mo48980c(b);
        int i4 = i - e;
        if (i2 != 2) {
            i3 = i2;
        }
        int b2 = c.mo48986b(i4, i3, z);
        if (b2 != -1) {
            return e + b2;
        }
        int b3 = m49629b(b, z);
        while (b3 != -1 && mo48980c(b3).m51031a()) {
            b3 = m49629b(b3, z);
        }
        if (b3 != -1) {
            return mo48978e(b3) + mo48980c(b3).mo48991a(z);
        }
        if (i2 == 2) {
            return mo48991a(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public int mo48991a(boolean z) {
        if (this.f19907b == 0) {
            return -1;
        }
        if (this.f19909d) {
            z = false;
        }
        int b = z ? this.f19908c.mo48762b() : this.f19907b - 1;
        while (mo48980c(b).m51031a()) {
            b = m49629b(b, z);
            if (b == -1) {
                return -1;
            }
        }
        return mo48978e(b) + mo48980c(b).mo48991a(z);
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: b */
    public int mo48990b(boolean z) {
        if (this.f19907b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f19909d) {
            z = false;
        }
        if (z) {
            i = this.f19908c.mo48760c();
        }
        while (mo48980c(i).m51031a()) {
            i = m49630a(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return mo48978e(i) + mo48980c(i).mo48990b(z);
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public final AbstractC5959af.C5962b mo48993a(int i, AbstractC5959af.C5962b bVar, boolean z, long j) {
        int b = mo48983b(i);
        int e = mo48978e(b);
        int d = mo48979d(b);
        mo48980c(b).mo48993a(i - e, bVar, z, j);
        bVar.f17307f += d;
        bVar.f17308g += d;
        return bVar;
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public final AbstractC5959af.C5961a mo48994a(int i, AbstractC5959af.C5961a aVar, boolean z) {
        int a = mo48985a(i);
        int e = mo48978e(a);
        mo48980c(a).mo48994a(i - mo48979d(a), aVar, z);
        aVar.f17298c += e;
        if (z) {
            aVar.f17297b = Pair.create(mo48977f(a), aVar.f17297b);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public final int mo48992a(Object obj) {
        int a;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int b = mo48982b(obj2);
        if (b == -1 || (a = mo48980c(b).mo48992a(obj3)) == -1) {
            return -1;
        }
        return mo48979d(b) + a;
    }

    /* renamed from: a */
    private int m49630a(int i, boolean z) {
        if (z) {
            return this.f19908c.mo48764a(i);
        }
        if (i < this.f19907b - 1) {
            return i + 1;
        }
        return -1;
    }

    /* renamed from: b */
    private int m49629b(int i, boolean z) {
        if (z) {
            return this.f19908c.mo48761b(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }
}
