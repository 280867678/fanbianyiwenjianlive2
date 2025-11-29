package p063c.p118i.p119a.p166b.p177v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.p005d.C0477f;
import p063c.p118i.p119a.p166b.C2559l;

/* renamed from: c.i.a.b.v.d */
/* loaded from: classes.dex */
public class C2588d {

    /* renamed from: a */
    public final ColorStateList f11801a;

    /* renamed from: b */
    public final ColorStateList f11802b;

    /* renamed from: c */
    public final ColorStateList f11803c;

    /* renamed from: d */
    public final ColorStateList f11804d;

    /* renamed from: e */
    public final String f11805e;

    /* renamed from: f */
    public final int f11806f;

    /* renamed from: g */
    public final int f11807g;

    /* renamed from: h */
    public final boolean f11808h;

    /* renamed from: i */
    public final float f11809i;

    /* renamed from: j */
    public final float f11810j;

    /* renamed from: k */
    public final float f11811k;

    /* renamed from: l */
    public final boolean f11812l;

    /* renamed from: m */
    public final float f11813m;

    /* renamed from: n */
    public float f11814n;

    /* renamed from: o */
    private final int f11815o;

    /* renamed from: p */
    private boolean f11816p = false;

    /* renamed from: q */
    private Typeface f11817q;

    /* renamed from: c.i.a.b.v.d$a */
    /* loaded from: classes.dex */
    public class C2589a extends C0477f.AbstractC0478a {

        /* renamed from: a */
        final /* synthetic */ AbstractC2592f f11818a;

        C2589a(AbstractC2592f abstractC2592f) {
            C2588d.this = r1;
            this.f11818a = abstractC2592f;
        }

        @Override // androidx.core.content.p005d.C0477f.AbstractC0478a
        /* renamed from: c */
        public void mo16626c(int i) {
            C2588d.this.f11816p = true;
            this.f11818a.mo9318a(i);
        }

        @Override // androidx.core.content.p005d.C0477f.AbstractC0478a
        /* renamed from: d */
        public void mo16625d(Typeface typeface) {
            C2588d c2588d = C2588d.this;
            c2588d.f11817q = Typeface.create(typeface, c2588d.f11806f);
            C2588d.this.f11816p = true;
            this.f11818a.mo9317b(C2588d.this.f11817q, false);
        }
    }

    /* renamed from: c.i.a.b.v.d$b */
    /* loaded from: classes.dex */
    public class C2590b extends AbstractC2592f {

        /* renamed from: a */
        final /* synthetic */ TextPaint f11820a;

        /* renamed from: b */
        final /* synthetic */ AbstractC2592f f11821b;

        C2590b(TextPaint textPaint, AbstractC2592f abstractC2592f) {
            C2588d.this = r1;
            this.f11820a = textPaint;
            this.f11821b = abstractC2592f;
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2592f
        /* renamed from: a */
        public void mo9318a(int i) {
            this.f11821b.mo9318a(i);
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2592f
        /* renamed from: b */
        public void mo9317b(Typeface typeface, boolean z) {
            C2588d.this.m16627l(this.f11820a, typeface);
            this.f11821b.mo9317b(typeface, z);
        }
    }

    public C2588d(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C2559l.f11302L7);
        this.f11814n = obtainStyledAttributes.getDimension(C2559l.f11312M7, 0.0f);
        this.f11801a = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11342P7);
        this.f11802b = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11352Q7);
        this.f11803c = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11362R7);
        this.f11806f = obtainStyledAttributes.getInt(C2559l.f11332O7, 0);
        this.f11807g = obtainStyledAttributes.getInt(C2559l.f11322N7, 1);
        int m16642e = C2587c.m16642e(obtainStyledAttributes, C2559l.f11422X7, C2559l.f11412W7);
        this.f11815o = obtainStyledAttributes.getResourceId(m16642e, 0);
        this.f11805e = obtainStyledAttributes.getString(m16642e);
        this.f11808h = obtainStyledAttributes.getBoolean(C2559l.f11432Y7, false);
        this.f11804d = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11372S7);
        this.f11809i = obtainStyledAttributes.getFloat(C2559l.f11382T7, 0.0f);
        this.f11810j = obtainStyledAttributes.getFloat(C2559l.f11392U7, 0.0f);
        this.f11811k = obtainStyledAttributes.getFloat(C2559l.f11402V7, 0.0f);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT < 21) {
            this.f11812l = false;
            this.f11813m = 0.0f;
            return;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, C2559l.f11329O4);
        int i2 = C2559l.f11339P4;
        this.f11812l = obtainStyledAttributes2.hasValue(i2);
        this.f11813m = obtainStyledAttributes2.getFloat(i2, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    /* renamed from: d */
    private void m16635d() {
        String str;
        if (this.f11817q == null && (str = this.f11805e) != null) {
            this.f11817q = Typeface.create(str, this.f11806f);
        }
        if (this.f11817q == null) {
            int i = this.f11807g;
            this.f11817q = i != 1 ? i != 2 ? i != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f11817q = Typeface.create(this.f11817q, this.f11806f);
        }
    }

    /* renamed from: i */
    private boolean m16630i(Context context) {
        return C2591e.m16624a();
    }

    /* renamed from: e */
    public Typeface m16634e() {
        m16635d();
        return this.f11817q;
    }

    /* renamed from: f */
    public Typeface m16633f(Context context) {
        if (this.f11816p) {
            return this.f11817q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface m24592b = C0477f.m24592b(context, this.f11815o);
                this.f11817q = m24592b;
                if (m24592b != null) {
                    this.f11817q = Typeface.create(m24592b, this.f11806f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.f11805e, e);
            }
        }
        m16635d();
        this.f11816p = true;
        return this.f11817q;
    }

    /* renamed from: g */
    public void m16632g(Context context, TextPaint textPaint, AbstractC2592f abstractC2592f) {
        m16627l(textPaint, m16634e());
        m16631h(context, new C2590b(textPaint, abstractC2592f));
    }

    /* renamed from: h */
    public void m16631h(Context context, AbstractC2592f abstractC2592f) {
        if (m16630i(context)) {
            m16633f(context);
        } else {
            m16635d();
        }
        int i = this.f11815o;
        if (i == 0) {
            this.f11816p = true;
        }
        if (this.f11816p) {
            abstractC2592f.mo9317b(this.f11817q, true);
            return;
        }
        try {
            C0477f.m24590d(context, i, new C2589a(abstractC2592f), null);
        } catch (Resources.NotFoundException unused) {
            this.f11816p = true;
            abstractC2592f.mo9318a(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.f11805e, e);
            this.f11816p = true;
            abstractC2592f.mo9318a(-3);
        }
    }

    /* renamed from: j */
    public void m16629j(Context context, TextPaint textPaint, AbstractC2592f abstractC2592f) {
        m16628k(context, textPaint, abstractC2592f);
        ColorStateList colorStateList = this.f11801a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.f11811k;
        float f2 = this.f11809i;
        float f3 = this.f11810j;
        ColorStateList colorStateList2 = this.f11804d;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: k */
    public void m16628k(Context context, TextPaint textPaint, AbstractC2592f abstractC2592f) {
        if (m16630i(context)) {
            m16627l(textPaint, m16633f(context));
        } else {
            m16632g(context, textPaint, abstractC2592f);
        }
    }

    /* renamed from: l */
    public void m16627l(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f11806f;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f11814n);
        if (Build.VERSION.SDK_INT < 21 || !this.f11812l) {
            return;
        }
        textPaint.setLetterSpacing(this.f11813m);
    }
}
