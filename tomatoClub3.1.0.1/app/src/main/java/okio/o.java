package okio;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Segment.java */
/* loaded from: classes2.dex */
public final class o {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    o f;
    o g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public o a(o oVar) {
        oVar.g = this;
        oVar.f = this.f;
        this.f.g = oVar;
        this.f = oVar;
        return oVar;
    }

    public o b() {
        o oVar = this.f;
        if (oVar == this) {
            oVar = null;
        }
        o oVar2 = this.g;
        oVar2.f = this.f;
        this.f.g = oVar2;
        this.f = null;
        this.g = null;
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o c() {
        this.d = true;
        return new o(this.a, this.b, this.c, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o d() {
        return new o((byte[]) this.a.clone(), this.b, this.c, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public o a(int i) {
        o oVar;
        if (i <= 0 || i > this.c - this.b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            oVar = c();
        } else {
            oVar = p.a();
            System.arraycopy(this.a, this.b, oVar.a, 0, i);
        }
        oVar.c = oVar.b + i;
        this.b += i;
        this.g.a(oVar);
        return oVar;
    }

    public void a() {
        o oVar = this.g;
        if (oVar == this) {
            throw new IllegalStateException();
        } else if (oVar.e) {
            int i = this.c - this.b;
            if (i <= (8192 - oVar.c) + (oVar.d ? 0 : oVar.b)) {
                a(this.g, i);
                b();
                p.a(this);
            }
        }
    }

    public void a(o oVar, int i) {
        if (oVar.e) {
            int i2 = oVar.c;
            if (i2 + i > 8192) {
                if (!oVar.d) {
                    int i3 = oVar.b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = oVar.a;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        oVar.c -= oVar.b;
                        oVar.b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.a, this.b, oVar.a, oVar.c, i);
            oVar.c += i;
            this.b += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
