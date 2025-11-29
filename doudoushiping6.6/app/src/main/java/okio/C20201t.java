package okio;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.t */
/* loaded from: classes3.dex */
public final class C20201t {

    /* renamed from: a */
    static final int f62460a = 8192;

    /* renamed from: b */
    static final int f62461b = 1024;

    /* renamed from: c */
    final byte[] f62462c;

    /* renamed from: d */
    int f62463d;

    /* renamed from: e */
    int f62464e;

    /* renamed from: f */
    boolean f62465f;

    /* renamed from: g */
    boolean f62466g;

    /* renamed from: h */
    C20201t f62467h;

    /* renamed from: i */
    C20201t f62468i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20201t() {
        this.f62462c = new byte[8192];
        this.f62466g = true;
        this.f62465f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20201t(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f62462c = bArr;
        this.f62463d = i;
        this.f62464e = i2;
        this.f62465f = z;
        this.f62466g = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C20201t m7323a() {
        this.f62465f = true;
        return new C20201t(this.f62462c, this.f62463d, this.f62464e, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C20201t m7319b() {
        return new C20201t((byte[]) this.f62462c.clone(), this.f62463d, this.f62464e, false, true);
    }

    @Nullable
    /* renamed from: c */
    public final C20201t m7318c() {
        C20201t tVar = this.f62467h;
        if (tVar == this) {
            tVar = null;
        }
        C20201t tVar2 = this.f62468i;
        tVar2.f62467h = this.f62467h;
        this.f62467h.f62468i = tVar2;
        this.f62467h = null;
        this.f62468i = null;
        return tVar;
    }

    /* renamed from: a */
    public final C20201t m7321a(C20201t tVar) {
        tVar.f62468i = this;
        tVar.f62467h = this.f62467h;
        this.f62467h.f62468i = tVar;
        this.f62467h = tVar;
        return tVar;
    }

    /* renamed from: a */
    public final C20201t m7322a(int i) {
        C20201t tVar;
        if (i <= 0 || i > this.f62464e - this.f62463d) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            tVar = m7323a();
        } else {
            tVar = C20202u.m7316a();
            System.arraycopy(this.f62462c, this.f62463d, tVar.f62462c, 0, i);
        }
        tVar.f62464e = tVar.f62463d + i;
        this.f62463d += i;
        this.f62468i.m7321a(tVar);
        return tVar;
    }

    /* renamed from: d */
    public final void m7317d() {
        C20201t tVar = this.f62468i;
        if (tVar == this) {
            throw new IllegalStateException();
        } else if (tVar.f62466g) {
            int i = this.f62464e - this.f62463d;
            if (i <= (8192 - tVar.f62464e) + (tVar.f62465f ? 0 : tVar.f62463d)) {
                m7320a(this.f62468i, i);
                m7318c();
                C20202u.m7315a(this);
            }
        }
    }

    /* renamed from: a */
    public final void m7320a(C20201t tVar, int i) {
        if (tVar.f62466g) {
            int i2 = tVar.f62464e;
            if (i2 + i > 8192) {
                if (!tVar.f62465f) {
                    int i3 = tVar.f62463d;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = tVar.f62462c;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        tVar.f62464e -= tVar.f62463d;
                        tVar.f62463d = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f62462c, this.f62463d, tVar.f62462c, tVar.f62464e, i);
            tVar.f62464e += i;
            this.f62463d += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
