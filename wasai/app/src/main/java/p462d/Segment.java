package p462d;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.o */
/* loaded from: classes2.dex */
public final class Segment {

    /* renamed from: a */
    final byte[] f26258a;

    /* renamed from: b */
    int f26259b;

    /* renamed from: c */
    int f26260c;

    /* renamed from: d */
    boolean f26261d;

    /* renamed from: e */
    boolean f26262e;

    /* renamed from: f */
    Segment f26263f;

    /* renamed from: g */
    Segment f26264g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Segment() {
        this.f26258a = new byte[8192];
        this.f26262e = true;
        this.f26261d = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Segment(Segment oVar) {
        this(oVar.f26258a, oVar.f26259b, oVar.f26260c);
        oVar.f26261d = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Segment(byte[] bArr, int i, int i2) {
        this.f26258a = bArr;
        this.f26259b = i;
        this.f26260c = i2;
        this.f26262e = false;
        this.f26261d = true;
    }

    @Nullable
    /* renamed from: a */
    public Segment m206a() {
        Segment oVar = this.f26263f;
        if (oVar == this) {
            oVar = null;
        }
        Segment oVar2 = this.f26264g;
        oVar2.f26263f = this.f26263f;
        this.f26263f.f26264g = oVar2;
        this.f26263f = null;
        this.f26264g = null;
        return oVar;
    }

    /* renamed from: a */
    public Segment m204a(Segment oVar) {
        oVar.f26264g = this;
        oVar.f26263f = this.f26263f;
        this.f26263f.f26264g = oVar;
        this.f26263f = oVar;
        return oVar;
    }

    /* renamed from: a */
    public Segment m205a(int i) {
        Segment oVar;
        if (i <= 0 || i > this.f26260c - this.f26259b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            oVar = new Segment(this);
        } else {
            oVar = SegmentPool.m201a();
            System.arraycopy(this.f26258a, this.f26259b, oVar.f26258a, 0, i);
        }
        oVar.f26260c = oVar.f26259b + i;
        this.f26259b += i;
        this.f26264g.m204a(oVar);
        return oVar;
    }

    /* renamed from: b */
    public void m202b() {
        Segment oVar = this.f26264g;
        if (oVar == this) {
            throw new IllegalStateException();
        } else if (oVar.f26262e) {
            int i = this.f26260c - this.f26259b;
            if (i <= (8192 - oVar.f26260c) + (oVar.f26261d ? 0 : oVar.f26259b)) {
                m203a(this.f26264g, i);
                m206a();
                SegmentPool.m200a(this);
            }
        }
    }

    /* renamed from: a */
    public void m203a(Segment oVar, int i) {
        if (oVar.f26262e) {
            int i2 = oVar.f26260c;
            if (i2 + i > 8192) {
                if (!oVar.f26261d) {
                    int i3 = oVar.f26259b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = oVar.f26258a;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        oVar.f26260c -= oVar.f26259b;
                        oVar.f26259b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f26258a, this.f26259b, oVar.f26258a, oVar.f26260c, i);
            oVar.f26260c += i;
            this.f26259b += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
