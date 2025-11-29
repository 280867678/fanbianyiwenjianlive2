package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import androidx.annotation.FontRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.ResourcesCompat;
import com.google.android.material.C3162R;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes.dex */
public class TextAppearance {
    @Nullable

    /* renamed from: a */
    public final ColorStateList f23296a;
    @Nullable

    /* renamed from: b */
    public final ColorStateList f23297b;
    @Nullable

    /* renamed from: c */
    public final ColorStateList f23298c;
    @Nullable

    /* renamed from: d */
    public final ColorStateList f23299d;
    @Nullable

    /* renamed from: e */
    public final String f23300e;

    /* renamed from: f */
    public final int f23301f;

    /* renamed from: g */
    public final int f23302g;

    /* renamed from: h */
    public final boolean f23303h;

    /* renamed from: i */
    public final float f23304i;

    /* renamed from: j */
    public final float f23305j;

    /* renamed from: k */
    public final float f23306k;

    /* renamed from: l */
    public final boolean f23307l;

    /* renamed from: m */
    public final float f23308m;

    /* renamed from: n */
    public float f23309n;
    @FontRes

    /* renamed from: o */
    public final int f23310o;

    /* renamed from: p */
    public boolean f23311p = false;

    /* renamed from: q */
    public Typeface f23312q;

    public TextAppearance(@NonNull Context context, @StyleRes int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C3162R.styleable.TextAppearance);
        this.f23309n = obtainStyledAttributes.getDimension(C3162R.styleable.TextAppearance_android_textSize, 0.0f);
        this.f23296a = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.TextAppearance_android_textColor);
        this.f23297b = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.TextAppearance_android_textColorHint);
        this.f23298c = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.TextAppearance_android_textColorLink);
        this.f23301f = obtainStyledAttributes.getInt(C3162R.styleable.TextAppearance_android_textStyle, 0);
        this.f23302g = obtainStyledAttributes.getInt(C3162R.styleable.TextAppearance_android_typeface, 1);
        int a = MaterialResources.m20253a(obtainStyledAttributes, C3162R.styleable.TextAppearance_fontFamily, C3162R.styleable.TextAppearance_android_fontFamily);
        this.f23310o = obtainStyledAttributes.getResourceId(a, 0);
        this.f23300e = obtainStyledAttributes.getString(a);
        this.f23303h = obtainStyledAttributes.getBoolean(C3162R.styleable.TextAppearance_textAllCaps, false);
        this.f23299d = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.TextAppearance_android_shadowColor);
        this.f23304i = obtainStyledAttributes.getFloat(C3162R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f23305j = obtainStyledAttributes.getFloat(C3162R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f23306k = obtainStyledAttributes.getFloat(C3162R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT >= 21) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, C3162R.styleable.MaterialTextAppearance);
            this.f23307l = obtainStyledAttributes2.hasValue(C3162R.styleable.MaterialTextAppearance_android_letterSpacing);
            this.f23308m = obtainStyledAttributes2.getFloat(C3162R.styleable.MaterialTextAppearance_android_letterSpacing, 0.0f);
            obtainStyledAttributes2.recycle();
            return;
        }
        this.f23307l = false;
        this.f23308m = 0.0f;
    }

    /* renamed from: b */
    public Typeface m20241b() {
        m20249a();
        return this.f23312q;
    }

    /* renamed from: c */
    public void m20238c(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull TextAppearanceFontCallback textAppearanceFontCallback) {
        if (m20240b(context)) {
            m20245a(textPaint, m20248a(context));
        } else {
            m20247a(context, textPaint, textAppearanceFontCallback);
        }
    }

    /* renamed from: b */
    public void m20239b(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull TextAppearanceFontCallback textAppearanceFontCallback) {
        m20238c(context, textPaint, textAppearanceFontCallback);
        ColorStateList colorStateList = this.f23296a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : WebView.NIGHT_MODE_COLOR);
        float f = this.f23306k;
        float f2 = this.f23304i;
        float f3 = this.f23305j;
        ColorStateList colorStateList2 = this.f23299d;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public Typeface m20248a(@NonNull Context context) {
        if (this.f23311p) {
            return this.f23312q;
        }
        if (!context.isRestricted()) {
            try {
                this.f23312q = ResourcesCompat.m40075b(context, this.f23310o);
                if (this.f23312q != null) {
                    this.f23312q = Typeface.create(this.f23312q, this.f23301f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.f23300e, e);
            }
        }
        m20249a();
        this.f23311p = true;
        return this.f23312q;
    }

    /* renamed from: b */
    public final boolean m20240b(Context context) {
        if (TextAppearanceConfig.m20235a()) {
            return true;
        }
        int i = this.f23310o;
        return (i != 0 ? ResourcesCompat.m40081a(context, i) : null) != null;
    }

    /* renamed from: a */
    public void m20246a(@NonNull Context context, @NonNull final TextAppearanceFontCallback textAppearanceFontCallback) {
        if (m20240b(context)) {
            m20248a(context);
        } else {
            m20249a();
        }
        if (this.f23310o == 0) {
            this.f23311p = true;
        }
        if (this.f23311p) {
            textAppearanceFontCallback.mo20233a(this.f23312q, true);
            return;
        }
        try {
            ResourcesCompat.m40078a(context, this.f23310o, new ResourcesCompat.FontCallback() { // from class: com.google.android.material.resources.TextAppearance.1
                @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                /* renamed from: a */
                public void mo20236a(@NonNull Typeface typeface) {
                    TextAppearance textAppearance = TextAppearance.this;
                    textAppearance.f23312q = Typeface.create(typeface, textAppearance.f23301f);
                    TextAppearance.this.f23311p = true;
                    textAppearanceFontCallback.mo20233a(TextAppearance.this.f23312q, false);
                }

                @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                /* renamed from: a */
                public void mo20237a(int i) {
                    TextAppearance.this.f23311p = true;
                    textAppearanceFontCallback.mo20234a(i);
                }
            }, null);
        } catch (Resources.NotFoundException unused) {
            this.f23311p = true;
            textAppearanceFontCallback.mo20234a(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.f23300e, e);
            this.f23311p = true;
            textAppearanceFontCallback.mo20234a(-3);
        }
    }

    /* renamed from: a */
    public void m20247a(@NonNull Context context, @NonNull final TextPaint textPaint, @NonNull final TextAppearanceFontCallback textAppearanceFontCallback) {
        m20245a(textPaint, m20241b());
        m20246a(context, new TextAppearanceFontCallback() { // from class: com.google.android.material.resources.TextAppearance.2
            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            /* renamed from: a */
            public void mo20233a(@NonNull Typeface typeface, boolean z) {
                TextAppearance.this.m20245a(textPaint, typeface);
                textAppearanceFontCallback.mo20233a(typeface, z);
            }

            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            /* renamed from: a */
            public void mo20234a(int i) {
                textAppearanceFontCallback.mo20234a(i);
            }
        });
    }

    /* renamed from: a */
    public final void m20249a() {
        String str;
        if (this.f23312q == null && (str = this.f23300e) != null) {
            this.f23312q = Typeface.create(str, this.f23301f);
        }
        if (this.f23312q == null) {
            int i = this.f23302g;
            if (i == 1) {
                this.f23312q = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.f23312q = Typeface.SERIF;
            } else if (i != 3) {
                this.f23312q = Typeface.DEFAULT;
            } else {
                this.f23312q = Typeface.MONOSPACE;
            }
            this.f23312q = Typeface.create(this.f23312q, this.f23301f);
        }
    }

    /* renamed from: a */
    public void m20245a(@NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f23301f;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f23309n);
        if (Build.VERSION.SDK_INT >= 21 && this.f23307l) {
            textPaint.setLetterSpacing(this.f23308m);
        }
    }
}
