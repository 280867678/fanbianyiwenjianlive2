package tencent.p466o8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import tencent.p210g0.C2073f;
import tencent.p210g0.ResourcesCompat;
import tencent.p583s1.outline;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.o8.b */
/* loaded from: classes.dex */
public class TextAppearance {

    /* renamed from: a */
    public final ColorStateList f16189a;

    /* renamed from: b */
    public final ColorStateList f16190b;

    /* renamed from: c */
    public final String f16191c;

    /* renamed from: d */
    public final int f16192d;

    /* renamed from: e */
    public final int f16193e;

    /* renamed from: f */
    public final float f16194f;

    /* renamed from: g */
    public final float f16195g;

    /* renamed from: h */
    public final float f16196h;

    /* renamed from: i */
    public final boolean f16197i;

    /* renamed from: j */
    public final float f16198j;

    /* renamed from: k */
    public float f16199k;

    /* renamed from: l */
    public final int f16200l;

    /* renamed from: m */
    public boolean f16201m = false;

    /* renamed from: n */
    public Typeface f16202n;

    /* compiled from: TextAppearance.java */
    /* renamed from: tencent.o8.b$a */
    /* loaded from: classes.dex */
    public class C4054a extends ResourcesCompat {

        /* renamed from: a */
        public final /* synthetic */ TextAppearanceFontCallback f16203a;

        public C4054a(TextAppearanceFontCallback dVar) {
            this.f16203a = dVar;
        }

        @Override // tencent.p210g0.ResourcesCompat
        /* renamed from: d */
        public void mo5133d(int i) {
            TextAppearance.this.f16201m = true;
            this.f16203a.mo5434a(i);
        }

        @Override // tencent.p210g0.ResourcesCompat
        /* renamed from: e */
        public void mo5132e(Typeface typeface) {
            TextAppearance bVar = TextAppearance.this;
            bVar.f16202n = Typeface.create(typeface, bVar.f16192d);
            TextAppearance bVar2 = TextAppearance.this;
            bVar2.f16201m = true;
            this.f16203a.mo5433b(bVar2.f16202n, false);
        }
    }

    public TextAppearance(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C5582a.f21234X);
        this.f16199k = obtainStyledAttributes.getDimension(0, 0.0f);
        this.f16189a = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 3);
        AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 4);
        AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 5);
        this.f16192d = obtainStyledAttributes.getInt(2, 0);
        this.f16193e = obtainStyledAttributes.getInt(1, 1);
        int i2 = !obtainStyledAttributes.hasValue(12) ? 10 : 12;
        this.f16200l = obtainStyledAttributes.getResourceId(i2, 0);
        this.f16191c = obtainStyledAttributes.getString(i2);
        obtainStyledAttributes.getBoolean(14, false);
        this.f16190b = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 6);
        this.f16194f = obtainStyledAttributes.getFloat(7, 0.0f);
        this.f16195g = obtainStyledAttributes.getFloat(8, 0.0f);
        this.f16196h = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, C5582a.f21217G);
        this.f16197i = obtainStyledAttributes2.hasValue(0);
        this.f16198j = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    /* renamed from: a */
    public final void m5441a() {
        String str;
        if (this.f16202n == null && (str = this.f16191c) != null) {
            this.f16202n = Typeface.create(str, this.f16192d);
        }
        if (this.f16202n == null) {
            int i = this.f16193e;
            if (i == 1) {
                this.f16202n = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.f16202n = Typeface.SERIF;
            } else if (i != 3) {
                this.f16202n = Typeface.DEFAULT;
            } else {
                this.f16202n = Typeface.MONOSPACE;
            }
            this.f16202n = Typeface.create(this.f16202n, this.f16192d);
        }
    }

    /* renamed from: b */
    public Typeface m5440b(Context context) {
        if (this.f16201m) {
            return this.f16202n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface a = C2073f.m8520a(context, this.f16200l);
                this.f16202n = a;
                if (a != null) {
                    this.f16202n = Typeface.create(a, this.f16192d);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                StringBuilder T = outline.m3646T("Error loading font ");
                T.append(this.f16191c);
                Log.d("TextAppearance", T.toString(), e);
            }
        }
        m5441a();
        this.f16201m = true;
        return this.f16202n;
    }

    /* renamed from: c */
    public void m5439c(Context context, TextAppearanceFontCallback dVar) {
        if (m5438d(context)) {
            m5440b(context);
        } else {
            m5441a();
        }
        int i = this.f16200l;
        if (i == 0) {
            this.f16201m = true;
        }
        if (this.f16201m) {
            dVar.mo5433b(this.f16202n, true);
            return;
        }
        try {
            C4054a aVar = new C4054a(dVar);
            if (context.isRestricted()) {
                aVar.m8523a(-4, null);
            } else {
                C2073f.m8519b(context, i, new TypedValue(), 0, aVar, null, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f16201m = true;
            dVar.mo5434a(1);
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("Error loading font ");
            T.append(this.f16191c);
            Log.d("TextAppearance", T.toString(), e);
            this.f16201m = true;
            dVar.mo5434a(-3);
        }
    }

    /* renamed from: d */
    public final boolean m5438d(Context context) {
        int i = this.f16200l;
        Typeface typeface = null;
        if (i != 0 && !context.isRestricted()) {
            typeface = C2073f.m8519b(context, i, new TypedValue(), 0, null, null, false, true);
        }
        return typeface != null;
    }

    /* renamed from: e */
    public void m5437e(Context context, TextPaint textPaint, TextAppearanceFontCallback dVar) {
        m5436f(context, textPaint, dVar);
        ColorStateList colorStateList = this.f16189a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.f16196h;
        float f2 = this.f16194f;
        float f3 = this.f16195g;
        ColorStateList colorStateList2 = this.f16190b;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: f */
    public void m5436f(Context context, TextPaint textPaint, TextAppearanceFontCallback dVar) {
        if (m5438d(context)) {
            m5435g(textPaint, m5440b(context));
            return;
        }
        m5441a();
        m5435g(textPaint, this.f16202n);
        m5439c(context, new C4055c(this, textPaint, dVar));
    }

    /* renamed from: g */
    public void m5435g(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f16192d;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f16199k);
        if (this.f16197i) {
            textPaint.setLetterSpacing(this.f16198j);
        }
    }
}
