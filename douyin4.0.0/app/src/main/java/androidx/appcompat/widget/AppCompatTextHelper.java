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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.l */
/* loaded from: classes.dex */
public class AppCompatTextHelper {

    /* renamed from: a */
    private static final int f1602a = -1;

    /* renamed from: b */
    private static final int f1603b = 1;

    /* renamed from: c */
    private static final int f1604c = 2;

    /* renamed from: d */
    private static final int f1605d = 3;
    @NonNull

    /* renamed from: e */
    private final TextView f1606e;

    /* renamed from: f */
    private TintInfo f1607f;

    /* renamed from: g */
    private TintInfo f1608g;

    /* renamed from: h */
    private TintInfo f1609h;

    /* renamed from: i */
    private TintInfo f1610i;

    /* renamed from: j */
    private TintInfo f1611j;

    /* renamed from: k */
    private TintInfo f1612k;

    /* renamed from: l */
    private TintInfo f1613l;
    @NonNull

    /* renamed from: m */
    private final AppCompatTextViewAutoSizeHelper f1614m;

    /* renamed from: n */
    private int f1615n = 0;

    /* renamed from: o */
    private int f1616o = -1;

    /* renamed from: p */
    private Typeface f1617p;

    /* renamed from: q */
    private boolean f1618q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatTextHelper(@NonNull TextView textView) {
        this.f1606e = textView;
        this.f1614m = new AppCompatTextViewAutoSizeHelper(this.f1606e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void m42554a(@Nullable AttributeSet attributeSet, int i) {
        ColorStateList colorStateList;
        String str;
        ColorStateList colorStateList2;
        boolean z;
        String str2;
        ColorStateList colorStateList3;
        boolean z2;
        int i2;
        Context context = this.f1606e.getContext();
        AppCompatDrawableManager b = AppCompatDrawableManager.m42604b();
        TintTypedArray a = TintTypedArray.m42708a(context, attributeSet, C0060R.styleable.AppCompatTextHelper, i, 0);
        TextView textView = this.f1606e;
        ViewCompat.m39072a(textView, textView.getContext(), C0060R.styleable.AppCompatTextHelper, attributeSet, a.m42719a(), i, 0);
        int g = a.m42689g(C0060R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (a.m42686j(C0060R.styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.f1607f = m42559a(context, b, a.m42689g(C0060R.styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (a.m42686j(C0060R.styleable.AppCompatTextHelper_android_drawableTop)) {
            this.f1608g = m42559a(context, b, a.m42689g(C0060R.styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (a.m42686j(C0060R.styleable.AppCompatTextHelper_android_drawableRight)) {
            this.f1609h = m42559a(context, b, a.m42689g(C0060R.styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (a.m42686j(C0060R.styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.f1610i = m42559a(context, b, a.m42689g(C0060R.styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (a.m42686j(C0060R.styleable.AppCompatTextHelper_android_drawableStart)) {
                this.f1611j = m42559a(context, b, a.m42689g(C0060R.styleable.AppCompatTextHelper_android_drawableStart, 0));
            }
            if (a.m42686j(C0060R.styleable.AppCompatTextHelper_android_drawableEnd)) {
                this.f1612k = m42559a(context, b, a.m42689g(C0060R.styleable.AppCompatTextHelper_android_drawableEnd, 0));
            }
        }
        a.m42694f();
        boolean z3 = this.f1606e.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (g != -1) {
            TintTypedArray a2 = TintTypedArray.m42710a(context, g, C0060R.styleable.TextAppearance);
            if (z3 || !a2.m42686j(C0060R.styleable.TextAppearance_textAllCaps)) {
                z2 = false;
                z = false;
            } else {
                z = a2.m42711a(C0060R.styleable.TextAppearance_textAllCaps, false);
                z2 = true;
            }
            m42560a(context, a2);
            if (Build.VERSION.SDK_INT < 23) {
                ColorStateList g2 = a2.m42686j(C0060R.styleable.TextAppearance_android_textColor) ? a2.m42690g(C0060R.styleable.TextAppearance_android_textColor) : null;
                colorStateList3 = a2.m42686j(C0060R.styleable.TextAppearance_android_textColorHint) ? a2.m42690g(C0060R.styleable.TextAppearance_android_textColorHint) : null;
                if (a2.m42686j(C0060R.styleable.TextAppearance_android_textColorLink)) {
                    colorStateList = a2.m42690g(C0060R.styleable.TextAppearance_android_textColorLink);
                    colorStateList2 = g2;
                } else {
                    colorStateList2 = g2;
                    colorStateList = null;
                }
            } else {
                colorStateList3 = null;
                colorStateList2 = null;
                colorStateList = null;
            }
            str = a2.m42686j(C0060R.styleable.TextAppearance_textLocale) ? a2.m42696e(C0060R.styleable.TextAppearance_textLocale) : null;
            str2 = (Build.VERSION.SDK_INT < 26 || !a2.m42686j(C0060R.styleable.TextAppearance_fontVariationSettings)) ? null : a2.m42696e(C0060R.styleable.TextAppearance_fontVariationSettings);
            a2.m42694f();
        } else {
            colorStateList3 = null;
            str2 = null;
            z2 = false;
            z = false;
            colorStateList2 = null;
            str = null;
            colorStateList = null;
        }
        TintTypedArray a3 = TintTypedArray.m42708a(context, attributeSet, C0060R.styleable.TextAppearance, i, 0);
        if (!z3 && a3.m42686j(C0060R.styleable.TextAppearance_textAllCaps)) {
            z = a3.m42711a(C0060R.styleable.TextAppearance_textAllCaps, false);
            z2 = true;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (a3.m42686j(C0060R.styleable.TextAppearance_android_textColor)) {
                colorStateList2 = a3.m42690g(C0060R.styleable.TextAppearance_android_textColor);
            }
            if (a3.m42686j(C0060R.styleable.TextAppearance_android_textColorHint)) {
                colorStateList3 = a3.m42690g(C0060R.styleable.TextAppearance_android_textColorHint);
            }
            if (a3.m42686j(C0060R.styleable.TextAppearance_android_textColorLink)) {
                colorStateList = a3.m42690g(C0060R.styleable.TextAppearance_android_textColorLink);
            }
        }
        if (a3.m42686j(C0060R.styleable.TextAppearance_textLocale)) {
            str = a3.m42696e(C0060R.styleable.TextAppearance_textLocale);
        }
        if (Build.VERSION.SDK_INT >= 26 && a3.m42686j(C0060R.styleable.TextAppearance_fontVariationSettings)) {
            str2 = a3.m42696e(C0060R.styleable.TextAppearance_fontVariationSettings);
        }
        if (Build.VERSION.SDK_INT >= 28 && a3.m42686j(C0060R.styleable.TextAppearance_android_textSize) && a3.m42695e(C0060R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f1606e.setTextSize(0, 0.0f);
        }
        m42560a(context, a3);
        a3.m42694f();
        if (colorStateList2 != null) {
            this.f1606e.setTextColor(colorStateList2);
        }
        if (colorStateList3 != null) {
            this.f1606e.setHintTextColor(colorStateList3);
        }
        if (colorStateList != null) {
            this.f1606e.setLinkTextColor(colorStateList);
        }
        if (!z3 && z2) {
            m42552a(z);
        }
        Typeface typeface = this.f1617p;
        if (typeface != null) {
            if (this.f1616o == -1) {
                this.f1606e.setTypeface(typeface, this.f1615n);
            } else {
                this.f1606e.setTypeface(typeface);
            }
        }
        if (str2 != null) {
            this.f1606e.setFontVariationSettings(str2);
        }
        if (str != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                this.f1606e.setTextLocales(LocaleList.forLanguageTags(str));
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.f1606e.setTextLocale(Locale.forLanguageTag(str.substring(0, str.indexOf(44))));
            }
        }
        this.f1614m.m42528a(attributeSet, i);
        if (AutoSizeableTextView.f5710d && this.f1614m.m42537a() != 0) {
            int[] e = this.f1614m.m42513e();
            if (e.length > 0) {
                if (this.f1606e.getAutoSizeStepGranularity() != -1.0f) {
                    this.f1606e.setAutoSizeTextTypeUniformWithConfiguration(this.f1614m.m42515c(), this.f1614m.m42514d(), this.f1614m.m42521b(), 0);
                } else {
                    this.f1606e.setAutoSizeTextTypeUniformWithPresetSizes(e, 0);
                }
            }
        }
        TintTypedArray a4 = TintTypedArray.m42709a(context, attributeSet, C0060R.styleable.AppCompatTextView);
        int g3 = a4.m42689g(C0060R.styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable a5 = g3 != -1 ? b.m42609a(context, g3) : null;
        int g4 = a4.m42689g(C0060R.styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable a6 = g4 != -1 ? b.m42609a(context, g4) : null;
        int g5 = a4.m42689g(C0060R.styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable a7 = g5 != -1 ? b.m42609a(context, g5) : null;
        int g6 = a4.m42689g(C0060R.styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable a8 = g6 != -1 ? b.m42609a(context, g6) : null;
        int g7 = a4.m42689g(C0060R.styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable a9 = g7 != -1 ? b.m42609a(context, g7) : null;
        int g8 = a4.m42689g(C0060R.styleable.AppCompatTextView_drawableEndCompat, -1);
        m42556a(a5, a6, a7, a8, a9, g8 != -1 ? b.m42609a(context, g8) : null);
        if (a4.m42686j(C0060R.styleable.AppCompatTextView_drawableTint)) {
            TextViewCompat.m38263a(this.f1606e, a4.m42690g(C0060R.styleable.AppCompatTextView_drawableTint));
        }
        if (a4.m42686j(C0060R.styleable.AppCompatTextView_drawableTintMode)) {
            i2 = -1;
            TextViewCompat.m38262a(this.f1606e, DrawableUtils.m42434a(a4.m42716a(C0060R.styleable.AppCompatTextView_drawableTintMode, -1), null));
        } else {
            i2 = -1;
        }
        int e2 = a4.m42695e(C0060R.styleable.AppCompatTextView_firstBaselineToTopHeight, i2);
        int e3 = a4.m42695e(C0060R.styleable.AppCompatTextView_lastBaselineToBottomHeight, i2);
        int e4 = a4.m42695e(C0060R.styleable.AppCompatTextView_lineHeight, i2);
        a4.m42694f();
        if (e2 != i2) {
            TextViewCompat.m38248c(this.f1606e, e2);
        }
        if (e3 != i2) {
            TextViewCompat.m38246d(this.f1606e, e3);
        }
        if (e4 != i2) {
            TextViewCompat.m38244e(this.f1606e, e4);
        }
    }

    /* renamed from: a */
    private void m42560a(Context context, TintTypedArray afVar) {
        int i;
        String e;
        this.f1615n = afVar.m42716a(C0060R.styleable.TextAppearance_android_textStyle, this.f1615n);
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1616o = afVar.m42716a(C0060R.styleable.TextAppearance_android_textFontWeight, -1);
            if (this.f1616o != -1) {
                this.f1615n = (this.f1615n & 2) | 0;
            }
        }
        if (afVar.m42686j(C0060R.styleable.TextAppearance_android_fontFamily) || afVar.m42686j(C0060R.styleable.TextAppearance_fontFamily)) {
            this.f1617p = null;
            if (afVar.m42686j(C0060R.styleable.TextAppearance_fontFamily)) {
                i = C0060R.styleable.TextAppearance_fontFamily;
            } else {
                i = C0060R.styleable.TextAppearance_android_fontFamily;
            }
            final int i2 = this.f1616o;
            final int i3 = this.f1615n;
            if (!context.isRestricted()) {
                final WeakReference weakReference = new WeakReference(this.f1606e);
                try {
                    Typeface a = afVar.m42714a(i, this.f1615n, new ResourcesCompat.AbstractC0520a() { // from class: androidx.appcompat.widget.l.1
                        @Override // androidx.core.content.res.ResourcesCompat.AbstractC0520a
                        /* renamed from: a */
                        public void mo17545a(int i4) {
                        }

                        @Override // androidx.core.content.res.ResourcesCompat.AbstractC0520a
                        /* renamed from: a */
                        public void mo17544a(@NonNull Typeface typeface) {
                            int i4;
                            if (Build.VERSION.SDK_INT >= 28 && (i4 = i2) != -1) {
                                typeface = Typeface.create(typeface, i4, (i3 & 2) != 0);
                            }
                            AppCompatTextHelper.this.m42553a(weakReference, typeface);
                        }
                    });
                    if (a != null) {
                        if (Build.VERSION.SDK_INT < 28 || this.f1616o == -1) {
                            this.f1617p = a;
                        } else {
                            this.f1617p = Typeface.create(Typeface.create(a, 0), this.f1616o, (this.f1615n & 2) != 0);
                        }
                    }
                    this.f1618q = this.f1617p == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f1617p == null && (e = afVar.m42696e(i)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f1616o == -1) {
                    this.f1617p = Typeface.create(e, this.f1615n);
                    return;
                }
                Typeface create = Typeface.create(e, 0);
                int i4 = this.f1616o;
                if ((this.f1615n & 2) != 0) {
                    z = true;
                }
                this.f1617p = Typeface.create(create, i4, z);
            }
        } else if (afVar.m42686j(C0060R.styleable.TextAppearance_android_typeface)) {
            this.f1618q = false;
            switch (afVar.m42716a(C0060R.styleable.TextAppearance_android_typeface, 1)) {
                case 1:
                    this.f1617p = Typeface.SANS_SERIF;
                    return;
                case 2:
                    this.f1617p = Typeface.SERIF;
                    return;
                case 3:
                    this.f1617p = Typeface.MONOSPACE;
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: a */
    void m42553a(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1618q) {
            this.f1617p = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.f1615n);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42561a(Context context, int i) {
        String e;
        ColorStateList g;
        TintTypedArray a = TintTypedArray.m42710a(context, i, C0060R.styleable.TextAppearance);
        if (a.m42686j(C0060R.styleable.TextAppearance_textAllCaps)) {
            m42552a(a.m42711a(C0060R.styleable.TextAppearance_textAllCaps, false));
        }
        if (Build.VERSION.SDK_INT < 23 && a.m42686j(C0060R.styleable.TextAppearance_android_textColor) && (g = a.m42690g(C0060R.styleable.TextAppearance_android_textColor)) != null) {
            this.f1606e.setTextColor(g);
        }
        if (a.m42686j(C0060R.styleable.TextAppearance_android_textSize) && a.m42695e(C0060R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f1606e.setTextSize(0, 0.0f);
        }
        m42560a(context, a);
        if (Build.VERSION.SDK_INT >= 26 && a.m42686j(C0060R.styleable.TextAppearance_fontVariationSettings) && (e = a.m42696e(C0060R.styleable.TextAppearance_fontVariationSettings)) != null) {
            this.f1606e.setFontVariationSettings(e);
        }
        a.m42694f();
        Typeface typeface = this.f1617p;
        if (typeface != null) {
            this.f1606e.setTypeface(typeface, this.f1615n);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42552a(boolean z) {
        this.f1606e.setAllCaps(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42565a() {
        m42549b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m42549b() {
        if (!(this.f1607f == null && this.f1608g == null && this.f1609h == null && this.f1610i == null)) {
            Drawable[] compoundDrawables = this.f1606e.getCompoundDrawables();
            m42555a(compoundDrawables[0], this.f1607f);
            m42555a(compoundDrawables[1], this.f1608g);
            m42555a(compoundDrawables[2], this.f1609h);
            m42555a(compoundDrawables[3], this.f1610i);
        }
        if (Build.VERSION.SDK_INT < 17) {
            return;
        }
        if (this.f1611j != null || this.f1612k != null) {
            Drawable[] compoundDrawablesRelative = this.f1606e.getCompoundDrawablesRelative();
            m42555a(compoundDrawablesRelative[0], this.f1611j);
            m42555a(compoundDrawablesRelative[2], this.f1612k);
        }
    }

    /* renamed from: a */
    private void m42555a(Drawable drawable, TintInfo adVar) {
        if (drawable != null && adVar != null) {
            AppCompatDrawableManager.m42605a(drawable, adVar, this.f1606e.getDrawableState());
        }
    }

    /* renamed from: a */
    private static TintInfo m42559a(Context context, AppCompatDrawableManager fVar, int i) {
        ColorStateList b = fVar.m42603b(context, i);
        if (b == null) {
            return null;
        }
        TintInfo adVar = new TintInfo();
        adVar.f1466d = true;
        adVar.f1463a = b;
        return adVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42551a(boolean z, int i, int i2, int i3, int i4) {
        if (!AutoSizeableTextView.f5710d) {
            m42547c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42563a(int i, float f) {
        if (!AutoSizeableTextView.f5710d && !m42546d()) {
            m42548b(i, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public void m42547c() {
        this.f1614m.m42512f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public boolean m42546d() {
        return this.f1614m.m42511g();
    }

    /* renamed from: b */
    private void m42548b(int i, float f) {
        this.f1614m.m42533a(i, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42564a(int i) {
        this.f1614m.m42534a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42562a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.f1614m.m42532a(i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42550a(@NonNull int[] iArr, int i) throws IllegalArgumentException {
        this.f1614m.m42522a(iArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m42545e() {
        return this.f1614m.m42537a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m42544f() {
        return this.f1614m.m42521b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m42543g() {
        return this.f1614m.m42515c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m42542h() {
        return this.f1614m.m42514d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int[] m42541i() {
        return this.f1614m.m42513e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: j */
    public ColorStateList m42540j() {
        TintInfo adVar = this.f1613l;
        if (adVar != null) {
            return adVar.f1463a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42558a(@Nullable ColorStateList colorStateList) {
        if (this.f1613l == null) {
            this.f1613l = new TintInfo();
        }
        TintInfo adVar = this.f1613l;
        adVar.f1463a = colorStateList;
        adVar.f1466d = colorStateList != null;
        m42538l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: k */
    public PorterDuff.Mode m42539k() {
        TintInfo adVar = this.f1613l;
        if (adVar != null) {
            return adVar.f1464b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42557a(@Nullable PorterDuff.Mode mode) {
        if (this.f1613l == null) {
            this.f1613l = new TintInfo();
        }
        TintInfo adVar = this.f1613l;
        adVar.f1464b = mode;
        adVar.f1465c = mode != null;
        m42538l();
    }

    /* renamed from: l */
    private void m42538l() {
        TintInfo adVar = this.f1613l;
        this.f1607f = adVar;
        this.f1608g = adVar;
        this.f1609h = adVar;
        this.f1610i = adVar;
        this.f1611j = adVar;
        this.f1612k = adVar;
    }

    /* renamed from: a */
    private void m42556a(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (Build.VERSION.SDK_INT >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f1606e.getCompoundDrawablesRelative();
            TextView textView = this.f1606e;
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
        } else if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
            if (Build.VERSION.SDK_INT >= 17) {
                Drawable[] compoundDrawablesRelative2 = this.f1606e.getCompoundDrawablesRelative();
                if (!(compoundDrawablesRelative2[0] == null && compoundDrawablesRelative2[2] == null)) {
                    TextView textView2 = this.f1606e;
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
            Drawable[] compoundDrawables = this.f1606e.getCompoundDrawables();
            TextView textView3 = this.f1606e;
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
}
