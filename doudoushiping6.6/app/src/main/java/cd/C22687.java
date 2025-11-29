package cd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.widget.AutoSizeableTextView;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import java.lang.ref.WeakReference;

@AbstractC22935(9)
/* renamed from: cd.̗̖̖̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22687 {

    /* renamed from: ̗̗̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int f68658 = 3;

    /* renamed from: ̗̗̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    private static final int f68659 = 2;

    /* renamed from: ̗̗̙̙̖̗̙  reason: not valid java name and contains not printable characters */
    private static final int f68660 = 1;
    private int mStyle = 0;

    /* renamed from: ̗̗̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private boolean f68661;

    /* renamed from: ̗̗̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    private Typeface f68662;

    /* renamed from: ̗̗̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    final TextView f68663;

    /* renamed from: ̗̗̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    private C22553 f68664;

    /* renamed from: ̗̗̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    private C22553 f68665;

    /* renamed from: ̗̗̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    private C22553 f68666;
    @AbstractC22905

    /* renamed from: ̗̗̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private final C22692 f68667;

    /* renamed from: ̗̗̙̙̙̙̗  reason: not valid java name and contains not printable characters */
    private C22553 f68668;

    /* renamed from: ̗ */
    public static C22687 m69206(TextView textView) {
        if (Build.VERSION.SDK_INT >= 17) {
            return new C22693(textView);
        }
        return new C22687(textView);
    }

    public C22687(TextView textView) {
        this.f68663 = textView;
        this.f68667 = new C22692(this.f68663);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: ̗ */
    public void mo69190(AttributeSet attributeSet, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        boolean z;
        boolean z2;
        Context context = this.f68663.getContext();
        C22666 r1 = C22666.m73003();
        C22558 r2 = C22558.m69313(context, attributeSet, C22830.AppCompatTextHelper, i, 0);
        int resourceId = r2.getResourceId(C22830.AppCompatTextHelper_android_textAppearance, -1);
        if (r2.hasValue(C22830.AppCompatTextHelper_android_drawableLeft)) {
            this.f68665 = m69208(context, r1, r2.getResourceId(C22830.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (r2.hasValue(C22830.AppCompatTextHelper_android_drawableTop)) {
            this.f68666 = m69208(context, r1, r2.getResourceId(C22830.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (r2.hasValue(C22830.AppCompatTextHelper_android_drawableRight)) {
            this.f68664 = m69208(context, r1, r2.getResourceId(C22830.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (r2.hasValue(C22830.AppCompatTextHelper_android_drawableBottom)) {
            this.f68668 = m69208(context, r1, r2.getResourceId(C22830.AppCompatTextHelper_android_drawableBottom, 0));
        }
        r2.recycle();
        boolean z3 = this.f68663.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z4 = true;
        ColorStateList colorStateList3 = null;
        if (resourceId != -1) {
            C22558 r4 = C22558.m69315(context, resourceId, C22830.TextAppearance);
            if (z3 || !r4.hasValue(C22830.TextAppearance_textAllCaps)) {
                z2 = false;
                z = false;
            } else {
                z = r4.getBoolean(C22830.TextAppearance_textAllCaps, false);
                z2 = true;
            }
            m69209(context, r4);
            if (Build.VERSION.SDK_INT < 23) {
                ColorStateList colorStateList4 = r4.hasValue(C22830.TextAppearance_android_textColor) ? r4.getColorStateList(C22830.TextAppearance_android_textColor) : null;
                colorStateList = r4.hasValue(C22830.TextAppearance_android_textColorHint) ? r4.getColorStateList(C22830.TextAppearance_android_textColorHint) : null;
                if (r4.hasValue(C22830.TextAppearance_android_textColorLink)) {
                    colorStateList2 = r4.getColorStateList(C22830.TextAppearance_android_textColorLink);
                    colorStateList3 = colorStateList4;
                } else {
                    colorStateList3 = colorStateList4;
                    colorStateList2 = null;
                }
            } else {
                colorStateList2 = null;
                colorStateList = null;
            }
            r4.recycle();
        } else {
            colorStateList2 = null;
            colorStateList = null;
            z2 = false;
            z = false;
        }
        C22558 r42 = C22558.m69313(context, attributeSet, C22830.TextAppearance, i, 0);
        if (z3 || !r42.hasValue(C22830.TextAppearance_textAllCaps)) {
            z4 = z2;
        } else {
            z = r42.getBoolean(C22830.TextAppearance_textAllCaps, false);
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (r42.hasValue(C22830.TextAppearance_android_textColor)) {
                colorStateList3 = r42.getColorStateList(C22830.TextAppearance_android_textColor);
            }
            if (r42.hasValue(C22830.TextAppearance_android_textColorHint)) {
                colorStateList = r42.getColorStateList(C22830.TextAppearance_android_textColorHint);
            }
            if (r42.hasValue(C22830.TextAppearance_android_textColorLink)) {
                colorStateList2 = r42.getColorStateList(C22830.TextAppearance_android_textColorLink);
            }
        }
        m69209(context, r42);
        r42.recycle();
        if (colorStateList3 != null) {
            this.f68663.setTextColor(colorStateList3);
        }
        if (colorStateList != null) {
            this.f68663.setHintTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            this.f68663.setLinkTextColor(colorStateList2);
        }
        if (!z3 && z4) {
            setAllCaps(z);
        }
        Typeface typeface = this.f68662;
        if (typeface != null) {
            this.f68663.setTypeface(typeface, this.mStyle);
        }
        this.f68667.m69195(attributeSet, i);
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE && this.f68667.getAutoSizeTextType() != 0) {
            int[] autoSizeTextAvailableSizes = this.f68667.getAutoSizeTextAvailableSizes();
            if (autoSizeTextAvailableSizes.length <= 0) {
                return;
            }
            if (this.f68663.getAutoSizeStepGranularity() != -1.0f) {
                this.f68663.setAutoSizeTextTypeUniformWithConfiguration(this.f68667.getAutoSizeMinTextSize(), this.f68667.getAutoSizeMaxTextSize(), this.f68667.getAutoSizeStepGranularity(), 0);
            } else {
                this.f68663.setAutoSizeTextTypeUniformWithPresetSizes(autoSizeTextAvailableSizes, 0);
            }
        }
    }

    /* renamed from: ̗ */
    private void m69209(Context context, C22558 r6) {
        String string;
        this.mStyle = r6.getInt(C22830.TextAppearance_android_textStyle, this.mStyle);
        boolean z = true;
        if (r6.hasValue(C22830.TextAppearance_android_fontFamily) || r6.hasValue(C22830.TextAppearance_fontFamily)) {
            this.f68662 = null;
            int i = r6.hasValue(C22830.TextAppearance_fontFamily) ? C22830.TextAppearance_fontFamily : C22830.TextAppearance_android_fontFamily;
            if (!context.isRestricted()) {
                try {
                    this.f68662 = r6.m69316(i, this.mStyle, new C22694(this, new WeakReference(this.f68663)));
                    if (this.f68662 != null) {
                        z = false;
                    }
                    this.f68661 = z;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f68662 == null && (string = r6.getString(i)) != null) {
                this.f68662 = Typeface.create(string, this.mStyle);
            }
        } else if (r6.hasValue(C22830.TextAppearance_android_typeface)) {
            this.f68661 = false;
            switch (r6.getInt(C22830.TextAppearance_android_typeface, 1)) {
                case 1:
                    this.f68662 = Typeface.SANS_SERIF;
                    return;
                case 2:
                    this.f68662 = Typeface.SERIF;
                    return;
                case 3:
                    this.f68662 = Typeface.MONOSPACE;
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public void m69204(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f68661) {
            this.f68662 = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.mStyle);
            }
        }
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73048(Context context, int i) {
        ColorStateList colorStateList;
        C22558 r4 = C22558.m69315(context, i, C22830.TextAppearance);
        if (r4.hasValue(C22830.TextAppearance_textAllCaps)) {
            setAllCaps(r4.getBoolean(C22830.TextAppearance_textAllCaps, false));
        }
        if (Build.VERSION.SDK_INT < 23 && r4.hasValue(C22830.TextAppearance_android_textColor) && (colorStateList = r4.getColorStateList(C22830.TextAppearance_android_textColor)) != null) {
            this.f68663.setTextColor(colorStateList);
        }
        m69209(context, r4);
        r4.recycle();
        Typeface typeface = this.f68662;
        if (typeface != null) {
            this.f68663.setTypeface(typeface, this.mStyle);
        }
    }

    public void setAllCaps(boolean z) {
        this.f68663.setAllCaps(z);
    }

    /* renamed from: ̗̙̖̗̙̖  reason: not valid java name and contains not printable characters */
    public void mo73047() {
        if (this.f68665 != null || this.f68666 != null || this.f68664 != null || this.f68668 != null) {
            Drawable[] compoundDrawables = this.f68663.getCompoundDrawables();
            m69207(compoundDrawables[0], this.f68665);
            m69207(compoundDrawables[1], this.f68666);
            m69207(compoundDrawables[2], this.f68664);
            m69207(compoundDrawables[3], this.f68668);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public final void m69207(Drawable drawable, C22553 r3) {
        if (drawable != null && r3 != null) {
            C22666.m69243(drawable, r3, this.f68663.getDrawableState());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̗ */
    public static C22553 m69208(Context context, C22666 r1, int i) {
        ColorStateList colorStateList = r1.m73005(context, i);
        if (colorStateList == null) {
            return null;
        }
        C22553 r12 = new C22553();
        r12.f68395 = true;
        r12.f68396 = colorStateList;
        return r12;
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            m73046();
        }
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public void setTextSize(int i, float f) {
        if (!AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE && !m73049()) {
            m73045(i, f);
        }
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̗̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73046() {
        this.f68667.m73059();
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̗̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    public boolean m73049() {
        return this.f68667.m73060();
    }

    /* renamed from: ̙̖̙  reason: not valid java name and contains not printable characters */
    private void m73045(int i, float f) {
        this.f68667.m73061(i, f);
    }

    public void setAutoSizeTextTypeWithDefaults(int i) {
        this.f68667.setAutoSizeTextTypeWithDefaults(i);
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.f68667.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(@AbstractC22905 int[] iArr, int i) throws IllegalArgumentException {
        this.f68667.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    public int getAutoSizeTextType() {
        return this.f68667.getAutoSizeTextType();
    }

    public int getAutoSizeStepGranularity() {
        return this.f68667.getAutoSizeStepGranularity();
    }

    public int getAutoSizeMinTextSize() {
        return this.f68667.getAutoSizeMinTextSize();
    }

    public int getAutoSizeMaxTextSize() {
        return this.f68667.getAutoSizeMaxTextSize();
    }

    public int[] getAutoSizeTextAvailableSizes() {
        return this.f68667.getAutoSizeTextAvailableSizes();
    }
}
