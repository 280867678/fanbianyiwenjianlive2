package com.google.android.material.p227f;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextPaint;
import android.util.Log;
import androidx.annotation.FontRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C4209R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.f.b */
/* loaded from: classes.dex */
public class TextAppearance {

    /* renamed from: m */
    private static final String f24178m = "TextAppearance";

    /* renamed from: n */
    private static final int f24179n = 1;

    /* renamed from: o */
    private static final int f24180o = 2;

    /* renamed from: p */
    private static final int f24181p = 3;

    /* renamed from: a */
    public final float f24182a;
    @Nullable

    /* renamed from: b */
    public final ColorStateList f24183b;
    @Nullable

    /* renamed from: c */
    public final ColorStateList f24184c;
    @Nullable

    /* renamed from: d */
    public final ColorStateList f24185d;

    /* renamed from: e */
    public final int f24186e;

    /* renamed from: f */
    public final int f24187f;
    @Nullable

    /* renamed from: g */
    public final String f24188g;

    /* renamed from: h */
    public final boolean f24189h;
    @Nullable

    /* renamed from: i */
    public final ColorStateList f24190i;

    /* renamed from: j */
    public final float f24191j;

    /* renamed from: k */
    public final float f24192k;

    /* renamed from: l */
    public final float f24193l;
    @FontRes

    /* renamed from: q */
    private final int f24194q;

    /* renamed from: r */
    private boolean f24195r = false;
    @Nullable

    /* renamed from: s */
    private Typeface f24196s;

    public TextAppearance(Context context, @StyleRes int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C4209R.styleable.TextAppearance);
        this.f24182a = obtainStyledAttributes.getDimension(C4209R.styleable.TextAppearance_android_textSize, 0.0f);
        this.f24183b = MaterialResources.m17558a(context, obtainStyledAttributes, C4209R.styleable.TextAppearance_android_textColor);
        this.f24184c = MaterialResources.m17558a(context, obtainStyledAttributes, C4209R.styleable.TextAppearance_android_textColorHint);
        this.f24185d = MaterialResources.m17558a(context, obtainStyledAttributes, C4209R.styleable.TextAppearance_android_textColorLink);
        this.f24186e = obtainStyledAttributes.getInt(C4209R.styleable.TextAppearance_android_textStyle, 0);
        this.f24187f = obtainStyledAttributes.getInt(C4209R.styleable.TextAppearance_android_typeface, 1);
        int a = MaterialResources.m17557a(obtainStyledAttributes, C4209R.styleable.TextAppearance_fontFamily, C4209R.styleable.TextAppearance_android_fontFamily);
        this.f24194q = obtainStyledAttributes.getResourceId(a, 0);
        this.f24188g = obtainStyledAttributes.getString(a);
        this.f24189h = obtainStyledAttributes.getBoolean(C4209R.styleable.TextAppearance_textAllCaps, false);
        this.f24190i = MaterialResources.m17558a(context, obtainStyledAttributes, C4209R.styleable.TextAppearance_android_shadowColor);
        this.f24191j = obtainStyledAttributes.getFloat(C4209R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f24192k = obtainStyledAttributes.getFloat(C4209R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f24193l = obtainStyledAttributes.getFloat(C4209R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public Typeface m17553a(Context context) {
        if (this.f24195r) {
            return this.f24196s;
        }
        if (!context.isRestricted()) {
            try {
                this.f24196s = ResourcesCompat.m39608a(context, this.f24194q);
                if (this.f24196s != null) {
                    this.f24196s = Typeface.create(this.f24196s, this.f24186e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d(f24178m, "Error loading font " + this.f24188g, e);
            }
        }
        m17554a();
        this.f24195r = true;
        return this.f24196s;
    }

    /* renamed from: a */
    public void m17552a(Context context, final TextPaint textPaint, @NonNull final ResourcesCompat.AbstractC0520a aVar) {
        if (this.f24195r) {
            m17551a(textPaint, this.f24196s);
            return;
        }
        m17554a();
        if (context.isRestricted()) {
            this.f24195r = true;
            m17551a(textPaint, this.f24196s);
            return;
        }
        try {
            ResourcesCompat.m39605a(context, this.f24194q, new ResourcesCompat.AbstractC0520a() { // from class: com.google.android.material.f.b.1
                @Override // androidx.core.content.res.ResourcesCompat.AbstractC0520a
                /* renamed from: a */
                public void mo17544a(@NonNull Typeface typeface) {
                    TextAppearance bVar = TextAppearance.this;
                    bVar.f24196s = Typeface.create(typeface, bVar.f24186e);
                    TextAppearance.this.m17551a(textPaint, typeface);
                    TextAppearance.this.f24195r = true;
                    aVar.mo17544a(typeface);
                }

                @Override // androidx.core.content.res.ResourcesCompat.AbstractC0520a
                /* renamed from: a */
                public void mo17545a(int i) {
                    TextAppearance.this.m17554a();
                    TextAppearance.this.f24195r = true;
                    aVar.mo17545a(i);
                }
            }, (Handler) null);
        } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
        } catch (Exception e) {
            Log.d(f24178m, "Error loading font " + this.f24188g, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17554a() {
        if (this.f24196s == null) {
            this.f24196s = Typeface.create(this.f24188g, this.f24186e);
        }
        if (this.f24196s == null) {
            switch (this.f24187f) {
                case 1:
                    this.f24196s = Typeface.SANS_SERIF;
                    break;
                case 2:
                    this.f24196s = Typeface.SERIF;
                    break;
                case 3:
                    this.f24196s = Typeface.MONOSPACE;
                    break;
                default:
                    this.f24196s = Typeface.DEFAULT;
                    break;
            }
            Typeface typeface = this.f24196s;
            if (typeface != null) {
                this.f24196s = Typeface.create(typeface, this.f24186e);
            }
        }
    }

    /* renamed from: b */
    public void m17547b(Context context, TextPaint textPaint, ResourcesCompat.AbstractC0520a aVar) {
        m17546c(context, textPaint, aVar);
        ColorStateList colorStateList = this.f24183b;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, this.f24183b.getDefaultColor()) : ViewCompat.f5179s);
        float f = this.f24193l;
        float f2 = this.f24191j;
        float f3 = this.f24192k;
        ColorStateList colorStateList2 = this.f24190i;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, this.f24190i.getDefaultColor()) : 0);
    }

    /* renamed from: c */
    public void m17546c(Context context, TextPaint textPaint, @Nullable ResourcesCompat.AbstractC0520a aVar) {
        if (TextAppearanceConfig.m17543a()) {
            m17551a(textPaint, m17553a(context));
            return;
        }
        m17552a(context, textPaint, aVar);
        if (!this.f24195r) {
            m17551a(textPaint, this.f24196s);
        }
    }

    /* renamed from: a */
    public void m17551a(@NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f24186e;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f24182a);
    }
}
