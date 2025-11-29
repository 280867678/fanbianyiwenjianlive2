package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.CstInsn;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.TypedConstant;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;

/* renamed from: com.android.dx.ssa.SCCP */
/* loaded from: classes.dex */
public class SCCP {

    /* renamed from: a */
    public final SsaMethod f11008a;

    /* renamed from: b */
    public final int f11009b;

    /* renamed from: c */
    public final int[] f11010c;

    /* renamed from: d */
    public final Constant[] f11011d;

    /* renamed from: g */
    public final BitSet f11014g;

    /* renamed from: e */
    public final ArrayList<SsaBasicBlock> f11012e = new ArrayList<>();

    /* renamed from: f */
    public final ArrayList<SsaBasicBlock> f11013f = new ArrayList<>();

    /* renamed from: h */
    public final ArrayList<SsaInsn> f11015h = new ArrayList<>();

    /* renamed from: i */
    public final ArrayList<SsaInsn> f11016i = new ArrayList<>();

    /* renamed from: j */
    public final ArrayList<SsaInsn> f11017j = new ArrayList<>();

    public SCCP(SsaMethod ssaMethod) {
        this.f11008a = ssaMethod;
        this.f11009b = ssaMethod.m33483i();
        int i = this.f11009b;
        this.f11010c = new int[i];
        this.f11011d = new Constant[i];
        this.f11014g = new BitSet(ssaMethod.m33492c().size());
        for (int i2 = 0; i2 < this.f11009b; i2++) {
            this.f11010c[i2] = 0;
            this.f11011d[i2] = null;
        }
    }

    /* renamed from: a */
    public static void m33597a(SsaMethod ssaMethod) {
        new SCCP(ssaMethod).m33593c();
    }

    /* renamed from: b */
    public final void m33595b(SsaBasicBlock ssaBasicBlock) {
        Iterator<SsaInsn> it = ssaBasicBlock.m33567d().iterator();
        while (it.hasNext()) {
            SsaInsn next = it.next();
            if (next instanceof PhiInsn) {
                m33601a((PhiInsn) next);
            } else {
                m33594b(next);
            }
        }
    }

    /* renamed from: c */
    public final void m33592c(SsaBasicBlock ssaBasicBlock) {
        Iterator<SsaInsn> it = ssaBasicBlock.m33567d().iterator();
        while (it.hasNext()) {
            SsaInsn next = it.next();
            if (next instanceof PhiInsn) {
                m33601a((PhiInsn) next);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public final void m33600a(SsaBasicBlock ssaBasicBlock) {
        if (!this.f11014g.get(ssaBasicBlock.m33570c())) {
            this.f11012e.add(ssaBasicBlock);
            this.f11014g.set(ssaBasicBlock.m33570c());
            return;
        }
        this.f11013f.add(ssaBasicBlock);
    }

    /* renamed from: c */
    public final void m33593c() {
        m33600a(this.f11008a.m33490d());
        while (true) {
            if (!this.f11012e.isEmpty() || !this.f11013f.isEmpty() || !this.f11015h.isEmpty() || !this.f11016i.isEmpty()) {
                while (!this.f11012e.isEmpty()) {
                    m33595b(this.f11012e.remove(this.f11012e.size() - 1));
                }
                while (!this.f11013f.isEmpty()) {
                    m33592c(this.f11013f.remove(this.f11013f.size() - 1));
                }
                while (!this.f11016i.isEmpty()) {
                    SsaInsn remove = this.f11016i.remove(this.f11016i.size() - 1);
                    if (this.f11014g.get(remove.m33526h().m33570c())) {
                        if (remove instanceof PhiInsn) {
                            m33601a((PhiInsn) remove);
                        } else {
                            m33594b(remove);
                        }
                    }
                }
                while (!this.f11015h.isEmpty()) {
                    SsaInsn remove2 = this.f11015h.remove(this.f11015h.size() - 1);
                    if (this.f11014g.get(remove2.m33526h().m33570c())) {
                        if (remove2 instanceof PhiInsn) {
                            m33601a((PhiInsn) remove2);
                        } else {
                            m33594b(remove2);
                        }
                    }
                }
            } else {
                m33596b();
                m33604a();
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
        if (r6 != null) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m33594b(com.android.p331dx.ssa.SsaInsn r9) {
        /*
            r8 = this;
            com.android.dx.rop.code.Insn r0 = r9.mo33523k()
            com.android.dx.rop.code.Rop r1 = r0.m34020j()
            int r1 = r1.m33918b()
            r2 = 1
            if (r1 != r2) goto L19
            com.android.dx.rop.code.Rop r1 = r0.m34020j()
            boolean r1 = r1.m33913g()
            if (r1 == 0) goto L1c
        L19:
            r8.m33599a(r9)
        L1c:
            com.android.dx.rop.code.Rop r1 = r9.mo33524j()
            int r1 = r1.m33916d()
            com.android.dx.rop.code.RegisterSpec r3 = r9.m33522l()
            r4 = 0
            if (r3 != 0) goto L4b
            r3 = 17
            if (r1 == r3) goto L35
            r3 = 18
            if (r1 != r3) goto L34
            goto L35
        L34:
            return
        L35:
            com.android.dx.ssa.SsaBasicBlock r3 = r9.m33526h()
            com.android.dx.ssa.SsaBasicBlock r3 = r3.m33559j()
            java.util.ArrayList r3 = r3.m33567d()
            java.lang.Object r3 = r3.get(r4)
            com.android.dx.ssa.SsaInsn r3 = (com.android.p331dx.ssa.SsaInsn) r3
            com.android.dx.rop.code.RegisterSpec r3 = r3.m33522l()
        L4b:
            int r5 = r3.m33959j()
            r6 = 0
            r7 = 2
            if (r1 == r7) goto L80
            r4 = 5
            if (r1 == r4) goto L79
            r0 = 56
            if (r1 == r0) goto L6c
            switch(r1) {
                case 14: goto L61;
                case 15: goto L61;
                case 16: goto L61;
                case 17: goto L61;
                case 18: goto L61;
                default: goto L5d;
            }
        L5d:
            switch(r1) {
                case 20: goto L61;
                case 21: goto L61;
                case 22: goto L61;
                case 23: goto L61;
                case 24: goto L61;
                case 25: goto L61;
                default: goto L60;
            }
        L60:
            goto L9f
        L61:
            int r0 = r3.mo33709d()
            com.android.dx.rop.cst.Constant r6 = r8.m33598a(r9, r0)
            if (r6 == 0) goto L9f
            goto La0
        L6c:
            int[] r9 = r8.f11010c
            r0 = r9[r5]
            if (r0 != r2) goto L9f
            r2 = r9[r5]
            com.android.dx.rop.cst.Constant[] r9 = r8.f11011d
            r6 = r9[r5]
            goto La0
        L79:
            com.android.dx.rop.code.CstInsn r0 = (com.android.p331dx.rop.code.CstInsn) r0
            com.android.dx.rop.cst.Constant r6 = r0.m34029o()
            goto La0
        L80:
            com.android.dx.rop.code.RegisterSpecList r0 = r9.mo33521m()
            int r0 = r0.size()
            if (r0 != r2) goto L9f
            com.android.dx.rop.code.RegisterSpecList r9 = r9.mo33521m()
            com.android.dx.rop.code.RegisterSpec r9 = r9.get(r4)
            int r9 = r9.m33959j()
            int[] r0 = r8.f11010c
            r2 = r0[r9]
            com.android.dx.rop.cst.Constant[] r0 = r8.f11011d
            r6 = r0[r9]
            goto La0
        L9f:
            r2 = 2
        La0:
            boolean r9 = r8.m33602a(r5, r2, r6)
            if (r9 == 0) goto La9
            r8.m33603a(r5, r2)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.ssa.SCCP.m33594b(com.android.dx.ssa.SsaInsn):void");
    }

    /* renamed from: a */
    public final void m33603a(int i, int i2) {
        if (i2 == 2) {
            for (SsaInsn ssaInsn : this.f11008a.m33489d(i)) {
                this.f11016i.add(ssaInsn);
            }
            return;
        }
        for (SsaInsn ssaInsn2 : this.f11008a.m33489d(i)) {
            this.f11015h.add(ssaInsn2);
        }
    }

    /* renamed from: a */
    public final boolean m33602a(int i, int i2, Constant constant) {
        if (i2 != 1) {
            int[] iArr = this.f11010c;
            if (iArr[i] == i2) {
                return false;
            }
            iArr[i] = i2;
            return true;
        } else if (this.f11010c[i] == i2 && this.f11011d[i].equals(constant)) {
            return false;
        } else {
            this.f11010c[i] = i2;
            this.f11011d[i] = constant;
            return true;
        }
    }

    /* renamed from: a */
    public final void m33601a(PhiInsn phiInsn) {
        int j = phiInsn.m33522l().m33959j();
        int i = 2;
        if (this.f11010c[j] != 2) {
            RegisterSpecList m = phiInsn.mo33521m();
            Constant constant = null;
            int size = m.size();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= size) {
                    i = i3;
                    break;
                }
                int c = phiInsn.m33612c(i2);
                int j2 = m.get(i2).m33959j();
                int i4 = this.f11010c[j2];
                if (this.f11014g.get(c)) {
                    if (i4 != 1) {
                        i = i4;
                        break;
                    } else if (constant == null) {
                        constant = this.f11011d[j2];
                        i3 = 1;
                    } else if (!this.f11011d[j2].equals(constant)) {
                        break;
                    }
                }
                i2++;
            }
            if (m33602a(j, i, constant)) {
                m33603a(j, i);
            }
        }
    }

    /* renamed from: b */
    public final void m33596b() {
        for (int i = 0; i < this.f11009b; i++) {
            if (this.f11010c[i] == 1 && (this.f11011d[i] instanceof TypedConstant)) {
                SsaInsn c = this.f11008a.m33491c(i);
                if (!c.m33522l().m33958k().mo33706g()) {
                    c.m33531a(c.m33522l().m33972a((TypedConstant) this.f11011d[i]));
                    for (SsaInsn ssaInsn : this.f11008a.m33489d(i)) {
                        if (!ssaInsn.mo33517q()) {
                            NormalSsaInsn normalSsaInsn = (NormalSsaInsn) ssaInsn;
                            RegisterSpecList m = ssaInsn.mo33521m();
                            int f = m.m33939f(i);
                            normalSsaInsn.m33632a(f, m.get(f).m33972a((TypedConstant) this.f11011d[i]));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
        if (r1 > 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
        if (r1 <= 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
        if (r1 >= 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
        if (r1 < 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        if (r1 != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
        if (r1 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
        r1 = r0;
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b6, code lost:
        if (r1 > r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
        if (r1 <= r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
        if (r1 >= r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
        if (r1 < r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c2, code lost:
        if (r1 != r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c5, code lost:
        if (r1 == r2) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.android.dx.rop.cst.Constant[]] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.android.dx.rop.cst.Constant[]] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m33599a(com.android.p331dx.ssa.SsaInsn r10) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.ssa.SCCP.m33599a(com.android.dx.ssa.SsaInsn):void");
    }

    /* renamed from: a */
    public final Constant m33598a(SsaInsn ssaInsn, int i) {
        Constant constant;
        int i2;
        Insn k = ssaInsn.mo33523k();
        int d = ssaInsn.mo33524j().m33916d();
        RegisterSpecList m = ssaInsn.mo33521m();
        boolean z = false;
        int j = m.get(0).m33959j();
        Constant constant2 = this.f11010c[j] != 1 ? null : this.f11011d[j];
        if (m.size() == 1) {
            constant = ((CstInsn) k).m34029o();
        } else {
            int j2 = m.get(1).m33959j();
            constant = this.f11010c[j2] != 1 ? null : this.f11011d[j2];
        }
        if (constant2 == null || constant == null || i != 6) {
            return null;
        }
        int r = ((CstInteger) constant2).m33816r();
        int r2 = ((CstInteger) constant).m33816r();
        switch (d) {
            case 14:
                i2 = r + r2;
                break;
            case 15:
                if (m.size() != 1) {
                    i2 = r - r2;
                    break;
                } else {
                    i2 = r2 - r;
                    break;
                }
            case 16:
                i2 = r * r2;
                break;
            case 17:
                if (r2 != 0) {
                    i2 = r / r2;
                    break;
                }
                i2 = 0;
                z = true;
                break;
            case 18:
                if (r2 != 0) {
                    i2 = r % r2;
                    break;
                }
                i2 = 0;
                z = true;
                break;
            case 19:
            default:
                throw new RuntimeException("Unexpected op");
            case 20:
                i2 = r & r2;
                break;
            case 21:
                i2 = r | r2;
                break;
            case 22:
                i2 = r ^ r2;
                break;
            case 23:
                i2 = r << r2;
                break;
            case 24:
                i2 = r >> r2;
                break;
            case 25:
                i2 = r >>> r2;
                break;
        }
        if (z) {
            return null;
        }
        return CstInteger.m33817a(i2);
    }

    /* renamed from: a */
    public final void m33604a() {
        Iterator<SsaInsn> it = this.f11017j.iterator();
        while (it.hasNext()) {
            SsaInsn next = it.next();
            SsaBasicBlock h = next.m33526h();
            int size = h.m33553p().size();
            int i = -1;
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = h.m33553p().get(i2);
                if (!this.f11014g.get(i3)) {
                    i = i3;
                }
            }
            if (size == 2 && i != -1) {
                h.m33574b(new PlainInsn(Rops.f10730s, next.mo33523k().m34019k(), (RegisterSpec) null, RegisterSpecList.f10535c));
                h.m33566d(i);
            }
        }
    }
}
