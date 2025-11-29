package f;

import d.g.e;
import d.j.b.d;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f3468a;

    /* renamed from: b  reason: collision with root package name */
    public int f3469b;

    /* renamed from: c  reason: collision with root package name */
    public int f3470c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3471d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3472e;

    /* renamed from: f  reason: collision with root package name */
    public t f3473f;

    /* renamed from: g  reason: collision with root package name */
    public t f3474g;

    public t() {
        this.f3468a = new byte[8192];
        this.f3472e = true;
        this.f3471d = false;
    }

    public t(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        d.d(bArr, "data");
        this.f3468a = bArr;
        this.f3469b = i;
        this.f3470c = i2;
        this.f3471d = z;
        this.f3472e = z2;
    }

    public final t a() {
        t tVar = this.f3473f;
        if (tVar == this) {
            tVar = null;
        }
        t tVar2 = this.f3474g;
        d.b(tVar2);
        tVar2.f3473f = this.f3473f;
        t tVar3 = this.f3473f;
        d.b(tVar3);
        tVar3.f3474g = this.f3474g;
        this.f3473f = null;
        this.f3474g = null;
        return tVar;
    }

    public final t b(t tVar) {
        d.d(tVar, "segment");
        tVar.f3474g = this;
        tVar.f3473f = this.f3473f;
        t tVar2 = this.f3473f;
        d.b(tVar2);
        tVar2.f3474g = tVar;
        this.f3473f = tVar;
        return tVar;
    }

    public final t c() {
        this.f3471d = true;
        return new t(this.f3468a, this.f3469b, this.f3470c, true, false);
    }

    public final void d(t tVar, int i) {
        d.d(tVar, "sink");
        if (tVar.f3472e) {
            int i2 = tVar.f3470c;
            if (i2 + i > 8192) {
                if (!tVar.f3471d) {
                    int i3 = tVar.f3469b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = tVar.f3468a;
                        e.c(bArr, bArr, 0, i3, i2, 2);
                        tVar.f3470c -= tVar.f3469b;
                        tVar.f3469b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = this.f3468a;
            byte[] bArr3 = tVar.f3468a;
            int i4 = tVar.f3470c;
            int i5 = this.f3469b;
            e.b(bArr2, bArr3, i4, i5, i5 + i);
            tVar.f3470c += i;
            this.f3469b += i;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }
}
