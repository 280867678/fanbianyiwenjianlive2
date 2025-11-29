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
import p006b.p007a.C0880j;
import p006b.p028g.p038l.C1158w;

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
        public void mo17633c(int i) {
        }

        @Override // androidx.core.content.p005d.C0477f.AbstractC0478a
        /* renamed from: d */
        public void mo17632d(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f1231a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f1232b & 2) != 0);
            }
            C0259n.this.m26660n(this.f1233c, typeface);
        }
    }

    public C0259n(TextView textView) {
        this.f1218a = textView;
        this.f1226i = new C0262o(textView);
    }

    /* renamed from: A */
    private void m26675A(int i, float f) {
        this.f1226i.m26617y(i, f);
    }

    /* renamed from: B */
    private void m26674B(Context context, C0242g0 c0242g0) {
        String m26742o;
        Typeface create;
        Typeface typeface;
        this.f1227j = c0242g0.m26746k(C0880j.f4543c3, this.f1227j);
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 28) {
            int m26746k = c0242g0.m26746k(C0880j.f4568h3, -1);
            this.f1228k = m26746k;
            if (m26746k != -1) {
                this.f1227j = (this.f1227j & 2) | 0;
            }
        }
        int i2 = C0880j.f4563g3;
        if (!c0242g0.m26738s(i2) && !c0242g0.m26738s(C0880j.f4573i3)) {
            int i3 = C0880j.f4538b3;
            if (!c0242g0.m26738s(i3)) {
                return;
            }
            this.f1230m = false;
            int m26746k2 = c0242g0.m26746k(i3, 1);
            if (m26746k2 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (m26746k2 == 2) {
                typeface = Typeface.SERIF;
            } else if (m26746k2 != 3) {
                return;
            } else {
                typeface = Typeface.MONOSPACE;
            }
            this.f1229l = typeface;
            return;
        }
        this.f1229l = null;
        int i4 = C0880j.f4573i3;
        if (c0242g0.m26738s(i4)) {
            i2 = i4;
        }
        int i5 = this.f1228k;
        int i6 = this.f1227j;
        if (!context.isRestricted()) {
            try {
                Typeface m26747j = c0242g0.m26747j(i2, this.f1227j, new C0260a(i5, i6, new WeakReference(this.f1218a)));
                if (m26747j != null) {
                    if (i >= 28 && this.f1228k != -1) {
                        m26747j = Typeface.create(Typeface.create(m26747j, 0), this.f1228k, (this.f1227j & 2) != 0);
                    }
                    this.f1229l = m26747j;
                }
                this.f1230m = this.f1229l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1229l != null || (m26742o = c0242g0.m26742o(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1228k == -1) {
            create = Typeface.create(m26742o, this.f1227j);
        } else {
            Typeface create2 = Typeface.create(m26742o, 0);
            int i7 = this.f1228k;
            if ((this.f1227j & 2) != 0) {
                z = true;
            }
            create = Typeface.create(create2, i7, z);
        }
        this.f1229l = create;
    }

    /* renamed from: a */
    private void m26673a(Drawable drawable, C0237e0 c0237e0) {
        if (drawable == null || c0237e0 == null) {
            return;
        }
        C0240g.m26764i(drawable, c0237e0, this.f1218a.getDrawableState());
    }

    /* renamed from: d */
    private static C0237e0 m26670d(Context context, C0240g c0240g, int i) {
        ColorStateList m26767f = c0240g.m26767f(context, i);
        if (m26767f != null) {
            C0237e0 c0237e0 = new C0237e0();
            c0237e0.f1136d = true;
            c0237e0.f1133a = m26767f;
            return c0237e0;
        }
        return null;
    }

    /* renamed from: x */
    private void m26650x(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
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
    private void m26649y() {
        C0237e0 c0237e0 = this.f1225h;
        this.f1219b = c0237e0;
        this.f1220c = c0237e0;
        this.f1221d = c0237e0;
        this.f1222e = c0237e0;
        this.f1223f = c0237e0;
        this.f1224g = c0237e0;
    }

    /* renamed from: b */
    public void m26672b() {
        if (this.f1219b != null || this.f1220c != null || this.f1221d != null || this.f1222e != null) {
            Drawable[] compoundDrawables = this.f1218a.getCompoundDrawables();
            m26673a(compoundDrawables[0], this.f1219b);
            m26673a(compoundDrawables[1], this.f1220c);
            m26673a(compoundDrawables[2], this.f1221d);
            m26673a(compoundDrawables[3], this.f1222e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f1223f == null && this.f1224g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.f1218a.getCompoundDrawablesRelative();
            m26673a(compoundDrawablesRelative[0], this.f1223f);
            m26673a(compoundDrawablesRelative[2], this.f1224g);
        }
    }

    /* renamed from: c */
    public void m26671c() {
        this.f1226i.m26640b();
    }

    /* renamed from: e */
    public int m26669e() {
        return this.f1226i.m26632j();
    }

    /* renamed from: f */
    public int m26668f() {
        return this.f1226i.m26631k();
    }

    /* renamed from: g */
    public int m26667g() {
        return this.f1226i.m26630l();
    }

    /* renamed from: h */
    public int[] m26666h() {
        return this.f1226i.m26629m();
    }

    /* renamed from: i */
    public int m26665i() {
        return this.f1226i.m26628n();
    }

    /* renamed from: j */
    public ColorStateList m26664j() {
        C0237e0 c0237e0 = this.f1225h;
        if (c0237e0 != null) {
            return c0237e0.f1133a;
        }
        return null;
    }

    /* renamed from: k */
    public PorterDuff.Mode m26663k() {
        C0237e0 c0237e0 = this.f1225h;
        if (c0237e0 != null) {
            return c0237e0.f1134b;
        }
        return null;
    }

    /* renamed from: l */
    public boolean m26662l() {
        return this.f1226i.m26623s();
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
    public void m26661m(AttributeSet attributeSet, int i) {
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
        C0242g0 m26736u;
        int i4;
        int i5;
        int i6;
        int m26751f;
        int m26751f2;
        int m26751f3;
        int[] m26629m;
        Context context = this.f1218a.getContext();
        C0240g m26771b = C0240g.m26771b();
        int[] iArr = C0880j.f4540c0;
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, iArr, i, 0);
        TextView textView = this.f1218a;
        C1158w.m22578l0(textView, textView.getContext(), iArr, attributeSet, m26735v.m26739r(), i, 0);
        int m26743n = m26735v.m26743n(C0880j.f4545d0, -1);
        int i7 = C0880j.f4560g0;
        if (m26735v.m26738s(i7)) {
            this.f1219b = m26670d(context, m26771b, m26735v.m26743n(i7, 0));
        }
        int i8 = C0880j.f4550e0;
        if (m26735v.m26738s(i8)) {
            this.f1220c = m26670d(context, m26771b, m26735v.m26743n(i8, 0));
        }
        int i9 = C0880j.f4565h0;
        if (m26735v.m26738s(i9)) {
            this.f1221d = m26670d(context, m26771b, m26735v.m26743n(i9, 0));
        }
        int i10 = C0880j.f4555f0;
        if (m26735v.m26738s(i10)) {
            this.f1222e = m26670d(context, m26771b, m26735v.m26743n(i10, 0));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 17) {
            int i12 = C0880j.f4570i0;
            if (m26735v.m26738s(i12)) {
                this.f1223f = m26670d(context, m26771b, m26735v.m26743n(i12, 0));
            }
            int i13 = C0880j.f4575j0;
            if (m26735v.m26738s(i13)) {
                this.f1224g = m26670d(context, m26771b, m26735v.m26743n(i13, 0));
            }
        }
        m26735v.m26734w();
        boolean z3 = this.f1218a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (m26743n != -1) {
            C0242g0 m26737t = C0242g0.m26737t(context, m26743n, C0880j.f4526Z2);
            if (!z3) {
                int i14 = C0880j.f4583k3;
                if (m26737t.m26738s(i14)) {
                    z = m26737t.m26756a(i14, false);
                    z2 = true;
                    m26674B(context, m26737t);
                    if (i11 >= 23) {
                        int i15 = C0880j.f4548d3;
                        colorStateList = m26737t.m26738s(i15) ? m26737t.m26754c(i15) : null;
                        int i16 = C0880j.f4553e3;
                        colorStateList2 = m26737t.m26738s(i16) ? m26737t.m26754c(i16) : null;
                        int i17 = C0880j.f4558f3;
                        if (m26737t.m26738s(i17)) {
                            colorStateList3 = m26737t.m26754c(i17);
                            int i18 = C0880j.f4588l3;
                            str2 = m26737t.m26738s(i18) ? m26737t.m26742o(i18) : null;
                            if (i11 >= 26) {
                                int i19 = C0880j.f4578j3;
                                if (m26737t.m26738s(i19)) {
                                    str = m26737t.m26742o(i19);
                                    m26737t.m26734w();
                                }
                            }
                            str = null;
                            m26737t.m26734w();
                        }
                    } else {
                        colorStateList = null;
                        colorStateList2 = null;
                    }
                    colorStateList3 = null;
                    int i182 = C0880j.f4588l3;
                    if (m26737t.m26738s(i182)) {
                    }
                    if (i11 >= 26) {
                    }
                    str = null;
                    m26737t.m26734w();
                }
            }
            z = false;
            z2 = false;
            m26674B(context, m26737t);
            if (i11 >= 23) {
            }
            colorStateList3 = null;
            int i1822 = C0880j.f4588l3;
            if (m26737t.m26738s(i1822)) {
            }
            if (i11 >= 26) {
            }
            str = null;
            m26737t.m26734w();
        } else {
            str = null;
            colorStateList = null;
            str2 = null;
            z = false;
            colorStateList2 = null;
            colorStateList3 = null;
            z2 = false;
        }
        C0242g0 m26735v2 = C0242g0.m26735v(context, attributeSet, C0880j.f4526Z2, i, 0);
        if (!z3) {
            int i20 = C0880j.f4583k3;
            if (m26735v2.m26738s(i20)) {
                str3 = str;
                z = m26735v2.m26756a(i20, false);
                i2 = 23;
                z2 = true;
                if (i11 < i2) {
                    int i21 = C0880j.f4548d3;
                    if (m26735v2.m26738s(i21)) {
                        colorStateList = m26735v2.m26754c(i21);
                    }
                    int i22 = C0880j.f4553e3;
                    if (m26735v2.m26738s(i22)) {
                        colorStateList2 = m26735v2.m26754c(i22);
                    }
                    int i23 = C0880j.f4558f3;
                    if (m26735v2.m26738s(i23)) {
                        colorStateList3 = m26735v2.m26754c(i23);
                    }
                }
                i3 = C0880j.f4588l3;
                if (m26735v2.m26738s(i3)) {
                    str2 = m26735v2.m26742o(i3);
                }
                if (i11 >= 26) {
                    int i24 = C0880j.f4578j3;
                    if (m26735v2.m26738s(i24)) {
                        str4 = m26735v2.m26742o(i24);
                        if (i11 >= 28) {
                            int i25 = C0880j.f4532a3;
                            if (m26735v2.m26738s(i25)) {
                                c0240g = m26771b;
                                if (m26735v2.m26751f(i25, -1) == 0) {
                                    this.f1218a.setTextSize(0, 0.0f);
                                }
                                m26674B(context, m26735v2);
                                m26735v2.m26734w();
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
                                    m26656r(z);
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
                                this.f1226i.m26622t(attributeSet, i);
                                if (AbstractC0500b.f2904E && this.f1226i.m26628n() != 0) {
                                    m26629m = this.f1226i.m26629m();
                                    if (m26629m.length > 0) {
                                        if (this.f1218a.getAutoSizeStepGranularity() != -1.0f) {
                                            this.f1218a.setAutoSizeTextTypeUniformWithConfiguration(this.f1226i.m26631k(), this.f1226i.m26632j(), this.f1226i.m26630l(), 0);
                                        } else {
                                            this.f1218a.setAutoSizeTextTypeUniformWithPresetSizes(m26629m, 0);
                                        }
                                    }
                                }
                                m26736u = C0242g0.m26736u(context, attributeSet, C0880j.f4580k0);
                                int m26743n2 = m26736u.m26743n(C0880j.f4620s0, -1);
                                C0240g c0240g2 = c0240g;
                                Drawable m26770c = m26743n2 == -1 ? c0240g2.m26770c(context, m26743n2) : null;
                                int m26743n3 = m26736u.m26743n(C0880j.f4645x0, -1);
                                Drawable m26770c2 = m26743n3 == -1 ? c0240g2.m26770c(context, m26743n3) : null;
                                int m26743n4 = m26736u.m26743n(C0880j.f4625t0, -1);
                                Drawable m26770c3 = m26743n4 == -1 ? c0240g2.m26770c(context, m26743n4) : null;
                                int m26743n5 = m26736u.m26743n(C0880j.f4610q0, -1);
                                Drawable m26770c4 = m26743n5 == -1 ? c0240g2.m26770c(context, m26743n5) : null;
                                int m26743n6 = m26736u.m26743n(C0880j.f4630u0, -1);
                                Drawable m26770c5 = m26743n6 == -1 ? c0240g2.m26770c(context, m26743n6) : null;
                                int m26743n7 = m26736u.m26743n(C0880j.f4615r0, -1);
                                m26650x(m26770c, m26770c2, m26770c3, m26770c4, m26770c5, m26743n7 == -1 ? c0240g2.m26770c(context, m26743n7) : null);
                                i4 = C0880j.f4635v0;
                                if (m26736u.m26738s(i4)) {
                                    C0507i.m25464j(this.f1218a, m26736u.m26754c(i4));
                                }
                                i5 = C0880j.f4640w0;
                                if (!m26736u.m26738s(i5)) {
                                    i6 = -1;
                                    C0507i.m25463k(this.f1218a, C0268r.m26576e(m26736u.m26746k(i5, -1), null));
                                } else {
                                    i6 = -1;
                                }
                                m26751f = m26736u.m26751f(C0880j.f4650y0, i6);
                                m26751f2 = m26736u.m26751f(C0880j.f4655z0, i6);
                                m26751f3 = m26736u.m26751f(C0880j.f4399A0, i6);
                                m26736u.m26734w();
                                if (m26751f != i6) {
                                    C0507i.m25461m(this.f1218a, m26751f);
                                }
                                if (m26751f2 != i6) {
                                    C0507i.m25460n(this.f1218a, m26751f2);
                                }
                                if (m26751f3 != i6) {
                                    return;
                                }
                                C0507i.m25459o(this.f1218a, m26751f3);
                                return;
                            }
                        }
                        c0240g = m26771b;
                        m26674B(context, m26735v2);
                        m26735v2.m26734w();
                        if (colorStateList != null) {
                        }
                        if (colorStateList2 != null) {
                        }
                        if (colorStateList3 != null) {
                        }
                        if (!z3) {
                            m26656r(z);
                        }
                        typeface = this.f1229l;
                        if (typeface != null) {
                        }
                        if (str4 != null) {
                        }
                        if (str2 != null) {
                        }
                        this.f1226i.m26622t(attributeSet, i);
                        if (AbstractC0500b.f2904E) {
                            m26629m = this.f1226i.m26629m();
                            if (m26629m.length > 0) {
                            }
                        }
                        m26736u = C0242g0.m26736u(context, attributeSet, C0880j.f4580k0);
                        int m26743n22 = m26736u.m26743n(C0880j.f4620s0, -1);
                        C0240g c0240g22 = c0240g;
                        if (m26743n22 == -1) {
                        }
                        int m26743n32 = m26736u.m26743n(C0880j.f4645x0, -1);
                        if (m26743n32 == -1) {
                        }
                        int m26743n42 = m26736u.m26743n(C0880j.f4625t0, -1);
                        if (m26743n42 == -1) {
                        }
                        int m26743n52 = m26736u.m26743n(C0880j.f4610q0, -1);
                        if (m26743n52 == -1) {
                        }
                        int m26743n62 = m26736u.m26743n(C0880j.f4630u0, -1);
                        if (m26743n62 == -1) {
                        }
                        int m26743n72 = m26736u.m26743n(C0880j.f4615r0, -1);
                        m26650x(m26770c, m26770c2, m26770c3, m26770c4, m26770c5, m26743n72 == -1 ? c0240g22.m26770c(context, m26743n72) : null);
                        i4 = C0880j.f4635v0;
                        if (m26736u.m26738s(i4)) {
                        }
                        i5 = C0880j.f4640w0;
                        if (!m26736u.m26738s(i5)) {
                        }
                        m26751f = m26736u.m26751f(C0880j.f4650y0, i6);
                        m26751f2 = m26736u.m26751f(C0880j.f4655z0, i6);
                        m26751f3 = m26736u.m26751f(C0880j.f4399A0, i6);
                        m26736u.m26734w();
                        if (m26751f != i6) {
                        }
                        if (m26751f2 != i6) {
                        }
                        if (m26751f3 != i6) {
                        }
                    }
                }
                str4 = str3;
                if (i11 >= 28) {
                }
                c0240g = m26771b;
                m26674B(context, m26735v2);
                m26735v2.m26734w();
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
                this.f1226i.m26622t(attributeSet, i);
                if (AbstractC0500b.f2904E) {
                }
                m26736u = C0242g0.m26736u(context, attributeSet, C0880j.f4580k0);
                int m26743n222 = m26736u.m26743n(C0880j.f4620s0, -1);
                C0240g c0240g222 = c0240g;
                if (m26743n222 == -1) {
                }
                int m26743n322 = m26736u.m26743n(C0880j.f4645x0, -1);
                if (m26743n322 == -1) {
                }
                int m26743n422 = m26736u.m26743n(C0880j.f4625t0, -1);
                if (m26743n422 == -1) {
                }
                int m26743n522 = m26736u.m26743n(C0880j.f4610q0, -1);
                if (m26743n522 == -1) {
                }
                int m26743n622 = m26736u.m26743n(C0880j.f4630u0, -1);
                if (m26743n622 == -1) {
                }
                int m26743n722 = m26736u.m26743n(C0880j.f4615r0, -1);
                m26650x(m26770c, m26770c2, m26770c3, m26770c4, m26770c5, m26743n722 == -1 ? c0240g222.m26770c(context, m26743n722) : null);
                i4 = C0880j.f4635v0;
                if (m26736u.m26738s(i4)) {
                }
                i5 = C0880j.f4640w0;
                if (!m26736u.m26738s(i5)) {
                }
                m26751f = m26736u.m26751f(C0880j.f4650y0, i6);
                m26751f2 = m26736u.m26751f(C0880j.f4655z0, i6);
                m26751f3 = m26736u.m26751f(C0880j.f4399A0, i6);
                m26736u.m26734w();
                if (m26751f != i6) {
                }
                if (m26751f2 != i6) {
                }
                if (m26751f3 != i6) {
                }
            }
        }
        str3 = str;
        i2 = 23;
        if (i11 < i2) {
        }
        i3 = C0880j.f4588l3;
        if (m26735v2.m26738s(i3)) {
        }
        if (i11 >= 26) {
        }
        str4 = str3;
        if (i11 >= 28) {
        }
        c0240g = m26771b;
        m26674B(context, m26735v2);
        m26735v2.m26734w();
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
        this.f1226i.m26622t(attributeSet, i);
        if (AbstractC0500b.f2904E) {
        }
        m26736u = C0242g0.m26736u(context, attributeSet, C0880j.f4580k0);
        int m26743n2222 = m26736u.m26743n(C0880j.f4620s0, -1);
        C0240g c0240g2222 = c0240g;
        if (m26743n2222 == -1) {
        }
        int m26743n3222 = m26736u.m26743n(C0880j.f4645x0, -1);
        if (m26743n3222 == -1) {
        }
        int m26743n4222 = m26736u.m26743n(C0880j.f4625t0, -1);
        if (m26743n4222 == -1) {
        }
        int m26743n5222 = m26736u.m26743n(C0880j.f4610q0, -1);
        if (m26743n5222 == -1) {
        }
        int m26743n6222 = m26736u.m26743n(C0880j.f4630u0, -1);
        if (m26743n6222 == -1) {
        }
        int m26743n7222 = m26736u.m26743n(C0880j.f4615r0, -1);
        m26650x(m26770c, m26770c2, m26770c3, m26770c4, m26770c5, m26743n7222 == -1 ? c0240g2222.m26770c(context, m26743n7222) : null);
        i4 = C0880j.f4635v0;
        if (m26736u.m26738s(i4)) {
        }
        i5 = C0880j.f4640w0;
        if (!m26736u.m26738s(i5)) {
        }
        m26751f = m26736u.m26751f(C0880j.f4650y0, i6);
        m26751f2 = m26736u.m26751f(C0880j.f4655z0, i6);
        m26751f3 = m26736u.m26751f(C0880j.f4399A0, i6);
        m26736u.m26734w();
        if (m26751f != i6) {
        }
        if (m26751f2 != i6) {
        }
        if (m26751f3 != i6) {
        }
    }

    /* renamed from: n */
    void m26660n(WeakReference<TextView> weakReference, Typeface typeface) {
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
    public void m26659o(boolean z, int i, int i2, int i3, int i4) {
        if (!AbstractC0500b.f2904E) {
            m26671c();
        }
    }

    /* renamed from: p */
    public void m26658p() {
        m26672b();
    }

    /* renamed from: q */
    public void m26657q(Context context, int i) {
        String m26742o;
        ColorStateList m26754c;
        C0242g0 m26737t = C0242g0.m26737t(context, i, C0880j.f4526Z2);
        int i2 = C0880j.f4583k3;
        if (m26737t.m26738s(i2)) {
            m26656r(m26737t.m26756a(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            int i4 = C0880j.f4548d3;
            if (m26737t.m26738s(i4) && (m26754c = m26737t.m26754c(i4)) != null) {
                this.f1218a.setTextColor(m26754c);
            }
        }
        int i5 = C0880j.f4532a3;
        if (m26737t.m26738s(i5) && m26737t.m26751f(i5, -1) == 0) {
            this.f1218a.setTextSize(0, 0.0f);
        }
        m26674B(context, m26737t);
        if (i3 >= 26) {
            int i6 = C0880j.f4578j3;
            if (m26737t.m26738s(i6) && (m26742o = m26737t.m26742o(i6)) != null) {
                this.f1218a.setFontVariationSettings(m26742o);
            }
        }
        m26737t.m26734w();
        Typeface typeface = this.f1229l;
        if (typeface != null) {
            this.f1218a.setTypeface(typeface, this.f1227j);
        }
    }

    /* renamed from: r */
    public void m26656r(boolean z) {
        this.f1218a.setAllCaps(z);
    }

    /* renamed from: s */
    public void m26655s(int i, int i2, int i3, int i4) {
        this.f1226i.m26621u(i, i2, i3, i4);
    }

    /* renamed from: t */
    public void m26654t(int[] iArr, int i) {
        this.f1226i.m26620v(iArr, i);
    }

    /* renamed from: u */
    public void m26653u(int i) {
        this.f1226i.m26619w(i);
    }

    /* renamed from: v */
    public void m26652v(ColorStateList colorStateList) {
        if (this.f1225h == null) {
            this.f1225h = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1225h;
        c0237e0.f1133a = colorStateList;
        c0237e0.f1136d = colorStateList != null;
        m26649y();
    }

    /* renamed from: w */
    public void m26651w(PorterDuff.Mode mode) {
        if (this.f1225h == null) {
            this.f1225h = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1225h;
        c0237e0.f1134b = mode;
        c0237e0.f1135c = mode != null;
        m26649y();
    }

    /* renamed from: z */
    public void m26648z(int i, float f) {
        if (AbstractC0500b.f2904E || m26662l()) {
            return;
        }
        m26675A(i, f);
    }
}
