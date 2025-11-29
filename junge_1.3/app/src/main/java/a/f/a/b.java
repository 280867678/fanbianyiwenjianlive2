package a.f.a;

import a.f.a.e;

/* loaded from: classes.dex */
public class b implements e.a {

    /* renamed from: c  reason: collision with root package name */
    public final a f616c;

    /* renamed from: a  reason: collision with root package name */
    public g f614a = null;

    /* renamed from: b  reason: collision with root package name */
    public float f615b = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    public boolean f617d = false;

    public b(c cVar) {
        this.f616c = new a(this, cVar);
    }

    @Override // a.f.a.e.a
    public void a(g gVar) {
        int i = gVar.f632c;
        float f2 = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f2 = 1000.0f;
            } else if (i == 3) {
                f2 = 1000000.0f;
            } else if (i == 4) {
                f2 = 1.0E9f;
            } else if (i == 5) {
                f2 = 1.0E12f;
            }
        }
        this.f616c.h(gVar, f2);
    }

    public b b(e eVar, int i) {
        this.f616c.h(eVar.k(i, "ep"), 1.0f);
        this.f616c.h(eVar.k(i, "em"), -1.0f);
        return this;
    }

    public b c(g gVar, g gVar2, g gVar3, g gVar4, float f2) {
        this.f616c.h(gVar, -1.0f);
        this.f616c.h(gVar2, 1.0f);
        this.f616c.h(gVar3, f2);
        this.f616c.h(gVar4, -f2);
        return this;
    }

    public b d(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f615b = i;
        }
        if (!z) {
            this.f616c.h(gVar, -1.0f);
            this.f616c.h(gVar2, 1.0f);
            this.f616c.h(gVar3, 1.0f);
        } else {
            this.f616c.h(gVar, 1.0f);
            this.f616c.h(gVar2, -1.0f);
            this.f616c.h(gVar3, -1.0f);
        }
        return this;
    }

    public b e(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f615b = i;
        }
        if (!z) {
            this.f616c.h(gVar, -1.0f);
            this.f616c.h(gVar2, 1.0f);
            this.f616c.h(gVar3, -1.0f);
        } else {
            this.f616c.h(gVar, 1.0f);
            this.f616c.h(gVar2, -1.0f);
            this.f616c.h(gVar3, 1.0f);
        }
        return this;
    }

    public b f(g gVar, g gVar2, g gVar3, g gVar4, float f2) {
        this.f616c.h(gVar3, 0.5f);
        this.f616c.h(gVar4, 0.5f);
        this.f616c.h(gVar, -0.5f);
        this.f616c.h(gVar2, -0.5f);
        this.f615b = -f2;
        return this;
    }

    public void g(g gVar) {
        g gVar2 = this.f614a;
        if (gVar2 != null) {
            this.f616c.h(gVar2, -1.0f);
            this.f614a = null;
        }
        float i = this.f616c.i(gVar, true) * (-1.0f);
        this.f614a = gVar;
        if (i != 1.0f) {
            this.f615b /= i;
            a aVar = this.f616c;
            int i2 = aVar.h;
            for (int i3 = 0; i2 != -1 && i3 < aVar.f607a; i3++) {
                float[] fArr = aVar.f613g;
                fArr[i2] = fArr[i2] / i;
                i2 = aVar.f612f[i2];
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r7 = this;
            a.f.a.g r0 = r7.f614a
            if (r0 != 0) goto L_0x0007
            java.lang.String r0 = "0"
            goto L_0x0016
        L_0x0007:
            java.lang.String r0 = ""
            java.lang.StringBuilder r0 = b.a.a.a.a.i(r0)
            a.f.a.g r1 = r7.f614a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x0016:
            java.lang.String r1 = " = "
            java.lang.String r0 = b.a.a.a.a.e(r0, r1)
            float r1 = r7.f615b
            r2 = 0
            r3 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x0033
            java.lang.StringBuilder r0 = b.a.a.a.a.i(r0)
            float r1 = r7.f615b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            goto L_0x0034
        L_0x0033:
            r1 = 0
        L_0x0034:
            a.f.a.a r4 = r7.f616c
            int r4 = r4.f607a
        L_0x0038:
            if (r3 >= r4) goto L_0x009a
            a.f.a.a r5 = r7.f616c
            a.f.a.g r5 = r5.e(r3)
            if (r5 != 0) goto L_0x0043
            goto L_0x0097
        L_0x0043:
            a.f.a.a r5 = r7.f616c
            float r5 = r5.f(r3)
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x004e
            goto L_0x0097
        L_0x004e:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x005d
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0077
            java.lang.StringBuilder r0 = b.a.a.a.a.i(r0)
            java.lang.String r1 = "- "
            goto L_0x006e
        L_0x005d:
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x0068
            java.lang.String r1 = " + "
            java.lang.String r0 = b.a.a.a.a.e(r0, r1)
            goto L_0x0077
        L_0x0068:
            java.lang.StringBuilder r0 = b.a.a.a.a.i(r0)
            java.lang.String r1 = " - "
        L_0x006e:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            float r5 = r5 * r6
        L_0x0077:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0083
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            goto L_0x0090
        L_0x0083:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " "
        L_0x0090:
            java.lang.String r5 = "null"
            java.lang.String r0 = b.a.a.a.a.g(r1, r0, r5)
            r1 = 1
        L_0x0097:
            int r3 = r3 + 1
            goto L_0x0038
        L_0x009a:
            if (r1 != 0) goto L_0x00a2
            java.lang.String r1 = "0.0"
            java.lang.String r0 = b.a.a.a.a.e(r0, r1)
        L_0x00a2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.b.toString():java.lang.String");
    }
}
