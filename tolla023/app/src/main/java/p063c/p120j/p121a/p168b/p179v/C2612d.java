package p063c.p120j.p121a.p168b.p179v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.p005d.C0477f;
import p063c.p120j.p121a.p168b.C2583l;

/* renamed from: c.j.a.b.v.d */
/* loaded from: classes.dex */
public class C2612d {

    /* renamed from: a */
    public final ColorStateList f11829a;

    /* renamed from: b */
    public final ColorStateList f11830b;

    /* renamed from: c */
    public final ColorStateList f11831c;

    /* renamed from: d */
    public final ColorStateList f11832d;

    /* renamed from: e */
    public final String f11833e;

    /* renamed from: f */
    public final int f11834f;

    /* renamed from: g */
    public final int f11835g;

    /* renamed from: h */
    public final boolean f11836h;

    /* renamed from: i */
    public final float f11837i;

    /* renamed from: j */
    public final float f11838j;

    /* renamed from: k */
    public final float f11839k;

    /* renamed from: l */
    public final boolean f11840l;

    /* renamed from: m */
    public final float f11841m;

    /* renamed from: n */
    public float f11842n;

    /* renamed from: o */
    private final int f11843o;

    /* renamed from: p */
    private boolean f11844p = false;

    /* renamed from: q */
    private Typeface f11845q;

    /* renamed from: c.j.a.b.v.d$a */
    /* loaded from: classes.dex */
    public class C2613a extends C0477f.AbstractC0478a {

        /* renamed from: a */
        final /* synthetic */ AbstractC2616f f11846a;

        C2613a(AbstractC2616f abstractC2616f) {
            C2612d.this = r1;
            this.f11846a = abstractC2616f;
        }

        @Override // androidx.core.content.p005d.C0477f.AbstractC0478a
        /* renamed from: c */
        public void mo17633c(int i) {
            C2612d.this.f11844p = true;
            this.f11846a.mo10228a(i);
        }

        @Override // androidx.core.content.p005d.C0477f.AbstractC0478a
        /* renamed from: d */
        public void mo17632d(Typeface typeface) {
            C2612d c2612d = C2612d.this;
            c2612d.f11845q = Typeface.create(typeface, c2612d.f11834f);
            C2612d.this.f11844p = true;
            this.f11846a.mo10227b(C2612d.this.f11845q, false);
        }
    }

    /* renamed from: c.j.a.b.v.d$b */
    /* loaded from: classes.dex */
    public class C2614b extends AbstractC2616f {

        /* renamed from: a */
        final /* synthetic */ TextPaint f11848a;

        /* renamed from: b */
        final /* synthetic */ AbstractC2616f f11849b;

        C2614b(TextPaint textPaint, AbstractC2616f abstractC2616f) {
            C2612d.this = r1;
            this.f11848a = textPaint;
            this.f11849b = abstractC2616f;
        }

        @Override // p063c.p120j.p121a.p168b.p179v.AbstractC2616f
        /* renamed from: a */
        public void mo10228a(int i) {
            this.f11849b.mo10228a(i);
        }

        @Override // p063c.p120j.p121a.p168b.p179v.AbstractC2616f
        /* renamed from: b */
        public void mo10227b(Typeface typeface, boolean z) {
            C2612d.this.m17634l(this.f11848a, typeface);
            this.f11849b.mo10227b(typeface, z);
        }
    }

    public C2612d(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C2583l.f11330L7);
        this.f11842n = obtainStyledAttributes.getDimension(C2583l.f11340M7, 0.0f);
        this.f11829a = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11370P7);
        this.f11830b = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11380Q7);
        this.f11831c = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11390R7);
        this.f11834f = obtainStyledAttributes.getInt(C2583l.f11360O7, 0);
        this.f11835g = obtainStyledAttributes.getInt(C2583l.f11350N7, 1);
        int m17649e = C2611c.m17649e(obtainStyledAttributes, C2583l.f11450X7, C2583l.f11440W7);
        this.f11843o = obtainStyledAttributes.getResourceId(m17649e, 0);
        this.f11833e = obtainStyledAttributes.getString(m17649e);
        this.f11836h = obtainStyledAttributes.getBoolean(C2583l.f11460Y7, false);
        this.f11832d = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11400S7);
        this.f11837i = obtainStyledAttributes.getFloat(C2583l.f11410T7, 0.0f);
        this.f11838j = obtainStyledAttributes.getFloat(C2583l.f11420U7, 0.0f);
        this.f11839k = obtainStyledAttributes.getFloat(C2583l.f11430V7, 0.0f);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT < 21) {
            this.f11840l = false;
            this.f11841m = 0.0f;
            return;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, C2583l.f11357O4);
        int i2 = C2583l.f11367P4;
        this.f11840l = obtainStyledAttributes2.hasValue(i2);
        this.f11841m = obtainStyledAttributes2.getFloat(i2, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    /* renamed from: d */
    private void m17642d() {
        String str;
        if (this.f11845q == null && (str = this.f11833e) != null) {
            this.f11845q = Typeface.create(str, this.f11834f);
        }
        if (this.f11845q == null) {
            int i = this.f11835g;
            this.f11845q = i != 1 ? i != 2 ? i != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f11845q = Typeface.create(this.f11845q, this.f11834f);
        }
    }

    /* renamed from: i */
    private boolean m17637i(Context context) {
        return C2615e.m17631a();
    }

    /* renamed from: e */
    public Typeface m17641e() {
        m17642d();
        return this.f11845q;
    }

    /* renamed from: f */
    public Typeface m17640f(Context context) {
        if (this.f11844p) {
            return this.f11845q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface m25627b = C0477f.m25627b(context, this.f11843o);
                this.f11845q = m25627b;
                if (m25627b != null) {
                    this.f11845q = Typeface.create(m25627b, this.f11834f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.f11833e, e);
            }
        }
        m17642d();
        this.f11844p = true;
        return this.f11845q;
    }

    /* renamed from: g */
    public void m17639g(Context context, TextPaint textPaint, AbstractC2616f abstractC2616f) {
        m17634l(textPaint, m17641e());
        m17638h(context, new C2614b(textPaint, abstractC2616f));
    }

    /* renamed from: h */
    public void m17638h(Context context, AbstractC2616f abstractC2616f) {
        if (m17637i(context)) {
            m17640f(context);
        } else {
            m17642d();
        }
        int i = this.f11843o;
        if (i == 0) {
            this.f11844p = true;
        }
        if (this.f11844p) {
            abstractC2616f.mo10227b(this.f11845q, true);
            return;
        }
        try {
            C0477f.m25625d(context, i, new C2613a(abstractC2616f), null);
        } catch (Resources.NotFoundException unused) {
            this.f11844p = true;
            abstractC2616f.mo10228a(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.f11833e, e);
            this.f11844p = true;
            abstractC2616f.mo10228a(-3);
        }
    }

    /* renamed from: j */
    public void m17636j(Context context, TextPaint textPaint, AbstractC2616f abstractC2616f) {
        m17635k(context, textPaint, abstractC2616f);
        ColorStateList colorStateList = this.f11829a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.f11839k;
        float f2 = this.f11837i;
        float f3 = this.f11838j;
        ColorStateList colorStateList2 = this.f11832d;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: k */
    public void m17635k(Context context, TextPaint textPaint, AbstractC2616f abstractC2616f) {
        if (m17637i(context)) {
            m17634l(textPaint, m17640f(context));
        } else {
            m17639g(context, textPaint, abstractC2616f);
        }
    }

    /* renamed from: l */
    public void m17634l(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f11834f;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f11842n);
        if (Build.VERSION.SDK_INT < 21 || !this.f11840l) {
            return;
        }
        textPaint.setLetterSpacing(this.f11841m);
    }
}
