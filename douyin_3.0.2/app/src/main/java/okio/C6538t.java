package okio;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Segment.java */
/* renamed from: okio.t */
/* loaded from: classes2.dex */
public final class C6538t {

    /* renamed from: a */
    static final int f33993a = 8192;

    /* renamed from: b */
    static final int f33994b = 1024;

    /* renamed from: c */
    final byte[] f33995c;

    /* renamed from: d */
    int f33996d;

    /* renamed from: e */
    int f33997e;

    /* renamed from: f */
    boolean f33998f;

    /* renamed from: g */
    boolean f33999g;

    /* renamed from: h */
    C6538t f34000h;

    /* renamed from: i */
    C6538t f34001i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6538t() {
        this.f33995c = new byte[8192];
        this.f33999g = true;
        this.f33998f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6538t(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f33995c = bArr;
        this.f33996d = i;
        this.f33997e = i2;
        this.f33998f = z;
        this.f33999g = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C6538t m629a() {
        this.f33998f = true;
        return new C6538t(this.f33995c, this.f33996d, this.f33997e, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C6538t m625b() {
        return new C6538t((byte[]) this.f33995c.clone(), this.f33996d, this.f33997e, false, true);
    }

    @Nullable
    /* renamed from: c */
    public final C6538t m624c() {
        C6538t tVar = this.f34000h;
        if (tVar == this) {
            tVar = null;
        }
        C6538t tVar2 = this.f34001i;
        tVar2.f34000h = this.f34000h;
        this.f34000h.f34001i = tVar2;
        this.f34000h = null;
        this.f34001i = null;
        return tVar;
    }

    /* renamed from: a */
    public final C6538t m627a(C6538t tVar) {
        tVar.f34001i = this;
        tVar.f34000h = this.f34000h;
        this.f34000h.f34001i = tVar;
        this.f34000h = tVar;
        return tVar;
    }

    /* renamed from: a */
    public final C6538t m628a(int i) {
        C6538t tVar;
        if (i <= 0 || i > this.f33997e - this.f33996d) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            tVar = m629a();
        } else {
            tVar = SegmentPool.m622a();
            System.arraycopy(this.f33995c, this.f33996d, tVar.f33995c, 0, i);
        }
        tVar.f33997e = tVar.f33996d + i;
        this.f33996d += i;
        this.f34001i.m627a(tVar);
        return tVar;
    }

    /* renamed from: d */
    public final void m623d() {
        C6538t tVar = this.f34001i;
        if (tVar == this) {
            throw new IllegalStateException();
        } else if (tVar.f33999g) {
            int i = this.f33997e - this.f33996d;
            if (i <= (8192 - tVar.f33997e) + (tVar.f33998f ? 0 : tVar.f33996d)) {
                m626a(this.f34001i, i);
                m624c();
                SegmentPool.m621a(this);
            }
        }
    }

    /* renamed from: a */
    public final void m626a(C6538t tVar, int i) {
        if (tVar.f33999g) {
            int i2 = tVar.f33997e;
            if (i2 + i > 8192) {
                if (!tVar.f33998f) {
                    int i3 = tVar.f33996d;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = tVar.f33995c;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        tVar.f33997e -= tVar.f33996d;
                        tVar.f33996d = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f33995c, this.f33996d, tVar.f33995c, tVar.f33997e, i);
            tVar.f33997e += i;
            this.f33996d += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
