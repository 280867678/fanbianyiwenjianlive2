package com.google.android.material.p207f;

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
import com.google.android.material.C3846R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.f.b */
/* loaded from: classes.dex */
public class TextAppearance {

    /* renamed from: m */
    private static final String f22152m = "TextAppearance";

    /* renamed from: n */
    private static final int f22153n = 1;

    /* renamed from: o */
    private static final int f22154o = 2;

    /* renamed from: p */
    private static final int f22155p = 3;

    /* renamed from: a */
    public final float f22156a;
    @Nullable

    /* renamed from: b */
    public final ColorStateList f22157b;
    @Nullable

    /* renamed from: c */
    public final ColorStateList f22158c;
    @Nullable

    /* renamed from: d */
    public final ColorStateList f22159d;

    /* renamed from: e */
    public final int f22160e;

    /* renamed from: f */
    public final int f22161f;
    @Nullable

    /* renamed from: g */
    public final String f22162g;

    /* renamed from: h */
    public final boolean f22163h;
    @Nullable

    /* renamed from: i */
    public final ColorStateList f22164i;

    /* renamed from: j */
    public final float f22165j;

    /* renamed from: k */
    public final float f22166k;

    /* renamed from: l */
    public final float f22167l;
    @FontRes

    /* renamed from: q */
    private final int f22168q;

    /* renamed from: r */
    private boolean f22169r = false;
    @Nullable

    /* renamed from: s */
    private Typeface f22170s;

    public TextAppearance(Context context, @StyleRes int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C3846R.styleable.TextAppearance);
        this.f22156a = obtainStyledAttributes.getDimension(C3846R.styleable.TextAppearance_android_textSize, 0.0f);
        this.f22157b = MaterialResources.m14973a(context, obtainStyledAttributes, C3846R.styleable.TextAppearance_android_textColor);
        this.f22158c = MaterialResources.m14973a(context, obtainStyledAttributes, C3846R.styleable.TextAppearance_android_textColorHint);
        this.f22159d = MaterialResources.m14973a(context, obtainStyledAttributes, C3846R.styleable.TextAppearance_android_textColorLink);
        this.f22160e = obtainStyledAttributes.getInt(C3846R.styleable.TextAppearance_android_textStyle, 0);
        this.f22161f = obtainStyledAttributes.getInt(C3846R.styleable.TextAppearance_android_typeface, 1);
        int a = MaterialResources.m14972a(obtainStyledAttributes, C3846R.styleable.TextAppearance_fontFamily, C3846R.styleable.TextAppearance_android_fontFamily);
        this.f22168q = obtainStyledAttributes.getResourceId(a, 0);
        this.f22162g = obtainStyledAttributes.getString(a);
        this.f22163h = obtainStyledAttributes.getBoolean(C3846R.styleable.TextAppearance_textAllCaps, false);
        this.f22164i = MaterialResources.m14973a(context, obtainStyledAttributes, C3846R.styleable.TextAppearance_android_shadowColor);
        this.f22165j = obtainStyledAttributes.getFloat(C3846R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f22166k = obtainStyledAttributes.getFloat(C3846R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f22167l = obtainStyledAttributes.getFloat(C3846R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public Typeface m14968a(Context context) {
        if (this.f22169r) {
            return this.f22170s;
        }
        if (!context.isRestricted()) {
            try {
                this.f22170s = ResourcesCompat.m35815a(context, this.f22168q);
                if (this.f22170s != null) {
                    this.f22170s = Typeface.create(this.f22170s, this.f22160e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d(f22152m, "Error loading font " + this.f22162g, e);
            }
        }
        m14969a();
        this.f22169r = true;
        return this.f22170s;
    }

    /* renamed from: a */
    public void m14967a(Context context, final TextPaint textPaint, @NonNull final ResourcesCompat.AbstractC0404a aVar) {
        if (this.f22169r) {
            m14966a(textPaint, this.f22170s);
            return;
        }
        m14969a();
        if (context.isRestricted()) {
            this.f22169r = true;
            m14966a(textPaint, this.f22170s);
            return;
        }
        try {
            ResourcesCompat.m35812a(context, this.f22168q, new ResourcesCompat.AbstractC0404a() { // from class: com.google.android.material.f.b.1
                @Override // androidx.core.content.res.ResourcesCompat.AbstractC0404a
                /* renamed from: a */
                public void mo14959a(@NonNull Typeface typeface) {
                    TextAppearance bVar = TextAppearance.this;
                    bVar.f22170s = Typeface.create(typeface, bVar.f22160e);
                    TextAppearance.this.m14966a(textPaint, typeface);
                    TextAppearance.this.f22169r = true;
                    aVar.mo14959a(typeface);
                }

                @Override // androidx.core.content.res.ResourcesCompat.AbstractC0404a
                /* renamed from: a */
                public void mo14960a(int i) {
                    TextAppearance.this.m14969a();
                    TextAppearance.this.f22169r = true;
                    aVar.mo14960a(i);
                }
            }, (Handler) null);
        } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
        } catch (Exception e) {
            Log.d(f22152m, "Error loading font " + this.f22162g, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14969a() {
        if (this.f22170s == null) {
            this.f22170s = Typeface.create(this.f22162g, this.f22160e);
        }
        if (this.f22170s == null) {
            switch (this.f22161f) {
                case 1:
                    this.f22170s = Typeface.SANS_SERIF;
                    break;
                case 2:
                    this.f22170s = Typeface.SERIF;
                    break;
                case 3:
                    this.f22170s = Typeface.MONOSPACE;
                    break;
                default:
                    this.f22170s = Typeface.DEFAULT;
                    break;
            }
            Typeface typeface = this.f22170s;
            if (typeface != null) {
                this.f22170s = Typeface.create(typeface, this.f22160e);
            }
        }
    }

    /* renamed from: b */
    public void m14962b(Context context, TextPaint textPaint, ResourcesCompat.AbstractC0404a aVar) {
        m14961c(context, textPaint, aVar);
        ColorStateList colorStateList = this.f22157b;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, this.f22157b.getDefaultColor()) : ViewCompat.f3799s);
        float f = this.f22167l;
        float f2 = this.f22165j;
        float f3 = this.f22166k;
        ColorStateList colorStateList2 = this.f22164i;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, this.f22164i.getDefaultColor()) : 0);
    }

    /* renamed from: c */
    public void m14961c(Context context, TextPaint textPaint, @Nullable ResourcesCompat.AbstractC0404a aVar) {
        if (TextAppearanceConfig.m14958a()) {
            m14966a(textPaint, m14968a(context));
            return;
        }
        m14967a(context, textPaint, aVar);
        if (!this.f22169r) {
            m14966a(textPaint, this.f22170s);
        }
    }

    /* renamed from: a */
    public void m14966a(@NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f22160e;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f22156a);
    }
}
