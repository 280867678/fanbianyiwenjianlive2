package a.d.a;

import a.d.a.e;

/* compiled from: ArrayRow.java */
/* loaded from: classes.dex */
public class b implements e.a {
    public boolean c;
    public final a d;

    /* renamed from: a */
    public h f793a = null;

    /* renamed from: b */
    public float f794b = 0.0f;
    public boolean e = false;

    public b(c cVar) {
        this.d = new a(this, cVar);
    }

    public b a(h hVar, h hVar2, h hVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f794b = i;
        }
        if (!z) {
            this.d.a(hVar, -1.0f);
            this.d.a(hVar2, 1.0f);
            this.d.a(hVar3, 1.0f);
        } else {
            this.d.a(hVar, 1.0f);
            this.d.a(hVar2, -1.0f);
            this.d.a(hVar3, -1.0f);
        }
        return this;
    }

    public b b(h hVar, h hVar2, h hVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f794b = i;
        }
        if (!z) {
            this.d.a(hVar, -1.0f);
            this.d.a(hVar2, 1.0f);
            this.d.a(hVar3, -1.0f);
        } else {
            this.d.a(hVar, 1.0f);
            this.d.a(hVar2, -1.0f);
            this.d.a(hVar3, 1.0f);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String sb;
        boolean z;
        if (this.f793a == null) {
            sb = b.a.a.a.a.a("", "0");
        } else {
            StringBuilder a2 = b.a.a.a.a.a("");
            a2.append(this.f793a);
            sb = a2.toString();
        }
        String a3 = b.a.a.a.a.a(sb, " = ");
        if (this.f794b != 0.0f) {
            StringBuilder a4 = b.a.a.a.a.a(a3);
            a4.append(this.f794b);
            a3 = a4.toString();
            z = true;
        } else {
            z = false;
        }
        int i = this.d.f791a;
        for (int i2 = 0; i2 < i; i2++) {
            h a5 = this.d.a(i2);
            if (a5 != null) {
                float b2 = this.d.b(i2);
                if (b2 != 0.0f) {
                    String hVar = a5.toString();
                    if (!z) {
                        if (b2 < 0.0f) {
                            a3 = b.a.a.a.a.a(a3, "- ");
                            b2 *= -1.0f;
                        }
                        a3 = b2 == 1.0f ? b.a.a.a.a.a(a3, hVar) : a3 + b2 + " " + hVar;
                        z = true;
                    } else if (b2 > 0.0f) {
                        a3 = b.a.a.a.a.a(a3, " + ");
                        if (b2 == 1.0f) {
                        }
                        z = true;
                    } else {
                        a3 = b.a.a.a.a.a(a3, " - ");
                        b2 *= -1.0f;
                        if (b2 == 1.0f) {
                        }
                        z = true;
                    }
                }
            }
        }
        return !z ? b.a.a.a.a.a(a3, "0.0") : a3;
    }

    public b a(e eVar, int i) {
        this.d.a(eVar.a(i, "ep"), 1.0f);
        this.d.a(eVar.a(i, "em"), -1.0f);
        return this;
    }

    public b b(h hVar, h hVar2, h hVar3, h hVar4, float f) {
        this.d.a(hVar3, 0.5f);
        this.d.a(hVar4, 0.5f);
        this.d.a(hVar, -0.5f);
        this.d.a(hVar2, -0.5f);
        this.f794b = -f;
        return this;
    }

    public b a(h hVar, h hVar2, h hVar3, h hVar4, float f) {
        this.d.a(hVar, -1.0f);
        this.d.a(hVar2, 1.0f);
        this.d.a(hVar3, f);
        this.d.a(hVar4, -f);
        return this;
    }

    public void b(h hVar) {
        h hVar2 = this.f793a;
        if (hVar2 != null) {
            this.d.a(hVar2, -1.0f);
            this.f793a = null;
        }
        float a2 = this.d.a(hVar, true) * (-1.0f);
        this.f793a = hVar;
        if (a2 == 1.0f) {
            return;
        }
        this.f794b /= a2;
        a aVar = this.d;
        int i = aVar.i;
        for (int i2 = 0; i != -1 && i2 < aVar.f791a; i2++) {
            float[] fArr = aVar.h;
            fArr[i] = fArr[i] / a2;
            i = aVar.g[i];
        }
    }

    public void a(e.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f793a = null;
            this.d.a();
            int i = 0;
            while (true) {
                a aVar2 = bVar.d;
                if (i >= aVar2.f791a) {
                    return;
                }
                this.d.a(aVar2.a(i), bVar.d.b(i), true);
                i++;
            }
        }
    }

    @Override // a.d.a.e.a
    public void a(h hVar) {
        int i = hVar.d;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.d.a(hVar, f);
    }
}
