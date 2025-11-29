package a.d.a.i;

import a.d.a.h;

/* compiled from: ConstraintAnchor.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b */
    public final d f807b;
    public final EnumC0004c c;
    public c d;
    public a.d.a.h i;

    /* renamed from: a */
    public j f806a = new j(this);
    public int e = 0;
    public int f = -1;
    public b g = b.NONE;
    public int h = 0;

    /* compiled from: ConstraintAnchor.java */
    /* loaded from: classes.dex */
    public enum a {
        RELAXED,
        STRICT
    }

    /* compiled from: ConstraintAnchor.java */
    /* loaded from: classes.dex */
    public enum b {
        NONE,
        STRONG,
        WEAK
    }

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: a.d.a.i.c$c */
    /* loaded from: classes.dex */
    public enum EnumC0004c {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public c(d dVar, EnumC0004c enumC0004c) {
        a aVar = a.RELAXED;
        this.f807b = dVar;
        this.c = enumC0004c;
    }

    public int a() {
        return this.h;
    }

    public int b() {
        c cVar;
        if (this.f807b.Y == 8) {
            return 0;
        }
        int i = this.f;
        return (i <= -1 || (cVar = this.d) == null || cVar.f807b.Y != 8) ? this.e : i;
    }

    public b c() {
        return this.g;
    }

    public boolean d() {
        return this.d != null;
    }

    public void e() {
        this.d = null;
        this.e = 0;
        this.f = -1;
        this.g = b.STRONG;
        this.h = 0;
        a aVar = a.RELAXED;
        this.f806a.e();
    }

    public void f() {
        a.d.a.h hVar = this.i;
        if (hVar == null) {
            this.i = new a.d.a.h(h.a.UNRESTRICTED);
        } else {
            hVar.a();
        }
    }

    public String toString() {
        return this.f807b.Z + ":" + this.c.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        if (r4.f807b.i() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006b, code lost:
        if (r10 != a.d.a.i.c.EnumC0004c.CENTER_Y) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0088, code lost:
        if (r10 != a.d.a.i.c.EnumC0004c.CENTER_X) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(c cVar, int i, int i2, b bVar, int i3, boolean z) {
        boolean z2;
        if (cVar == null) {
            this.d = null;
            this.e = 0;
            this.f = -1;
            this.g = b.NONE;
            this.h = 2;
            return true;
        }
        if (!z) {
            EnumC0004c enumC0004c = cVar.c;
            EnumC0004c enumC0004c2 = this.c;
            if (enumC0004c == enumC0004c2) {
                if (enumC0004c2 == EnumC0004c.BASELINE) {
                    if (cVar.f807b.i()) {
                    }
                    z2 = false;
                }
                z2 = true;
            } else {
                switch (enumC0004c2.ordinal()) {
                    case 0:
                    case 5:
                    case 7:
                    case 8:
                        z2 = false;
                        break;
                    case 1:
                    case 3:
                        z2 = enumC0004c == EnumC0004c.LEFT || enumC0004c == EnumC0004c.RIGHT;
                        if (cVar.f807b instanceof g) {
                            if (!z2) {
                                break;
                            }
                            z2 = true;
                            break;
                        }
                        break;
                    case 2:
                    case 4:
                        z2 = enumC0004c == EnumC0004c.TOP || enumC0004c == EnumC0004c.BOTTOM;
                        if (cVar.f807b instanceof g) {
                            if (!z2) {
                                break;
                            }
                            z2 = true;
                            break;
                        }
                        break;
                    case 6:
                        z2 = (enumC0004c == EnumC0004c.BASELINE || enumC0004c == EnumC0004c.CENTER_X || enumC0004c == EnumC0004c.CENTER_Y) ? false : true;
                        break;
                    default:
                        throw new AssertionError(this.c.name());
                }
            }
            if (!z2) {
                return false;
            }
        }
        this.d = cVar;
        if (i > 0) {
            this.e = i;
        } else {
            this.e = 0;
        }
        this.f = i2;
        this.g = bVar;
        this.h = i3;
        return true;
    }
}
