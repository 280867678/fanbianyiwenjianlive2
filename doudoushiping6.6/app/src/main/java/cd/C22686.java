package cd;

import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̖̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22686 extends C22695 {
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;

    /* renamed from: ̗̖̗̖̖̙  reason: not valid java name and contains not printable characters */
    public static final int f68647 = 0;

    /* renamed from: ̗̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    private static final int f68648 = 3;

    /* renamed from: ̗̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private boolean f68650 = true;

    /* renamed from: ̗̙̖̗̗̗  reason: not valid java name and contains not printable characters */
    private int f68656 = 0;

    /* renamed from: ̖̗̗̗̗  reason: not valid java name and contains not printable characters */
    private int f68649 = 0;

    /* renamed from: ̗̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private int f68652 = 8;

    /* renamed from: ̗̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    private ArrayList<C22678> f68654 = new ArrayList<>();

    /* renamed from: ̗̖̗̖̙̙  reason: not valid java name and contains not printable characters */
    private ArrayList<C22682> f68651 = new ArrayList<>();

    /* renamed from: ̗̙̖̗̗̖  reason: not valid java name and contains not printable characters */
    private ArrayList<C22713> f68655 = new ArrayList<>();

    /* renamed from: ̗̙̗̖̙̙  reason: not valid java name and contains not printable characters */
    private ArrayList<C22713> f68657 = new ArrayList<>();

    /* renamed from: ̗̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    private C22873 f68653 = null;

    @Override // cd.C22695
    public String getType() {
        return CryptoBox.decrypt("A4891A7C6443D8F1D1E87EFE8DA62F773FCBAA4B1088308D");
    }

    @Override // cd.C22695
    /* renamed from: ̗̖̖̙̙  reason: not valid java name and contains not printable characters */
    public boolean mo73036() {
        return true;
    }

    public C22686() {
    }

    public C22686(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    public C22686(int i, int i2) {
        super(i, i2);
    }

    public int getNumRows() {
        return this.f68649;
    }

    /* renamed from: ̙̗̗̙  reason: not valid java name and contains not printable characters */
    public int m73043() {
        return this.f68656;
    }

    /* renamed from: ̙̗̗̗  reason: not valid java name and contains not printable characters */
    public int m73042() {
        return this.f68652;
    }

    /* renamed from: ̙̗̗̖  reason: not valid java name and contains not printable characters */
    public String m73041() {
        int size = this.f68654.size();
        String str = "";
        for (int i = 0; i < size; i++) {
            C22678 r3 = this.f68654.get(i);
            if (r3.f68622 == 1) {
                str = str + CryptoBox.decrypt("C389EA47C542D0BA");
            } else if (r3.f68622 == 0) {
                str = str + CryptoBox.decrypt("09E3035933F29D04");
            } else if (r3.f68622 == 3) {
                str = str + CryptoBox.decrypt("49BAC5D2D0B6012B");
            } else if (r3.f68622 == 2) {
                str = str + CryptoBox.decrypt("D1213A5A34BE17E4");
            }
        }
        return str;
    }

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    public String m73038(int i) {
        C22678 r3 = this.f68654.get(i);
        return r3.f68622 == 1 ? CryptoBox.decrypt("C389EA47C542D0BA") : r3.f68622 == 0 ? CryptoBox.decrypt("09E3035933F29D04") : r3.f68622 == 3 ? CryptoBox.decrypt("49BAC5D2D0B6012B") : r3.f68622 == 2 ? CryptoBox.decrypt("D1213A5A34BE17E4") : CryptoBox.decrypt("3110B6B1FEE2DAFC");
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public void m73037(int i) {
        if (this.f68650 && this.f68656 != i) {
            this.f68656 = i;
            m73026();
            m73032();
        }
    }

    /* renamed from: ̖̖̙  reason: not valid java name and contains not printable characters */
    public void m73031(int i) {
        if (!this.f68650 && this.f68656 != i) {
            this.f68649 = i;
            m73028();
            m73032();
        }
    }

    /* renamed from: ̙̗̖̗  reason: not valid java name and contains not printable characters */
    public boolean m73040() {
        return this.f68650;
    }

    /* renamed from: ̖ */
    public void m69214(boolean z) {
        this.f68650 = z;
    }

    /* renamed from: ̙̙̙  reason: not valid java name and contains not printable characters */
    public void m73044(int i) {
        if (i > 1) {
            this.f68652 = i;
        }
    }

    /* renamed from: ̖̖̗  reason: not valid java name and contains not printable characters */
    public void m73030(int i, int i2) {
        if (i < this.f68654.size()) {
            this.f68654.get(i).f68622 = i2;
            m73027();
        }
    }

    /* renamed from: ̙̖̙  reason: not valid java name and contains not printable characters */
    public void m73039(int i) {
        C22678 r2 = this.f68654.get(i);
        switch (r2.f68622) {
            case 0:
                r2.f68622 = 2;
                break;
            case 1:
                r2.f68622 = 0;
                break;
            case 2:
                r2.f68622 = 1;
                break;
        }
        m73027();
    }

    /* renamed from: ̙̙ */
    public void m69210(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == 'L') {
                m73030(i, 1);
            } else if (charAt == 'C') {
                m73030(i, 0);
            } else if (charAt == 'F') {
                m73030(i, 3);
            } else if (charAt == 'R') {
                m73030(i, 2);
            } else {
                m73030(i, 0);
            }
        }
    }

    @Override // cd.C22695
    /* renamed from: ̖̗̖̙  reason: not valid java name and contains not printable characters */
    public ArrayList<C22713> mo73033() {
        return this.f68655;
    }

    @Override // cd.C22695
    /* renamed from: ̖̗̙̙  reason: not valid java name and contains not printable characters */
    public ArrayList<C22713> mo73035() {
        return this.f68657;
    }

    /* renamed from: ̗̙ */
    public void m69211(C22873 r9) {
        super.̗̙(r9);
        int size = this.f68860.size();
        if (size != 0) {
            m73032();
            if (r9 == this.f68728) {
                int size2 = this.f68655.size();
                int i = 0;
                while (true) {
                    boolean z = true;
                    if (i >= size2) {
                        break;
                    }
                    C22713 r5 = this.f68655.get(i);
                    if (̗̖̗̖̗() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        z = false;
                    }
                    r5.m69173(z);
                    r5.m69170(r9);
                    i++;
                }
                int size3 = this.f68657.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    C22713 r52 = this.f68657.get(i2);
                    r52.m69173(̗̗̖̙̙() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    r52.m69170(r9);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    this.f68860.get(i3).̗̙(r9);
                }
            }
        }
    }

    /* renamed from: ̖̗̖̗  reason: not valid java name and contains not printable characters */
    public void m73032() {
        int size = this.f68860.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f68860.get(i2).̗̙̗̖̖();
        }
        int i3 = size + i;
        if (this.f68650) {
            if (this.f68656 == 0) {
                m73037(1);
            }
            int i4 = this.f68656;
            int i5 = i3 / i4;
            if (i4 * i5 < i3) {
                i5++;
            }
            if (this.f68649 != i5 || this.f68655.size() != this.f68656 - 1) {
                this.f68649 = i5;
                m73028();
            } else {
                return;
            }
        } else {
            if (this.f68649 == 0) {
                m73031(1);
            }
            int i6 = this.f68649;
            int i7 = i3 / i6;
            if (i6 * i7 < i3) {
                i7++;
            }
            if (this.f68656 != i7 || this.f68657.size() != this.f68649 - 1) {
                this.f68656 = i7;
                m73026();
            } else {
                return;
            }
        }
        m73027();
    }

    /* renamed from: ̗ */
    public void m69213(C22873 r1, String str) {
        this.f68653 = r1;
        super.̗(r1, str);
        m73029();
    }

    /* renamed from: ̙̗̖̖  reason: not valid java name and contains not printable characters */
    private void m73029() {
        if (this.f68653 != null) {
            int size = this.f68655.size();
            for (int i = 0; i < size; i++) {
                C22873 r4 = this.f68653;
                this.f68655.get(i).̗(r4, ̗̖̙̗̖() + CryptoBox.decrypt("0D2B95963D851EBF") + i);
            }
            int size2 = this.f68657.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C22873 r3 = this.f68653;
                this.f68657.get(i2).̗(r3, ̗̖̙̗̖() + CryptoBox.decrypt("E1221DF0E7D186B7") + i2);
            }
        }
    }

    /* renamed from: ̖̗̖̖  reason: not valid java name and contains not printable characters */
    private void m73026() {
        this.f68654.clear();
        float f = 100.0f / this.f68656;
        ConstraintWidget constraintWidget = this;
        float f2 = f;
        for (int i = 0; i < this.f68656; i++) {
            C22678 r4 = new C22678(this);
            r4.f68624 = constraintWidget;
            if (i < this.f68656 - 1) {
                C22713 r2 = new C22713();
                r2.setOrientation(1);
                r2.̗̗(this);
                r2.m73095((int) f2);
                f2 += f;
                r4.f68623 = r2;
                this.f68655.add(r2);
            } else {
                r4.f68623 = this;
            }
            constraintWidget = r4.f68623;
            this.f68654.add(r4);
        }
        m73029();
    }

    /* renamed from: ̖̗̙̗  reason: not valid java name and contains not printable characters */
    private void m73028() {
        this.f68651.clear();
        float f = 100.0f / this.f68649;
        ConstraintWidget constraintWidget = this;
        float f2 = f;
        for (int i = 0; i < this.f68649; i++) {
            C22682 r5 = new C22682(this);
            r5.f68637 = constraintWidget;
            if (i < this.f68649 - 1) {
                C22713 r3 = new C22713();
                r3.setOrientation(0);
                r3.̗̗(this);
                r3.m73095((int) f2);
                f2 += f;
                r5.f68638 = r3;
                this.f68657.add(r3);
            } else {
                r5.f68638 = this;
            }
            constraintWidget = r5.f68638;
            this.f68651.add(r5);
        }
        m73029();
    }

    /* renamed from: ̖̗̙̖  reason: not valid java name and contains not printable characters */
    private void m73027() {
        int size = this.f68860.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = this.f68860.get(i2);
            int i3 = i + constraintWidget.̗̙̗̖̖();
            int i4 = this.f68656;
            int i5 = i3 % i4;
            C22682 r4 = this.f68651.get(i3 / i4);
            C22678 r5 = this.f68654.get(i5);
            ConstraintWidget constraintWidget2 = r5.f68624;
            ConstraintWidget constraintWidget3 = r5.f68623;
            ConstraintWidget constraintWidget4 = r4.f68637;
            ConstraintWidget constraintWidget5 = r4.f68638;
            constraintWidget.̗(ConstraintAnchor.Type.LEFT).̗(constraintWidget2.̗(ConstraintAnchor.Type.LEFT), this.f68652);
            if (constraintWidget3 instanceof C22713) {
                constraintWidget.̗(ConstraintAnchor.Type.RIGHT).̗(constraintWidget3.̗(ConstraintAnchor.Type.LEFT), this.f68652);
            } else {
                constraintWidget.̗(ConstraintAnchor.Type.RIGHT).̗(constraintWidget3.̗(ConstraintAnchor.Type.RIGHT), this.f68652);
            }
            switch (r5.f68622) {
                case 1:
                    constraintWidget.̗(ConstraintAnchor.Type.LEFT).̗(ConstraintAnchor.Strength.STRONG);
                    constraintWidget.̗(ConstraintAnchor.Type.RIGHT).̗(ConstraintAnchor.Strength.WEAK);
                    break;
                case 2:
                    constraintWidget.̗(ConstraintAnchor.Type.LEFT).̗(ConstraintAnchor.Strength.WEAK);
                    constraintWidget.̗(ConstraintAnchor.Type.RIGHT).̗(ConstraintAnchor.Strength.STRONG);
                    break;
                case 3:
                    constraintWidget.̗(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                    break;
            }
            constraintWidget.̗(ConstraintAnchor.Type.TOP).̗(constraintWidget4.̗(ConstraintAnchor.Type.TOP), this.f68652);
            if (constraintWidget5 instanceof C22713) {
                constraintWidget.̗(ConstraintAnchor.Type.BOTTOM).̗(constraintWidget5.̗(ConstraintAnchor.Type.TOP), this.f68652);
            } else {
                constraintWidget.̗(ConstraintAnchor.Type.BOTTOM).̗(constraintWidget5.̗(ConstraintAnchor.Type.BOTTOM), this.f68652);
            }
            i = i3 + 1;
        }
    }

    /* renamed from: ̗̗ */
    public void m69212(C22873 r5) {
        super.̗̗(r5);
        if (r5 == this.f68728) {
            int size = this.f68655.size();
            for (int i = 0; i < size; i++) {
                this.f68655.get(i).m69171(r5);
            }
            int size2 = this.f68657.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f68657.get(i2).m69171(r5);
            }
        }
    }

    /* renamed from: ̖̗̗̙  reason: not valid java name and contains not printable characters */
    public void m73034() {
        int size = this.f68655.size();
        for (int i = 0; i < size; i++) {
            this.f68655.get(i).m73103();
        }
        int size2 = this.f68657.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.f68657.get(i2).m73103();
        }
    }
}
