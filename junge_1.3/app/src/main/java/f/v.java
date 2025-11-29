package f;

import b.b.a.a.a;
import d.g.e;
import d.j.b.d;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class v extends h {

    /* renamed from: g  reason: collision with root package name */
    public final transient byte[][] f3479g;
    public final transient int[] h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(byte[][] bArr, int[] iArr) {
        super(h.f3437e.f3441d);
        d.d(bArr, "segments");
        d.d(iArr, "directory");
        this.f3479g = bArr;
        this.h = iArr;
    }

    @Override // f.h
    public String a() {
        return m().a();
    }

    @Override // f.h
    public h b(String str) {
        d.d(str, "algorithm");
        d.d(this, "$this$commonSegmentDigest");
        d.d(str, "algorithm");
        d.d(str, "algorithm");
        MessageDigest instance = MessageDigest.getInstance(str);
        int length = this.f3479g.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.h;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            byte[] bArr = this.f3479g[i];
            d.d(bArr, "input");
            instance.update(bArr, i3, i4 - i2);
            i++;
            i2 = i4;
        }
        return new h(instance.digest());
    }

    @Override // f.h
    public int c() {
        return this.h[this.f3479g.length - 1];
    }

    @Override // f.h
    public String d() {
        return m().d();
    }

    @Override // f.h
    public byte[] e() {
        return l();
    }

    @Override // f.h
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.c() == c() && g(0, hVar, 0, c())) {
                return true;
            }
        }
        return false;
    }

    @Override // f.h
    public byte f(int i) {
        a.i(this.h[this.f3479g.length - 1], i, 1L);
        int N = a.N(this, i);
        int i2 = N == 0 ? 0 : this.h[N - 1];
        int[] iArr = this.h;
        byte[][] bArr = this.f3479g;
        return bArr[N][(i - i2) + iArr[bArr.length + N]];
    }

    @Override // f.h
    public boolean g(int i, h hVar, int i2, int i3) {
        d.d(hVar, "other");
        if (i < 0 || i > c() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int N = a.N(this, i);
        while (i < i4) {
            int i5 = N == 0 ? 0 : this.h[N - 1];
            int[] iArr = this.h;
            int i6 = iArr[this.f3479g.length + N];
            int min = Math.min(i4, (iArr[N] - i5) + i5) - i;
            if (!hVar.h(i2, this.f3479g[N], (i - i5) + i6, min)) {
                return false;
            }
            i2 += min;
            i += min;
            N++;
        }
        return true;
    }

    @Override // f.h
    public boolean h(int i, byte[] bArr, int i2, int i3) {
        d.d(bArr, "other");
        if (i < 0 || i > c() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int N = a.N(this, i);
        while (i < i4) {
            int i5 = N == 0 ? 0 : this.h[N - 1];
            int[] iArr = this.h;
            int i6 = iArr[this.f3479g.length + N];
            int min = Math.min(i4, (iArr[N] - i5) + i5) - i;
            if (!a.e(this.f3479g[N], (i - i5) + i6, bArr, i2, min)) {
                return false;
            }
            i2 += min;
            i += min;
            N++;
        }
        return true;
    }

    @Override // f.h
    public int hashCode() {
        int i = this.f3439b;
        if (i != 0) {
            return i;
        }
        int length = this.f3479g.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.h;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr = this.f3479g[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.f3439b = i3;
        return i3;
    }

    @Override // f.h
    public h i() {
        return m().i();
    }

    @Override // f.h
    public void k(e eVar, int i, int i2) {
        d.d(eVar, "buffer");
        int i3 = i + i2;
        int N = a.N(this, i);
        while (i < i3) {
            int i4 = N == 0 ? 0 : this.h[N - 1];
            int[] iArr = this.h;
            int i5 = iArr[this.f3479g.length + N];
            int min = Math.min(i3, (iArr[N] - i4) + i4) - i;
            int i6 = (i - i4) + i5;
            t tVar = new t(this.f3479g[N], i6, i6 + min, true, false);
            t tVar2 = eVar.f3435b;
            if (tVar2 == null) {
                tVar.f3474g = tVar;
                tVar.f3473f = tVar;
                eVar.f3435b = tVar;
            } else {
                d.b(tVar2);
                t tVar3 = tVar2.f3474g;
                d.b(tVar3);
                tVar3.b(tVar);
            }
            i += min;
            N++;
        }
        eVar.f3436c += i2;
    }

    public byte[] l() {
        byte[] bArr = new byte[c()];
        int length = this.f3479g.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.h;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            e.b(this.f3479g[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public final h m() {
        return new h(l());
    }

    @Override // f.h
    public String toString() {
        return m().toString();
    }
}
