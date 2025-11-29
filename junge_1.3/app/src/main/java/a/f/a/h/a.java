package a.f.a.h;

import a.f.a.b;
import a.f.a.e;
import a.f.a.g;
import a.f.a.h.d;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a extends h {
    public int k0 = 0;
    public ArrayList<j> l0 = new ArrayList<>(4);
    public boolean m0 = true;

    @Override // a.f.a.h.d
    public void a(e eVar) {
        Object[] objArr;
        boolean z;
        c cVar;
        g gVar;
        int i;
        int i2;
        d.a aVar = d.a.MATCH_CONSTRAINT;
        d.a aVar2 = d.a.WRAP_CONTENT;
        c[] cVarArr = this.A;
        cVarArr[0] = this.s;
        cVarArr[2] = this.t;
        cVarArr[1] = this.u;
        cVarArr[3] = this.v;
        int i3 = 0;
        while (true) {
            objArr = this.A;
            if (i3 >= objArr.length) {
                break;
            }
            objArr[i3].i = eVar.l(objArr[i3]);
            i3++;
        }
        int i4 = this.k0;
        if (i4 >= 0 && i4 < 4) {
            c cVar2 = objArr[i4];
            for (int i5 = 0; i5 < this.j0; i5++) {
                d dVar = this.i0[i5];
                if ((this.m0 || dVar.b()) && ((((i = this.k0) == 0 || i == 1) && dVar.i() == aVar) || (((i2 = this.k0) == 2 || i2 == 3) && dVar.m() == aVar))) {
                    z = true;
                    break;
                }
            }
            z = false;
            int i6 = this.k0;
            if (i6 == 0 || i6 == 1 ? this.D.i() == aVar2 : this.D.m() == aVar2) {
                z = false;
            }
            for (int i7 = 0; i7 < this.j0; i7++) {
                d dVar2 = this.i0[i7];
                if (this.m0 || dVar2.b()) {
                    g l = eVar.l(dVar2.A[this.k0]);
                    c[] cVarArr2 = dVar2.A;
                    int i8 = this.k0;
                    cVarArr2[i8].i = l;
                    if (i8 == 0 || i8 == 2) {
                        g gVar2 = cVar2.i;
                        b m = eVar.m();
                        g n = eVar.n();
                        n.f632c = 0;
                        m.e(gVar2, l, n, 0);
                        if (z) {
                            m.f616c.h(eVar.k(1, null), (int) (m.f616c.c(n) * (-1.0f)));
                        }
                        eVar.c(m);
                    } else {
                        g gVar3 = cVar2.i;
                        b m2 = eVar.m();
                        g n2 = eVar.n();
                        n2.f632c = 0;
                        m2.d(gVar3, l, n2, 0);
                        if (z) {
                            m2.f616c.h(eVar.k(1, null), (int) (m2.f616c.c(n2) * (-1.0f)));
                        }
                        eVar.c(m2);
                    }
                }
            }
            int i9 = this.k0;
            if (i9 == 0) {
                eVar.d(this.u.i, this.s.i, 0, 6);
                if (!z) {
                    gVar = this.s.i;
                    cVar = this.D.u;
                } else {
                    return;
                }
            } else if (i9 == 1) {
                eVar.d(this.s.i, this.u.i, 0, 6);
                if (!z) {
                    gVar = this.s.i;
                    cVar = this.D.s;
                } else {
                    return;
                }
            } else if (i9 == 2) {
                eVar.d(this.v.i, this.t.i, 0, 6);
                if (!z) {
                    gVar = this.t.i;
                    cVar = this.D.v;
                } else {
                    return;
                }
            } else if (i9 == 3) {
                eVar.d(this.t.i, this.v.i, 0, 6);
                if (!z) {
                    gVar = this.t.i;
                    cVar = this.D.t;
                } else {
                    return;
                }
            } else {
                return;
            }
            eVar.d(gVar, cVar.i, 0, 5);
        }
    }

    @Override // a.f.a.h.d
    public boolean b() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b A[SYNTHETIC] */
    @Override // a.f.a.h.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r8) {
        /*
            r7 = this;
            a.f.a.h.d r8 = r7.D
            if (r8 != 0) goto L_0x0005
            return
        L_0x0005:
            a.f.a.h.e r8 = (a.f.a.h.e) r8
            r0 = 2
            boolean r8 = r8.I(r0)
            if (r8 != 0) goto L_0x000f
            return
        L_0x000f:
            int r8 = r7.k0
            r1 = 3
            r2 = 1
            if (r8 == 0) goto L_0x0027
            if (r8 == r2) goto L_0x0024
            if (r8 == r0) goto L_0x0021
            if (r8 == r1) goto L_0x001c
            return
        L_0x001c:
            a.f.a.h.c r3 = r7.v
        L_0x001e:
            a.f.a.h.j r3 = r3.f650a
            goto L_0x002a
        L_0x0021:
            a.f.a.h.c r3 = r7.t
            goto L_0x001e
        L_0x0024:
            a.f.a.h.c r3 = r7.u
            goto L_0x001e
        L_0x0027:
            a.f.a.h.c r3 = r7.s
            goto L_0x001e
        L_0x002a:
            r4 = 5
            r3.h = r4
            r4 = 0
            r5 = 0
            if (r8 == 0) goto L_0x003e
            if (r8 != r2) goto L_0x0034
            goto L_0x003e
        L_0x0034:
            a.f.a.h.c r8 = r7.s
            a.f.a.h.j r8 = r8.f650a
            r8.j(r5, r4)
            a.f.a.h.c r8 = r7.u
            goto L_0x0047
        L_0x003e:
            a.f.a.h.c r8 = r7.t
            a.f.a.h.j r8 = r8.f650a
            r8.j(r5, r4)
            a.f.a.h.c r8 = r7.v
        L_0x0047:
            a.f.a.h.j r8 = r8.f650a
            r8.j(r5, r4)
            java.util.ArrayList<a.f.a.h.j> r8 = r7.l0
            r8.clear()
            r8 = 0
        L_0x0052:
            int r4 = r7.j0
            if (r8 >= r4) goto L_0x008e
            a.f.a.h.d[] r4 = r7.i0
            r4 = r4[r8]
            boolean r6 = r7.m0
            if (r6 != 0) goto L_0x0065
            boolean r6 = r4.b()
            if (r6 != 0) goto L_0x0065
            goto L_0x008b
        L_0x0065:
            int r6 = r7.k0
            if (r6 == 0) goto L_0x007c
            if (r6 == r2) goto L_0x0079
            if (r6 == r0) goto L_0x0076
            if (r6 == r1) goto L_0x0071
            r4 = r5
            goto L_0x007f
        L_0x0071:
            a.f.a.h.c r4 = r4.v
        L_0x0073:
            a.f.a.h.j r4 = r4.f650a
            goto L_0x007f
        L_0x0076:
            a.f.a.h.c r4 = r4.t
            goto L_0x0073
        L_0x0079:
            a.f.a.h.c r4 = r4.u
            goto L_0x0073
        L_0x007c:
            a.f.a.h.c r4 = r4.s
            goto L_0x0073
        L_0x007f:
            if (r4 == 0) goto L_0x008b
            java.util.ArrayList<a.f.a.h.j> r6 = r7.l0
            r6.add(r4)
            java.util.HashSet<a.f.a.h.l> r4 = r4.f693a
            r4.add(r3)
        L_0x008b:
            int r8 = r8 + 1
            goto L_0x0052
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.h.a.c(int):void");
    }

    @Override // a.f.a.h.d
    public void s() {
        super.s();
        this.l0.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    @Override // a.f.a.h.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u() {
        /*
            r11 = this;
            int r0 = r11.k0
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L_0x0020
            if (r0 == r4) goto L_0x001a
            if (r0 == r3) goto L_0x0015
            if (r0 == r2) goto L_0x0012
            return
        L_0x0012:
            a.f.a.h.c r0 = r11.v
            goto L_0x001c
        L_0x0015:
            a.f.a.h.c r0 = r11.t
        L_0x0017:
            a.f.a.h.j r0 = r0.f650a
            goto L_0x0023
        L_0x001a:
            a.f.a.h.c r0 = r11.u
        L_0x001c:
            a.f.a.h.j r0 = r0.f650a
            r1 = 0
            goto L_0x0023
        L_0x0020:
            a.f.a.h.c r0 = r11.s
            goto L_0x0017
        L_0x0023:
            java.util.ArrayList<a.f.a.h.j> r5 = r11.l0
            int r5 = r5.size()
            r6 = 0
            r7 = 0
        L_0x002b:
            if (r7 >= r5) goto L_0x0055
            java.util.ArrayList<a.f.a.h.j> r8 = r11.l0
            java.lang.Object r8 = r8.get(r7)
            a.f.a.h.j r8 = (a.f.a.h.j) r8
            int r9 = r8.f694b
            if (r9 == r4) goto L_0x003a
            return
        L_0x003a:
            int r9 = r11.k0
            if (r9 == 0) goto L_0x0048
            if (r9 != r3) goto L_0x0041
            goto L_0x0048
        L_0x0041:
            float r9 = r8.f691g
            int r10 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r10 <= 0) goto L_0x0052
            goto L_0x004e
        L_0x0048:
            float r9 = r8.f691g
            int r10 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r10 >= 0) goto L_0x0052
        L_0x004e:
            a.f.a.h.j r1 = r8.f690f
            r6 = r1
            r1 = r9
        L_0x0052:
            int r7 = r7 + 1
            goto L_0x002b
        L_0x0055:
            r0.f690f = r6
            r0.f691g = r1
            r0.a()
            int r0 = r11.k0
            if (r0 == 0) goto L_0x0070
            if (r0 == r4) goto L_0x006d
            if (r0 == r3) goto L_0x006a
            if (r0 == r2) goto L_0x0067
            return
        L_0x0067:
            a.f.a.h.c r0 = r11.t
            goto L_0x0072
        L_0x006a:
            a.f.a.h.c r0 = r11.v
            goto L_0x0072
        L_0x006d:
            a.f.a.h.c r0 = r11.s
            goto L_0x0072
        L_0x0070:
            a.f.a.h.c r0 = r11.u
        L_0x0072:
            a.f.a.h.j r0 = r0.f650a
            r0.j(r6, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.h.a.u():void");
    }
}
