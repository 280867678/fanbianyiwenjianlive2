package okio;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Segment.java */
/* renamed from: okio.t */
/* loaded from: classes2.dex */
public final class C7606t {

    /* renamed from: a */
    static final int f37511a = 8192;

    /* renamed from: b */
    static final int f37512b = 1024;

    /* renamed from: c */
    final byte[] f37513c;

    /* renamed from: d */
    int f37514d;

    /* renamed from: e */
    int f37515e;

    /* renamed from: f */
    boolean f37516f;

    /* renamed from: g */
    boolean f37517g;

    /* renamed from: h */
    C7606t f37518h;

    /* renamed from: i */
    C7606t f37519i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7606t() {
        this.f37513c = new byte[8192];
        this.f37517g = true;
        this.f37516f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7606t(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f37513c = bArr;
        this.f37514d = i;
        this.f37515e = i2;
        this.f37516f = z;
        this.f37517g = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C7606t m629a() {
        this.f37516f = true;
        return new C7606t(this.f37513c, this.f37514d, this.f37515e, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C7606t m625b() {
        return new C7606t((byte[]) this.f37513c.clone(), this.f37514d, this.f37515e, false, true);
    }

    @Nullable
    /* renamed from: c */
    public final C7606t m624c() {
        C7606t tVar = this.f37518h;
        if (tVar == this) {
            tVar = null;
        }
        C7606t tVar2 = this.f37519i;
        tVar2.f37518h = this.f37518h;
        this.f37518h.f37519i = tVar2;
        this.f37518h = null;
        this.f37519i = null;
        return tVar;
    }

    /* renamed from: a */
    public final C7606t m627a(C7606t tVar) {
        tVar.f37519i = this;
        tVar.f37518h = this.f37518h;
        this.f37518h.f37519i = tVar;
        this.f37518h = tVar;
        return tVar;
    }

    /* renamed from: a */
    public final C7606t m628a(int i) {
        C7606t tVar;
        if (i <= 0 || i > this.f37515e - this.f37514d) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            tVar = m629a();
        } else {
            tVar = SegmentPool.m622a();
            System.arraycopy(this.f37513c, this.f37514d, tVar.f37513c, 0, i);
        }
        tVar.f37515e = tVar.f37514d + i;
        this.f37514d += i;
        this.f37519i.m627a(tVar);
        return tVar;
    }

    /* renamed from: d */
    public final void m623d() {
        C7606t tVar = this.f37519i;
        if (tVar == this) {
            throw new IllegalStateException();
        } else if (tVar.f37517g) {
            int i = this.f37515e - this.f37514d;
            if (i <= (8192 - tVar.f37515e) + (tVar.f37516f ? 0 : tVar.f37514d)) {
                m626a(this.f37519i, i);
                m624c();
                SegmentPool.m621a(this);
            }
        }
    }

    /* renamed from: a */
    public final void m626a(C7606t tVar, int i) {
        if (tVar.f37517g) {
            int i2 = tVar.f37515e;
            if (i2 + i > 8192) {
                if (!tVar.f37516f) {
                    int i3 = tVar.f37514d;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = tVar.f37513c;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        tVar.f37515e -= tVar.f37514d;
                        tVar.f37514d = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f37513c, this.f37514d, tVar.f37513c, tVar.f37515e, i);
            tVar.f37515e += i;
            this.f37514d += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
