package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.appcompat.R;
import androidx.core.content.res.ResourcesCompat.FontCallback;
import androidx.core.view.ViewCompat;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

class AppCompatTextHelper {
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    private static final int TEXT_FONT_WEIGHT_UNSPECIFIED = -1;
    private boolean mAsyncFontPending;
    @NonNull
    private final AppCompatTextViewAutoSizeHelper mAutoSizeTextHelper;
    private TintInfo mDrawableBottomTint;
    private TintInfo mDrawableEndTint;
    private TintInfo mDrawableLeftTint;
    private TintInfo mDrawableRightTint;
    private TintInfo mDrawableStartTint;
    private TintInfo mDrawableTint;
    private TintInfo mDrawableTopTint;
    private Typeface mFontTypeface;
    private int mFontWeight = -1;
    private int mStyle = 0;
    @NonNull
    private final TextView mView;

    class AnonymousClass1 extends FontCallback {
        final /* synthetic */ int val$fontWeight;
        final /* synthetic */ int val$style;
        final /* synthetic */ WeakReference val$textViewWeak;

        public void onFontRetrievalFailed(int i) {
        }

        AnonymousClass1(int i, int i2, WeakReference weakReference) {
            this.val$fontWeight = i;
            this.val$style = i2;
            this.val$textViewWeak = weakReference;
        }

        public void onFontRetrieved(@NonNull Typeface typeface) {
            if (VERSION.SDK_INT >= 28) {
                int i = this.val$fontWeight;
                if (i != -1) {
                    typeface = Typeface.create(typeface, i, (this.val$style & 2) != 0);
                }
            }
            AppCompatTextHelper.this.onAsyncTypefaceReceived(this.val$textViewWeak, typeface);
        }
    }

    private void updateTypefaceAndStyle(android.content.Context r1, androidx.appcompat.widget.TintTypedArray r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception in method: androidx.appcompat.widget.AppCompatTextHelper.updateTypefaceAndStyle(android.content.Context, androidx.appcompat.widget.TintTypedArray):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:59)
	at jadx.core.ProcessClass.process(ProcessClass.java:42)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 7 more
*/
        /*
        r0 = this;
        r0 = androidx.appcompat.R.styleable.TextAppearance_android_textStyle;
        r1 = r9.mStyle;
        r0 = r11.getInt(r0, r1);
        r9.mStyle = r0;
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 28;
        r2 = 2;
        r3 = -1;
        r4 = 0;
        if (r0 < r1) goto L_0x0025;
        r0 = androidx.appcompat.R.styleable.TextAppearance_android_textFontWeight;
        r0 = r11.getInt(r0, r3);
        r9.mFontWeight = r0;
        r0 = r9.mFontWeight;
        if (r0 == r3) goto L_0x0025;
        r0 = r9.mStyle;
        r0 = r0 & r2;
        r0 = r0 | r4;
        r9.mStyle = r0;
        r0 = androidx.appcompat.R.styleable.TextAppearance_android_fontFamily;
        r0 = r11.hasValue(r0);
        r5 = 1;
        if (r0 != 0) goto L_0x005e;
        r0 = androidx.appcompat.R.styleable.TextAppearance_fontFamily;
        r0 = r11.hasValue(r0);
        if (r0 == 0) goto L_0x0037;
        goto L_0x005e;
        r10 = androidx.appcompat.R.styleable.TextAppearance_android_typeface;
        r10 = r11.hasValue(r10);
        if (r10 == 0) goto L_0x005d;
        r9.mAsyncFontPending = r4;
        r10 = androidx.appcompat.R.styleable.TextAppearance_android_typeface;
        r10 = r11.getInt(r10, r5);
        if (r10 == r5) goto L_0x0059;
        if (r10 == r2) goto L_0x0054;
        r11 = 3;
        if (r10 == r11) goto L_0x004f;
        goto L_0x005d;
        r10 = android.graphics.Typeface.MONOSPACE;
        r9.mFontTypeface = r10;
        goto L_0x005d;
        r10 = android.graphics.Typeface.SERIF;
        r9.mFontTypeface = r10;
        goto L_0x005d;
        r10 = android.graphics.Typeface.SANS_SERIF;
        r9.mFontTypeface = r10;
        return;
        r0 = 0;
        r9.mFontTypeface = r0;
        r0 = androidx.appcompat.R.styleable.TextAppearance_fontFamily;
        r0 = r11.hasValue(r0);
        if (r0 == 0) goto L_0x006c;
        r0 = androidx.appcompat.R.styleable.TextAppearance_fontFamily;
        goto L_0x006e;
        r0 = androidx.appcompat.R.styleable.TextAppearance_android_fontFamily;
        r6 = r9.mFontWeight;
        r7 = r9.mStyle;
        r10 = r10.isRestricted();
        if (r10 != 0) goto L_0x00b6;
        r10 = new java.lang.ref.WeakReference;
        r8 = r9.mView;
        r10.<init>(r8);
        r8 = new androidx.appcompat.widget.AppCompatTextHelper$1;
        r8.<init>(r6, r7, r10);
        r10 = r9.mStyle;
        r10 = r11.getFont(r0, r10, r8);
        if (r10 == 0) goto L_0x00ab;
        r6 = android.os.Build.VERSION.SDK_INT;
        if (r6 < r1) goto L_0x00a9;
        r6 = r9.mFontWeight;
        if (r6 == r3) goto L_0x00a9;
        r10 = android.graphics.Typeface.create(r10, r4);
        r6 = r9.mFontWeight;
        r7 = r9.mStyle;
        r7 = r7 & r2;
        if (r7 == 0) goto L_0x00a1;
        r7 = 1;
        goto L_0x00a2;
        r7 = 0;
        r10 = android.graphics.Typeface.create(r10, r6, r7);
        r9.mFontTypeface = r10;
        goto L_0x00ab;
        r9.mFontTypeface = r10;
        r10 = r9.mFontTypeface;
        if (r10 != 0) goto L_0x00b1;
        r10 = 1;
        goto L_0x00b2;
        r10 = 0;
        r9.mAsyncFontPending = r10;
        goto L_0x00b6;
        r10 = r9.mFontTypeface;
        if (r10 != 0) goto L_0x00e3;
        r10 = r11.getString(r0);
        if (r10 == 0) goto L_0x00e3;
        r11 = android.os.Build.VERSION.SDK_INT;
        if (r11 < r1) goto L_0x00db;
        r11 = r9.mFontWeight;
        if (r11 == r3) goto L_0x00db;
        r10 = android.graphics.Typeface.create(r10, r4);
        r11 = r9.mFontWeight;
        r0 = r9.mStyle;
        r0 = r0 & r2;
        if (r0 == 0) goto L_0x00d4;
        r4 = 1;
        r10 = android.graphics.Typeface.create(r10, r11, r4);
        r9.mFontTypeface = r10;
        goto L_0x00e3;
        r11 = r9.mStyle;
        r10 = android.graphics.Typeface.create(r10, r11);
        r9.mFontTypeface = r10;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextHelper.updateTypefaceAndStyle(android.content.Context, androidx.appcompat.widget.TintTypedArray):void");
    }

    AppCompatTextHelper(@NonNull TextView textView) {
        this.mView = textView;
        this.mAutoSizeTextHelper = new AppCompatTextViewAutoSizeHelper(this.mView);
    }

    @SuppressLint({"NewApi"})
    void loadFromAttributes(@Nullable AttributeSet attributeSet, int i) {
        TintTypedArray obtainStyledAttributes;
        Object obj;
        boolean z;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        String string;
        String string2;
        int i2;
        AttributeSet attributeSet2 = attributeSet;
        int i3 = i;
        Context context = this.mView.getContext();
        AppCompatDrawableManager appCompatDrawableManager = AppCompatDrawableManager.get();
        TintTypedArray obtainStyledAttributes2 = TintTypedArray.obtainStyledAttributes(context, attributeSet2, R.styleable.AppCompatTextHelper, i3, 0);
        View view = this.mView;
        ViewCompat.saveAttributeDataForStyleable(view, view.getContext(), R.styleable.AppCompatTextHelper, attributeSet, obtainStyledAttributes2.getWrappedTypeArray(), i, 0);
        int resourceId = obtainStyledAttributes2.getResourceId(R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTextHelper_android_drawableLeft)) {
            r7.mDrawableLeftTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTextHelper_android_drawableTop)) {
            r7.mDrawableTopTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTextHelper_android_drawableRight)) {
            r7.mDrawableRightTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTextHelper_android_drawableBottom)) {
            r7.mDrawableBottomTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (VERSION.SDK_INT >= 17) {
            if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTextHelper_android_drawableStart)) {
                r7.mDrawableStartTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableStart, 0));
            }
            if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTextHelper_android_drawableEnd)) {
                r7.mDrawableEndTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableEnd, 0));
            }
        }
        obtainStyledAttributes2.recycle();
        boolean z2 = r7.mView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId != -1) {
            obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, resourceId, R.styleable.TextAppearance);
            if (z2 || !obtainStyledAttributes.hasValue(R.styleable.TextAppearance_textAllCaps)) {
                obj = null;
                z = false;
            } else {
                z = obtainStyledAttributes.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
                obj = 1;
            }
            updateTypefaceAndStyle(context, obtainStyledAttributes);
            if (VERSION.SDK_INT < 23) {
                colorStateList = obtainStyledAttributes.hasValue(R.styleable.TextAppearance_android_textColor) ? obtainStyledAttributes.getColorStateList(R.styleable.TextAppearance_android_textColor) : null;
                colorStateList2 = obtainStyledAttributes.hasValue(R.styleable.TextAppearance_android_textColorHint) ? obtainStyledAttributes.getColorStateList(R.styleable.TextAppearance_android_textColorHint) : null;
                if (obtainStyledAttributes.hasValue(R.styleable.TextAppearance_android_textColorLink)) {
                    ColorStateList colorStateList4 = colorStateList;
                    colorStateList = obtainStyledAttributes.getColorStateList(R.styleable.TextAppearance_android_textColorLink);
                    colorStateList3 = colorStateList4;
                    string = obtainStyledAttributes.hasValue(R.styleable.TextAppearance_textLocale) ? obtainStyledAttributes.getString(R.styleable.TextAppearance_textLocale) : null;
                    string2 = (VERSION.SDK_INT >= 26 || !obtainStyledAttributes.hasValue(R.styleable.TextAppearance_fontVariationSettings)) ? null : obtainStyledAttributes.getString(R.styleable.TextAppearance_fontVariationSettings);
                    obtainStyledAttributes.recycle();
                } else {
                    colorStateList3 = colorStateList;
                }
            } else {
                colorStateList2 = null;
                colorStateList3 = null;
            }
            colorStateList = null;
            if (obtainStyledAttributes.hasValue(R.styleable.TextAppearance_textLocale)) {
            }
            if (VERSION.SDK_INT >= 26) {
            }
            obtainStyledAttributes.recycle();
        } else {
            colorStateList2 = null;
            string2 = null;
            obj = null;
            z = false;
            colorStateList3 = null;
            string = null;
            colorStateList = null;
        }
        obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet2, R.styleable.TextAppearance, i3, 0);
        Object obj2;
        if (z2 || !obtainStyledAttributes.hasValue(R.styleable.TextAppearance_textAllCaps)) {
            obj2 = obj;
        } else {
            z = obtainStyledAttributes.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
            obj2 = 1;
        }
        if (VERSION.SDK_INT < 23) {
            if (obtainStyledAttributes.hasValue(R.styleable.TextAppearance_android_textColor)) {
                colorStateList3 = obtainStyledAttributes.getColorStateList(R.styleable.TextAppearance_android_textColor);
            }
            if (obtainStyledAttributes.hasValue(R.styleable.TextAppearance_android_textColorHint)) {
                colorStateList2 = obtainStyledAttributes.getColorStateList(R.styleable.TextAppearance_android_textColorHint);
            }
            if (obtainStyledAttributes.hasValue(R.styleable.TextAppearance_android_textColorLink)) {
                colorStateList = obtainStyledAttributes.getColorStateList(R.styleable.TextAppearance_android_textColorLink);
            }
        }
        if (obtainStyledAttributes.hasValue(R.styleable.TextAppearance_textLocale)) {
            string = obtainStyledAttributes.getString(R.styleable.TextAppearance_textLocale);
        }
        if (VERSION.SDK_INT >= 26 && obtainStyledAttributes.hasValue(R.styleable.TextAppearance_fontVariationSettings)) {
            string2 = obtainStyledAttributes.getString(R.styleable.TextAppearance_fontVariationSettings);
        }
        if (VERSION.SDK_INT >= 28 && obtainStyledAttributes.hasValue(R.styleable.TextAppearance_android_textSize) && obtainStyledAttributes.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, -1) == 0) {
            r7.mView.setTextSize(0, 0.0f);
        }
        updateTypefaceAndStyle(context, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        if (colorStateList3 != null) {
            r7.mView.setTextColor(colorStateList3);
        }
        if (colorStateList2 != null) {
            r7.mView.setHintTextColor(colorStateList2);
        }
        if (colorStateList != null) {
            r7.mView.setLinkTextColor(colorStateList);
        }
        if (!(z2 || r16 == null)) {
            setAllCaps(z);
        }
        Typeface typeface = r7.mFontTypeface;
        if (typeface != null) {
            if (r7.mFontWeight == -1) {
                r7.mView.setTypeface(typeface, r7.mStyle);
            } else {
                r7.mView.setTypeface(typeface);
            }
        }
        if (string2 != null) {
            r7.mView.setFontVariationSettings(string2);
        }
        if (string != null) {
            resourceId = VERSION.SDK_INT;
            if (resourceId >= 24) {
                r7.mView.setTextLocales(LocaleList.forLanguageTags(string));
            } else if (resourceId >= 21) {
                r7.mView.setTextLocale(Locale.forLanguageTag(string.substring(0, string.indexOf(44))));
            }
        }
        r7.mAutoSizeTextHelper.loadFromAttributes(attributeSet2, i3);
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE && r7.mAutoSizeTextHelper.getAutoSizeTextType() != 0) {
            int[] autoSizeTextAvailableSizes = r7.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
            if (autoSizeTextAvailableSizes.length > 0) {
                if (((float) r7.mView.getAutoSizeStepGranularity()) != -1.0f) {
                    r7.mView.setAutoSizeTextTypeUniformWithConfiguration(r7.mAutoSizeTextHelper.getAutoSizeMinTextSize(), r7.mAutoSizeTextHelper.getAutoSizeMaxTextSize(), r7.mAutoSizeTextHelper.getAutoSizeStepGranularity(), 0);
                } else {
                    r7.mView.setAutoSizeTextTypeUniformWithPresetSizes(autoSizeTextAvailableSizes, 0);
                }
            }
        }
        TintTypedArray obtainStyledAttributes3 = TintTypedArray.obtainStyledAttributes(context, attributeSet2, R.styleable.AppCompatTextView);
        resourceId = obtainStyledAttributes3.getResourceId(R.styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawable = resourceId != -1 ? appCompatDrawableManager.getDrawable(context, resourceId) : null;
        resourceId = obtainStyledAttributes3.getResourceId(R.styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawable2 = resourceId != -1 ? appCompatDrawableManager.getDrawable(context, resourceId) : null;
        resourceId = obtainStyledAttributes3.getResourceId(R.styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawable3 = resourceId != -1 ? appCompatDrawableManager.getDrawable(context, resourceId) : null;
        resourceId = obtainStyledAttributes3.getResourceId(R.styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawable4 = resourceId != -1 ? appCompatDrawableManager.getDrawable(context, resourceId) : null;
        resourceId = obtainStyledAttributes3.getResourceId(R.styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawable5 = resourceId != -1 ? appCompatDrawableManager.getDrawable(context, resourceId) : null;
        resourceId = obtainStyledAttributes3.getResourceId(R.styleable.AppCompatTextView_drawableEndCompat, -1);
        setCompoundDrawables(drawable, drawable2, drawable3, drawable4, drawable5, resourceId != -1 ? appCompatDrawableManager.getDrawable(context, resourceId) : null);
        if (obtainStyledAttributes3.hasValue(R.styleable.AppCompatTextView_drawableTint)) {
            TextViewCompat.setCompoundDrawableTintList(r7.mView, obtainStyledAttributes3.getColorStateList(R.styleable.AppCompatTextView_drawableTint));
        }
        if (obtainStyledAttributes3.hasValue(R.styleable.AppCompatTextView_drawableTintMode)) {
            i2 = -1;
            TextViewCompat.setCompoundDrawableTintMode(r7.mView, DrawableUtils.parseTintMode(obtainStyledAttributes3.getInt(R.styleable.AppCompatTextView_drawableTintMode, -1), null));
        } else {
            i2 = -1;
        }
        resourceId = obtainStyledAttributes3.getDimensionPixelSize(R.styleable.AppCompatTextView_firstBaselineToTopHeight, i2);
        int dimensionPixelSize = obtainStyledAttributes3.getDimensionPixelSize(R.styleable.AppCompatTextView_lastBaselineToBottomHeight, i2);
        int dimensionPixelSize2 = obtainStyledAttributes3.getDimensionPixelSize(R.styleable.AppCompatTextView_lineHeight, i2);
        obtainStyledAttributes3.recycle();
        if (resourceId != i2) {
            TextViewCompat.setFirstBaselineToTopHeight(r7.mView, resourceId);
        }
        if (dimensionPixelSize != i2) {
            TextViewCompat.setLastBaselineToBottomHeight(r7.mView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i2) {
            TextViewCompat.setLineHeight(r7.mView, dimensionPixelSize2);
        }
    }

    void onAsyncTypefaceReceived(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.mAsyncFontPending) {
            this.mFontTypeface = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.mStyle);
            }
        }
    }

    void onSetTextAppearance(Context context, int i) {
        i = TintTypedArray.obtainStyledAttributes(context, i, R.styleable.TextAppearance);
        if (i.hasValue(R.styleable.TextAppearance_textAllCaps)) {
            setAllCaps(i.getBoolean(R.styleable.TextAppearance_textAllCaps, false));
        }
        if (VERSION.SDK_INT < 23) {
            ColorStateList colorStateList;
            if (i.hasValue(R.styleable.TextAppearance_android_textColor)) {
                colorStateList = i.getColorStateList(R.styleable.TextAppearance_android_textColor);
                if (colorStateList != null) {
                    this.mView.setTextColor(colorStateList);
                }
            }
            if (i.hasValue(R.styleable.TextAppearance_android_textColorLink)) {
                colorStateList = i.getColorStateList(R.styleable.TextAppearance_android_textColorLink);
                if (colorStateList != null) {
                    this.mView.setLinkTextColor(colorStateList);
                }
            }
            if (i.hasValue(R.styleable.TextAppearance_android_textColorHint)) {
                colorStateList = i.getColorStateList(R.styleable.TextAppearance_android_textColorHint);
                if (colorStateList != null) {
                    this.mView.setHintTextColor(colorStateList);
                }
            }
        }
        if (i.hasValue(R.styleable.TextAppearance_android_textSize) && i.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        updateTypefaceAndStyle(context, i);
        if (VERSION.SDK_INT >= 26 && i.hasValue(R.styleable.TextAppearance_fontVariationSettings) != null) {
            context = i.getString(R.styleable.TextAppearance_fontVariationSettings);
            if (context != null) {
                this.mView.setFontVariationSettings(context);
            }
        }
        i.recycle();
        context = this.mFontTypeface;
        if (context != null) {
            this.mView.setTypeface(context, this.mStyle);
        }
    }

    void setAllCaps(boolean z) {
        this.mView.setAllCaps(z);
    }

    void onSetCompoundDrawables() {
        applyCompoundDrawablesTints();
    }

    void applyCompoundDrawablesTints() {
        if (!(this.mDrawableLeftTint == null && this.mDrawableTopTint == null && this.mDrawableRightTint == null && this.mDrawableBottomTint == null)) {
            Drawable[] compoundDrawables = this.mView.getCompoundDrawables();
            applyCompoundDrawableTint(compoundDrawables[0], this.mDrawableLeftTint);
            applyCompoundDrawableTint(compoundDrawables[1], this.mDrawableTopTint);
            applyCompoundDrawableTint(compoundDrawables[2], this.mDrawableRightTint);
            applyCompoundDrawableTint(compoundDrawables[3], this.mDrawableBottomTint);
        }
        if (VERSION.SDK_INT < 17) {
            return;
        }
        if (this.mDrawableStartTint != null || this.mDrawableEndTint != null) {
            compoundDrawables = this.mView.getCompoundDrawablesRelative();
            applyCompoundDrawableTint(compoundDrawables[0], this.mDrawableStartTint);
            applyCompoundDrawableTint(compoundDrawables[2], this.mDrawableEndTint);
        }
    }

    private void applyCompoundDrawableTint(Drawable drawable, TintInfo tintInfo) {
        if (drawable != null && tintInfo != null) {
            AppCompatDrawableManager.tintDrawable(drawable, tintInfo, this.mView.getDrawableState());
        }
    }

    private static TintInfo createTintInfo(Context context, AppCompatDrawableManager appCompatDrawableManager, int i) {
        context = appCompatDrawableManager.getTintList(context, i);
        if (context == null) {
            return null;
        }
        appCompatDrawableManager = new TintInfo();
        appCompatDrawableManager.mHasTintList = true;
        appCompatDrawableManager.mTintList = context;
        return appCompatDrawableManager;
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            autoSizeText();
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    void setTextSize(int i, float f) {
        if (!AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE && !isAutoSizeEnabled()) {
            setTextSizeInternal(i, f);
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    void autoSizeText() {
        this.mAutoSizeTextHelper.autoSizeText();
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    boolean isAutoSizeEnabled() {
        return this.mAutoSizeTextHelper.isAutoSizeEnabled();
    }

    private void setTextSizeInternal(int i, float f) {
        this.mAutoSizeTextHelper.setTextSizeInternal(i, f);
    }

    void setAutoSizeTextTypeWithDefaults(int i) {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeWithDefaults(i);
    }

    void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i) throws IllegalArgumentException {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    int getAutoSizeTextType() {
        return this.mAutoSizeTextHelper.getAutoSizeTextType();
    }

    int getAutoSizeStepGranularity() {
        return this.mAutoSizeTextHelper.getAutoSizeStepGranularity();
    }

    int getAutoSizeMinTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMinTextSize();
    }

    int getAutoSizeMaxTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMaxTextSize();
    }

    int[] getAutoSizeTextAvailableSizes() {
        return this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
    }

    @Nullable
    ColorStateList getCompoundDrawableTintList() {
        TintInfo tintInfo = this.mDrawableTint;
        return tintInfo != null ? tintInfo.mTintList : null;
    }

    void setCompoundDrawableTintList(@Nullable ColorStateList colorStateList) {
        if (this.mDrawableTint == null) {
            this.mDrawableTint = new TintInfo();
        }
        TintInfo tintInfo = this.mDrawableTint;
        tintInfo.mTintList = colorStateList;
        tintInfo.mHasTintList = colorStateList != null ? true : null;
        setCompoundTints();
    }

    @Nullable
    Mode getCompoundDrawableTintMode() {
        TintInfo tintInfo = this.mDrawableTint;
        return tintInfo != null ? tintInfo.mTintMode : null;
    }

    void setCompoundDrawableTintMode(@Nullable Mode mode) {
        if (this.mDrawableTint == null) {
            this.mDrawableTint = new TintInfo();
        }
        TintInfo tintInfo = this.mDrawableTint;
        tintInfo.mTintMode = mode;
        tintInfo.mHasTintMode = mode != null ? true : null;
        setCompoundTints();
    }

    private void setCompoundTints() {
        TintInfo tintInfo = this.mDrawableTint;
        this.mDrawableLeftTint = tintInfo;
        this.mDrawableTopTint = tintInfo;
        this.mDrawableRightTint = tintInfo;
        this.mDrawableBottomTint = tintInfo;
        this.mDrawableStartTint = tintInfo;
        this.mDrawableEndTint = tintInfo;
    }

    private void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (VERSION.SDK_INT >= 17 && (drawable5 != null || drawable6 != null)) {
            drawable = this.mView.getCompoundDrawablesRelative();
            drawable3 = this.mView;
            if (drawable5 == null) {
                drawable5 = drawable[0];
            }
            if (drawable2 == null) {
                drawable2 = drawable[1];
            }
            if (drawable6 == null) {
                drawable6 = drawable[2];
            }
            if (drawable4 == null) {
                drawable4 = drawable[3];
            }
            drawable3.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        } else if (!(drawable == null && drawable2 == null && drawable3 == null && drawable4 == null)) {
            if (VERSION.SDK_INT >= 17) {
                drawable5 = this.mView.getCompoundDrawablesRelative();
                if (!(drawable5[0] == null && drawable5[2] == null)) {
                    drawable = this.mView;
                    drawable3 = drawable5[0];
                    if (drawable2 == null) {
                        drawable2 = drawable5[1];
                    }
                    drawable6 = drawable5[2];
                    if (drawable4 == null) {
                        drawable4 = drawable5[3];
                    }
                    drawable.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable3, drawable2, drawable6, drawable4);
                    return;
                }
            }
            drawable5 = this.mView.getCompoundDrawables();
            drawable6 = this.mView;
            if (drawable == null) {
                drawable = drawable5[0];
            }
            if (drawable2 == null) {
                drawable2 = drawable5[1];
            }
            if (drawable3 == null) {
                drawable3 = drawable5[2];
            }
            if (drawable4 == null) {
                drawable4 = drawable5[3];
            }
            drawable6.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }
    }
}
