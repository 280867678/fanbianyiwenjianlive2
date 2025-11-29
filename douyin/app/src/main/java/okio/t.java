package okio;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Segment.java */
/* loaded from: classes2.dex */
public final class t {
    static final int h = 8192;
    static final int i = 1024;

    /* renamed from: a  reason: collision with root package name */
    final byte[] f10583a;

    /* renamed from: b  reason: collision with root package name */
    int f10584b;

    /* renamed from: c  reason: collision with root package name */
    int f10585c;

    /* renamed from: d  reason: collision with root package name */
    boolean f10586d;
    boolean e;
    t f;
    t g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t() {
        this.f10583a = new byte[8192];
        this.e = true;
        this.f10586d = false;
    }

    public final t a(t tVar) {
        tVar.g = this;
        tVar.f = this.f;
        this.f.g = tVar;
        this.f = tVar;
        return tVar;
    }

    @Nullable
    public final t b() {
        t tVar = this.f;
        if (tVar == this) {
            tVar = null;
        }
        t tVar2 = this.g;
        tVar2.f = this.f;
        this.f.g = tVar2;
        this.f = null;
        this.g = null;
        return tVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final t c() {
        this.f10586d = true;
        return new t(this.f10583a, this.f10584b, this.f10585c, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final t d() {
        return new t((byte[]) this.f10583a.clone(), this.f10584b, this.f10585c, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        this.f10583a = bArr;
        this.f10584b = i2;
        this.f10585c = i3;
        this.f10586d = z;
        this.e = z2;
    }

    public final t a(int i2) {
        t tVar;
        if (i2 <= 0 || i2 > this.f10585c - this.f10584b) {
            throw new IllegalArgumentException();
        }
        if (i2 >= 1024) {
            tVar = c();
        } else {
            tVar = u.a();
            System.arraycopy(this.f10583a, this.f10584b, tVar.f10583a, 0, i2);
        }
        tVar.f10585c = tVar.f10584b + i2;
        this.f10584b += i2;
        this.g.a(tVar);
        return tVar;
    }

    public final void a() {
        t tVar = this.g;
        if (tVar == this) {
            throw new IllegalStateException();
        } else if (tVar.e) {
            int i2 = this.f10585c - this.f10584b;
            if (i2 <= (8192 - tVar.f10585c) + (tVar.f10586d ? 0 : tVar.f10584b)) {
                a(this.g, i2);
                b();
                u.a(this);
            }
        }
    }

    public final void a(t tVar, int i2) {
        if (tVar.e) {
            int i3 = tVar.f10585c;
            if (i3 + i2 > 8192) {
                if (!tVar.f10586d) {
                    int i4 = tVar.f10584b;
                    if ((i3 + i2) - i4 <= 8192) {
                        byte[] bArr = tVar.f10583a;
                        System.arraycopy(bArr, i4, bArr, 0, i3 - i4);
                        tVar.f10585c -= tVar.f10584b;
                        tVar.f10584b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f10583a, this.f10584b, tVar.f10583a, tVar.f10585c, i2);
            tVar.f10585c += i2;
            this.f10584b += i2;
            return;
        }
        throw new IllegalArgumentException();
    }
}
