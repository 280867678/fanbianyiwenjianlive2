package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import com.alipay.sdk.util.C1705g;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.solver.widgets.a */
/* loaded from: classes.dex */
public class Barrier extends HelperWidget {

    /* renamed from: a */
    public static final int f3099a = 0;

    /* renamed from: aY */
    private static final boolean f3100aY = true;

    /* renamed from: aZ */
    private static final boolean f3101aZ = false;

    /* renamed from: b */
    public static final int f3102b = 1;

    /* renamed from: c */
    public static final int f3103c = 2;

    /* renamed from: d */
    public static final int f3104d = 3;

    /* renamed from: ba */
    private int f3105ba = 0;

    /* renamed from: bb */
    private boolean f3106bb = true;

    /* renamed from: bc */
    private int f3107bc = 0;

    /* renamed from: e */
    boolean f3108e = false;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public boolean mo40807a() {
        return true;
    }

    public Barrier() {
    }

    public Barrier(String str) {
        m41078b(str);
    }

    /* renamed from: b */
    public int m41019b() {
        return this.f3105ba;
    }

    /* renamed from: a */
    public void m41021a(int i) {
        this.f3105ba = i;
    }

    /* renamed from: a */
    public void m41020a(boolean z) {
        this.f3106bb = z;
    }

    /* renamed from: c */
    public boolean m41017c() {
        return this.f3106bb;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public boolean mo40794d() {
        return this.f3108e;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: e */
    public boolean mo40793e() {
        return this.f3108e;
    }

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40785a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo40785a(constraintWidget, hashMap);
        Barrier aVar = (Barrier) constraintWidget;
        this.f3105ba = aVar.f3105ba;
        this.f3106bb = aVar.f3106bb;
        this.f3107bc = aVar.f3107bc;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + m41145F() + " {";
        for (int i = 0; i < this.f3346be; i++) {
            ConstraintWidget constraintWidget = this.f3345bd[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.m41145F();
        }
        return str + C1705g.f11538d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void m41016f() {
        for (int i = 0; i < this.f3346be; i++) {
            ConstraintWidget constraintWidget = this.f3345bd[i];
            int i2 = this.f3105ba;
            if (i2 == 0 || i2 == 1) {
                constraintWidget.m41116a(0, true);
            } else if (i2 == 2 || i2 == 3) {
                constraintWidget.m41116a(1, true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40805a(LinearSystem eVar, boolean z) {
        boolean z2;
        this.f3055ag[0] = this.f3021T;
        this.f3055ag[2] = this.f3022U;
        this.f3055ag[1] = this.f3023V;
        this.f3055ag[3] = this.f3024W;
        for (int i = 0; i < this.f3055ag.length; i++) {
            this.f3055ag[i].f2972f = eVar.m41395a(this.f3055ag[i]);
        }
        int i2 = this.f3105ba;
        if (i2 >= 0 && i2 < 4) {
            ConstraintAnchor constraintAnchor = this.f3055ag[this.f3105ba];
            if (!this.f3108e) {
                m41013i();
            }
            if (this.f3108e) {
                this.f3108e = false;
                int i3 = this.f3105ba;
                if (i3 == 0 || i3 == 1) {
                    eVar.m41409a(this.f3021T.f2972f, this.f3063aq);
                    eVar.m41409a(this.f3023V.f2972f, this.f3063aq);
                } else if (i3 == 2 || i3 == 3) {
                    eVar.m41409a(this.f3022U.f2972f, this.f3064ar);
                    eVar.m41409a(this.f3024W.f2972f, this.f3064ar);
                }
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 >= this.f3346be) {
                        z2 = false;
                        break;
                    }
                    ConstraintWidget constraintWidget = this.f3345bd[i4];
                    if (this.f3106bb || constraintWidget.mo40807a()) {
                        int i5 = this.f3105ba;
                        if ((i5 == 0 || i5 == 1) && constraintWidget.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3021T.f2969c != null && constraintWidget.f3023V.f2969c != null) {
                            z2 = true;
                            break;
                        }
                        int i6 = this.f3105ba;
                        if ((i6 == 2 || i6 == 3) && constraintWidget.m41089ak() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3022U.f2969c != null && constraintWidget.f3024W.f2969c != null) {
                            z2 = true;
                            break;
                        }
                    }
                    i4++;
                }
                boolean z3 = this.f3021T.m41165c() || this.f3023V.m41165c();
                boolean z4 = this.f3022U.m41165c() || this.f3024W.m41165c();
                boolean z5 = !z2 && ((this.f3105ba == 0 && z3) || ((this.f3105ba == 2 && z4) || ((this.f3105ba == 1 && z3) || (this.f3105ba == 3 && z4))));
                int i7 = 5;
                if (!z5) {
                    i7 = 4;
                }
                for (int i8 = 0; i8 < this.f3346be; i8++) {
                    ConstraintWidget constraintWidget2 = this.f3345bd[i8];
                    if (this.f3106bb || constraintWidget2.mo40807a()) {
                        SolverVariable a = eVar.m41395a(constraintWidget2.f3055ag[this.f3105ba]);
                        constraintWidget2.f3055ag[this.f3105ba].f2972f = a;
                        int i9 = (constraintWidget2.f3055ag[this.f3105ba].f2969c == null || constraintWidget2.f3055ag[this.f3105ba].f2969c.f2967a != this) ? 0 : constraintWidget2.f3055ag[this.f3105ba].f2970d + 0;
                        int i10 = this.f3105ba;
                        if (i10 == 0 || i10 == 2) {
                            eVar.m41389b(constraintAnchor.f2972f, a, this.f3107bc - i9, z2);
                        } else {
                            eVar.m41405a(constraintAnchor.f2972f, a, this.f3107bc + i9, z2);
                        }
                        eVar.m41382c(constraintAnchor.f2972f, a, this.f3107bc + i9, i7);
                    }
                }
                int i11 = this.f3105ba;
                if (i11 == 0) {
                    eVar.m41382c(this.f3023V.f2972f, this.f3021T.f2972f, 0, 8);
                    eVar.m41382c(this.f3021T.f2972f, this.f3058al.f3023V.f2972f, 0, 4);
                    eVar.m41382c(this.f3021T.f2972f, this.f3058al.f3021T.f2972f, 0, 0);
                } else if (i11 == 1) {
                    eVar.m41382c(this.f3021T.f2972f, this.f3023V.f2972f, 0, 8);
                    eVar.m41382c(this.f3021T.f2972f, this.f3058al.f3021T.f2972f, 0, 4);
                    eVar.m41382c(this.f3021T.f2972f, this.f3058al.f3023V.f2972f, 0, 0);
                } else if (i11 == 2) {
                    eVar.m41382c(this.f3024W.f2972f, this.f3022U.f2972f, 0, 8);
                    eVar.m41382c(this.f3022U.f2972f, this.f3058al.f3024W.f2972f, 0, 4);
                    eVar.m41382c(this.f3022U.f2972f, this.f3058al.f3022U.f2972f, 0, 0);
                } else if (i11 == 3) {
                    eVar.m41382c(this.f3022U.f2972f, this.f3024W.f2972f, 0, 8);
                    eVar.m41382c(this.f3022U.f2972f, this.f3058al.f3022U.f2972f, 0, 4);
                    eVar.m41382c(this.f3022U.f2972f, this.f3058al.f3024W.f2972f, 0, 0);
                }
            }
        }
    }

    /* renamed from: b */
    public void m41018b(int i) {
        this.f3107bc = i;
    }

    /* renamed from: g */
    public int m41015g() {
        return this.f3107bc;
    }

    /* renamed from: h */
    public int m41014h() {
        switch (this.f3105ba) {
            case 0:
            case 1:
                return 0;
            case 2:
            case 3:
                return 1;
            default:
                return -1;
        }
    }

    /* renamed from: i */
    public boolean m41013i() {
        boolean z = true;
        for (int i = 0; i < this.f3346be; i++) {
            ConstraintWidget constraintWidget = this.f3345bd[i];
            if (this.f3106bb || constraintWidget.mo40807a()) {
                int i2 = this.f3105ba;
                if ((i2 == 0 || i2 == 1) && !constraintWidget.mo40794d()) {
                    z = false;
                } else {
                    int i3 = this.f3105ba;
                    if ((i3 == 2 || i3 == 3) && !constraintWidget.mo40793e()) {
                        z = false;
                    }
                }
            }
        }
        if (!z || this.f3346be <= 0) {
            return false;
        }
        int i4 = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.f3346be; i5++) {
            ConstraintWidget constraintWidget2 = this.f3345bd[i5];
            if (this.f3106bb || constraintWidget2.mo40807a()) {
                if (!z2) {
                    int i6 = this.f3105ba;
                    if (i6 == 0) {
                        i4 = constraintWidget2.mo40804a(ConstraintAnchor.Type.LEFT).m41163d();
                    } else if (i6 == 1) {
                        i4 = constraintWidget2.mo40804a(ConstraintAnchor.Type.RIGHT).m41163d();
                    } else if (i6 == 2) {
                        i4 = constraintWidget2.mo40804a(ConstraintAnchor.Type.TOP).m41163d();
                    } else if (i6 == 3) {
                        i4 = constraintWidget2.mo40804a(ConstraintAnchor.Type.BOTTOM).m41163d();
                    }
                    z2 = true;
                }
                int i7 = this.f3105ba;
                if (i7 == 0) {
                    i4 = Math.min(i4, constraintWidget2.mo40804a(ConstraintAnchor.Type.LEFT).m41163d());
                } else if (i7 == 1) {
                    i4 = Math.max(i4, constraintWidget2.mo40804a(ConstraintAnchor.Type.RIGHT).m41163d());
                } else if (i7 == 2) {
                    i4 = Math.min(i4, constraintWidget2.mo40804a(ConstraintAnchor.Type.TOP).m41163d());
                } else if (i7 == 3) {
                    i4 = Math.max(i4, constraintWidget2.mo40804a(ConstraintAnchor.Type.BOTTOM).m41163d());
                }
            }
        }
        int i8 = i4 + this.f3107bc;
        int i9 = this.f3105ba;
        if (i9 == 0 || i9 == 1) {
            m41121a(i8, i8);
        } else {
            m41081b(i8, i8);
        }
        this.f3108e = true;
        return true;
    }
}
