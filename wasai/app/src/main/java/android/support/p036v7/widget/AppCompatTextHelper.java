package android.support.p036v7.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.content.p030a.ResourcesCompat;
import android.support.p025v4.widget.AutoSizeableTextView;
import android.support.p025v4.widget.TextViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* renamed from: android.support.v7.widget.z */
/* loaded from: classes.dex */
class AppCompatTextHelper {

    /* renamed from: a */
    private final TextView f4340a;

    /* renamed from: b */
    private TintInfo f4341b;

    /* renamed from: c */
    private TintInfo f4342c;

    /* renamed from: d */
    private TintInfo f4343d;

    /* renamed from: e */
    private TintInfo f4344e;

    /* renamed from: f */
    private TintInfo f4345f;

    /* renamed from: g */
    private TintInfo f4346g;

    /* renamed from: h */
    private final AppCompatTextViewAutoSizeHelper f4347h;

    /* renamed from: i */
    private int f4348i = 0;

    /* renamed from: j */
    private Typeface f4349j;

    /* renamed from: k */
    private boolean f4350k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatTextHelper(TextView textView) {
        this.f4340a = textView;
        this.f4347h = new AppCompatTextViewAutoSizeHelper(this.f4340a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void m21705a(AttributeSet attributeSet, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        boolean z;
        Context context = this.f4340a.getContext();
        AppCompatDrawableManager a = AppCompatDrawableManager.m21780a();
        TintTypedArray a2 = TintTypedArray.m22005a(context, attributeSet, C0512a.C0522j.AppCompatTextHelper, i, 0);
        int g = a2.m21993g(C0512a.C0522j.AppCompatTextHelper_android_textAppearance, -1);
        if (a2.m21994g(C0512a.C0522j.AppCompatTextHelper_android_drawableLeft)) {
            this.f4341b = m21707a(context, a, a2.m21993g(C0512a.C0522j.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (a2.m21994g(C0512a.C0522j.AppCompatTextHelper_android_drawableTop)) {
            this.f4342c = m21707a(context, a, a2.m21993g(C0512a.C0522j.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (a2.m21994g(C0512a.C0522j.AppCompatTextHelper_android_drawableRight)) {
            this.f4343d = m21707a(context, a, a2.m21993g(C0512a.C0522j.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (a2.m21994g(C0512a.C0522j.AppCompatTextHelper_android_drawableBottom)) {
            this.f4344e = m21707a(context, a, a2.m21993g(C0512a.C0522j.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (a2.m21994g(C0512a.C0522j.AppCompatTextHelper_android_drawableStart)) {
                this.f4345f = m21707a(context, a, a2.m21993g(C0512a.C0522j.AppCompatTextHelper_android_drawableStart, 0));
            }
            if (a2.m21994g(C0512a.C0522j.AppCompatTextHelper_android_drawableEnd)) {
                this.f4346g = m21707a(context, a, a2.m21993g(C0512a.C0522j.AppCompatTextHelper_android_drawableEnd, 0));
            }
        }
        a2.m22013a();
        boolean z2 = this.f4340a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z3 = true;
        ColorStateList colorStateList3 = null;
        if (g != -1) {
            TintTypedArray a3 = TintTypedArray.m22007a(context, g, C0512a.C0522j.TextAppearance);
            if (z2 || !a3.m21994g(C0512a.C0522j.TextAppearance_textAllCaps)) {
                z3 = false;
                z = false;
            } else {
                z = a3.m22008a(C0512a.C0522j.TextAppearance_textAllCaps, false);
                z3 = true;
            }
            m21708a(context, a3);
            if (Build.VERSION.SDK_INT < 23) {
                ColorStateList e = a3.m21994g(C0512a.C0522j.TextAppearance_android_textColor) ? a3.m21998e(C0512a.C0522j.TextAppearance_android_textColor) : null;
                colorStateList = a3.m21994g(C0512a.C0522j.TextAppearance_android_textColorHint) ? a3.m21998e(C0512a.C0522j.TextAppearance_android_textColorHint) : null;
                if (a3.m21994g(C0512a.C0522j.TextAppearance_android_textColorLink)) {
                    colorStateList2 = a3.m21998e(C0512a.C0522j.TextAppearance_android_textColorLink);
                    colorStateList3 = e;
                } else {
                    colorStateList2 = null;
                    colorStateList3 = e;
                }
            } else {
                colorStateList2 = null;
                colorStateList = null;
            }
            a3.m22013a();
        } else {
            colorStateList2 = null;
            colorStateList = null;
            z3 = false;
            z = false;
        }
        TintTypedArray a4 = TintTypedArray.m22005a(context, attributeSet, C0512a.C0522j.TextAppearance, i, 0);
        if (!z2 && a4.m21994g(C0512a.C0522j.TextAppearance_textAllCaps)) {
            z = a4.m22008a(C0512a.C0522j.TextAppearance_textAllCaps, false);
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (a4.m21994g(C0512a.C0522j.TextAppearance_android_textColor)) {
                colorStateList3 = a4.m21998e(C0512a.C0522j.TextAppearance_android_textColor);
            }
            if (a4.m21994g(C0512a.C0522j.TextAppearance_android_textColorHint)) {
                colorStateList = a4.m21998e(C0512a.C0522j.TextAppearance_android_textColorHint);
            }
            if (a4.m21994g(C0512a.C0522j.TextAppearance_android_textColorLink)) {
                colorStateList2 = a4.m21998e(C0512a.C0522j.TextAppearance_android_textColorLink);
            }
        }
        if (Build.VERSION.SDK_INT >= 28 && a4.m21994g(C0512a.C0522j.TextAppearance_android_textSize) && a4.m21997e(C0512a.C0522j.TextAppearance_android_textSize, -1) == 0) {
            this.f4340a.setTextSize(0, 0.0f);
        }
        m21708a(context, a4);
        a4.m22013a();
        if (colorStateList3 != null) {
            this.f4340a.setTextColor(colorStateList3);
        }
        if (colorStateList != null) {
            this.f4340a.setHintTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            this.f4340a.setLinkTextColor(colorStateList2);
        }
        if (!z2 && z3) {
            m21703a(z);
        }
        Typeface typeface = this.f4349j;
        if (typeface != null) {
            this.f4340a.setTypeface(typeface, this.f4348i);
        }
        this.f4347h.m22409a(attributeSet, i);
        if (AutoSizeableTextView.f2534a && this.f4347h.m22418a() != 0) {
            int[] e2 = this.f4347h.m22399e();
            if (e2.length > 0) {
                if (this.f4340a.getAutoSizeStepGranularity() != -1.0f) {
                    this.f4340a.setAutoSizeTextTypeUniformWithConfiguration(this.f4347h.m22401c(), this.f4347h.m22400d(), this.f4347h.m22402b(), 0);
                } else {
                    this.f4340a.setAutoSizeTextTypeUniformWithPresetSizes(e2, 0);
                }
            }
        }
        TintTypedArray a5 = TintTypedArray.m22006a(context, attributeSet, C0512a.C0522j.AppCompatTextView);
        int e3 = a5.m21997e(C0512a.C0522j.AppCompatTextView_firstBaselineToTopHeight, -1);
        int e4 = a5.m21997e(C0512a.C0522j.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int e5 = a5.m21997e(C0512a.C0522j.AppCompatTextView_lineHeight, -1);
        a5.m22013a();
        if (e3 != -1) {
            TextViewCompat.m23457b(this.f4340a, e3);
        }
        if (e4 != -1) {
            TextViewCompat.m23455c(this.f4340a, e4);
        }
        if (e5 != -1) {
            TextViewCompat.m23453d(this.f4340a, e5);
        }
    }

    /* renamed from: a */
    private void m21708a(Context context, TintTypedArray bqVar) {
        String d;
        this.f4348i = bqVar.m22010a(C0512a.C0522j.TextAppearance_android_textStyle, this.f4348i);
        boolean z = true;
        if (bqVar.m21994g(C0512a.C0522j.TextAppearance_android_fontFamily) || bqVar.m21994g(C0512a.C0522j.TextAppearance_fontFamily)) {
            this.f4349j = null;
            int i = bqVar.m21994g(C0512a.C0522j.TextAppearance_fontFamily) ? C0512a.C0522j.TextAppearance_fontFamily : C0512a.C0522j.TextAppearance_android_fontFamily;
            if (!context.isRestricted()) {
                final WeakReference weakReference = new WeakReference(this.f4340a);
                try {
                    this.f4349j = bqVar.m22009a(i, this.f4348i, new ResourcesCompat.AbstractC0316a() { // from class: android.support.v7.widget.z.1
                        @Override // android.support.p025v4.content.p030a.ResourcesCompat.AbstractC0316a
                        /* renamed from: a */
                        public void mo21692a(int i2) {
                        }

                        @Override // android.support.p025v4.content.p030a.ResourcesCompat.AbstractC0316a
                        /* renamed from: a */
                        public void mo21691a(Typeface typeface) {
                            AppCompatTextHelper.this.m21704a(weakReference, typeface);
                        }
                    });
                    if (this.f4349j != null) {
                        z = false;
                    }
                    this.f4350k = z;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f4349j == null && (d = bqVar.m22000d(i)) != null) {
                this.f4349j = Typeface.create(d, this.f4348i);
            }
        } else if (bqVar.m21994g(C0512a.C0522j.TextAppearance_android_typeface)) {
            this.f4350k = false;
            switch (bqVar.m22010a(C0512a.C0522j.TextAppearance_android_typeface, 1)) {
                case 1:
                    this.f4349j = Typeface.SANS_SERIF;
                    return;
                case 2:
                    this.f4349j = Typeface.SERIF;
                    return;
                case 3:
                    this.f4349j = Typeface.MONOSPACE;
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: a */
    void m21704a(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f4350k) {
            this.f4349j = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.f4348i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21709a(Context context, int i) {
        ColorStateList e;
        TintTypedArray a = TintTypedArray.m22007a(context, i, C0512a.C0522j.TextAppearance);
        if (a.m21994g(C0512a.C0522j.TextAppearance_textAllCaps)) {
            m21703a(a.m22008a(C0512a.C0522j.TextAppearance_textAllCaps, false));
        }
        if (Build.VERSION.SDK_INT < 23 && a.m21994g(C0512a.C0522j.TextAppearance_android_textColor) && (e = a.m21998e(C0512a.C0522j.TextAppearance_android_textColor)) != null) {
            this.f4340a.setTextColor(e);
        }
        if (a.m21994g(C0512a.C0522j.TextAppearance_android_textSize) && a.m21997e(C0512a.C0522j.TextAppearance_android_textSize, -1) == 0) {
            this.f4340a.setTextSize(0, 0.0f);
        }
        m21708a(context, a);
        a.m22013a();
        Typeface typeface = this.f4349j;
        if (typeface != null) {
            this.f4340a.setTypeface(typeface, this.f4348i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21703a(boolean z) {
        this.f4340a.setAllCaps(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21713a() {
        if (!(this.f4341b == null && this.f4342c == null && this.f4343d == null && this.f4344e == null)) {
            Drawable[] compoundDrawables = this.f4340a.getCompoundDrawables();
            m21706a(compoundDrawables[0], this.f4341b);
            m21706a(compoundDrawables[1], this.f4342c);
            m21706a(compoundDrawables[2], this.f4343d);
            m21706a(compoundDrawables[3], this.f4344e);
        }
        if (Build.VERSION.SDK_INT < 17) {
            return;
        }
        if (this.f4345f != null || this.f4346g != null) {
            Drawable[] compoundDrawablesRelative = this.f4340a.getCompoundDrawablesRelative();
            m21706a(compoundDrawablesRelative[0], this.f4345f);
            m21706a(compoundDrawablesRelative[2], this.f4346g);
        }
    }

    /* renamed from: a */
    private void m21706a(Drawable drawable, TintInfo boVar) {
        if (drawable != null && boVar != null) {
            AppCompatDrawableManager.m21765a(drawable, boVar, this.f4340a.getDrawableState());
        }
    }

    /* renamed from: a */
    private static TintInfo m21707a(Context context, AppCompatDrawableManager lVar, int i) {
        ColorStateList b = lVar.m21759b(context, i);
        if (b == null) {
            return null;
        }
        TintInfo boVar = new TintInfo();
        boVar.f4129d = true;
        boVar.f4126a = b;
        return boVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21702a(boolean z, int i, int i2, int i3, int i4) {
        if (!AutoSizeableTextView.f2534a) {
            m21700b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21711a(int i, float f) {
        if (!AutoSizeableTextView.f2534a && !m21698c()) {
            m21699b(i, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21700b() {
        this.f4347h.m22398f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m21698c() {
        return this.f4347h.m22397g();
    }

    /* renamed from: b */
    private void m21699b(int i, float f) {
        this.f4347h.m22414a(i, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21712a(int i) {
        this.f4347h.m22415a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21710a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.f4347h.m22413a(i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21701a(int[] iArr, int i) throws IllegalArgumentException {
        this.f4347h.m22403a(iArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m21697d() {
        return this.f4347h.m22418a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m21696e() {
        return this.f4347h.m22402b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m21695f() {
        return this.f4347h.m22401c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m21694g() {
        return this.f4347h.m22400d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int[] m21693h() {
        return this.f4347h.m22399e();
    }
}
