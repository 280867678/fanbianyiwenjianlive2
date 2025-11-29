package a.f.a.h;

import a.f.a.g;

/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    public final d f651b;

    /* renamed from: c  reason: collision with root package name */
    public final b f652c;

    /* renamed from: d  reason: collision with root package name */
    public c f653d;
    public g i;

    /* renamed from: a  reason: collision with root package name */
    public j f650a = new j(this);

    /* renamed from: e  reason: collision with root package name */
    public int f654e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f655f = -1;

    /* renamed from: g  reason: collision with root package name */
    public a f656g = a.NONE;
    public int h = 0;

    /* loaded from: classes.dex */
    public enum a {
        NONE,
        STRONG,
        WEAK
    }

    /* loaded from: classes.dex */
    public enum b {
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

    public c(d dVar, b bVar) {
        this.f651b = dVar;
        this.f652c = bVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
        if ((r6.f651b.Q > 0) == false) goto L_0x0056;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
        if (r4 != r12) goto L_0x0054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006c, code lost:
        if (r4 != r12) goto L_0x0056;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0085, code lost:
        if (r4 != r2) goto L_0x0056;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(a.f.a.h.c r7, int r8, int r9, a.f.a.h.c.a r10, int r11, boolean r12) {
        /*
            r6 = this;
            r0 = 0
            r1 = 1
            if (r7 != 0) goto L_0x0014
            r7 = 0
            r6.f653d = r7
            r6.f654e = r0
            r7 = -1
            r6.f655f = r7
            a.f.a.h.c$a r7 = a.f.a.h.c.a.NONE
            r6.f656g = r7
            r7 = 2
            r6.h = r7
            return r1
        L_0x0014:
            if (r12 != 0) goto L_0x008b
            a.f.a.h.c$b r12 = a.f.a.h.c.b.CENTER_Y
            a.f.a.h.c$b r2 = a.f.a.h.c.b.CENTER_X
            a.f.a.h.c$b r3 = a.f.a.h.c.b.BASELINE
            a.f.a.h.c$b r4 = r7.f652c
            a.f.a.h.c$b r5 = r6.f652c
            if (r4 != r5) goto L_0x003b
            if (r5 != r3) goto L_0x0054
            a.f.a.h.d r12 = r7.f651b
            int r12 = r12.Q
            if (r12 <= 0) goto L_0x002c
            r12 = 1
            goto L_0x002d
        L_0x002c:
            r12 = 0
        L_0x002d:
            if (r12 == 0) goto L_0x0056
            a.f.a.h.d r12 = r6.f651b
            int r12 = r12.Q
            if (r12 <= 0) goto L_0x0037
            r12 = 1
            goto L_0x0038
        L_0x0037:
            r12 = 0
        L_0x0038:
            if (r12 != 0) goto L_0x0054
            goto L_0x0056
        L_0x003b:
            int r5 = r5.ordinal()
            switch(r5) {
                case 0: goto L_0x0056;
                case 1: goto L_0x0071;
                case 2: goto L_0x0058;
                case 3: goto L_0x0071;
                case 4: goto L_0x0058;
                case 5: goto L_0x0056;
                case 6: goto L_0x004e;
                case 7: goto L_0x0056;
                case 8: goto L_0x0056;
                default: goto L_0x0042;
            }
        L_0x0042:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            a.f.a.h.c$b r8 = r6.f652c
            java.lang.String r8 = r8.name()
            r7.<init>(r8)
            throw r7
        L_0x004e:
            if (r4 == r3) goto L_0x0056
            if (r4 == r2) goto L_0x0056
            if (r4 == r12) goto L_0x0056
        L_0x0054:
            r12 = 1
            goto L_0x0088
        L_0x0056:
            r12 = 0
            goto L_0x0088
        L_0x0058:
            a.f.a.h.c$b r2 = a.f.a.h.c.b.TOP
            if (r4 == r2) goto L_0x0063
            a.f.a.h.c$b r2 = a.f.a.h.c.b.BOTTOM
            if (r4 != r2) goto L_0x0061
            goto L_0x0063
        L_0x0061:
            r2 = 0
            goto L_0x0064
        L_0x0063:
            r2 = 1
        L_0x0064:
            a.f.a.h.d r3 = r7.f651b
            boolean r3 = r3 instanceof a.f.a.h.g
            if (r3 == 0) goto L_0x006f
            if (r2 != 0) goto L_0x0054
            if (r4 != r12) goto L_0x0056
            goto L_0x0054
        L_0x006f:
            r12 = r2
            goto L_0x0088
        L_0x0071:
            a.f.a.h.c$b r12 = a.f.a.h.c.b.LEFT
            if (r4 == r12) goto L_0x007c
            a.f.a.h.c$b r12 = a.f.a.h.c.b.RIGHT
            if (r4 != r12) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r12 = 0
            goto L_0x007d
        L_0x007c:
            r12 = 1
        L_0x007d:
            a.f.a.h.d r3 = r7.f651b
            boolean r3 = r3 instanceof a.f.a.h.g
            if (r3 == 0) goto L_0x0088
            if (r12 != 0) goto L_0x0054
            if (r4 != r2) goto L_0x0056
            goto L_0x0054
        L_0x0088:
            if (r12 != 0) goto L_0x008b
            return r0
        L_0x008b:
            r6.f653d = r7
            if (r8 <= 0) goto L_0x0092
            r6.f654e = r8
            goto L_0x0094
        L_0x0092:
            r6.f654e = r0
        L_0x0094:
            r6.f655f = r9
            r6.f656g = r10
            r6.h = r11
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.h.c.a(a.f.a.h.c, int, int, a.f.a.h.c$a, int, boolean):boolean");
    }

    public int b() {
        c cVar;
        if (this.f651b.Y == 8) {
            return 0;
        }
        int i = this.f655f;
        return (i <= -1 || (cVar = this.f653d) == null || cVar.f651b.Y != 8) ? this.f654e : i;
    }

    public boolean c() {
        return this.f653d != null;
    }

    public void d() {
        this.f653d = null;
        this.f654e = 0;
        this.f655f = -1;
        this.f656g = a.STRONG;
        this.h = 0;
        this.f650a.i();
    }

    public void e() {
        g gVar = this.i;
        if (gVar == null) {
            this.i = new g(g.a.UNRESTRICTED);
        } else {
            gVar.c();
        }
    }

    public String toString() {
        return this.f651b.Z + ":" + this.f652c.toString();
    }
}
