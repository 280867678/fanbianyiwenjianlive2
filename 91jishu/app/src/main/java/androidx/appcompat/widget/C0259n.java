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
import androidx.core.content.p005d.C0477f;
import androidx.core.widget.AbstractC0500b;
import androidx.core.widget.C0507i;
import java.lang.ref.WeakReference;
import java.util.Locale;
import p006b.p007a.C0872j;
import p006b.p028g.p038l.C1150w;

/* renamed from: androidx.appcompat.widget.n */
/* loaded from: classes.dex */
public class C0259n {

    /* renamed from: a */
    private final TextView f1218a;

    /* renamed from: b */
    private C0237e0 f1219b;

    /* renamed from: c */
    private C0237e0 f1220c;

    /* renamed from: d */
    private C0237e0 f1221d;

    /* renamed from: e */
    private C0237e0 f1222e;

    /* renamed from: f */
    private C0237e0 f1223f;

    /* renamed from: g */
    private C0237e0 f1224g;

    /* renamed from: h */
    private C0237e0 f1225h;

    /* renamed from: i */
    private final C0262o f1226i;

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
    public class C0260a extends C0477f.AbstractC0478a {

        /* renamed from: a */
        final /* synthetic */ int f1231a;

        /* renamed from: b */
        final /* synthetic */ int f1232b;

        /* renamed from: c */
        final /* synthetic */ WeakReference f1233c;

        C0260a(int i, int i2, WeakReference weakReference) {
            C0259n.this = r1;
            this.f1231a = i;
            this.f1232b = i2;
            this.f1233c = weakReference;
        }

        @Override // androidx.core.content.p005d.C0477f.AbstractC0478a
        /* renamed from: c */
        public void mo16626c(int i) {
        }

        @Override // androidx.core.content.p005d.C0477f.AbstractC0478a
        /* renamed from: d */
        public void mo16625d(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f1231a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f1232b & 2) != 0);
            }
            C0259n.this.m25625n(this.f1233c, typeface);
        }
    }

    public C0259n(TextView textView) {
        this.f1218a = textView;
        this.f1226i = new C0262o(textView);
    }

    /* renamed from: A */
    private void m25640A(int i, float f) {
        this.f1226i.m25582y(i, f);
    }

    /* renamed from: B */
    private void m25639B(Context context, C0242g0 c0242g0) {
        String m25707o;
        Typeface create;
        Typeface typeface;
        this.f1227j = c0242g0.m25711k(C0872j.f4558c3, this.f1227j);
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 28) {
            int m25711k = c0242g0.m25711k(C0872j.f4583h3, -1);
            this.f1228k = m25711k;
            if (m25711k != -1) {
                this.f1227j = (this.f1227j & 2) | 0;
            }
        }
        int i2 = C0872j.f4578g3;
        if (!c0242g0.m25703s(i2) && !c0242g0.m25703s(C0872j.f4588i3)) {
            int i3 = C0872j.f4553b3;
            if (!c0242g0.m25703s(i3)) {
                return;
            }
            this.f1230m = false;
            int m25711k2 = c0242g0.m25711k(i3, 1);
            if (m25711k2 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (m25711k2 == 2) {
                typeface = Typeface.SERIF;
            } else if (m25711k2 != 3) {
                return;
            } else {
                typeface = Typeface.MONOSPACE;
            }
            this.f1229l = typeface;
            return;
        }
        this.f1229l = null;
        int i4 = C0872j.f4588i3;
        if (c0242g0.m25703s(i4)) {
            i2 = i4;
        }
        int i5 = this.f1228k;
        int i6 = this.f1227j;
        if (!context.isRestricted()) {
            try {
                Typeface m25712j = c0242g0.m25712j(i2, this.f1227j, new C0260a(i5, i6, new WeakReference(this.f1218a)));
                if (m25712j != null) {
                    if (i >= 28 && this.f1228k != -1) {
                        m25712j = Typeface.create(Typeface.create(m25712j, 0), this.f1228k, (this.f1227j & 2) != 0);
                    }
                    this.f1229l = m25712j;
                }
                this.f1230m = this.f1229l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1229l != null || (m25707o = c0242g0.m25707o(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1228k == -1) {
            create = Typeface.create(m25707o, this.f1227j);
        } else {
            Typeface create2 = Typeface.create(m25707o, 0);
            int i7 = this.f1228k;
            if ((this.f1227j & 2) != 0) {
                z = true;
            }
            create = Typeface.create(create2, i7, z);
        }
        this.f1229l = create;
    }

    /* renamed from: a */
    private void m25638a(Drawable drawable, C0237e0 c0237e0) {
        if (drawable == null || c0237e0 == null) {
            return;
        }
        C0240g.m25729i(drawable, c0237e0, this.f1218a.getDrawableState());
    }

    /* renamed from: d */
    private static C0237e0 m25635d(Context context, C0240g c0240g, int i) {
        ColorStateList m25732f = c0240g.m25732f(context, i);
        if (m25732f != null) {
            C0237e0 c0237e0 = new C0237e0();
            c0237e0.f1136d = true;
            c0237e0.f1133a = m25732f;
            return c0237e0;
        }
        return null;
    }

    /* renamed from: x */
    private void m25615x(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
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
    private void m25614y() {
        C0237e0 c0237e0 = this.f1225h;
        this.f1219b = c0237e0;
        this.f1220c = c0237e0;
        this.f1221d = c0237e0;
        this.f1222e = c0237e0;
        this.f1223f = c0237e0;
        this.f1224g = c0237e0;
    }

    /* renamed from: b */
    public void m25637b() {
        if (this.f1219b != null || this.f1220c != null || this.f1221d != null || this.f1222e != null) {
            Drawable[] compoundDrawables = this.f1218a.getCompoundDrawables();
            m25638a(compoundDrawables[0], this.f1219b);
            m25638a(compoundDrawables[1], this.f1220c);
            m25638a(compoundDrawables[2], this.f1221d);
            m25638a(compoundDrawables[3], this.f1222e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f1223f == null && this.f1224g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.f1218a.getCompoundDrawablesRelative();
            m25638a(compoundDrawablesRelative[0], this.f1223f);
            m25638a(compoundDrawablesRelative[2], this.f1224g);
        }
    }

    /* renamed from: c */
    public void m25636c() {
        this.f1226i.m25605b();
    }

    /* renamed from: e */
    public int m25634e() {
        return this.f1226i.m25597j();
    }

    /* renamed from: f */
    public int m25633f() {
        return this.f1226i.m25596k();
    }

    /* renamed from: g */
    public int m25632g() {
        return this.f1226i.m25595l();
    }

    /* renamed from: h */
    public int[] m25631h() {
        return this.f1226i.m25594m();
    }

    /* renamed from: i */
    public int m25630i() {
        return this.f1226i.m25593n();
    }

    /* renamed from: j */
    public ColorStateList m25629j() {
        C0237e0 c0237e0 = this.f1225h;
        if (c0237e0 != null) {
            return c0237e0.f1133a;
        }
        return null;
    }

    /* renamed from: k */
    public PorterDuff.Mode m25628k() {
        C0237e0 c0237e0 = this.f1225h;
        if (c0237e0 != null) {
            return c0237e0.f1134b;
        }
        return null;
    }

    /* renamed from: l */
    public boolean m25627l() {
        return this.f1226i.m25588s();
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
    public void m25626m(AttributeSet attributeSet, int i) {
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
        C0240g c0240g;
        Typeface typeface;
        C0242g0 m25701u;
        int i4;
        int i5;
        int i6;
        int m25716f;
        int m25716f2;
        int m25716f3;
        int[] m25594m;
        Context context = this.f1218a.getContext();
        C0240g m25736b = C0240g.m25736b();
        int[] iArr = C0872j.f4555c0;
        C0242g0 m25700v = C0242g0.m25700v(context, attributeSet, iArr, i, 0);
        TextView textView = this.f1218a;
        C1150w.m21533l0(textView, textView.getContext(), iArr, attributeSet, m25700v.m25704r(), i, 0);
        int m25708n = m25700v.m25708n(C0872j.f4560d0, -1);
        int i7 = C0872j.f4575g0;
        if (m25700v.m25703s(i7)) {
            this.f1219b = m25635d(context, m25736b, m25700v.m25708n(i7, 0));
        }
        int i8 = C0872j.f4565e0;
        if (m25700v.m25703s(i8)) {
            this.f1220c = m25635d(context, m25736b, m25700v.m25708n(i8, 0));
        }
        int i9 = C0872j.f4580h0;
        if (m25700v.m25703s(i9)) {
            this.f1221d = m25635d(context, m25736b, m25700v.m25708n(i9, 0));
        }
        int i10 = C0872j.f4570f0;
        if (m25700v.m25703s(i10)) {
            this.f1222e = m25635d(context, m25736b, m25700v.m25708n(i10, 0));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 17) {
            int i12 = C0872j.f4585i0;
            if (m25700v.m25703s(i12)) {
                this.f1223f = m25635d(context, m25736b, m25700v.m25708n(i12, 0));
            }
            int i13 = C0872j.f4590j0;
            if (m25700v.m25703s(i13)) {
                this.f1224g = m25635d(context, m25736b, m25700v.m25708n(i13, 0));
            }
        }
        m25700v.m25699w();
        boolean z3 = this.f1218a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (m25708n != -1) {
            C0242g0 m25702t = C0242g0.m25702t(context, m25708n, C0872j.f4541Z2);
            if (!z3) {
                int i14 = C0872j.f4598k3;
                if (m25702t.m25703s(i14)) {
                    z = m25702t.m25721a(i14, false);
                    z2 = true;
                    m25639B(context, m25702t);
                    if (i11 >= 23) {
                        int i15 = C0872j.f4563d3;
                        colorStateList = m25702t.m25703s(i15) ? m25702t.m25719c(i15) : null;
                        int i16 = C0872j.f4568e3;
                        colorStateList2 = m25702t.m25703s(i16) ? m25702t.m25719c(i16) : null;
                        int i17 = C0872j.f4573f3;
                        if (m25702t.m25703s(i17)) {
                            colorStateList3 = m25702t.m25719c(i17);
                            int i18 = C0872j.f4603l3;
                            str2 = m25702t.m25703s(i18) ? m25702t.m25707o(i18) : null;
                            if (i11 >= 26) {
                                int i19 = C0872j.f4593j3;
                                if (m25702t.m25703s(i19)) {
                                    str = m25702t.m25707o(i19);
                                    m25702t.m25699w();
                                }
                            }
                            str = null;
                            m25702t.m25699w();
                        }
                    } else {
                        colorStateList = null;
                        colorStateList2 = null;
                    }
                    colorStateList3 = null;
                    int i182 = C0872j.f4603l3;
                    if (m25702t.m25703s(i182)) {
                    }
                    if (i11 >= 26) {
                    }
                    str = null;
                    m25702t.m25699w();
                }
            }
            z = false;
            z2 = false;
            m25639B(context, m25702t);
            if (i11 >= 23) {
            }
            colorStateList3 = null;
            int i1822 = C0872j.f4603l3;
            if (m25702t.m25703s(i1822)) {
            }
            if (i11 >= 26) {
            }
            str = null;
            m25702t.m25699w();
        } else {
            str = null;
            colorStateList = null;
            str2 = null;
            z = false;
            colorStateList2 = null;
            colorStateList3 = null;
            z2 = false;
        }
        C0242g0 m25700v2 = C0242g0.m25700v(context, attributeSet, C0872j.f4541Z2, i, 0);
        if (!z3) {
            int i20 = C0872j.f4598k3;
            if (m25700v2.m25703s(i20)) {
                str3 = str;
                z = m25700v2.m25721a(i20, false);
                i2 = 23;
                z2 = true;
                if (i11 < i2) {
                    int i21 = C0872j.f4563d3;
                    if (m25700v2.m25703s(i21)) {
                        colorStateList = m25700v2.m25719c(i21);
                    }
                    int i22 = C0872j.f4568e3;
                    if (m25700v2.m25703s(i22)) {
                        colorStateList2 = m25700v2.m25719c(i22);
                    }
                    int i23 = C0872j.f4573f3;
                    if (m25700v2.m25703s(i23)) {
                        colorStateList3 = m25700v2.m25719c(i23);
                    }
                }
                i3 = C0872j.f4603l3;
                if (m25700v2.m25703s(i3)) {
                    str2 = m25700v2.m25707o(i3);
                }
                if (i11 >= 26) {
                    int i24 = C0872j.f4593j3;
                    if (m25700v2.m25703s(i24)) {
                        str4 = m25700v2.m25707o(i24);
                        if (i11 >= 28) {
                            int i25 = C0872j.f4547a3;
                            if (m25700v2.m25703s(i25)) {
                                c0240g = m25736b;
                                if (m25700v2.m25716f(i25, -1) == 0) {
                                    this.f1218a.setTextSize(0, 0.0f);
                                }
                                m25639B(context, m25700v2);
                                m25700v2.m25699w();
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
                                    m25621r(z);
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
                                this.f1226i.m25587t(attributeSet, i);
                                if (AbstractC0500b.f2904E && this.f1226i.m25593n() != 0) {
                                    m25594m = this.f1226i.m25594m();
                                    if (m25594m.length > 0) {
                                        if (this.f1218a.getAutoSizeStepGranularity() != -1.0f) {
                                            this.f1218a.setAutoSizeTextTypeUniformWithConfiguration(this.f1226i.m25596k(), this.f1226i.m25597j(), this.f1226i.m25595l(), 0);
                                        } else {
                                            this.f1218a.setAutoSizeTextTypeUniformWithPresetSizes(m25594m, 0);
                                        }
                                    }
                                }
                                m25701u = C0242g0.m25701u(context, attributeSet, C0872j.f4595k0);
                                int m25708n2 = m25701u.m25708n(C0872j.f4635s0, -1);
                                C0240g c0240g2 = c0240g;
                                Drawable m25735c = m25708n2 == -1 ? c0240g2.m25735c(context, m25708n2) : null;
                                int m25708n3 = m25701u.m25708n(C0872j.f4660x0, -1);
                                Drawable m25735c2 = m25708n3 == -1 ? c0240g2.m25735c(context, m25708n3) : null;
                                int m25708n4 = m25701u.m25708n(C0872j.f4640t0, -1);
                                Drawable m25735c3 = m25708n4 == -1 ? c0240g2.m25735c(context, m25708n4) : null;
                                int m25708n5 = m25701u.m25708n(C0872j.f4625q0, -1);
                                Drawable m25735c4 = m25708n5 == -1 ? c0240g2.m25735c(context, m25708n5) : null;
                                int m25708n6 = m25701u.m25708n(C0872j.f4645u0, -1);
                                Drawable m25735c5 = m25708n6 == -1 ? c0240g2.m25735c(context, m25708n6) : null;
                                int m25708n7 = m25701u.m25708n(C0872j.f4630r0, -1);
                                m25615x(m25735c, m25735c2, m25735c3, m25735c4, m25735c5, m25708n7 == -1 ? c0240g2.m25735c(context, m25708n7) : null);
                                i4 = C0872j.f4650v0;
                                if (m25701u.m25703s(i4)) {
                                    C0507i.m24429j(this.f1218a, m25701u.m25719c(i4));
                                }
                                i5 = C0872j.f4655w0;
                                if (!m25701u.m25703s(i5)) {
                                    i6 = -1;
                                    C0507i.m24428k(this.f1218a, C0268r.m25541e(m25701u.m25711k(i5, -1), null));
                                } else {
                                    i6 = -1;
                                }
                                m25716f = m25701u.m25716f(C0872j.f4665y0, i6);
                                m25716f2 = m25701u.m25716f(C0872j.f4670z0, i6);
                                m25716f3 = m25701u.m25716f(C0872j.f4414A0, i6);
                                m25701u.m25699w();
                                if (m25716f != i6) {
                                    C0507i.m24426m(this.f1218a, m25716f);
                                }
                                if (m25716f2 != i6) {
                                    C0507i.m24425n(this.f1218a, m25716f2);
                                }
                                if (m25716f3 != i6) {
                                    return;
                                }
                                C0507i.m24424o(this.f1218a, m25716f3);
                                return;
                            }
                        }
                        c0240g = m25736b;
                        m25639B(context, m25700v2);
                        m25700v2.m25699w();
                        if (colorStateList != null) {
                        }
                        if (colorStateList2 != null) {
                        }
                        if (colorStateList3 != null) {
                        }
                        if (!z3) {
                            m25621r(z);
                        }
                        typeface = this.f1229l;
                        if (typeface != null) {
                        }
                        if (str4 != null) {
                        }
                        if (str2 != null) {
                        }
                        this.f1226i.m25587t(attributeSet, i);
                        if (AbstractC0500b.f2904E) {
                            m25594m = this.f1226i.m25594m();
                            if (m25594m.length > 0) {
                            }
                        }
                        m25701u = C0242g0.m25701u(context, attributeSet, C0872j.f4595k0);
                        int m25708n22 = m25701u.m25708n(C0872j.f4635s0, -1);
                        C0240g c0240g22 = c0240g;
                        if (m25708n22 == -1) {
                        }
                        int m25708n32 = m25701u.m25708n(C0872j.f4660x0, -1);
                        if (m25708n32 == -1) {
                        }
                        int m25708n42 = m25701u.m25708n(C0872j.f4640t0, -1);
                        if (m25708n42 == -1) {
                        }
                        int m25708n52 = m25701u.m25708n(C0872j.f4625q0, -1);
                        if (m25708n52 == -1) {
                        }
                        int m25708n62 = m25701u.m25708n(C0872j.f4645u0, -1);
                        if (m25708n62 == -1) {
                        }
                        int m25708n72 = m25701u.m25708n(C0872j.f4630r0, -1);
                        m25615x(m25735c, m25735c2, m25735c3, m25735c4, m25735c5, m25708n72 == -1 ? c0240g22.m25735c(context, m25708n72) : null);
                        i4 = C0872j.f4650v0;
                        if (m25701u.m25703s(i4)) {
                        }
                        i5 = C0872j.f4655w0;
                        if (!m25701u.m25703s(i5)) {
                        }
                        m25716f = m25701u.m25716f(C0872j.f4665y0, i6);
                        m25716f2 = m25701u.m25716f(C0872j.f4670z0, i6);
                        m25716f3 = m25701u.m25716f(C0872j.f4414A0, i6);
                        m25701u.m25699w();
                        if (m25716f != i6) {
                        }
                        if (m25716f2 != i6) {
                        }
                        if (m25716f3 != i6) {
                        }
                    }
                }
                str4 = str3;
                if (i11 >= 28) {
                }
                c0240g = m25736b;
                m25639B(context, m25700v2);
                m25700v2.m25699w();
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
                this.f1226i.m25587t(attributeSet, i);
                if (AbstractC0500b.f2904E) {
                }
                m25701u = C0242g0.m25701u(context, attributeSet, C0872j.f4595k0);
                int m25708n222 = m25701u.m25708n(C0872j.f4635s0, -1);
                C0240g c0240g222 = c0240g;
                if (m25708n222 == -1) {
                }
                int m25708n322 = m25701u.m25708n(C0872j.f4660x0, -1);
                if (m25708n322 == -1) {
                }
                int m25708n422 = m25701u.m25708n(C0872j.f4640t0, -1);
                if (m25708n422 == -1) {
                }
                int m25708n522 = m25701u.m25708n(C0872j.f4625q0, -1);
                if (m25708n522 == -1) {
                }
                int m25708n622 = m25701u.m25708n(C0872j.f4645u0, -1);
                if (m25708n622 == -1) {
                }
                int m25708n722 = m25701u.m25708n(C0872j.f4630r0, -1);
                m25615x(m25735c, m25735c2, m25735c3, m25735c4, m25735c5, m25708n722 == -1 ? c0240g222.m25735c(context, m25708n722) : null);
                i4 = C0872j.f4650v0;
                if (m25701u.m25703s(i4)) {
                }
                i5 = C0872j.f4655w0;
                if (!m25701u.m25703s(i5)) {
                }
                m25716f = m25701u.m25716f(C0872j.f4665y0, i6);
                m25716f2 = m25701u.m25716f(C0872j.f4670z0, i6);
                m25716f3 = m25701u.m25716f(C0872j.f4414A0, i6);
                m25701u.m25699w();
                if (m25716f != i6) {
                }
                if (m25716f2 != i6) {
                }
                if (m25716f3 != i6) {
                }
            }
        }
        str3 = str;
        i2 = 23;
        if (i11 < i2) {
        }
        i3 = C0872j.f4603l3;
        if (m25700v2.m25703s(i3)) {
        }
        if (i11 >= 26) {
        }
        str4 = str3;
        if (i11 >= 28) {
        }
        c0240g = m25736b;
        m25639B(context, m25700v2);
        m25700v2.m25699w();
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
        this.f1226i.m25587t(attributeSet, i);
        if (AbstractC0500b.f2904E) {
        }
        m25701u = C0242g0.m25701u(context, attributeSet, C0872j.f4595k0);
        int m25708n2222 = m25701u.m25708n(C0872j.f4635s0, -1);
        C0240g c0240g2222 = c0240g;
        if (m25708n2222 == -1) {
        }
        int m25708n3222 = m25701u.m25708n(C0872j.f4660x0, -1);
        if (m25708n3222 == -1) {
        }
        int m25708n4222 = m25701u.m25708n(C0872j.f4640t0, -1);
        if (m25708n4222 == -1) {
        }
        int m25708n5222 = m25701u.m25708n(C0872j.f4625q0, -1);
        if (m25708n5222 == -1) {
        }
        int m25708n6222 = m25701u.m25708n(C0872j.f4645u0, -1);
        if (m25708n6222 == -1) {
        }
        int m25708n7222 = m25701u.m25708n(C0872j.f4630r0, -1);
        m25615x(m25735c, m25735c2, m25735c3, m25735c4, m25735c5, m25708n7222 == -1 ? c0240g2222.m25735c(context, m25708n7222) : null);
        i4 = C0872j.f4650v0;
        if (m25701u.m25703s(i4)) {
        }
        i5 = C0872j.f4655w0;
        if (!m25701u.m25703s(i5)) {
        }
        m25716f = m25701u.m25716f(C0872j.f4665y0, i6);
        m25716f2 = m25701u.m25716f(C0872j.f4670z0, i6);
        m25716f3 = m25701u.m25716f(C0872j.f4414A0, i6);
        m25701u.m25699w();
        if (m25716f != i6) {
        }
        if (m25716f2 != i6) {
        }
        if (m25716f3 != i6) {
        }
    }

    /* renamed from: n */
    void m25625n(WeakReference<TextView> weakReference, Typeface typeface) {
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
    public void m25624o(boolean z, int i, int i2, int i3, int i4) {
        if (!AbstractC0500b.f2904E) {
            m25636c();
        }
    }

    /* renamed from: p */
    public void m25623p() {
        m25637b();
    }

    /* renamed from: q */
    public void m25622q(Context context, int i) {
        String m25707o;
        ColorStateList m25719c;
        C0242g0 m25702t = C0242g0.m25702t(context, i, C0872j.f4541Z2);
        int i2 = C0872j.f4598k3;
        if (m25702t.m25703s(i2)) {
            m25621r(m25702t.m25721a(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            int i4 = C0872j.f4563d3;
            if (m25702t.m25703s(i4) && (m25719c = m25702t.m25719c(i4)) != null) {
                this.f1218a.setTextColor(m25719c);
            }
        }
        int i5 = C0872j.f4547a3;
        if (m25702t.m25703s(i5) && m25702t.m25716f(i5, -1) == 0) {
            this.f1218a.setTextSize(0, 0.0f);
        }
        m25639B(context, m25702t);
        if (i3 >= 26) {
            int i6 = C0872j.f4593j3;
            if (m25702t.m25703s(i6) && (m25707o = m25702t.m25707o(i6)) != null) {
                this.f1218a.setFontVariationSettings(m25707o);
            }
        }
        m25702t.m25699w();
        Typeface typeface = this.f1229l;
        if (typeface != null) {
            this.f1218a.setTypeface(typeface, this.f1227j);
        }
    }

    /* renamed from: r */
    public void m25621r(boolean z) {
        this.f1218a.setAllCaps(z);
    }

    /* renamed from: s */
    public void m25620s(int i, int i2, int i3, int i4) {
        this.f1226i.m25586u(i, i2, i3, i4);
    }

    /* renamed from: t */
    public void m25619t(int[] iArr, int i) {
        this.f1226i.m25585v(iArr, i);
    }

    /* renamed from: u */
    public void m25618u(int i) {
        this.f1226i.m25584w(i);
    }

    /* renamed from: v */
    public void m25617v(ColorStateList colorStateList) {
        if (this.f1225h == null) {
            this.f1225h = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1225h;
        c0237e0.f1133a = colorStateList;
        c0237e0.f1136d = colorStateList != null;
        m25614y();
    }

    /* renamed from: w */
    public void m25616w(PorterDuff.Mode mode) {
        if (this.f1225h == null) {
            this.f1225h = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1225h;
        c0237e0.f1134b = mode;
        c0237e0.f1135c = mode != null;
        m25614y();
    }

    /* renamed from: z */
    public void m25613z(int i, float f) {
        if (AbstractC0500b.f2904E || m25627l()) {
            return;
        }
        m25640A(i, f);
    }
}
