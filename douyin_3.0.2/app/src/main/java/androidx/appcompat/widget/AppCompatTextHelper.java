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
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.l */
/* loaded from: classes.dex */
public class AppCompatTextHelper {

    /* renamed from: a */
    private static final int f1608a = -1;

    /* renamed from: b */
    private static final int f1609b = 1;

    /* renamed from: c */
    private static final int f1610c = 2;

    /* renamed from: d */
    private static final int f1611d = 3;

    /* renamed from: e */
    private final TextView f1612e;

    /* renamed from: f */
    private TintInfo f1613f;

    /* renamed from: g */
    private TintInfo f1614g;

    /* renamed from: h */
    private TintInfo f1615h;

    /* renamed from: i */
    private TintInfo f1616i;

    /* renamed from: j */
    private TintInfo f1617j;

    /* renamed from: k */
    private TintInfo f1618k;

    /* renamed from: l */
    private TintInfo f1619l;
    @NonNull

    /* renamed from: m */
    private final AppCompatTextViewAutoSizeHelper f1620m;

    /* renamed from: n */
    private int f1621n = 0;

    /* renamed from: o */
    private int f1622o = -1;

    /* renamed from: p */
    private Typeface f1623p;

    /* renamed from: q */
    private boolean f1624q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatTextHelper(TextView textView) {
        this.f1612e = textView;
        this.f1620m = new AppCompatTextViewAutoSizeHelper(this.f1612e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void m37632a(AttributeSet attributeSet, int i) {
        ColorStateList colorStateList;
        boolean z;
        boolean z2;
        ColorStateList colorStateList2;
        String str;
        ColorStateList colorStateList3;
        String str2;
        AppCompatDrawableManager fVar;
        Drawable drawable;
        AppCompatDrawableManager fVar2;
        int i2;
        Context context = this.f1612e.getContext();
        AppCompatDrawableManager b = AppCompatDrawableManager.m37683b();
        TintTypedArray a = TintTypedArray.m37787a(context, attributeSet, C0060R.styleable.AppCompatTextHelper, i, 0);
        int g = a.m37769g(C0060R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (a.m37766j(C0060R.styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.f1613f = m37638a(context, b, a.m37769g(C0060R.styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (a.m37766j(C0060R.styleable.AppCompatTextHelper_android_drawableTop)) {
            this.f1614g = m37638a(context, b, a.m37769g(C0060R.styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (a.m37766j(C0060R.styleable.AppCompatTextHelper_android_drawableRight)) {
            this.f1615h = m37638a(context, b, a.m37769g(C0060R.styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (a.m37766j(C0060R.styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.f1616i = m37638a(context, b, a.m37769g(C0060R.styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (a.m37766j(C0060R.styleable.AppCompatTextHelper_android_drawableStart)) {
                this.f1617j = m37638a(context, b, a.m37769g(C0060R.styleable.AppCompatTextHelper_android_drawableStart, 0));
            }
            if (a.m37766j(C0060R.styleable.AppCompatTextHelper_android_drawableEnd)) {
                this.f1618k = m37638a(context, b, a.m37769g(C0060R.styleable.AppCompatTextHelper_android_drawableEnd, 0));
            }
        }
        a.m37776e();
        boolean z3 = this.f1612e.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (g != -1) {
            TintTypedArray a2 = TintTypedArray.m37789a(context, g, C0060R.styleable.TextAppearance);
            if (z3 || !a2.m37766j(C0060R.styleable.TextAppearance_textAllCaps)) {
                z2 = false;
                z = false;
            } else {
                z = a2.m37790a(C0060R.styleable.TextAppearance_textAllCaps, false);
                z2 = true;
            }
            m37639a(context, a2);
            if (Build.VERSION.SDK_INT < 23) {
                ColorStateList g2 = a2.m37766j(C0060R.styleable.TextAppearance_android_textColor) ? a2.m37770g(C0060R.styleable.TextAppearance_android_textColor) : null;
                colorStateList3 = a2.m37766j(C0060R.styleable.TextAppearance_android_textColorHint) ? a2.m37770g(C0060R.styleable.TextAppearance_android_textColorHint) : null;
                if (a2.m37766j(C0060R.styleable.TextAppearance_android_textColorLink)) {
                    colorStateList = a2.m37770g(C0060R.styleable.TextAppearance_android_textColorLink);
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
            str2 = a2.m37766j(C0060R.styleable.TextAppearance_textLocale) ? a2.m37775e(C0060R.styleable.TextAppearance_textLocale) : null;
            str = (Build.VERSION.SDK_INT < 26 || !a2.m37766j(C0060R.styleable.TextAppearance_fontVariationSettings)) ? null : a2.m37775e(C0060R.styleable.TextAppearance_fontVariationSettings);
            a2.m37776e();
        } else {
            str2 = null;
            colorStateList3 = null;
            str = null;
            colorStateList2 = null;
            z2 = false;
            z = false;
            colorStateList = null;
        }
        TintTypedArray a3 = TintTypedArray.m37787a(context, attributeSet, C0060R.styleable.TextAppearance, i, 0);
        if (!z3 && a3.m37766j(C0060R.styleable.TextAppearance_textAllCaps)) {
            z = a3.m37790a(C0060R.styleable.TextAppearance_textAllCaps, false);
            z2 = true;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (a3.m37766j(C0060R.styleable.TextAppearance_android_textColor)) {
                colorStateList2 = a3.m37770g(C0060R.styleable.TextAppearance_android_textColor);
            }
            if (a3.m37766j(C0060R.styleable.TextAppearance_android_textColorHint)) {
                colorStateList3 = a3.m37770g(C0060R.styleable.TextAppearance_android_textColorHint);
            }
            if (a3.m37766j(C0060R.styleable.TextAppearance_android_textColorLink)) {
                colorStateList = a3.m37770g(C0060R.styleable.TextAppearance_android_textColorLink);
            }
        }
        if (a3.m37766j(C0060R.styleable.TextAppearance_textLocale)) {
            str2 = a3.m37775e(C0060R.styleable.TextAppearance_textLocale);
        }
        if (Build.VERSION.SDK_INT >= 26 && a3.m37766j(C0060R.styleable.TextAppearance_fontVariationSettings)) {
            str = a3.m37775e(C0060R.styleable.TextAppearance_fontVariationSettings);
        }
        if (Build.VERSION.SDK_INT < 28) {
            fVar = b;
        } else if (!a3.m37766j(C0060R.styleable.TextAppearance_android_textSize)) {
            fVar = b;
        } else if (a3.m37774e(C0060R.styleable.TextAppearance_android_textSize, -1) == 0) {
            fVar = b;
            this.f1612e.setTextSize(0, 0.0f);
        } else {
            fVar = b;
        }
        m37639a(context, a3);
        a3.m37776e();
        if (colorStateList2 != null) {
            this.f1612e.setTextColor(colorStateList2);
        }
        if (colorStateList3 != null) {
            this.f1612e.setHintTextColor(colorStateList3);
        }
        if (colorStateList != null) {
            this.f1612e.setLinkTextColor(colorStateList);
        }
        if (!z3 && z2) {
            m37630a(z);
        }
        Typeface typeface = this.f1623p;
        if (typeface != null) {
            if (this.f1622o == -1) {
                this.f1612e.setTypeface(typeface, this.f1621n);
            } else {
                this.f1612e.setTypeface(typeface);
            }
        }
        if (str != null) {
            this.f1612e.setFontVariationSettings(str);
        }
        if (str2 != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                this.f1612e.setTextLocales(LocaleList.forLanguageTags(str2));
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.f1612e.setTextLocale(Locale.forLanguageTag(str2.substring(0, str2.indexOf(44))));
            }
        }
        this.f1620m.m37606a(attributeSet, i);
        if (AutoSizeableTextView.f4305d && this.f1620m.m37615a() != 0) {
            int[] e = this.f1620m.m37591e();
            if (e.length > 0) {
                if (this.f1612e.getAutoSizeStepGranularity() != -1.0f) {
                    this.f1612e.setAutoSizeTextTypeUniformWithConfiguration(this.f1620m.m37593c(), this.f1620m.m37592d(), this.f1620m.m37599b(), 0);
                } else {
                    this.f1612e.setAutoSizeTextTypeUniformWithPresetSizes(e, 0);
                }
            }
        }
        TintTypedArray a4 = TintTypedArray.m37788a(context, attributeSet, C0060R.styleable.AppCompatTextView);
        int g3 = a4.m37769g(C0060R.styleable.AppCompatTextView_drawableLeftCompat, -1);
        if (g3 != -1) {
            fVar2 = fVar;
            drawable = fVar2.m37688a(context, g3);
        } else {
            fVar2 = fVar;
            drawable = null;
        }
        int g4 = a4.m37769g(C0060R.styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable a5 = g4 != -1 ? fVar2.m37688a(context, g4) : null;
        int g5 = a4.m37769g(C0060R.styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable a6 = g5 != -1 ? fVar2.m37688a(context, g5) : null;
        int g6 = a4.m37769g(C0060R.styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable a7 = g6 != -1 ? fVar2.m37688a(context, g6) : null;
        int g7 = a4.m37769g(C0060R.styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable a8 = g7 != -1 ? fVar2.m37688a(context, g7) : null;
        int g8 = a4.m37769g(C0060R.styleable.AppCompatTextView_drawableEndCompat, -1);
        m37634a(drawable, a5, a6, a7, a8, g8 != -1 ? fVar2.m37688a(context, g8) : null);
        if (a4.m37766j(C0060R.styleable.AppCompatTextView_drawableTint)) {
            TextViewCompat.m34559a(this.f1612e, a4.m37770g(C0060R.styleable.AppCompatTextView_drawableTint));
        }
        if (a4.m37766j(C0060R.styleable.AppCompatTextView_drawableTintMode)) {
            i2 = -1;
            TextViewCompat.m34558a(this.f1612e, DrawableUtils.m37514a(a4.m37795a(C0060R.styleable.AppCompatTextView_drawableTintMode, -1), null));
        } else {
            i2 = -1;
        }
        int e2 = a4.m37774e(C0060R.styleable.AppCompatTextView_firstBaselineToTopHeight, i2);
        int e3 = a4.m37774e(C0060R.styleable.AppCompatTextView_lastBaselineToBottomHeight, i2);
        int e4 = a4.m37774e(C0060R.styleable.AppCompatTextView_lineHeight, i2);
        a4.m37776e();
        if (e2 != i2) {
            TextViewCompat.m34544c(this.f1612e, e2);
        }
        if (e3 != i2) {
            TextViewCompat.m34542d(this.f1612e, e3);
        }
        if (e4 != i2) {
            TextViewCompat.m34540e(this.f1612e, e4);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m37635a(@NonNull Typeface typeface) {
        if (this.f1624q) {
            this.f1612e.setTypeface(typeface);
            this.f1623p = typeface;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m37631a(@NonNull Runnable runnable) {
        this.f1612e.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatTextHelper.java */
    /* renamed from: androidx.appcompat.widget.l$a */
    /* loaded from: classes.dex */
    public static class C0252a extends ResourcesCompat.AbstractC0404a {

        /* renamed from: a */
        private final WeakReference<AppCompatTextHelper> f1625a;

        /* renamed from: b */
        private final int f1626b;

        /* renamed from: c */
        private final int f1627c;

        @Override // androidx.core.content.res.ResourcesCompat.AbstractC0404a
        /* renamed from: a */
        public void mo14960a(int i) {
        }

        /* compiled from: AppCompatTextHelper.java */
        /* renamed from: androidx.appcompat.widget.l$a$a */
        /* loaded from: classes.dex */
        private class RunnableC0253a implements Runnable {

            /* renamed from: b */
            private final WeakReference<AppCompatTextHelper> f1629b;

            /* renamed from: c */
            private final Typeface f1630c;

            RunnableC0253a(WeakReference<AppCompatTextHelper> weakReference, @NonNull Typeface typeface) {
                this.f1629b = weakReference;
                this.f1630c = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                AppCompatTextHelper lVar = this.f1629b.get();
                if (lVar != null) {
                    lVar.m37635a(this.f1630c);
                }
            }
        }

        C0252a(@NonNull AppCompatTextHelper lVar, int i, int i2) {
            this.f1625a = new WeakReference<>(lVar);
            this.f1626b = i;
            this.f1627c = i2;
        }

        @Override // androidx.core.content.res.ResourcesCompat.AbstractC0404a
        /* renamed from: a */
        public void mo14959a(@NonNull Typeface typeface) {
            int i;
            AppCompatTextHelper lVar = this.f1625a.get();
            if (lVar != null) {
                if (Build.VERSION.SDK_INT >= 28 && (i = this.f1626b) != -1) {
                    typeface = Typeface.create(typeface, i, (this.f1627c & 2) != 0);
                }
                lVar.m37631a(new RunnableC0253a(this.f1625a, typeface));
            }
        }
    }

    /* renamed from: a */
    private void m37639a(Context context, TintTypedArray afVar) {
        String e;
        this.f1621n = afVar.m37795a(C0060R.styleable.TextAppearance_android_textStyle, this.f1621n);
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1622o = afVar.m37795a(C0060R.styleable.TextAppearance_android_textFontWeight, -1);
            if (this.f1622o != -1) {
                this.f1621n = (this.f1621n & 2) | 0;
            }
        }
        if (afVar.m37766j(C0060R.styleable.TextAppearance_android_fontFamily) || afVar.m37766j(C0060R.styleable.TextAppearance_fontFamily)) {
            this.f1623p = null;
            int i = afVar.m37766j(C0060R.styleable.TextAppearance_fontFamily) ? C0060R.styleable.TextAppearance_fontFamily : C0060R.styleable.TextAppearance_android_fontFamily;
            int i2 = this.f1622o;
            int i3 = this.f1621n;
            if (!context.isRestricted()) {
                try {
                    Typeface a = afVar.m37793a(i, this.f1621n, new C0252a(this, i2, i3));
                    if (a != null) {
                        if (Build.VERSION.SDK_INT < 28 || this.f1622o == -1) {
                            this.f1623p = a;
                        } else {
                            this.f1623p = Typeface.create(Typeface.create(a, 0), this.f1622o, (this.f1621n & 2) != 0);
                        }
                    }
                    this.f1624q = this.f1623p == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f1623p == null && (e = afVar.m37775e(i)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f1622o == -1) {
                    this.f1623p = Typeface.create(e, this.f1621n);
                    return;
                }
                Typeface create = Typeface.create(e, 0);
                int i4 = this.f1622o;
                if ((this.f1621n & 2) != 0) {
                    z = true;
                }
                this.f1623p = Typeface.create(create, i4, z);
            }
        } else if (afVar.m37766j(C0060R.styleable.TextAppearance_android_typeface)) {
            this.f1624q = false;
            switch (afVar.m37795a(C0060R.styleable.TextAppearance_android_typeface, 1)) {
                case 1:
                    this.f1623p = Typeface.SANS_SERIF;
                    return;
                case 2:
                    this.f1623p = Typeface.SERIF;
                    return;
                case 3:
                    this.f1623p = Typeface.MONOSPACE;
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37640a(Context context, int i) {
        String e;
        ColorStateList g;
        TintTypedArray a = TintTypedArray.m37789a(context, i, C0060R.styleable.TextAppearance);
        if (a.m37766j(C0060R.styleable.TextAppearance_textAllCaps)) {
            m37630a(a.m37790a(C0060R.styleable.TextAppearance_textAllCaps, false));
        }
        if (Build.VERSION.SDK_INT < 23 && a.m37766j(C0060R.styleable.TextAppearance_android_textColor) && (g = a.m37770g(C0060R.styleable.TextAppearance_android_textColor)) != null) {
            this.f1612e.setTextColor(g);
        }
        if (a.m37766j(C0060R.styleable.TextAppearance_android_textSize) && a.m37774e(C0060R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f1612e.setTextSize(0, 0.0f);
        }
        m37639a(context, a);
        if (Build.VERSION.SDK_INT >= 26 && a.m37766j(C0060R.styleable.TextAppearance_fontVariationSettings) && (e = a.m37775e(C0060R.styleable.TextAppearance_fontVariationSettings)) != null) {
            this.f1612e.setFontVariationSettings(e);
        }
        a.m37776e();
        Typeface typeface = this.f1623p;
        if (typeface != null) {
            this.f1612e.setTypeface(typeface, this.f1621n);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37630a(boolean z) {
        this.f1612e.setAllCaps(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37644a() {
        m37627b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m37627b() {
        if (!(this.f1613f == null && this.f1614g == null && this.f1615h == null && this.f1616i == null)) {
            Drawable[] compoundDrawables = this.f1612e.getCompoundDrawables();
            m37633a(compoundDrawables[0], this.f1613f);
            m37633a(compoundDrawables[1], this.f1614g);
            m37633a(compoundDrawables[2], this.f1615h);
            m37633a(compoundDrawables[3], this.f1616i);
        }
        if (Build.VERSION.SDK_INT < 17) {
            return;
        }
        if (this.f1617j != null || this.f1618k != null) {
            Drawable[] compoundDrawablesRelative = this.f1612e.getCompoundDrawablesRelative();
            m37633a(compoundDrawablesRelative[0], this.f1617j);
            m37633a(compoundDrawablesRelative[2], this.f1618k);
        }
    }

    /* renamed from: a */
    private void m37633a(Drawable drawable, TintInfo adVar) {
        if (drawable != null && adVar != null) {
            AppCompatDrawableManager.m37684a(drawable, adVar, this.f1612e.getDrawableState());
        }
    }

    /* renamed from: a */
    private static TintInfo m37638a(Context context, AppCompatDrawableManager fVar, int i) {
        ColorStateList b = fVar.m37682b(context, i);
        if (b == null) {
            return null;
        }
        TintInfo adVar = new TintInfo();
        adVar.f1472d = true;
        adVar.f1469a = b;
        return adVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m37629a(boolean z, int i, int i2, int i3, int i4) {
        if (!AutoSizeableTextView.f4305d) {
            m37625c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m37642a(int i, float f) {
        if (!AutoSizeableTextView.f4305d && !m37624d()) {
            m37626b(i, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public void m37625c() {
        this.f1620m.m37590f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public boolean m37624d() {
        return this.f1620m.m37589g();
    }

    /* renamed from: b */
    private void m37626b(int i, float f) {
        this.f1620m.m37611a(i, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37643a(int i) {
        this.f1620m.m37612a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37641a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.f1620m.m37610a(i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37628a(@NonNull int[] iArr, int i) throws IllegalArgumentException {
        this.f1620m.m37600a(iArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m37623e() {
        return this.f1620m.m37615a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m37622f() {
        return this.f1620m.m37599b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m37621g() {
        return this.f1620m.m37593c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m37620h() {
        return this.f1620m.m37592d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int[] m37619i() {
        return this.f1620m.m37591e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: j */
    public ColorStateList m37618j() {
        TintInfo adVar = this.f1619l;
        if (adVar != null) {
            return adVar.f1469a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37637a(@Nullable ColorStateList colorStateList) {
        if (this.f1619l == null) {
            this.f1619l = new TintInfo();
        }
        TintInfo adVar = this.f1619l;
        adVar.f1469a = colorStateList;
        adVar.f1472d = colorStateList != null;
        m37616l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: k */
    public PorterDuff.Mode m37617k() {
        TintInfo adVar = this.f1619l;
        if (adVar != null) {
            return adVar.f1470b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37636a(@Nullable PorterDuff.Mode mode) {
        if (this.f1619l == null) {
            this.f1619l = new TintInfo();
        }
        TintInfo adVar = this.f1619l;
        adVar.f1470b = mode;
        adVar.f1471c = mode != null;
        m37616l();
    }

    /* renamed from: l */
    private void m37616l() {
        TintInfo adVar = this.f1619l;
        this.f1613f = adVar;
        this.f1614g = adVar;
        this.f1615h = adVar;
        this.f1616i = adVar;
        this.f1617j = adVar;
        this.f1618k = adVar;
    }

    /* renamed from: a */
    private void m37634a(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (Build.VERSION.SDK_INT >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f1612e.getCompoundDrawablesRelative();
            TextView textView = this.f1612e;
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
                Drawable[] compoundDrawablesRelative2 = this.f1612e.getCompoundDrawablesRelative();
                if (!(compoundDrawablesRelative2[0] == null && compoundDrawablesRelative2[2] == null)) {
                    TextView textView2 = this.f1612e;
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
            Drawable[] compoundDrawables = this.f1612e.getCompoundDrawables();
            TextView textView3 = this.f1612e;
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
