package cd;

import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̖̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22718 extends C22735 {

    /* renamed from: ̖̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68761 = 2;

    /* renamed from: ̖̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    public static final int f68762 = 4;

    /* renamed from: ̖̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    public static final int f68763 = 1;

    /* renamed from: ̖̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    public static final int f68764 = 0;

    /* renamed from: ̙̖̖̖̖̗  reason: not valid java name and contains not printable characters */
    public static final int f68765 = 3;

    /* renamed from: ̙̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68766 = 5;
    float offset;

    /* renamed from: ̖̖̖̖̖̙  reason: not valid java name and contains not printable characters */
    ConstraintAnchor f68767;

    /* renamed from: ̖̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    private C22718 f68770;

    /* renamed from: ̖̙̖̖̖̙  reason: not valid java name and contains not printable characters */
    C22718 f68771;

    /* renamed from: ̖̙̙̖̙̙  reason: not valid java name and contains not printable characters */
    C22718 f68773;

    /* renamed from: ̗̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    float f68775;

    /* renamed from: ̙̙̖̙̖̙  reason: not valid java name and contains not printable characters */
    float f68776;

    /* renamed from: ̙̙̖̙̙̗  reason: not valid java name and contains not printable characters */
    private float f68777;
    int type = 0;

    /* renamed from: ̖̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private C22739 f68769 = null;

    /* renamed from: ̖̙̙̙̖̙  reason: not valid java name and contains not printable characters */
    private int f68774 = 1;

    /* renamed from: ̖̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    private C22739 f68772 = null;

    /* renamed from: ̖̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    private int f68768 = 1;

    /* renamed from: ̗̖̖̖  reason: not valid java name and contains not printable characters */
    String m73115(int i) {
        return i == 1 ? CryptoBox.decrypt("5772F752EB80BBD2") : i == 2 ? CryptoBox.decrypt("D7DB79C647E813FA") : i == 3 ? CryptoBox.decrypt("1E6224322AFE981A") : i == 4 ? CryptoBox.decrypt("1C48AC2B52A0EAD5") : i == 5 ? CryptoBox.decrypt("B1E3355435710F3B") : CryptoBox.decrypt("E033158ABEF35D3D85287776984EC507");
    }

    public C22718(ConstraintAnchor constraintAnchor) {
        this.f68767 = constraintAnchor;
    }

    @Override // cd.C22735
    /* renamed from: ̗ */
    public void mo69136(C22739 r3) {
        C22739 r0 = this.f68769;
        if (r0 == r3) {
            this.f68769 = null;
            this.offset = this.f68774;
        } else if (r0 == this.f68772) {
            this.f68772 = null;
            this.f68777 = this.f68768;
        }
        mo73114();
    }

    public String toString() {
        if (this.state != 1) {
            return CryptoBox.decrypt("7F28C35360C1735A") + this.f68767 + CryptoBox.decrypt("DC72A61E38D6C6BE36D30E3BC00E74B6A2A178CCC6160F14") + m73115(this.type);
        } else if (this.f68773 == this) {
            return CryptoBox.decrypt("BDBAA606328A389B") + this.f68767 + CryptoBox.decrypt("9928D8CCD322DB42D30E9BEF1F1A2C5B") + this.f68776 + CryptoBox.decrypt("C9E7E300BEAE33700DE4E25A10F59A9B") + m73115(this.type);
        } else {
            return CryptoBox.decrypt("BDBAA606328A389B") + this.f68767 + CryptoBox.decrypt("9928D8CCD322DB42D30E9BEF1F1A2C5B") + this.f68773 + CryptoBox.decrypt("20A8FE156CD69E38") + this.f68776 + CryptoBox.decrypt("804045E7C2A905146D6435791E1E1009") + m73115(this.type);
        }
    }

    /* renamed from: ̗ */
    public void m69164(C22718 r2, float f) {
        if (this.state == 0 || !(this.f68773 == r2 || this.f68776 == f)) {
            this.f68773 = r2;
            this.f68776 = f;
            if (this.state == 1) {
                invalidate();
            }
            m73136();
        }
    }

    @Override // cd.C22735
    /* renamed from: ̖̙̖̗  reason: not valid java name and contains not printable characters */
    public void mo73114() {
        C22718 r0;
        C22718 r02;
        C22718 r03;
        C22718 r04;
        C22718 r05;
        C22718 r06;
        float f;
        float f2;
        float f3;
        C22718 r07;
        boolean z = true;
        if (this.state != 1 && this.type != 4) {
            C22739 r08 = this.f68769;
            if (r08 != null) {
                if (r08.state == 1) {
                    this.offset = this.f68774 * this.f68769.value;
                } else {
                    return;
                }
            }
            C22739 r09 = this.f68772;
            if (r09 != null) {
                if (r09.state == 1) {
                    this.f68777 = this.f68768 * this.f68772.value;
                } else {
                    return;
                }
            }
            if (this.type == 1 && ((r07 = this.f68771) == null || r07.state == 1)) {
                C22718 r010 = this.f68771;
                if (r010 == null) {
                    this.f68773 = this;
                    this.f68776 = this.offset;
                } else {
                    this.f68773 = r010.f68773;
                    this.f68776 = r010.f68776 + this.offset;
                }
                m73136();
            } else if (this.type == 2 && (r04 = this.f68771) != null && r04.state == 1 && (r05 = this.f68770) != null && (r06 = r05.f68771) != null && r06.state == 1) {
                if (C22873.m73328() != null) {
                    C22873.m73328().f69402++;
                }
                this.f68773 = this.f68771.f68773;
                C22718 r011 = this.f68770;
                r011.f68773 = r011.f68771.f68773;
                int i = 0;
                if (!(this.f68767.̗̖̖̗̙̖ == ConstraintAnchor.Type.RIGHT || this.f68767.̗̖̖̗̙̖ == ConstraintAnchor.Type.BOTTOM)) {
                    z = false;
                }
                if (z) {
                    f = this.f68771.f68776 - this.f68770.f68771.f68776;
                } else {
                    f = this.f68770.f68771.f68776 - this.f68771.f68776;
                }
                if (this.f68767.̗̖̖̗̙̖ == ConstraintAnchor.Type.LEFT || this.f68767.̗̖̖̗̙̖ == ConstraintAnchor.Type.RIGHT) {
                    f3 = f - this.f68767.̗̖̙̗̖̗.getWidth();
                    f2 = this.f68767.̗̖̙̗̖̗.̗̗̙̖̖̖;
                } else {
                    f3 = f - this.f68767.̗̖̙̗̖̗.getHeight();
                    f2 = this.f68767.̗̖̙̗̖̗.̗̗̖̖̖̙;
                }
                i = this.f68767.̙̖̗̖();
                int i2 = this.f68770.f68767.̙̖̗̖();
                if (this.f68767.̙̙̖̖() == this.f68770.f68767.̙̙̖̖()) {
                    f2 = 0.5f;
                    i2 = 0;
                }
                float f4 = i;
                float f5 = i2;
                float f6 = (f3 - f4) - f5;
                if (z) {
                    C22718 r1 = this.f68770;
                    r1.f68776 = r1.f68771.f68776 + f5 + (f6 * f2);
                    this.f68776 = (this.f68771.f68776 - f4) - (f6 * (1.0f - f2));
                } else {
                    this.f68776 = this.f68771.f68776 + f4 + (f6 * f2);
                    C22718 r12 = this.f68770;
                    r12.f68776 = (r12.f68771.f68776 - f5) - (f6 * (1.0f - f2));
                }
                m73136();
                this.f68770.m73136();
            } else if (this.type == 3 && (r0 = this.f68771) != null && r0.state == 1 && (r02 = this.f68770) != null && (r03 = r02.f68771) != null && r03.state == 1) {
                if (C22873.m73328() != null) {
                    C22873.m73328().f69425++;
                }
                C22718 r012 = this.f68771;
                this.f68773 = r012.f68773;
                C22718 r13 = this.f68770;
                C22718 r2 = r13.f68771;
                r13.f68773 = r2.f68773;
                this.f68776 = r012.f68776 + this.offset;
                r13.f68776 = r2.f68776 + r13.offset;
                m73136();
                this.f68770.m73136();
            } else if (this.type == 5) {
                this.f68767.̗̖̙̗̖̗.̖̙̖̗();
            }
        }
    }

    public void setType(int i) {
        this.type = i;
    }

    @Override // cd.C22735
    public void reset() {
        super.reset();
        this.f68771 = null;
        this.offset = 0.0f;
        this.f68769 = null;
        this.f68774 = 1;
        this.f68772 = null;
        this.f68768 = 1;
        this.f68773 = null;
        this.f68776 = 0.0f;
        this.f68775 = 0.0f;
        this.f68770 = null;
        this.f68777 = 0.0f;
        this.type = 0;
    }

    public void update() {
        ConstraintAnchor constraintAnchor = this.f68767.̙̙̖̖();
        if (constraintAnchor != null) {
            if (constraintAnchor.̙̙̖̖() == this.f68767) {
                this.type = 4;
                constraintAnchor.̖̖̗̗().type = 4;
            }
            int i = this.f68767.̙̖̗̖();
            if (this.f68767.̗̖̖̗̙̖ == ConstraintAnchor.Type.RIGHT || this.f68767.̗̖̖̗̙̖ == ConstraintAnchor.Type.BOTTOM) {
                i = -i;
            }
            m69163(constraintAnchor.̖̖̗̗(), i);
        }
    }

    /* renamed from: ̗ */
    public void m69165(int i, C22718 r2, int i2) {
        this.type = i;
        this.f68771 = r2;
        this.offset = i2;
        this.f68771.m69137(this);
    }

    /* renamed from: ̗ */
    public void m69163(C22718 r1, int i) {
        this.f68771 = r1;
        this.offset = i;
        this.f68771.m69137(this);
    }

    /* renamed from: ̗ */
    public void m69162(C22718 r1, int i, C22739 r3) {
        this.f68771 = r1;
        this.f68771.m69137(this);
        this.f68769 = r3;
        this.f68774 = i;
        this.f68769.m69137(this);
    }

    /* renamed from: ̖ */
    public void m69167(C22718 r1, float f) {
        this.f68770 = r1;
        this.f68777 = f;
    }

    /* renamed from: ̖ */
    public void m69166(C22718 r1, int i, C22739 r3) {
        this.f68770 = r1;
        this.f68772 = r3;
        this.f68768 = i;
    }

    /* renamed from: ̙̙ */
    public void m69161(C22873 r5) {
        SolverVariable solverVariable = this.f68767.̙̖̗̗();
        C22718 r1 = this.f68773;
        if (r1 == null) {
            r5.m68852(solverVariable, (int) (this.f68776 + 0.5f));
        } else {
            r5.m68846(solverVariable, r5.m68847(r1.f68767), (int) (this.f68776 + 0.5f), 6);
        }
    }

    /* renamed from: ̗̗̗̖̖  reason: not valid java name and contains not printable characters */
    public float m73116() {
        return this.f68776;
    }
}
