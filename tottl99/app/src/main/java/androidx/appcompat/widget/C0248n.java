package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.core.content.p005d.C0466f;
import androidx.core.widget.AbstractC0489b;
import androidx.core.widget.C0496i;
import java.lang.ref.WeakReference;
import java.util.Locale;
import p006b.p007a.C0854j;
import p006b.p028g.p038l.C1132w;

/* renamed from: androidx.appcompat.widget.n */
/* loaded from: classes.dex */
public class C0248n {

    /* renamed from: a */
    private final TextView f1218a;

    /* renamed from: b */
    private C0226e0 f1219b;

    /* renamed from: c */
    private C0226e0 f1220c;

    /* renamed from: d */
    private C0226e0 f1221d;

    /* renamed from: e */
    private C0226e0 f1222e;

    /* renamed from: f */
    private C0226e0 f1223f;

    /* renamed from: g */
    private C0226e0 f1224g;

    /* renamed from: h */
    private C0226e0 f1225h;

    /* renamed from: i */
    private final C0251o f1226i;

    /* renamed from: j */
    private int f1227j = 0;

    /* renamed from: k */
    private int f1228k = -1;

    /* renamed from: l */
    private Typeface f1229l;

    /* renamed from: m */
    private boolean f1230m;

    /* renamed from: androidx.appcompat.widget.n$a */
    /* loaded from: classes.dex */
    public class C0249a extends C0466f.AbstractC0467a {

        /* renamed from: a */
        final /* synthetic */ int f1231a;

        /* renamed from: b */
        final /* synthetic */ int f1232b;

        /* renamed from: c */
        final /* synthetic */ WeakReference f1233c;

        C0249a(int i, int i2, WeakReference weakReference) {
            C0248n.this = r1;
            this.f1231a = i;
            this.f1232b = i2;
            this.f1233c = weakReference;
        }

        @Override // androidx.core.content.p005d.C0466f.AbstractC0467a
        /* renamed from: c */
        public void mo1813c(int i) {
        }

        @Override // androidx.core.content.p005d.C0466f.AbstractC0467a
        /* renamed from: d */
        public void mo1814d(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f1231a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f1232b & 2) != 0);
            }
            C0248n.this.mo1802n(this.f1233c, typeface);
        }
    }

    public C0248n(TextView textView) {
        this.f1218a = textView;
        this.f1226i = new C0251o(textView);
    }

    /* renamed from: A */
    private void m1300A(int i, float f) {
        this.f1226i.mo1829y(i, f);
    }

    /* renamed from: B */
    private void m1301B(Context context, C0231g0 c0231g0) {
        String mo1714o;
        Typeface create;
        Typeface typeface;
        this.f1227j = c0231g0.mo1710k(C0854j.f4552c3, this.f1227j);
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 28) {
            int mo1710k = c0231g0.mo1710k(C0854j.f4577h3, -1);
            this.f1228k = mo1710k;
            if (mo1710k != -1) {
                this.f1227j = (this.f1227j & 2) | 0;
            }
        }
        int i2 = C0854j.f4572g3;
        if (!c0231g0.mo1718s(i2) && !c0231g0.mo1718s(C0854j.f4582i3)) {
            int i3 = C0854j.f4547b3;
            if (!c0231g0.mo1718s(i3)) {
                return;
            }
            this.f1230m = false;
            int mo1710k2 = c0231g0.mo1710k(i3, 1);
            if (mo1710k2 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (mo1710k2 == 2) {
                typeface = Typeface.SERIF;
            } else if (mo1710k2 != 3) {
                return;
            } else {
                typeface = Typeface.MONOSPACE;
            }
            this.f1229l = typeface;
            return;
        }
        this.f1229l = null;
        int i4 = C0854j.f4582i3;
        if (c0231g0.mo1718s(i4)) {
            i2 = i4;
        }
        int i5 = this.f1228k;
        int i6 = this.f1227j;
        if (!context.isRestricted()) {
            try {
                Typeface mo1709j = c0231g0.mo1709j(i2, this.f1227j, new C0249a(i5, i6, new WeakReference(this.f1218a)));
                if (mo1709j != null) {
                    if (i >= 28 && this.f1228k != -1) {
                        mo1709j = Typeface.create(Typeface.create(mo1709j, 0), this.f1228k, (this.f1227j & 2) != 0);
                    }
                    this.f1229l = mo1709j;
                }
                this.f1230m = this.f1229l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1229l != null || (mo1714o = c0231g0.mo1714o(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1228k == -1) {
            create = Typeface.create(mo1714o, this.f1227j);
        } else {
            Typeface create2 = Typeface.create(mo1714o, 0);
            int i7 = this.f1228k;
            if ((this.f1227j & 2) != 0) {
                z = true;
            }
            create = Typeface.create(create2, i7, z);
        }
        this.f1229l = create;
    }

    /* renamed from: a */
    private void m1302a(Drawable drawable, C0226e0 c0226e0) {
        if (drawable == null || c0226e0 == null) {
            return;
        }
        C0229g.m1174i(drawable, c0226e0, this.f1218a.getDrawableState());
    }

    /* renamed from: d */
    private static C0226e0 m1303d(Context context, C0229g c0229g, int i) {
        ColorStateList mo1693f = c0229g.mo1693f(context, i);
        if (mo1693f != null) {
            C0226e0 c0226e0 = new C0226e0();
            c0226e0.f1136d = true;
            c0226e0.f1133a = mo1693f;
            return c0226e0;
        }
        return null;
    }

    /* renamed from: x */
    private void m1304x(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f1218a.getCompoundDrawablesRelative();
            TextView textView = this.f1218a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        } else if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
        } else {
            if (i >= 17) {
                Drawable[] compoundDrawablesRelative2 = this.f1218a.getCompoundDrawablesRelative();
                if (compoundDrawablesRelative2[0] != null || compoundDrawablesRelative2[2] != null) {
                    TextView textView2 = this.f1218a;
                    Drawable drawable7 = compoundDrawablesRelative2[0];
                    if (drawable2 == null) {
                        drawable2 = compoundDrawablesRelative2[1];
                    }
                    Drawable drawable8 = compoundDrawablesRelative2[2];
                    if (drawable4 == null) {
                        drawable4 = compoundDrawablesRelative2[3];
                    }
                    textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                    return;
                }
            }
            Drawable[] compoundDrawables = this.f1218a.getCompoundDrawables();
            TextView textView3 = this.f1218a;
            if (drawable == null) {
                drawable = compoundDrawables[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawables[1];
            }
            if (drawable3 == null) {
                drawable3 = compoundDrawables[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawables[3];
            }
            textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }
    }

    /* renamed from: y */
    private void m1305y() {
        C0226e0 c0226e0 = this.f1225h;
        this.f1219b = c0226e0;
        this.f1220c = c0226e0;
        this.f1221d = c0226e0;
        this.f1222e = c0226e0;
        this.f1223f = c0226e0;
        this.f1224g = c0226e0;
    }

    /* renamed from: b */
    public void mo1791b() {
        if (this.f1219b != null || this.f1220c != null || this.f1221d != null || this.f1222e != null) {
            Drawable[] compoundDrawables = this.f1218a.getCompoundDrawables();
            m1302a(compoundDrawables[0], this.f1219b);
            m1302a(compoundDrawables[1], this.f1220c);
            m1302a(compoundDrawables[2], this.f1221d);
            m1302a(compoundDrawables[3], this.f1222e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f1223f == null && this.f1224g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.f1218a.getCompoundDrawablesRelative();
            m1302a(compoundDrawablesRelative[0], this.f1223f);
            m1302a(compoundDrawablesRelative[2], this.f1224g);
        }
    }

    /* renamed from: c */
    public void mo1792c() {
        this.f1226i.mo1816b();
    }

    /* renamed from: e */
    public int mo1793e() {
        return this.f1226i.mo1818j();
    }

    /* renamed from: f */
    public int mo1794f() {
        return this.f1226i.mo1819k();
    }

    /* renamed from: g */
    public int mo1795g() {
        return this.f1226i.mo1820l();
    }

    /* renamed from: h */
    public int[] mo1796h() {
        return this.f1226i.mo1821m();
    }

    /* renamed from: i */
    public int mo1797i() {
        return this.f1226i.mo1822n();
    }

    /* renamed from: j */
    public ColorStateList mo1798j() {
        C0226e0 c0226e0 = this.f1225h;
        if (c0226e0 != null) {
            return c0226e0.f1133a;
        }
        return null;
    }

    /* renamed from: k */
    public PorterDuff.Mode mo1799k() {
        C0226e0 c0226e0 = this.f1225h;
        if (c0226e0 != null) {
            return c0226e0.f1134b;
        }
        return null;
    }

    /* renamed from: l */
    public boolean mo1800l() {
        return this.f1226i.mo1824s();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e9  */
    @SuppressLint({"NewApi"})
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1801m(AttributeSet attributeSet, int i) {
        String str;
        ColorStateList colorStateList;
        String str2;
        boolean z;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        boolean z2;
        String str3;
        int i2;
        int i3;
        String str4;
        C0229g c0229g;
        Typeface typeface;
        C0231g0 m1192u;
        int i4;
        int i5;
        int i6;
        int mo1705f;
        int mo1705f2;
        int mo1705f3;
        int[] mo1821m;
        Context context = this.f1218a.getContext();
        C0229g m1171b = C0229g.m1171b();
        int[] iArr = C0854j.f4549c0;
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, iArr, i, 0);
        TextView textView = this.f1218a;
        C1132w.m6315l0(textView, textView.getContext(), iArr, attributeSet, m1193v.mo1717r(), i, 0);
        int mo1713n = m1193v.mo1713n(C0854j.f4554d0, -1);
        int i7 = C0854j.f4569g0;
        if (m1193v.mo1718s(i7)) {
            this.f1219b = m1303d(context, m1171b, m1193v.mo1713n(i7, 0));
        }
        int i8 = C0854j.f4559e0;
        if (m1193v.mo1718s(i8)) {
            this.f1220c = m1303d(context, m1171b, m1193v.mo1713n(i8, 0));
        }
        int i9 = C0854j.f4574h0;
        if (m1193v.mo1718s(i9)) {
            this.f1221d = m1303d(context, m1171b, m1193v.mo1713n(i9, 0));
        }
        int i10 = C0854j.f4564f0;
        if (m1193v.mo1718s(i10)) {
            this.f1222e = m1303d(context, m1171b, m1193v.mo1713n(i10, 0));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 17) {
            int i12 = C0854j.f4579i0;
            if (m1193v.mo1718s(i12)) {
                this.f1223f = m1303d(context, m1171b, m1193v.mo1713n(i12, 0));
            }
            int i13 = C0854j.f4584j0;
            if (m1193v.mo1718s(i13)) {
                this.f1224g = m1303d(context, m1171b, m1193v.mo1713n(i13, 0));
            }
        }
        m1193v.mo1719w();
        boolean z3 = this.f1218a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (mo1713n != -1) {
            C0231g0 m1191t = C0231g0.m1191t(context, mo1713n, C0854j.f4535Z2);
            if (!z3) {
                int i14 = C0854j.f4592k3;
                if (m1191t.mo1718s(i14)) {
                    z = m1191t.mo1700a(i14, false);
                    z2 = true;
                    m1301B(context, m1191t);
                    if (i11 >= 23) {
                        int i15 = C0854j.f4557d3;
                        colorStateList = m1191t.mo1718s(i15) ? m1191t.mo1702c(i15) : null;
                        int i16 = C0854j.f4562e3;
                        colorStateList2 = m1191t.mo1718s(i16) ? m1191t.mo1702c(i16) : null;
                        int i17 = C0854j.f4567f3;
                        if (m1191t.mo1718s(i17)) {
                            colorStateList3 = m1191t.mo1702c(i17);
                            int i18 = C0854j.f4597l3;
                            str2 = m1191t.mo1718s(i18) ? m1191t.mo1714o(i18) : null;
                            if (i11 >= 26) {
                                int i19 = C0854j.f4587j3;
                                if (m1191t.mo1718s(i19)) {
                                    str = m1191t.mo1714o(i19);
                                    m1191t.mo1719w();
                                }
                            }
                            str = null;
                            m1191t.mo1719w();
                        }
                    } else {
                        colorStateList = null;
                        colorStateList2 = null;
                    }
                    colorStateList3 = null;
                    int i182 = C0854j.f4597l3;
                    if (m1191t.mo1718s(i182)) {
                    }
                    if (i11 >= 26) {
                    }
                    str = null;
                    m1191t.mo1719w();
                }
            }
            z = false;
            z2 = false;
            m1301B(context, m1191t);
            if (i11 >= 23) {
            }
            colorStateList3 = null;
            int i1822 = C0854j.f4597l3;
            if (m1191t.mo1718s(i1822)) {
            }
            if (i11 >= 26) {
            }
            str = null;
            m1191t.mo1719w();
        } else {
            str = null;
            colorStateList = null;
            str2 = null;
            z = false;
            colorStateList2 = null;
            colorStateList3 = null;
            z2 = false;
        }
        C0231g0 m1193v2 = C0231g0.m1193v(context, attributeSet, C0854j.f4535Z2, i, 0);
        if (!z3) {
            int i20 = C0854j.f4592k3;
            if (m1193v2.mo1718s(i20)) {
                str3 = str;
                z = m1193v2.mo1700a(i20, false);
                i2 = 23;
                z2 = true;
                if (i11 < i2) {
                    int i21 = C0854j.f4557d3;
                    if (m1193v2.mo1718s(i21)) {
                        colorStateList = m1193v2.mo1702c(i21);
                    }
                    int i22 = C0854j.f4562e3;
                    if (m1193v2.mo1718s(i22)) {
                        colorStateList2 = m1193v2.mo1702c(i22);
                    }
                    int i23 = C0854j.f4567f3;
                    if (m1193v2.mo1718s(i23)) {
                        colorStateList3 = m1193v2.mo1702c(i23);
                    }
                }
                i3 = C0854j.f4597l3;
                if (m1193v2.mo1718s(i3)) {
                    str2 = m1193v2.mo1714o(i3);
                }
                if (i11 >= 26) {
                    int i24 = C0854j.f4587j3;
                    if (m1193v2.mo1718s(i24)) {
                        str4 = m1193v2.mo1714o(i24);
                        if (i11 >= 28) {
                            int i25 = C0854j.f4541a3;
                            if (m1193v2.mo1718s(i25)) {
                                c0229g = m1171b;
                                if (m1193v2.mo1705f(i25, -1) == 0) {
                                    this.f1218a.setTextSize(0, 0.0f);
                                }
                                m1301B(context, m1193v2);
                                m1193v2.mo1719w();
                                if (colorStateList != null) {
                                    this.f1218a.setTextColor(colorStateList);
                                }
                                if (colorStateList2 != null) {
                                    this.f1218a.setHintTextColor(colorStateList2);
                                }
                                if (colorStateList3 != null) {
                                    this.f1218a.setLinkTextColor(colorStateList3);
                                }
                                if (!z3 && z2) {
                                    mo1806r(z);
                                }
                                typeface = this.f1229l;
                                if (typeface != null) {
                                    if (this.f1228k == -1) {
                                        this.f1218a.setTypeface(typeface, this.f1227j);
                                    } else {
                                        this.f1218a.setTypeface(typeface);
                                    }
                                }
                                if (str4 != null) {
                                    this.f1218a.setFontVariationSettings(str4);
                                }
                                if (str2 != null) {
                                    if (i11 >= 24) {
                                        this.f1218a.setTextLocales(LocaleList.forLanguageTags(str2));
                                    } else if (i11 >= 21) {
                                        this.f1218a.setTextLocale(Locale.forLanguageTag(str2.substring(0, str2.indexOf(44))));
                                    }
                                }
                                this.f1226i.mo1825t(attributeSet, i);
                                if (AbstractC0489b.f2904E && this.f1226i.mo1822n() != 0) {
                                    mo1821m = this.f1226i.mo1821m();
                                    if (mo1821m.length > 0) {
                                        if (this.f1218a.getAutoSizeStepGranularity() != -1.0f) {
                                            this.f1218a.setAutoSizeTextTypeUniformWithConfiguration(this.f1226i.mo1819k(), this.f1226i.mo1818j(), this.f1226i.mo1820l(), 0);
                                        } else {
                                            this.f1218a.setAutoSizeTextTypeUniformWithPresetSizes(mo1821m, 0);
                                        }
                                    }
                                }
                                m1192u = C0231g0.m1192u(context, attributeSet, C0854j.f4589k0);
                                int mo1713n2 = m1192u.mo1713n(C0854j.f4629s0, -1);
                                C0229g c0229g2 = c0229g;
                                Drawable mo1691c = mo1713n2 == -1 ? c0229g2.mo1691c(context, mo1713n2) : null;
                                int mo1713n3 = m1192u.mo1713n(C0854j.f4654x0, -1);
                                Drawable mo1691c2 = mo1713n3 == -1 ? c0229g2.mo1691c(context, mo1713n3) : null;
                                int mo1713n4 = m1192u.mo1713n(C0854j.f4634t0, -1);
                                Drawable mo1691c3 = mo1713n4 == -1 ? c0229g2.mo1691c(context, mo1713n4) : null;
                                int mo1713n5 = m1192u.mo1713n(C0854j.f4619q0, -1);
                                Drawable mo1691c4 = mo1713n5 == -1 ? c0229g2.mo1691c(context, mo1713n5) : null;
                                int mo1713n6 = m1192u.mo1713n(C0854j.f4639u0, -1);
                                Drawable mo1691c5 = mo1713n6 == -1 ? c0229g2.mo1691c(context, mo1713n6) : null;
                                int mo1713n7 = m1192u.mo1713n(C0854j.f4624r0, -1);
                                m1304x(mo1691c, mo1691c2, mo1691c3, mo1691c4, mo1691c5, mo1713n7 == -1 ? c0229g2.mo1691c(context, mo1713n7) : null);
                                i4 = C0854j.f4644v0;
                                if (m1192u.mo1718s(i4)) {
                                    C0496i.m2701j(this.f1218a, m1192u.mo1702c(i4));
                                }
                                i5 = C0854j.f4649w0;
                                if (!m1192u.mo1718s(i5)) {
                                    i6 = -1;
                                    C0496i.m2702k(this.f1218a, C0257r.m1404e(m1192u.mo1710k(i5, -1), null));
                                } else {
                                    i6 = -1;
                                }
                                mo1705f = m1192u.mo1705f(C0854j.f4659y0, i6);
                                mo1705f2 = m1192u.mo1705f(C0854j.f4664z0, i6);
                                mo1705f3 = m1192u.mo1705f(C0854j.f4408A0, i6);
                                m1192u.mo1719w();
                                if (mo1705f != i6) {
                                    C0496i.m2704m(this.f1218a, mo1705f);
                                }
                                if (mo1705f2 != i6) {
                                    C0496i.m2705n(this.f1218a, mo1705f2);
                                }
                                if (mo1705f3 != i6) {
                                    return;
                                }
                                C0496i.m2706o(this.f1218a, mo1705f3);
                                return;
                            }
                        }
                        c0229g = m1171b;
                        m1301B(context, m1193v2);
                        m1193v2.mo1719w();
                        if (colorStateList != null) {
                        }
                        if (colorStateList2 != null) {
                        }
                        if (colorStateList3 != null) {
                        }
                        if (!z3) {
                            mo1806r(z);
                        }
                        typeface = this.f1229l;
                        if (typeface != null) {
                        }
                        if (str4 != null) {
                        }
                        if (str2 != null) {
                        }
                        this.f1226i.mo1825t(attributeSet, i);
                        if (AbstractC0489b.f2904E) {
                            mo1821m = this.f1226i.mo1821m();
                            if (mo1821m.length > 0) {
                            }
                        }
                        m1192u = C0231g0.m1192u(context, attributeSet, C0854j.f4589k0);
                        int mo1713n22 = m1192u.mo1713n(C0854j.f4629s0, -1);
                        C0229g c0229g22 = c0229g;
                        if (mo1713n22 == -1) {
                        }
                        int mo1713n32 = m1192u.mo1713n(C0854j.f4654x0, -1);
                        if (mo1713n32 == -1) {
                        }
                        int mo1713n42 = m1192u.mo1713n(C0854j.f4634t0, -1);
                        if (mo1713n42 == -1) {
                        }
                        int mo1713n52 = m1192u.mo1713n(C0854j.f4619q0, -1);
                        if (mo1713n52 == -1) {
                        }
                        int mo1713n62 = m1192u.mo1713n(C0854j.f4639u0, -1);
                        if (mo1713n62 == -1) {
                        }
                        int mo1713n72 = m1192u.mo1713n(C0854j.f4624r0, -1);
                        m1304x(mo1691c, mo1691c2, mo1691c3, mo1691c4, mo1691c5, mo1713n72 == -1 ? c0229g22.mo1691c(context, mo1713n72) : null);
                        i4 = C0854j.f4644v0;
                        if (m1192u.mo1718s(i4)) {
                        }
                        i5 = C0854j.f4649w0;
                        if (!m1192u.mo1718s(i5)) {
                        }
                        mo1705f = m1192u.mo1705f(C0854j.f4659y0, i6);
                        mo1705f2 = m1192u.mo1705f(C0854j.f4664z0, i6);
                        mo1705f3 = m1192u.mo1705f(C0854j.f4408A0, i6);
                        m1192u.mo1719w();
                        if (mo1705f != i6) {
                        }
                        if (mo1705f2 != i6) {
                        }
                        if (mo1705f3 != i6) {
                        }
                    }
                }
                str4 = str3;
                if (i11 >= 28) {
                }
                c0229g = m1171b;
                m1301B(context, m1193v2);
                m1193v2.mo1719w();
                if (colorStateList != null) {
                }
                if (colorStateList2 != null) {
                }
                if (colorStateList3 != null) {
                }
                if (!z3) {
                }
                typeface = this.f1229l;
                if (typeface != null) {
                }
                if (str4 != null) {
                }
                if (str2 != null) {
                }
                this.f1226i.mo1825t(attributeSet, i);
                if (AbstractC0489b.f2904E) {
                }
                m1192u = C0231g0.m1192u(context, attributeSet, C0854j.f4589k0);
                int mo1713n222 = m1192u.mo1713n(C0854j.f4629s0, -1);
                C0229g c0229g222 = c0229g;
                if (mo1713n222 == -1) {
                }
                int mo1713n322 = m1192u.mo1713n(C0854j.f4654x0, -1);
                if (mo1713n322 == -1) {
                }
                int mo1713n422 = m1192u.mo1713n(C0854j.f4634t0, -1);
                if (mo1713n422 == -1) {
                }
                int mo1713n522 = m1192u.mo1713n(C0854j.f4619q0, -1);
                if (mo1713n522 == -1) {
                }
                int mo1713n622 = m1192u.mo1713n(C0854j.f4639u0, -1);
                if (mo1713n622 == -1) {
                }
                int mo1713n722 = m1192u.mo1713n(C0854j.f4624r0, -1);
                m1304x(mo1691c, mo1691c2, mo1691c3, mo1691c4, mo1691c5, mo1713n722 == -1 ? c0229g222.mo1691c(context, mo1713n722) : null);
                i4 = C0854j.f4644v0;
                if (m1192u.mo1718s(i4)) {
                }
                i5 = C0854j.f4649w0;
                if (!m1192u.mo1718s(i5)) {
                }
                mo1705f = m1192u.mo1705f(C0854j.f4659y0, i6);
                mo1705f2 = m1192u.mo1705f(C0854j.f4664z0, i6);
                mo1705f3 = m1192u.mo1705f(C0854j.f4408A0, i6);
                m1192u.mo1719w();
                if (mo1705f != i6) {
                }
                if (mo1705f2 != i6) {
                }
                if (mo1705f3 != i6) {
                }
            }
        }
        str3 = str;
        i2 = 23;
        if (i11 < i2) {
        }
        i3 = C0854j.f4597l3;
        if (m1193v2.mo1718s(i3)) {
        }
        if (i11 >= 26) {
        }
        str4 = str3;
        if (i11 >= 28) {
        }
        c0229g = m1171b;
        m1301B(context, m1193v2);
        m1193v2.mo1719w();
        if (colorStateList != null) {
        }
        if (colorStateList2 != null) {
        }
        if (colorStateList3 != null) {
        }
        if (!z3) {
        }
        typeface = this.f1229l;
        if (typeface != null) {
        }
        if (str4 != null) {
        }
        if (str2 != null) {
        }
        this.f1226i.mo1825t(attributeSet, i);
        if (AbstractC0489b.f2904E) {
        }
        m1192u = C0231g0.m1192u(context, attributeSet, C0854j.f4589k0);
        int mo1713n2222 = m1192u.mo1713n(C0854j.f4629s0, -1);
        C0229g c0229g2222 = c0229g;
        if (mo1713n2222 == -1) {
        }
        int mo1713n3222 = m1192u.mo1713n(C0854j.f4654x0, -1);
        if (mo1713n3222 == -1) {
        }
        int mo1713n4222 = m1192u.mo1713n(C0854j.f4634t0, -1);
        if (mo1713n4222 == -1) {
        }
        int mo1713n5222 = m1192u.mo1713n(C0854j.f4619q0, -1);
        if (mo1713n5222 == -1) {
        }
        int mo1713n6222 = m1192u.mo1713n(C0854j.f4639u0, -1);
        if (mo1713n6222 == -1) {
        }
        int mo1713n7222 = m1192u.mo1713n(C0854j.f4624r0, -1);
        m1304x(mo1691c, mo1691c2, mo1691c3, mo1691c4, mo1691c5, mo1713n7222 == -1 ? c0229g2222.mo1691c(context, mo1713n7222) : null);
        i4 = C0854j.f4644v0;
        if (m1192u.mo1718s(i4)) {
        }
        i5 = C0854j.f4649w0;
        if (!m1192u.mo1718s(i5)) {
        }
        mo1705f = m1192u.mo1705f(C0854j.f4659y0, i6);
        mo1705f2 = m1192u.mo1705f(C0854j.f4664z0, i6);
        mo1705f3 = m1192u.mo1705f(C0854j.f4408A0, i6);
        m1192u.mo1719w();
        if (mo1705f != i6) {
        }
        if (mo1705f2 != i6) {
        }
        if (mo1705f3 != i6) {
        }
    }

    /* renamed from: n */
    void mo1802n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1230m) {
            this.f1229l = typeface;
            TextView textView = weakReference.get();
            if (textView == null) {
                return;
            }
            textView.setTypeface(typeface, this.f1227j);
        }
    }

    /* renamed from: o */
    public void mo1803o(boolean z, int i, int i2, int i3, int i4) {
        if (!AbstractC0489b.f2904E) {
            mo1792c();
        }
    }

    /* renamed from: p */
    public void mo1804p() {
        mo1791b();
    }

    /* renamed from: q */
    public void mo1805q(Context context, int i) {
        String mo1714o;
        ColorStateList mo1702c;
        C0231g0 m1191t = C0231g0.m1191t(context, i, C0854j.f4535Z2);
        int i2 = C0854j.f4592k3;
        if (m1191t.mo1718s(i2)) {
            mo1806r(m1191t.mo1700a(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            int i4 = C0854j.f4557d3;
            if (m1191t.mo1718s(i4) && (mo1702c = m1191t.mo1702c(i4)) != null) {
                this.f1218a.setTextColor(mo1702c);
            }
        }
        int i5 = C0854j.f4541a3;
        if (m1191t.mo1718s(i5) && m1191t.mo1705f(i5, -1) == 0) {
            this.f1218a.setTextSize(0, 0.0f);
        }
        m1301B(context, m1191t);
        if (i3 >= 26) {
            int i6 = C0854j.f4587j3;
            if (m1191t.mo1718s(i6) && (mo1714o = m1191t.mo1714o(i6)) != null) {
                this.f1218a.setFontVariationSettings(mo1714o);
            }
        }
        m1191t.mo1719w();
        Typeface typeface = this.f1229l;
        if (typeface != null) {
            this.f1218a.setTypeface(typeface, this.f1227j);
        }
    }

    /* renamed from: r */
    public void mo1806r(boolean z) {
        this.f1218a.setAllCaps(z);
    }

    /* renamed from: s */
    public void mo1807s(int i, int i2, int i3, int i4) {
        this.f1226i.mo1826u(i, i2, i3, i4);
    }

    /* renamed from: t */
    public void mo1808t(int[] iArr, int i) {
        this.f1226i.mo1827v(iArr, i);
    }

    /* renamed from: u */
    public void mo1809u(int i) {
        this.f1226i.mo1828w(i);
    }

    /* renamed from: v */
    public void mo1810v(ColorStateList colorStateList) {
        if (this.f1225h == null) {
            this.f1225h = new C0226e0();
        }
        C0226e0 c0226e0 = this.f1225h;
        c0226e0.f1133a = colorStateList;
        c0226e0.f1136d = colorStateList != null;
        m1305y();
    }

    /* renamed from: w */
    public void mo1811w(PorterDuff.Mode mode) {
        if (this.f1225h == null) {
            this.f1225h = new C0226e0();
        }
        C0226e0 c0226e0 = this.f1225h;
        c0226e0.f1134b = mode;
        c0226e0.f1135c = mode != null;
        m1305y();
    }

    /* renamed from: z */
    public void mo1812z(int i, float f) {
        if (AbstractC0489b.f2904E || mo1800l()) {
            return;
        }
        m1300A(i, f);
    }
}
