package a.f.a.h;

import a.f.a.e;
import a.f.a.h.c;
import com.junge.algorithmAide.db.DaoMaster;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d {
    public c[] A;
    public ArrayList<c> B;
    public a[] C;
    public int R;
    public int S;
    public int T;
    public int U;
    public Object X;

    /* renamed from: c  reason: collision with root package name */
    public k f669c;

    /* renamed from: d  reason: collision with root package name */
    public k f670d;
    public c z;

    /* renamed from: a  reason: collision with root package name */
    public int f667a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f668b = -1;

    /* renamed from: e  reason: collision with root package name */
    public int f671e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f672f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int[] f673g = new int[2];
    public int h = 0;
    public int i = 0;
    public float j = 1.0f;
    public int k = 0;
    public int l = 0;
    public float m = 1.0f;
    public int n = -1;
    public float o = 1.0f;
    public f p = null;
    public int[] q = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float r = 0.0f;
    public c s = new c(this, c.b.LEFT);
    public c t = new c(this, c.b.TOP);
    public c u = new c(this, c.b.RIGHT);
    public c v = new c(this, c.b.BOTTOM);
    public c w = new c(this, c.b.BASELINE);
    public c x = new c(this, c.b.CENTER_X);
    public c y = new c(this, c.b.CENTER_Y);
    public d D = null;
    public int E = 0;
    public int F = 0;
    public float G = 0.0f;
    public int H = -1;
    public int I = 0;
    public int J = 0;
    public int K = 0;
    public int L = 0;
    public int M = 0;
    public int N = 0;
    public int O = 0;
    public int P = 0;
    public int Q = 0;
    public float V = 0.5f;
    public float W = 0.5f;
    public int Y = 0;
    public String Z = null;
    public boolean a0 = false;
    public boolean b0 = false;
    public boolean c0 = false;
    public int d0 = 0;
    public int e0 = 0;
    public float[] f0 = {-1.0f, -1.0f};
    public d[] g0 = {null, null};
    public d[] h0 = {null, null};

    /* loaded from: classes.dex */
    public enum a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public d() {
        c cVar = new c(this, c.b.CENTER);
        this.z = cVar;
        this.A = new c[]{this.s, this.u, this.t, this.v, this.w, cVar};
        ArrayList<c> arrayList = new ArrayList<>();
        this.B = arrayList;
        a aVar = a.FIXED;
        this.C = new a[]{aVar, aVar};
        arrayList.add(this.s);
        this.B.add(this.t);
        this.B.add(this.u);
        this.B.add(this.v);
        this.B.add(this.x);
        this.B.add(this.y);
        this.B.add(this.z);
        this.B.add(this.w);
    }

    public void A(int i, int i2) {
        this.J = i;
        int i3 = i2 - i;
        this.F = i3;
        int i4 = this.S;
        if (i3 < i4) {
            this.F = i4;
        }
    }

    public void B(a aVar) {
        this.C[1] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            w(this.U);
        }
    }

    public void C(int i) {
        this.E = i;
        int i2 = this.R;
        if (i < i2) {
            this.E = i2;
        }
    }

    public void D() {
        int i = this.I;
        int i2 = this.J;
        this.M = i;
        this.N = i2;
    }

    public void E(e eVar) {
        int i;
        int i2;
        int o = eVar.o(this.s);
        int o2 = eVar.o(this.t);
        int o3 = eVar.o(this.u);
        int o4 = eVar.o(this.v);
        int i3 = o4 - o2;
        if (o3 - o < 0 || i3 < 0 || o == Integer.MIN_VALUE || o == Integer.MAX_VALUE || o2 == Integer.MIN_VALUE || o2 == Integer.MAX_VALUE || o3 == Integer.MIN_VALUE || o3 == Integer.MAX_VALUE || o4 == Integer.MIN_VALUE || o4 == Integer.MAX_VALUE) {
            o4 = 0;
            o = 0;
            o2 = 0;
            o3 = 0;
        }
        int i4 = o3 - o;
        int i5 = o4 - o2;
        this.I = o;
        this.J = o2;
        if (this.Y == 8) {
            this.E = 0;
            this.F = 0;
            return;
        }
        a[] aVarArr = this.C;
        a aVar = aVarArr[0];
        a aVar2 = a.FIXED;
        if (aVar == aVar2 && i4 < (i2 = this.E)) {
            i4 = i2;
        }
        if (aVarArr[1] == aVar2 && i5 < (i = this.F)) {
            i5 = i;
        }
        this.E = i4;
        this.F = i5;
        int i6 = this.S;
        if (i5 < i6) {
            this.F = i6;
        }
        int i7 = this.R;
        if (i4 < i7) {
            this.E = i7;
        }
        this.b0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0334 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(a.f.a.e r42) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.h.d.a(a.f.a.e):void");
    }

    public boolean b() {
        return this.Y != 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01d2, code lost:
        if (r9 != false) goto L_0x01df;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01dd, code lost:
        if (r9 != false) goto L_0x01df;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01df, code lost:
        r7.h(r4, 1, k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01e8, code lost:
        r7.f688d = r4;
        r7.f689e = r1;
        r4.f693a.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
        if (r9 != false) goto L_0x010f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a1, code lost:
        if (r9 != false) goto L_0x010f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a5, code lost:
        r6.f688d = r3;
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00fe, code lost:
        if (r9 != false) goto L_0x010f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x010d, code lost:
        if (r9 != false) goto L_0x010f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x010f, code lost:
        r6.h(r3, 1, l());
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0118, code lost:
        r2 = n();
        r6.f688d = r3;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x011f, code lost:
        r6.f689e = r2;
        r3.f693a.add(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r18) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.h.d.c(int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x019a, code lost:
        if (r25 != false) goto L_0x01a3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a1, code lost:
        if (r25 != false) goto L_0x01a3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01a3, code lost:
        r24.f(r27, r3, 0, 5);
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0293 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(a.f.a.e r24, boolean r25, a.f.a.g r26, a.f.a.g r27, a.f.a.h.d.a r28, boolean r29, a.f.a.h.c r30, a.f.a.h.c r31, int r32, int r33, int r34, int r35, float r36, boolean r37, boolean r38, int r39, int r40, int r41, float r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.h.d.d(a.f.a.e, boolean, a.f.a.g, a.f.a.g, a.f.a.h.d$a, boolean, a.f.a.h.c, a.f.a.h.c, int, int, int, int, float, boolean, boolean, int, int, int, float, boolean):void");
    }

    public void e(e eVar) {
        eVar.l(this.s);
        eVar.l(this.t);
        eVar.l(this.u);
        eVar.l(this.v);
        if (this.Q > 0) {
            eVar.l(this.w);
        }
    }

    public c f(c.b bVar) {
        switch (bVar.ordinal()) {
            case 0:
                return null;
            case DaoMaster.SCHEMA_VERSION /* 1 */:
                return this.s;
            case 2:
                return this.t;
            case 3:
                return this.u;
            case 4:
                return this.v;
            case 5:
                return this.w;
            case 6:
                return this.z;
            case 7:
                return this.x;
            case 8:
                return this.y;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public a g(int i) {
        if (i == 0) {
            return i();
        }
        if (i == 1) {
            return m();
        }
        return null;
    }

    public int h() {
        if (this.Y == 8) {
            return 0;
        }
        return this.F;
    }

    public a i() {
        return this.C[0];
    }

    public int j(int i) {
        if (i == 0) {
            return n();
        }
        if (i == 1) {
            return h();
        }
        return 0;
    }

    public k k() {
        if (this.f670d == null) {
            this.f670d = new k();
        }
        return this.f670d;
    }

    public k l() {
        if (this.f669c == null) {
            this.f669c = new k();
        }
        return this.f669c;
    }

    public a m() {
        return this.C[1];
    }

    public int n() {
        if (this.Y == 8) {
            return 0;
        }
        return this.E;
    }

    public void o(c.b bVar, d dVar, c.b bVar2, int i, int i2) {
        f(bVar).a(dVar.f(bVar2), i, i2, c.a.STRONG, 0, true);
    }

    public final boolean p(int i) {
        int i2 = i * 2;
        c[] cVarArr = this.A;
        if (!(cVarArr[i2].f653d == null || cVarArr[i2].f653d.f653d == cVarArr[i2])) {
            int i3 = i2 + 1;
            if (cVarArr[i3].f653d != null && cVarArr[i3].f653d.f653d == cVarArr[i3]) {
                return true;
            }
        }
        return false;
    }

    public boolean q() {
        return this.s.f650a.f694b == 1 && this.u.f650a.f694b == 1 && this.t.f650a.f694b == 1 && this.v.f650a.f694b == 1;
    }

    public void r() {
        this.s.d();
        this.t.d();
        this.u.d();
        this.v.d();
        this.w.d();
        this.x.d();
        this.y.d();
        this.z.d();
        this.D = null;
        this.r = 0.0f;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = -1;
        this.I = 0;
        this.J = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0.5f;
        this.W = 0.5f;
        a[] aVarArr = this.C;
        a aVar = a.FIXED;
        aVarArr[0] = aVar;
        aVarArr[1] = aVar;
        this.X = null;
        this.Y = 0;
        this.d0 = 0;
        this.e0 = 0;
        float[] fArr = this.f0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f667a = -1;
        this.f668b = -1;
        int[] iArr = this.q;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f671e = 0;
        this.f672f = 0;
        this.j = 1.0f;
        this.m = 1.0f;
        this.i = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.h = 0;
        this.k = 0;
        this.n = -1;
        this.o = 1.0f;
        k kVar = this.f669c;
        if (kVar != null) {
            kVar.f694b = 0;
            kVar.f693a.clear();
            kVar.f692c = 0.0f;
        }
        k kVar2 = this.f670d;
        if (kVar2 != null) {
            kVar2.f694b = 0;
            kVar2.f693a.clear();
            kVar2.f692c = 0.0f;
        }
        this.p = null;
        this.a0 = false;
        this.b0 = false;
        this.c0 = false;
    }

    public void s() {
        for (int i = 0; i < 6; i++) {
            this.A[i].f650a.i();
        }
    }

    public void t(a.f.a.c cVar) {
        this.s.e();
        this.t.e();
        this.u.e();
        this.v.e();
        this.w.e();
        this.z.e();
        this.x.e();
        this.y.e();
    }

    public String toString() {
        String str = "";
        StringBuilder i = b.a.a.a.a.i(str);
        if (this.Z != null) {
            str = b.a.a.a.a.g(b.a.a.a.a.i("id: "), this.Z, " ");
        }
        i.append(str);
        i.append("(");
        i.append(this.I);
        i.append(", ");
        i.append(this.J);
        i.append(") - (");
        i.append(this.E);
        i.append(" x ");
        i.append(this.F);
        i.append(") wrap: (");
        i.append(this.T);
        i.append(" x ");
        i.append(this.U);
        i.append(")");
        return i.toString();
    }

    public void u() {
    }

    public void v(int i, int i2, int i3) {
        if (i3 == 0) {
            this.I = i;
            int i4 = i2 - i;
            this.E = i4;
            int i5 = this.R;
            if (i4 < i5) {
                this.E = i5;
            }
        } else if (i3 == 1) {
            this.J = i;
            int i6 = i2 - i;
            this.F = i6;
            int i7 = this.S;
            if (i6 < i7) {
                this.F = i7;
            }
        }
        this.b0 = true;
    }

    public void w(int i) {
        this.F = i;
        int i2 = this.S;
        if (i < i2) {
            this.F = i2;
        }
    }

    public void x(int i, int i2) {
        this.I = i;
        int i3 = i2 - i;
        this.E = i3;
        int i4 = this.R;
        if (i3 < i4) {
            this.E = i4;
        }
    }

    public void y(a aVar) {
        this.C[0] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            C(this.T);
        }
    }

    public void z(int i, int i2) {
        this.O = i;
        this.P = i2;
    }
}
