package androidx.constraintlayout.widget;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* renamed from: androidx.constraintlayout.widget.b */
/* loaded from: classes.dex */
public class ConstraintProperties {

    /* renamed from: c */
    public static final int f3681c = 1;

    /* renamed from: d */
    public static final int f3682d = 2;

    /* renamed from: e */
    public static final int f3683e = 3;

    /* renamed from: f */
    public static final int f3684f = 4;

    /* renamed from: g */
    public static final int f3685g = 5;

    /* renamed from: h */
    public static final int f3686h = 6;

    /* renamed from: i */
    public static final int f3687i = 7;

    /* renamed from: j */
    public static final int f3688j = -1;

    /* renamed from: k */
    public static final int f3689k = 0;

    /* renamed from: l */
    public static final int f3690l = 0;

    /* renamed from: m */
    public static final int f3691m = -2;

    /* renamed from: n */
    public static final int f3692n = 1;

    /* renamed from: o */
    public static final int f3693o = 0;

    /* renamed from: a */
    ConstraintLayout.LayoutParams f3694a;

    /* renamed from: b */
    View f3695b;

    /* renamed from: p */
    private String m40598p(int i) {
        switch (i) {
            case 1:
                return TtmlNode.f19455I;
            case 2:
                return TtmlNode.f19457K;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return TtmlNode.f19458L;
            case 7:
                return TtmlNode.f19459M;
            default:
                return "undefined";
        }
    }

    /* renamed from: c */
    public void m40631c() {
    }

    /* renamed from: i */
    public ConstraintProperties m40613i(float f) {
        return this;
    }

    /* renamed from: a */
    public ConstraintProperties m40639a(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        if (i3 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (i6 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else {
            if (i2 == 1 || i2 == 2) {
                m40640a(1, i, i2, i3);
                m40640a(2, i4, i5, i6);
                this.f3694a.f3528R = f;
            } else if (i2 == 6 || i2 == 7) {
                m40640a(6, i, i2, i3);
                m40640a(7, i4, i5, i6);
                this.f3694a.f3528R = f;
            } else {
                m40640a(3, i, i2, i3);
                m40640a(4, i4, i5, i6);
                this.f3694a.f3529S = f;
            }
            return this;
        }
    }

    /* renamed from: b */
    public ConstraintProperties m40632b(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        m40640a(1, i, i2, i3);
        m40640a(2, i4, i5, i6);
        this.f3694a.f3528R = f;
        return this;
    }

    /* renamed from: c */
    public ConstraintProperties m40627c(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        m40640a(6, i, i2, i3);
        m40640a(7, i4, i5, i6);
        this.f3694a.f3528R = f;
        return this;
    }

    /* renamed from: d */
    public ConstraintProperties m40623d(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        m40640a(3, i, i2, i3);
        m40640a(4, i4, i5, i6);
        this.f3694a.f3529S = f;
        return this;
    }

    /* renamed from: a */
    public ConstraintProperties m40642a(int i) {
        if (i == 0) {
            m40639a(0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            m40639a(i, 2, 0, i, 1, 0, 0.5f);
        }
        return this;
    }

    /* renamed from: b */
    public ConstraintProperties m40634b(int i) {
        if (i == 0) {
            m40639a(0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            m40639a(i, 7, 0, i, 6, 0, 0.5f);
        }
        return this;
    }

    /* renamed from: c */
    public ConstraintProperties m40629c(int i) {
        if (i == 0) {
            m40639a(0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            m40639a(i, 4, 0, i, 3, 0, 0.5f);
        }
        return this;
    }

    /* renamed from: d */
    public ConstraintProperties m40625d(int i) {
        switch (i) {
            case 1:
                ConstraintLayout.LayoutParams layoutParams = this.f3694a;
                layoutParams.f3574w = -1;
                layoutParams.f3573v = -1;
                layoutParams.leftMargin = -1;
                layoutParams.f3522L = -1;
                break;
            case 2:
                ConstraintLayout.LayoutParams layoutParams2 = this.f3694a;
                layoutParams2.f3576y = -1;
                layoutParams2.f3575x = -1;
                layoutParams2.rightMargin = -1;
                layoutParams2.f3524N = -1;
                break;
            case 3:
                ConstraintLayout.LayoutParams layoutParams3 = this.f3694a;
                layoutParams3.f3511A = -1;
                layoutParams3.f3577z = -1;
                layoutParams3.topMargin = -1;
                layoutParams3.f3523M = -1;
                break;
            case 4:
                ConstraintLayout.LayoutParams layoutParams4 = this.f3694a;
                layoutParams4.f3512B = -1;
                layoutParams4.f3513C = -1;
                layoutParams4.bottomMargin = -1;
                layoutParams4.f3525O = -1;
                break;
            case 5:
                this.f3694a.f3514D = -1;
                break;
            case 6:
                ConstraintLayout.LayoutParams layoutParams5 = this.f3694a;
                layoutParams5.f3518H = -1;
                layoutParams5.f3519I = -1;
                layoutParams5.setMarginStart(-1);
                this.f3694a.f3526P = -1;
                break;
            case 7:
                ConstraintLayout.LayoutParams layoutParams6 = this.f3694a;
                layoutParams6.f3520J = -1;
                layoutParams6.f3521K = -1;
                layoutParams6.setMarginEnd(-1);
                this.f3694a.f3527Q = -1;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    /* renamed from: a */
    public ConstraintProperties m40641a(int i, int i2) {
        switch (i) {
            case 1:
                this.f3694a.leftMargin = i2;
                break;
            case 2:
                this.f3694a.rightMargin = i2;
                break;
            case 3:
                this.f3694a.topMargin = i2;
                break;
            case 4:
                this.f3694a.bottomMargin = i2;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.f3694a.setMarginStart(i2);
                break;
            case 7:
                this.f3694a.setMarginEnd(i2);
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    /* renamed from: b */
    public ConstraintProperties m40633b(int i, int i2) {
        switch (i) {
            case 1:
                this.f3694a.f3522L = i2;
                break;
            case 2:
                this.f3694a.f3524N = i2;
                break;
            case 3:
                this.f3694a.f3523M = i2;
                break;
            case 4:
                this.f3694a.f3525O = i2;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.f3694a.f3526P = i2;
                break;
            case 7:
                this.f3694a.f3527Q = i2;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    /* renamed from: a */
    public ConstraintProperties m40644a(float f) {
        this.f3694a.f3528R = f;
        return this;
    }

    /* renamed from: b */
    public ConstraintProperties m40636b(float f) {
        this.f3694a.f3529S = f;
        return this;
    }

    /* renamed from: a */
    public ConstraintProperties m40638a(String str) {
        this.f3694a.f3530T = str;
        return this;
    }

    /* renamed from: e */
    public ConstraintProperties m40621e(int i) {
        this.f3695b.setVisibility(i);
        return this;
    }

    /* renamed from: c */
    public ConstraintProperties m40630c(float f) {
        this.f3695b.setAlpha(f);
        return this;
    }

    /* renamed from: d */
    public ConstraintProperties m40626d(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3695b.setElevation(f);
        }
        return this;
    }

    /* renamed from: e */
    public ConstraintProperties m40622e(float f) {
        this.f3695b.setRotation(f);
        return this;
    }

    /* renamed from: f */
    public ConstraintProperties m40619f(float f) {
        this.f3695b.setRotationX(f);
        return this;
    }

    /* renamed from: g */
    public ConstraintProperties m40617g(float f) {
        this.f3695b.setRotationY(f);
        return this;
    }

    /* renamed from: h */
    public ConstraintProperties m40615h(float f) {
        this.f3695b.setScaleY(f);
        return this;
    }

    /* renamed from: j */
    public ConstraintProperties m40611j(float f) {
        this.f3695b.setPivotX(f);
        return this;
    }

    /* renamed from: k */
    public ConstraintProperties m40609k(float f) {
        this.f3695b.setPivotY(f);
        return this;
    }

    /* renamed from: a */
    public ConstraintProperties m40643a(float f, float f2) {
        this.f3695b.setPivotX(f);
        this.f3695b.setPivotY(f2);
        return this;
    }

    /* renamed from: l */
    public ConstraintProperties m40607l(float f) {
        this.f3695b.setTranslationX(f);
        return this;
    }

    /* renamed from: m */
    public ConstraintProperties m40605m(float f) {
        this.f3695b.setTranslationY(f);
        return this;
    }

    /* renamed from: b */
    public ConstraintProperties m40635b(float f, float f2) {
        this.f3695b.setTranslationX(f);
        this.f3695b.setTranslationY(f2);
        return this;
    }

    /* renamed from: n */
    public ConstraintProperties m40603n(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3695b.setTranslationZ(f);
        }
        return this;
    }

    /* renamed from: f */
    public ConstraintProperties m40618f(int i) {
        this.f3694a.height = i;
        return this;
    }

    /* renamed from: g */
    public ConstraintProperties m40616g(int i) {
        this.f3694a.width = i;
        return this;
    }

    /* renamed from: h */
    public ConstraintProperties m40614h(int i) {
        this.f3694a.f3549af = i;
        return this;
    }

    /* renamed from: i */
    public ConstraintProperties m40612i(int i) {
        this.f3694a.f3548ae = i;
        return this;
    }

    /* renamed from: j */
    public ConstraintProperties m40610j(int i) {
        this.f3694a.f3547ad = i;
        return this;
    }

    /* renamed from: k */
    public ConstraintProperties m40608k(int i) {
        this.f3694a.f3546ac = i;
        return this;
    }

    /* renamed from: l */
    public ConstraintProperties m40606l(int i) {
        this.f3694a.f3545ab = i;
        return this;
    }

    /* renamed from: m */
    public ConstraintProperties m40604m(int i) {
        this.f3694a.f3544aa = i;
        return this;
    }

    /* renamed from: o */
    public ConstraintProperties m40601o(float f) {
        this.f3694a.f3533W = f;
        return this;
    }

    /* renamed from: p */
    public ConstraintProperties m40599p(float f) {
        this.f3694a.f3534X = f;
        return this;
    }

    /* renamed from: n */
    public ConstraintProperties m40602n(int i) {
        this.f3694a.f3535Y = i;
        return this;
    }

    /* renamed from: o */
    public ConstraintProperties m40600o(int i) {
        this.f3694a.f3536Z = i;
        return this;
    }

    /* renamed from: c */
    public ConstraintProperties m40628c(int i, int i2) {
        m40640a(1, i, i == 0 ? 1 : 2, 0);
        m40640a(2, i2, i2 == 0 ? 2 : 1, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i)).m40640a(2, this.f3695b.getId(), 1, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i2)).m40640a(1, this.f3695b.getId(), 2, 0);
        }
        return this;
    }

    /* renamed from: d */
    public ConstraintProperties m40624d(int i, int i2) {
        m40640a(6, i, i == 0 ? 6 : 7, 0);
        m40640a(7, i2, i2 == 0 ? 7 : 6, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i)).m40640a(7, this.f3695b.getId(), 6, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i2)).m40640a(6, this.f3695b.getId(), 7, 0);
        }
        return this;
    }

    /* renamed from: e */
    public ConstraintProperties m40620e(int i, int i2) {
        m40640a(3, i, i == 0 ? 3 : 4, 0);
        m40640a(4, i2, i2 == 0 ? 4 : 3, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i)).m40640a(4, this.f3695b.getId(), 3, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i2)).m40640a(3, this.f3695b.getId(), 4, 0);
        }
        return this;
    }

    /* renamed from: a */
    public ConstraintProperties m40645a() {
        int i = this.f3694a.f3511A;
        int i2 = this.f3694a.f3512B;
        ConstraintLayout.LayoutParams layoutParams = this.f3694a;
        if (!(i == -1 && i2 == -1)) {
            ConstraintProperties bVar = new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i));
            ConstraintProperties bVar2 = new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i2));
            ConstraintLayout.LayoutParams layoutParams2 = this.f3694a;
            if (i == -1 || i2 == -1) {
                ConstraintLayout.LayoutParams layoutParams3 = this.f3694a;
                if (!(i == -1 && i2 == -1)) {
                    int i3 = this.f3694a.f3513C;
                    ConstraintLayout.LayoutParams layoutParams4 = this.f3694a;
                    if (i3 != -1) {
                        bVar.m40640a(4, layoutParams4.f3513C, 4, 0);
                    } else {
                        int i4 = layoutParams4.f3577z;
                        ConstraintLayout.LayoutParams layoutParams5 = this.f3694a;
                        if (i4 != -1) {
                            bVar2.m40640a(3, layoutParams5.f3577z, 3, 0);
                        }
                    }
                }
            } else {
                bVar.m40640a(4, i2, 3, 0);
                bVar2.m40640a(3, i, 4, 0);
            }
        }
        m40625d(3);
        m40625d(4);
        return this;
    }

    /* renamed from: b */
    public ConstraintProperties m40637b() {
        int i = this.f3694a.f3574w;
        int i2 = this.f3694a.f3575x;
        ConstraintLayout.LayoutParams layoutParams = this.f3694a;
        if (i == -1 && i2 == -1) {
            int i3 = layoutParams.f3518H;
            int i4 = this.f3694a.f3520J;
            ConstraintLayout.LayoutParams layoutParams2 = this.f3694a;
            if (!(i3 == -1 && i4 == -1)) {
                ConstraintProperties bVar = new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i3));
                ConstraintProperties bVar2 = new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i4));
                ConstraintLayout.LayoutParams layoutParams3 = this.f3694a;
                if (i3 == -1 || i4 == -1) {
                    ConstraintLayout.LayoutParams layoutParams4 = this.f3694a;
                    if (!(i == -1 && i4 == -1)) {
                        int i5 = this.f3694a.f3576y;
                        ConstraintLayout.LayoutParams layoutParams5 = this.f3694a;
                        if (i5 != -1) {
                            bVar.m40640a(7, layoutParams5.f3576y, 7, 0);
                        } else {
                            int i6 = layoutParams5.f3573v;
                            ConstraintLayout.LayoutParams layoutParams6 = this.f3694a;
                            if (i6 != -1) {
                                bVar2.m40640a(6, layoutParams6.f3573v, 6, 0);
                            }
                        }
                    }
                } else {
                    bVar.m40640a(7, i4, 6, 0);
                    bVar2.m40640a(6, i, 7, 0);
                }
            }
            m40625d(6);
            m40625d(7);
        } else {
            ConstraintProperties bVar3 = new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i));
            ConstraintProperties bVar4 = new ConstraintProperties(((ViewGroup) this.f3695b.getParent()).findViewById(i2));
            ConstraintLayout.LayoutParams layoutParams7 = this.f3694a;
            if (i == -1 || i2 == -1) {
                ConstraintLayout.LayoutParams layoutParams8 = this.f3694a;
                if (!(i == -1 && i2 == -1)) {
                    int i7 = this.f3694a.f3576y;
                    ConstraintLayout.LayoutParams layoutParams9 = this.f3694a;
                    if (i7 != -1) {
                        bVar3.m40640a(2, layoutParams9.f3576y, 2, 0);
                    } else {
                        int i8 = layoutParams9.f3573v;
                        ConstraintLayout.LayoutParams layoutParams10 = this.f3694a;
                        if (i8 != -1) {
                            bVar4.m40640a(1, layoutParams10.f3573v, 1, 0);
                        }
                    }
                }
            } else {
                bVar3.m40640a(2, i2, 1, 0);
                bVar4.m40640a(1, i, 2, 0);
            }
            m40625d(1);
            m40625d(2);
        }
        return this;
    }

    /* renamed from: a */
    public ConstraintProperties m40640a(int i, int i2, int i3, int i4) {
        switch (i) {
            case 1:
                if (i3 == 1) {
                    ConstraintLayout.LayoutParams layoutParams = this.f3694a;
                    layoutParams.f3573v = i2;
                    layoutParams.f3574w = -1;
                } else if (i3 == 2) {
                    ConstraintLayout.LayoutParams layoutParams2 = this.f3694a;
                    layoutParams2.f3574w = i2;
                    layoutParams2.f3573v = -1;
                } else {
                    throw new IllegalArgumentException("Left to " + m40598p(i3) + " undefined");
                }
                this.f3694a.leftMargin = i4;
                break;
            case 2:
                if (i3 == 1) {
                    ConstraintLayout.LayoutParams layoutParams3 = this.f3694a;
                    layoutParams3.f3575x = i2;
                    layoutParams3.f3576y = -1;
                } else if (i3 == 2) {
                    ConstraintLayout.LayoutParams layoutParams4 = this.f3694a;
                    layoutParams4.f3576y = i2;
                    layoutParams4.f3575x = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40598p(i3) + " undefined");
                }
                this.f3694a.rightMargin = i4;
                break;
            case 3:
                if (i3 == 3) {
                    ConstraintLayout.LayoutParams layoutParams5 = this.f3694a;
                    layoutParams5.f3577z = i2;
                    layoutParams5.f3511A = -1;
                    layoutParams5.f3514D = -1;
                } else if (i3 == 4) {
                    ConstraintLayout.LayoutParams layoutParams6 = this.f3694a;
                    layoutParams6.f3511A = i2;
                    layoutParams6.f3577z = -1;
                    layoutParams6.f3514D = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40598p(i3) + " undefined");
                }
                this.f3694a.topMargin = i4;
                break;
            case 4:
                if (i3 == 4) {
                    ConstraintLayout.LayoutParams layoutParams7 = this.f3694a;
                    layoutParams7.f3513C = i2;
                    layoutParams7.f3512B = -1;
                    layoutParams7.f3514D = -1;
                } else if (i3 == 3) {
                    ConstraintLayout.LayoutParams layoutParams8 = this.f3694a;
                    layoutParams8.f3512B = i2;
                    layoutParams8.f3513C = -1;
                    layoutParams8.f3514D = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40598p(i3) + " undefined");
                }
                this.f3694a.bottomMargin = i4;
                break;
            case 5:
                if (i3 == 5) {
                    ConstraintLayout.LayoutParams layoutParams9 = this.f3694a;
                    layoutParams9.f3514D = i2;
                    layoutParams9.f3513C = -1;
                    layoutParams9.f3512B = -1;
                    layoutParams9.f3577z = -1;
                    layoutParams9.f3511A = -1;
                    break;
                } else {
                    throw new IllegalArgumentException("right to " + m40598p(i3) + " undefined");
                }
            case 6:
                if (i3 == 6) {
                    ConstraintLayout.LayoutParams layoutParams10 = this.f3694a;
                    layoutParams10.f3519I = i2;
                    layoutParams10.f3518H = -1;
                } else if (i3 == 7) {
                    ConstraintLayout.LayoutParams layoutParams11 = this.f3694a;
                    layoutParams11.f3518H = i2;
                    layoutParams11.f3519I = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40598p(i3) + " undefined");
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    this.f3694a.setMarginStart(i4);
                    break;
                }
                break;
            case 7:
                if (i3 == 7) {
                    ConstraintLayout.LayoutParams layoutParams12 = this.f3694a;
                    layoutParams12.f3521K = i2;
                    layoutParams12.f3520J = -1;
                } else if (i3 == 6) {
                    ConstraintLayout.LayoutParams layoutParams13 = this.f3694a;
                    layoutParams13.f3520J = i2;
                    layoutParams13.f3521K = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40598p(i3) + " undefined");
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    this.f3694a.setMarginEnd(i4);
                    break;
                }
                break;
            default:
                throw new IllegalArgumentException(m40598p(i) + " to " + m40598p(i3) + " unknown");
        }
        return this;
    }

    public ConstraintProperties(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f3694a = (ConstraintLayout.LayoutParams) layoutParams;
            this.f3695b = view;
            return;
        }
        throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
    }
}
