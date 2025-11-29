package p063c.p120j.p121a.p168b.p169a0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.C4950k;
import com.google.android.material.internal.C4956n;
import p006b.p028g.p029d.C1025a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p179v.C2612d;
import p063c.p120j.p121a.p168b.p182y.C2628f;
import p063c.p120j.p121a.p168b.p182y.C2629g;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2635j;

/* renamed from: c.j.a.b.a0.a */
/* loaded from: classes.dex */
public class C2571a extends C2630h implements C4950k.AbstractC4952b {

    /* renamed from: y */
    private static final int f10876y = C2582k.f11180L;

    /* renamed from: z */
    private static final int f10877z = C2573b.f10923a0;

    /* renamed from: A */
    private CharSequence f10878A;

    /* renamed from: B */
    private final Context f10879B;

    /* renamed from: D */
    private final C4950k f10881D;

    /* renamed from: I */
    private int f10884I;

    /* renamed from: J */
    private int f10885J;

    /* renamed from: K */
    private int f10886K;

    /* renamed from: L */
    private int f10887L;

    /* renamed from: M */
    private int f10888M;

    /* renamed from: N */
    private int f10889N;

    /* renamed from: C */
    private final Paint.FontMetrics f10880C = new Paint.FontMetrics();

    /* renamed from: G */
    private final View.OnLayoutChangeListener f10882G = new View$OnLayoutChangeListenerC2572a();

    /* renamed from: H */
    private final Rect f10883H = new Rect();

    /* renamed from: O */
    private float f10890O = 1.0f;

    /* renamed from: P */
    private float f10891P = 1.0f;

    /* renamed from: Q */
    private final float f10892Q = 0.5f;

    /* renamed from: R */
    private float f10893R = 0.5f;

    /* renamed from: S */
    private float f10894S = 1.0f;

    /* renamed from: c.j.a.b.a0.a$a */
    /* loaded from: classes.dex */
    class View$OnLayoutChangeListenerC2572a implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC2572a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C2571a.this.m17789E0(view);
        }
    }

    private C2571a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C4950k c4950k = new C4950k(this);
        this.f10881D = c4950k;
        this.f10879B = context;
        c4950k.m10234e().density = context.getResources().getDisplayMetrics().density;
        c4950k.m10234e().setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public void m17789E0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f10889N = iArr[0];
        view.getWindowVisibleDisplayFrame(this.f10883H);
    }

    /* renamed from: r0 */
    private float m17787r0() {
        int i;
        if (((this.f10883H.right - getBounds().right) - this.f10889N) - this.f10887L < 0) {
            i = ((this.f10883H.right - getBounds().right) - this.f10889N) - this.f10887L;
        } else if (((this.f10883H.left - getBounds().left) - this.f10889N) + this.f10887L <= 0) {
            return 0.0f;
        } else {
            i = ((this.f10883H.left - getBounds().left) - this.f10889N) + this.f10887L;
        }
        return i;
    }

    /* renamed from: s0 */
    private float m17786s0() {
        this.f10881D.m10234e().getFontMetrics(this.f10880C);
        Paint.FontMetrics fontMetrics = this.f10880C;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: t0 */
    private float m17785t0(Rect rect) {
        return rect.centerY() - m17786s0();
    }

    /* renamed from: u0 */
    public static C2571a m17784u0(Context context, AttributeSet attributeSet, int i, int i2) {
        C2571a c2571a = new C2571a(context, attributeSet, i, i2);
        c2571a.m17779z0(attributeSet, i, i2);
        return c2571a;
    }

    /* renamed from: v0 */
    private C2628f m17783v0() {
        float width = ((float) (getBounds().width() - (this.f10888M * Math.sqrt(2.0d)))) / 2.0f;
        return new C2635j(new C2629g(this.f10888M), Math.min(Math.max(-m17787r0(), -width), width));
    }

    /* renamed from: x0 */
    private void m17781x0(Canvas canvas) {
        if (this.f10878A == null) {
            return;
        }
        Rect bounds = getBounds();
        int m17785t0 = (int) m17785t0(bounds);
        if (this.f10881D.m10235d() != null) {
            this.f10881D.m10234e().drawableState = getState();
            this.f10881D.m10229j(this.f10879B);
            this.f10881D.m10234e().setAlpha((int) (this.f10894S * 255.0f));
        }
        CharSequence charSequence = this.f10878A;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), m17785t0, this.f10881D.m10234e());
    }

    /* renamed from: y0 */
    private float m17780y0() {
        CharSequence charSequence = this.f10878A;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f10881D.m10233f(charSequence.toString());
    }

    /* renamed from: z0 */
    private void m17779z0(AttributeSet attributeSet, int i, int i2) {
        TypedArray m10214h = C4956n.m10214h(this.f10879B, attributeSet, C2583l.f11658q9, i, i2, new int[0]);
        this.f10888M = this.f10879B.getResources().getDimensionPixelSize(C2575d.f11028s0);
        setShapeAppearanceModel(m17615D().m17521v().m17489s(m17783v0()).m17495m());
        m17791C0(m10214h.getText(C2583l.f11724w9));
        m17790D0(C2611c.m17648f(this.f10879B, m10214h, C2583l.f11669r9));
        m17592a0(ColorStateList.valueOf(m10214h.getColor(C2583l.f11735x9, C2601a.m17680f(C1025a.m23067e(C2601a.m17683c(this.f10879B, 16842801, C2571a.class.getCanonicalName()), 229), C1025a.m23067e(C2601a.m17683c(this.f10879B, C2573b.f10937o, C2571a.class.getCanonicalName()), 153)))));
        m17570l0(ColorStateList.valueOf(C2601a.m17683c(this.f10879B, C2573b.f10941s, C2571a.class.getCanonicalName())));
        this.f10884I = m10214h.getDimensionPixelSize(C2583l.f11680s9, 0);
        this.f10885J = m10214h.getDimensionPixelSize(C2583l.f11702u9, 0);
        this.f10886K = m10214h.getDimensionPixelSize(C2583l.f11713v9, 0);
        this.f10887L = m10214h.getDimensionPixelSize(C2583l.f11691t9, 0);
        m10214h.recycle();
    }

    /* renamed from: A0 */
    public void m17793A0(View view) {
        if (view == null) {
            return;
        }
        m17789E0(view);
        view.addOnLayoutChangeListener(this.f10882G);
    }

    /* renamed from: B0 */
    public void m17792B0(float f) {
        this.f10893R = 1.2f;
        this.f10890O = f;
        this.f10891P = f;
        this.f10894S = C2584a.m17777b(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    /* renamed from: C0 */
    public void m17791C0(CharSequence charSequence) {
        if (!TextUtils.equals(this.f10878A, charSequence)) {
            this.f10878A = charSequence;
            this.f10881D.m10230i(true);
            invalidateSelf();
        }
    }

    /* renamed from: D0 */
    public void m17790D0(C2612d c2612d) {
        this.f10881D.m10231h(c2612d, this.f10879B);
    }

    @Override // com.google.android.material.internal.C4950k.AbstractC4952b
    /* renamed from: a */
    public void mo10226a() {
        invalidateSelf();
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.scale(this.f10890O, this.f10891P, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.f10893R));
        canvas.translate(m17787r0(), (float) (-((this.f10888M * Math.sqrt(2.0d)) - this.f10888M)));
        super.draw(canvas);
        m17781x0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.f10881D.m10234e().getTextSize(), this.f10886K);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.f10884I * 2) + m17780y0(), this.f10885J);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(m17615D().m17521v().m17489s(m17783v0()).m17495m());
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable, com.google.android.material.internal.C4950k.AbstractC4952b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: w0 */
    public void m17782w0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.f10882G);
    }
}
