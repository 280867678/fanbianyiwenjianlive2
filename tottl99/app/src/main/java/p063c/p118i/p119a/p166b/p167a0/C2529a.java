package p063c.p118i.p119a.p166b.p167a0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.C4853k;
import com.google.android.material.internal.C4859n;
import p006b.p028g.p029d.C0999a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p177v.C2570d;
import p063c.p118i.p119a.p166b.p180y.C2586f;
import p063c.p118i.p119a.p166b.p180y.C2587g;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2593j;

/* renamed from: c.i.a.b.a0.a */
/* loaded from: classes.dex */
public class C2529a extends C2588h implements C4853k.AbstractC4855b {

    /* renamed from: y */
    private static final int f10842y = C2540k.f11146L;

    /* renamed from: z */
    private static final int f10843z = C2531b.f10889a0;

    /* renamed from: A */
    private CharSequence f10844A;

    /* renamed from: B */
    private final Context f10845B;

    /* renamed from: D */
    private final C4853k f10847D;

    /* renamed from: I */
    private int f10850I;

    /* renamed from: J */
    private int f10851J;

    /* renamed from: K */
    private int f10852K;

    /* renamed from: L */
    private int f10853L;

    /* renamed from: M */
    private int f10854M;

    /* renamed from: N */
    private int f10855N;

    /* renamed from: C */
    private final Paint.FontMetrics f10846C = new Paint.FontMetrics();

    /* renamed from: G */
    private final View.OnLayoutChangeListener f10848G = new View$OnLayoutChangeListenerC2530a();

    /* renamed from: H */
    private final Rect f10849H = new Rect();

    /* renamed from: O */
    private float f10856O = 1.0f;

    /* renamed from: P */
    private float f10857P = 1.0f;

    /* renamed from: Q */
    private final float f10858Q = 0.5f;

    /* renamed from: R */
    private float f10859R = 0.5f;

    /* renamed from: S */
    private float f10860S = 1.0f;

    /* renamed from: c.i.a.b.a0.a$a */
    /* loaded from: classes.dex */
    class View$OnLayoutChangeListenerC2530a implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC2530a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C2529a.this.m12625E0(view);
        }
    }

    private C2529a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C4853k c4853k = new C4853k(this);
        this.f10847D = c4853k;
        this.f10845B = context;
        c4853k.mo17571e().density = context.getResources().getDisplayMetrics().density;
        c4853k.mo17571e().setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public void m12625E0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f10855N = iArr[0];
        view.getWindowVisibleDisplayFrame(this.f10849H);
    }

    /* renamed from: r0 */
    private float m12627r0() {
        int i;
        if (((this.f10849H.right - getBounds().right) - this.f10855N) - this.f10853L < 0) {
            i = ((this.f10849H.right - getBounds().right) - this.f10855N) - this.f10853L;
        } else if (((this.f10849H.left - getBounds().left) - this.f10855N) + this.f10853L <= 0) {
            return 0.0f;
        } else {
            i = ((this.f10849H.left - getBounds().left) - this.f10855N) + this.f10853L;
        }
        return i;
    }

    /* renamed from: s0 */
    private float m12628s0() {
        this.f10847D.mo17571e().getFontMetrics(this.f10846C);
        Paint.FontMetrics fontMetrics = this.f10846C;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: t0 */
    private float m12629t0(Rect rect) {
        return rect.centerY() - m12628s0();
    }

    /* renamed from: u0 */
    public static C2529a m12630u0(Context context, AttributeSet attributeSet, int i, int i2) {
        C2529a c2529a = new C2529a(context, attributeSet, i, i2);
        c2529a.m12634z0(attributeSet, i, i2);
        return c2529a;
    }

    /* renamed from: v0 */
    private C2586f m12631v0() {
        float width = ((float) (getBounds().width() - (this.f10854M * Math.sqrt(2.0d)))) / 2.0f;
        return new C2593j(new C2587g(this.f10854M), Math.min(Math.max(-m12627r0(), -width), width));
    }

    /* renamed from: x0 */
    private void m12632x0(Canvas canvas) {
        if (this.f10844A == null) {
            return;
        }
        Rect bounds = getBounds();
        int m12629t0 = (int) m12629t0(bounds);
        if (this.f10847D.mo17570d() != null) {
            this.f10847D.mo17571e().drawableState = getState();
            this.f10847D.mo17576j(this.f10845B);
            this.f10847D.mo17571e().setAlpha((int) (this.f10860S * 255.0f));
        }
        CharSequence charSequence = this.f10844A;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), m12629t0, this.f10847D.mo17571e());
    }

    /* renamed from: y0 */
    private float m12633y0() {
        CharSequence charSequence = this.f10844A;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f10847D.mo17572f(charSequence.toString());
    }

    /* renamed from: z0 */
    private void m12634z0(AttributeSet attributeSet, int i, int i2) {
        TypedArray m21717h = C4859n.m21717h(this.f10845B, attributeSet, C2541l.f11624q9, i, i2, new int[0]);
        this.f10854M = this.f10845B.getResources().getDimensionPixelSize(C2533d.f10994s0);
        setShapeAppearanceModel(mo9288D().mo9356v().mo9375s(m12631v0()).mo9370m());
        mo9156C0(m21717h.getText(C2541l.f11690w9));
        mo9157D0(C2569c.m12778f(this.f10845B, m21717h, C2541l.f11635r9));
        mo9303a0(ColorStateList.valueOf(m21717h.getColor(C2541l.f11701x9, C2559a.m12743f(C0999a.m5763e(C2559a.m12740c(this.f10845B, 16842801, C2529a.class.getCanonicalName()), 229), C0999a.m5763e(C2559a.m12740c(this.f10845B, C2531b.f10903o, C2529a.class.getCanonicalName()), 153)))));
        mo9323l0(ColorStateList.valueOf(C2559a.m12740c(this.f10845B, C2531b.f10907s, C2529a.class.getCanonicalName())));
        this.f10850I = m21717h.getDimensionPixelSize(C2541l.f11646s9, 0);
        this.f10851J = m21717h.getDimensionPixelSize(C2541l.f11668u9, 0);
        this.f10852K = m21717h.getDimensionPixelSize(C2541l.f11679v9, 0);
        this.f10853L = m21717h.getDimensionPixelSize(C2541l.f11657t9, 0);
        m21717h.recycle();
    }

    /* renamed from: A0 */
    public void mo9154A0(View view) {
        if (view == null) {
            return;
        }
        m12625E0(view);
        view.addOnLayoutChangeListener(this.f10848G);
    }

    /* renamed from: B0 */
    public void mo9155B0(float f) {
        this.f10859R = 1.2f;
        this.f10856O = f;
        this.f10857P = f;
        this.f10860S = C2542a.m12642b(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    /* renamed from: C0 */
    public void mo9156C0(CharSequence charSequence) {
        if (!TextUtils.equals(this.f10844A, charSequence)) {
            this.f10844A = charSequence;
            this.f10847D.mo17575i(true);
            invalidateSelf();
        }
    }

    /* renamed from: D0 */
    public void mo9157D0(C2570d c2570d) {
        this.f10847D.mo17574h(c2570d, this.f10845B);
    }

    @Override // com.google.android.material.internal.C4853k.AbstractC4855b
    /* renamed from: a */
    public void mo9158a() {
        invalidateSelf();
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.scale(this.f10856O, this.f10857P, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.f10859R));
        canvas.translate(m12627r0(), (float) (-((this.f10854M * Math.sqrt(2.0d)) - this.f10854M)));
        super.draw(canvas);
        m12632x0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.f10847D.mo17571e().getTextSize(), this.f10852K);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.f10850I * 2) + m12633y0(), this.f10851J);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(mo9288D().mo9356v().mo9375s(m12631v0()).mo9370m());
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable, com.google.android.material.internal.C4853k.AbstractC4855b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: w0 */
    public void mo9164w0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.f10848G);
    }
}
