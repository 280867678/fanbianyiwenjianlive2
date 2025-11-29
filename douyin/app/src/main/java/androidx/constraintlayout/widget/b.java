package androidx.constraintlayout.widget;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: ConstraintProperties.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    public static final int f590c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f591d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = -1;
    public static final int k = 0;
    public static final int l = 0;
    public static final int m = -2;
    public static final int n = 1;
    public static final int o = 0;

    /* renamed from: a  reason: collision with root package name */
    ConstraintLayout.LayoutParams f592a;

    /* renamed from: b  reason: collision with root package name */
    View f593b;

    public b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f592a = (ConstraintLayout.LayoutParams) layoutParams;
            this.f593b = view;
            return;
        }
        throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
    }

    private String p(int i2) {
        switch (i2) {
            case 1:
                return com.google.android.exoplayer2.text.ttml.b.T;
            case 2:
                return com.google.android.exoplayer2.text.ttml.b.V;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return com.google.android.exoplayer2.text.ttml.b.W;
            case 7:
                return com.google.android.exoplayer2.text.ttml.b.X;
            default:
                return "undefined";
        }
    }

    public b a(int i2, int i3, int i4, int i5, int i6, int i7, float f2) {
        if (i4 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (i7 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (f2 <= 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else {
            if (i3 == 1 || i3 == 2) {
                a(1, i2, i3, i4);
                a(2, i5, i6, i7);
                this.f592a.z = f2;
            } else if (i3 == 6 || i3 == 7) {
                a(6, i2, i3, i4);
                a(7, i5, i6, i7);
                this.f592a.z = f2;
            } else {
                a(3, i2, i3, i4);
                a(4, i5, i6, i7);
                this.f592a.A = f2;
            }
            return this;
        }
    }

    public void a() {
    }

    public b b(int i2, int i3, int i4, int i5, int i6, int i7, float f2) {
        a(1, i2, i3, i4);
        a(2, i5, i6, i7);
        this.f592a.z = f2;
        return this;
    }

    public b c(int i2, int i3, int i4, int i5, int i6, int i7, float f2) {
        a(6, i2, i3, i4);
        a(7, i5, i6, i7);
        this.f592a.z = f2;
        return this;
    }

    public b d(int i2, int i3, int i4, int i5, int i6, int i7, float f2) {
        a(3, i2, i3, i4);
        a(4, i5, i6, i7);
        this.f592a.A = f2;
        return this;
    }

    public b e(int i2, int i3) {
        switch (i2) {
            case 1:
                ((ViewGroup.MarginLayoutParams) this.f592a).leftMargin = i3;
                break;
            case 2:
                ((ViewGroup.MarginLayoutParams) this.f592a).rightMargin = i3;
                break;
            case 3:
                ((ViewGroup.MarginLayoutParams) this.f592a).topMargin = i3;
                break;
            case 4:
                ((ViewGroup.MarginLayoutParams) this.f592a).bottomMargin = i3;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.f592a.setMarginStart(i3);
                break;
            case 7:
                this.f592a.setMarginEnd(i3);
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public b f(float f2) {
        this.f593b.setRotationX(f2);
        return this;
    }

    public b g(float f2) {
        this.f593b.setRotationY(f2);
        return this;
    }

    public b h(float f2) {
        this.f593b.setScaleY(f2);
        return this;
    }

    public b i(float f2) {
        return this;
    }

    public b i(int i2) {
        this.f592a.L = i2;
        return this;
    }

    public b j(float f2) {
        this.f593b.setPivotX(f2);
        return this;
    }

    public b k(float f2) {
        this.f593b.setPivotY(f2);
        return this;
    }

    public b l(float f2) {
        this.f593b.setTranslationX(f2);
        return this;
    }

    public b m(int i2) {
        switch (i2) {
            case 1:
                ConstraintLayout.LayoutParams layoutParams = this.f592a;
                layoutParams.e = -1;
                layoutParams.f567d = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = -1;
                layoutParams.t = -1;
                break;
            case 2:
                ConstraintLayout.LayoutParams layoutParams2 = this.f592a;
                layoutParams2.g = -1;
                layoutParams2.f = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = -1;
                layoutParams2.v = -1;
                break;
            case 3:
                ConstraintLayout.LayoutParams layoutParams3 = this.f592a;
                layoutParams3.i = -1;
                layoutParams3.h = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = -1;
                layoutParams3.u = -1;
                break;
            case 4:
                ConstraintLayout.LayoutParams layoutParams4 = this.f592a;
                layoutParams4.j = -1;
                layoutParams4.k = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = -1;
                layoutParams4.w = -1;
                break;
            case 5:
                this.f592a.l = -1;
                break;
            case 6:
                ConstraintLayout.LayoutParams layoutParams5 = this.f592a;
                layoutParams5.p = -1;
                layoutParams5.q = -1;
                layoutParams5.setMarginStart(-1);
                this.f592a.x = -1;
                break;
            case 7:
                ConstraintLayout.LayoutParams layoutParams6 = this.f592a;
                layoutParams6.r = -1;
                layoutParams6.s = -1;
                layoutParams6.setMarginEnd(-1);
                this.f592a.y = -1;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public b n(float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f593b.setTranslationZ(f2);
        }
        return this;
    }

    public b o(float f2) {
        this.f592a.A = f2;
        return this;
    }

    public b p(float f2) {
        this.f592a.F = f2;
        return this;
    }

    public b f(int i2) {
        ((ViewGroup.MarginLayoutParams) this.f592a).height = i2;
        return this;
    }

    public b g(int i2) {
        this.f592a.N = i2;
        return this;
    }

    public b h(int i2) {
        this.f592a.M = i2;
        return this;
    }

    public b j(int i2) {
        this.f592a.K = i2;
        return this;
    }

    public b k(int i2) {
        ((ViewGroup.MarginLayoutParams) this.f592a).width = i2;
        return this;
    }

    public b l(int i2) {
        this.f592a.G = i2;
        return this;
    }

    public b o(int i2) {
        this.f593b.setVisibility(i2);
        return this;
    }

    public b n(int i2) {
        this.f592a.H = i2;
        return this;
    }

    public b b(int i2) {
        if (i2 == 0) {
            a(0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            a(i2, 7, 0, i2, 6, 0, 0.5f);
        }
        return this;
    }

    public b c(int i2) {
        if (i2 == 0) {
            a(0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            a(i2, 4, 0, i2, 3, 0, 0.5f);
        }
        return this;
    }

    public b d(int i2, int i3) {
        switch (i2) {
            case 1:
                this.f592a.t = i3;
                break;
            case 2:
                this.f592a.v = i3;
                break;
            case 3:
                this.f592a.u = i3;
                break;
            case 4:
                this.f592a.w = i3;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.f592a.x = i3;
                break;
            case 7:
                this.f592a.y = i3;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public b b(float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f593b.setElevation(f2);
        }
        return this;
    }

    public b c(float f2) {
        this.f592a.z = f2;
        return this;
    }

    public b c(int i2, int i3) {
        a(3, i2, i2 == 0 ? 3 : 4, 0);
        a(4, i3, i3 == 0 ? 4 : 3, 0);
        if (i2 != 0) {
            new b(((ViewGroup) this.f593b.getParent()).findViewById(i2)).a(4, this.f593b.getId(), 3, 0);
        }
        if (i3 != 0) {
            new b(((ViewGroup) this.f593b.getParent()).findViewById(i3)).a(3, this.f593b.getId(), 4, 0);
        }
        return this;
    }

    public b b(float f2, float f3) {
        this.f593b.setTranslationX(f2);
        this.f593b.setTranslationY(f3);
        return this;
    }

    public b e(float f2) {
        this.f593b.setRotation(f2);
        return this;
    }

    public b b(int i2, int i3) {
        a(6, i2, i2 == 0 ? 6 : 7, 0);
        a(7, i3, i3 == 0 ? 7 : 6, 0);
        if (i2 != 0) {
            new b(((ViewGroup) this.f593b.getParent()).findViewById(i2)).a(7, this.f593b.getId(), 6, 0);
        }
        if (i3 != 0) {
            new b(((ViewGroup) this.f593b.getParent()).findViewById(i3)).a(6, this.f593b.getId(), 7, 0);
        }
        return this;
    }

    public b e(int i2) {
        this.f592a.I = i2;
        return this;
    }

    public b d(int i2) {
        this.f592a.J = i2;
        return this;
    }

    public b a(int i2) {
        if (i2 == 0) {
            a(0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            a(i2, 2, 0, i2, 1, 0, 0.5f);
        }
        return this;
    }

    public b d(float f2) {
        this.f592a.E = f2;
        return this;
    }

    public b a(String str) {
        this.f592a.B = str;
        return this;
    }

    public b c() {
        ConstraintLayout.LayoutParams layoutParams = this.f592a;
        int i2 = layoutParams.i;
        int i3 = layoutParams.j;
        if (!(i2 == -1 && i3 == -1)) {
            b bVar = new b(((ViewGroup) this.f593b.getParent()).findViewById(i2));
            b bVar2 = new b(((ViewGroup) this.f593b.getParent()).findViewById(i3));
            if (i2 != -1 && i3 != -1) {
                bVar.a(4, i3, 3, 0);
                bVar2.a(3, i2, 4, 0);
            } else if (!(i2 == -1 && i3 == -1)) {
                ConstraintLayout.LayoutParams layoutParams2 = this.f592a;
                int i4 = layoutParams2.k;
                if (i4 != -1) {
                    bVar.a(4, i4, 4, 0);
                } else {
                    int i5 = layoutParams2.h;
                    if (i5 != -1) {
                        bVar2.a(3, i5, 3, 0);
                    }
                }
            }
        }
        m(3);
        m(4);
        return this;
    }

    public b a(float f2) {
        this.f593b.setAlpha(f2);
        return this;
    }

    public b a(float f2, float f3) {
        this.f593b.setPivotX(f2);
        this.f593b.setPivotY(f3);
        return this;
    }

    public b b() {
        ConstraintLayout.LayoutParams layoutParams = this.f592a;
        int i2 = layoutParams.e;
        int i3 = layoutParams.f;
        if (i2 == -1 && i3 == -1) {
            int i4 = layoutParams.p;
            int i5 = layoutParams.r;
            if (!(i4 == -1 && i5 == -1)) {
                b bVar = new b(((ViewGroup) this.f593b.getParent()).findViewById(i4));
                b bVar2 = new b(((ViewGroup) this.f593b.getParent()).findViewById(i5));
                if (i4 != -1 && i5 != -1) {
                    bVar.a(7, i5, 6, 0);
                    bVar2.a(6, i2, 7, 0);
                } else if (!(i2 == -1 && i5 == -1)) {
                    ConstraintLayout.LayoutParams layoutParams2 = this.f592a;
                    int i6 = layoutParams2.g;
                    if (i6 != -1) {
                        bVar.a(7, i6, 7, 0);
                    } else {
                        int i7 = layoutParams2.f567d;
                        if (i7 != -1) {
                            bVar2.a(6, i7, 6, 0);
                        }
                    }
                }
            }
            m(6);
            m(7);
        } else {
            b bVar3 = new b(((ViewGroup) this.f593b.getParent()).findViewById(i2));
            b bVar4 = new b(((ViewGroup) this.f593b.getParent()).findViewById(i3));
            if (i2 != -1 && i3 != -1) {
                bVar3.a(2, i3, 1, 0);
                bVar4.a(1, i2, 2, 0);
            } else if (!(i2 == -1 && i3 == -1)) {
                ConstraintLayout.LayoutParams layoutParams3 = this.f592a;
                int i8 = layoutParams3.g;
                if (i8 != -1) {
                    bVar3.a(2, i8, 2, 0);
                } else {
                    int i9 = layoutParams3.f567d;
                    if (i9 != -1) {
                        bVar4.a(1, i9, 1, 0);
                    }
                }
            }
            m(1);
            m(2);
        }
        return this;
    }

    public b a(int i2, int i3) {
        a(1, i2, i2 == 0 ? 1 : 2, 0);
        a(2, i3, i3 == 0 ? 2 : 1, 0);
        if (i2 != 0) {
            new b(((ViewGroup) this.f593b.getParent()).findViewById(i2)).a(2, this.f593b.getId(), 1, 0);
        }
        if (i3 != 0) {
            new b(((ViewGroup) this.f593b.getParent()).findViewById(i3)).a(1, this.f593b.getId(), 2, 0);
        }
        return this;
    }

    public b a(int i2, int i3, int i4, int i5) {
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    ConstraintLayout.LayoutParams layoutParams = this.f592a;
                    layoutParams.f567d = i3;
                    layoutParams.e = -1;
                } else if (i4 == 2) {
                    ConstraintLayout.LayoutParams layoutParams2 = this.f592a;
                    layoutParams2.e = i3;
                    layoutParams2.f567d = -1;
                } else {
                    throw new IllegalArgumentException("Left to " + p(i4) + " undefined");
                }
                ((ViewGroup.MarginLayoutParams) this.f592a).leftMargin = i5;
                break;
            case 2:
                if (i4 == 1) {
                    ConstraintLayout.LayoutParams layoutParams3 = this.f592a;
                    layoutParams3.f = i3;
                    layoutParams3.g = -1;
                } else if (i4 == 2) {
                    ConstraintLayout.LayoutParams layoutParams4 = this.f592a;
                    layoutParams4.g = i3;
                    layoutParams4.f = -1;
                } else {
                    throw new IllegalArgumentException("right to " + p(i4) + " undefined");
                }
                ((ViewGroup.MarginLayoutParams) this.f592a).rightMargin = i5;
                break;
            case 3:
                if (i4 == 3) {
                    ConstraintLayout.LayoutParams layoutParams5 = this.f592a;
                    layoutParams5.h = i3;
                    layoutParams5.i = -1;
                    layoutParams5.l = -1;
                } else if (i4 == 4) {
                    ConstraintLayout.LayoutParams layoutParams6 = this.f592a;
                    layoutParams6.i = i3;
                    layoutParams6.h = -1;
                    layoutParams6.l = -1;
                } else {
                    throw new IllegalArgumentException("right to " + p(i4) + " undefined");
                }
                ((ViewGroup.MarginLayoutParams) this.f592a).topMargin = i5;
                break;
            case 4:
                if (i4 == 4) {
                    ConstraintLayout.LayoutParams layoutParams7 = this.f592a;
                    layoutParams7.k = i3;
                    layoutParams7.j = -1;
                    layoutParams7.l = -1;
                } else if (i4 == 3) {
                    ConstraintLayout.LayoutParams layoutParams8 = this.f592a;
                    layoutParams8.j = i3;
                    layoutParams8.k = -1;
                    layoutParams8.l = -1;
                } else {
                    throw new IllegalArgumentException("right to " + p(i4) + " undefined");
                }
                ((ViewGroup.MarginLayoutParams) this.f592a).bottomMargin = i5;
                break;
            case 5:
                if (i4 == 5) {
                    ConstraintLayout.LayoutParams layoutParams9 = this.f592a;
                    layoutParams9.l = i3;
                    layoutParams9.k = -1;
                    layoutParams9.j = -1;
                    layoutParams9.h = -1;
                    layoutParams9.i = -1;
                    break;
                } else {
                    throw new IllegalArgumentException("right to " + p(i4) + " undefined");
                }
            case 6:
                if (i4 == 6) {
                    ConstraintLayout.LayoutParams layoutParams10 = this.f592a;
                    layoutParams10.q = i3;
                    layoutParams10.p = -1;
                } else if (i4 == 7) {
                    ConstraintLayout.LayoutParams layoutParams11 = this.f592a;
                    layoutParams11.p = i3;
                    layoutParams11.q = -1;
                } else {
                    throw new IllegalArgumentException("right to " + p(i4) + " undefined");
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    this.f592a.setMarginStart(i5);
                    break;
                }
                break;
            case 7:
                if (i4 == 7) {
                    ConstraintLayout.LayoutParams layoutParams12 = this.f592a;
                    layoutParams12.s = i3;
                    layoutParams12.r = -1;
                } else if (i4 == 6) {
                    ConstraintLayout.LayoutParams layoutParams13 = this.f592a;
                    layoutParams13.r = i3;
                    layoutParams13.s = -1;
                } else {
                    throw new IllegalArgumentException("right to " + p(i4) + " undefined");
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    this.f592a.setMarginEnd(i5);
                    break;
                }
                break;
            default:
                throw new IllegalArgumentException(p(i2) + " to " + p(i4) + " unknown");
        }
        return this;
    }

    public b m(float f2) {
        this.f593b.setTranslationY(f2);
        return this;
    }
}
