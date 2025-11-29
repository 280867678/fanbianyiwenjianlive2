package p063c.p118i.p119a.p166b.p177v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.p005d.C0466f;
import p063c.p118i.p119a.p166b.C2541l;

/* renamed from: c.i.a.b.v.d */
/* loaded from: classes.dex */
public class C2570d {

    /* renamed from: a */
    public final ColorStateList f11795a;

    /* renamed from: b */
    public final ColorStateList f11796b;

    /* renamed from: c */
    public final ColorStateList f11797c;

    /* renamed from: d */
    public final ColorStateList f11798d;

    /* renamed from: e */
    public final String f11799e;

    /* renamed from: f */
    public final int f11800f;

    /* renamed from: g */
    public final int f11801g;

    /* renamed from: h */
    public final boolean f11802h;

    /* renamed from: i */
    public final float f11803i;

    /* renamed from: j */
    public final float f11804j;

    /* renamed from: k */
    public final float f11805k;

    /* renamed from: l */
    public final boolean f11806l;

    /* renamed from: m */
    public final float f11807m;

    /* renamed from: n */
    public float f11808n;

    /* renamed from: o */
    private final int f11809o;

    /* renamed from: p */
    private boolean f11810p = false;

    /* renamed from: q */
    private Typeface f11811q;

    /* renamed from: c.i.a.b.v.d$a */
    /* loaded from: classes.dex */
    public class C2571a extends C0466f.AbstractC0467a {

        /* renamed from: a */
        final /* synthetic */ AbstractC2574f f11812a;

        C2571a(AbstractC2574f abstractC2574f) {
            C2570d.this = r1;
            this.f11812a = abstractC2574f;
        }

        @Override // androidx.core.content.p005d.C0466f.AbstractC0467a
        /* renamed from: c */
        public void mo1813c(int i) {
            C2570d.this.f11810p = true;
            this.f11812a.mo9244a(i);
        }

        @Override // androidx.core.content.p005d.C0466f.AbstractC0467a
        /* renamed from: d */
        public void mo1814d(Typeface typeface) {
            C2570d c2570d = C2570d.this;
            c2570d.f11811q = Typeface.create(typeface, c2570d.f11800f);
            C2570d.this.f11810p = true;
            this.f11812a.mo9245b(C2570d.this.f11811q, false);
        }
    }

    /* renamed from: c.i.a.b.v.d$b */
    /* loaded from: classes.dex */
    public class C2572b extends AbstractC2574f {

        /* renamed from: a */
        final /* synthetic */ TextPaint f11814a;

        /* renamed from: b */
        final /* synthetic */ AbstractC2574f f11815b;

        C2572b(TextPaint textPaint, AbstractC2574f abstractC2574f) {
            C2570d.this = r1;
            this.f11814a = textPaint;
            this.f11815b = abstractC2574f;
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2574f
        /* renamed from: a */
        public void mo9244a(int i) {
            this.f11815b.mo9244a(i);
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2574f
        /* renamed from: b */
        public void mo9245b(Typeface typeface, boolean z) {
            C2570d.this.mo9254l(this.f11814a, typeface);
            this.f11815b.mo9245b(typeface, z);
        }
    }

    public C2570d(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C2541l.f11296L7);
        this.f11808n = obtainStyledAttributes.getDimension(C2541l.f11306M7, 0.0f);
        this.f11795a = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11336P7);
        this.f11796b = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11346Q7);
        this.f11797c = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11356R7);
        this.f11800f = obtainStyledAttributes.getInt(C2541l.f11326O7, 0);
        this.f11801g = obtainStyledAttributes.getInt(C2541l.f11316N7, 1);
        int m12777e = C2569c.m12777e(obtainStyledAttributes, C2541l.f11416X7, C2541l.f11406W7);
        this.f11809o = obtainStyledAttributes.getResourceId(m12777e, 0);
        this.f11799e = obtainStyledAttributes.getString(m12777e);
        this.f11802h = obtainStyledAttributes.getBoolean(C2541l.f11426Y7, false);
        this.f11798d = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11366S7);
        this.f11803i = obtainStyledAttributes.getFloat(C2541l.f11376T7, 0.0f);
        this.f11804j = obtainStyledAttributes.getFloat(C2541l.f11386U7, 0.0f);
        this.f11805k = obtainStyledAttributes.getFloat(C2541l.f11396V7, 0.0f);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT < 21) {
            this.f11806l = false;
            this.f11807m = 0.0f;
            return;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, C2541l.f11323O4);
        int i2 = C2541l.f11333P4;
        this.f11806l = obtainStyledAttributes2.hasValue(i2);
        this.f11807m = obtainStyledAttributes2.getFloat(i2, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    /* renamed from: d */
    private void m12784d() {
        String str;
        if (this.f11811q == null && (str = this.f11799e) != null) {
            this.f11811q = Typeface.create(str, this.f11800f);
        }
        if (this.f11811q == null) {
            int i = this.f11801g;
            this.f11811q = i != 1 ? i != 2 ? i != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f11811q = Typeface.create(this.f11811q, this.f11800f);
        }
    }

    /* renamed from: i */
    private boolean m12785i(Context context) {
        return C2573e.m12797a();
    }

    /* renamed from: e */
    public Typeface mo9248e() {
        m12784d();
        return this.f11811q;
    }

    /* renamed from: f */
    public Typeface mo9249f(Context context) {
        if (this.f11810p) {
            return this.f11811q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface m2521b = C0466f.m2521b(context, this.f11809o);
                this.f11811q = m2521b;
                if (m2521b != null) {
                    this.f11811q = Typeface.create(m2521b, this.f11800f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.f11799e, e);
            }
        }
        m12784d();
        this.f11810p = true;
        return this.f11811q;
    }

    /* renamed from: g */
    public void mo9250g(Context context, TextPaint textPaint, AbstractC2574f abstractC2574f) {
        mo9254l(textPaint, mo9248e());
        mo9251h(context, new C2572b(textPaint, abstractC2574f));
    }

    /* renamed from: h */
    public void mo9251h(Context context, AbstractC2574f abstractC2574f) {
        if (m12785i(context)) {
            mo9249f(context);
        } else {
            m12784d();
        }
        int i = this.f11809o;
        if (i == 0) {
            this.f11810p = true;
        }
        if (this.f11810p) {
            abstractC2574f.mo9245b(this.f11811q, true);
            return;
        }
        try {
            C0466f.m2523d(context, i, new C2571a(abstractC2574f), null);
        } catch (Resources.NotFoundException unused) {
            this.f11810p = true;
            abstractC2574f.mo9244a(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.f11799e, e);
            this.f11810p = true;
            abstractC2574f.mo9244a(-3);
        }
    }

    /* renamed from: j */
    public void mo9252j(Context context, TextPaint textPaint, AbstractC2574f abstractC2574f) {
        mo9253k(context, textPaint, abstractC2574f);
        ColorStateList colorStateList = this.f11795a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.f11805k;
        float f2 = this.f11803i;
        float f3 = this.f11804j;
        ColorStateList colorStateList2 = this.f11798d;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: k */
    public void mo9253k(Context context, TextPaint textPaint, AbstractC2574f abstractC2574f) {
        if (m12785i(context)) {
            mo9254l(textPaint, mo9249f(context));
        } else {
            mo9250g(context, textPaint, abstractC2574f);
        }
    }

    /* renamed from: l */
    public void mo9254l(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f11800f;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f11808n);
        if (Build.VERSION.SDK_INT < 21 || !this.f11806l) {
            return;
        }
        textPaint.setLetterSpacing(this.f11807m);
    }
}
