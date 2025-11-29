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
import com.google.android.material.internal.C4877k;
import com.google.android.material.internal.C4883n;
import p006b.p028g.p029d.C1017a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p177v.C2588d;
import p063c.p118i.p119a.p166b.p180y.C2604f;
import p063c.p118i.p119a.p166b.p180y.C2605g;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2611j;

/* renamed from: c.i.a.b.a0.a */
/* loaded from: classes.dex */
public class C2547a extends C2606h implements C4877k.AbstractC4879b {

    /* renamed from: y */
    private static final int f10848y = C2558k.f11152L;

    /* renamed from: z */
    private static final int f10849z = C2549b.f10895a0;

    /* renamed from: A */
    private CharSequence f10850A;

    /* renamed from: B */
    private final Context f10851B;

    /* renamed from: D */
    private final C4877k f10853D;

    /* renamed from: I */
    private int f10856I;

    /* renamed from: J */
    private int f10857J;

    /* renamed from: K */
    private int f10858K;

    /* renamed from: L */
    private int f10859L;

    /* renamed from: M */
    private int f10860M;

    /* renamed from: N */
    private int f10861N;

    /* renamed from: C */
    private final Paint.FontMetrics f10852C = new Paint.FontMetrics();

    /* renamed from: G */
    private final View.OnLayoutChangeListener f10854G = new View$OnLayoutChangeListenerC2548a();

    /* renamed from: H */
    private final Rect f10855H = new Rect();

    /* renamed from: O */
    private float f10862O = 1.0f;

    /* renamed from: P */
    private float f10863P = 1.0f;

    /* renamed from: Q */
    private final float f10864Q = 0.5f;

    /* renamed from: R */
    private float f10865R = 0.5f;

    /* renamed from: S */
    private float f10866S = 1.0f;

    /* renamed from: c.i.a.b.a0.a$a */
    /* loaded from: classes.dex */
    class View$OnLayoutChangeListenerC2548a implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC2548a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C2547a.this.m16782E0(view);
        }
    }

    private C2547a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C4877k c4877k = new C4877k(this);
        this.f10853D = c4877k;
        this.f10851B = context;
        c4877k.m9324e().density = context.getResources().getDisplayMetrics().density;
        c4877k.m9324e().setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public void m16782E0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f10861N = iArr[0];
        view.getWindowVisibleDisplayFrame(this.f10855H);
    }

    /* renamed from: r0 */
    private float m16780r0() {
        int i;
        if (((this.f10855H.right - getBounds().right) - this.f10861N) - this.f10859L < 0) {
            i = ((this.f10855H.right - getBounds().right) - this.f10861N) - this.f10859L;
        } else if (((this.f10855H.left - getBounds().left) - this.f10861N) + this.f10859L <= 0) {
            return 0.0f;
        } else {
            i = ((this.f10855H.left - getBounds().left) - this.f10861N) + this.f10859L;
        }
        return i;
    }

    /* renamed from: s0 */
    private float m16779s0() {
        this.f10853D.m9324e().getFontMetrics(this.f10852C);
        Paint.FontMetrics fontMetrics = this.f10852C;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: t0 */
    private float m16778t0(Rect rect) {
        return rect.centerY() - m16779s0();
    }

    /* renamed from: u0 */
    public static C2547a m16777u0(Context context, AttributeSet attributeSet, int i, int i2) {
        C2547a c2547a = new C2547a(context, attributeSet, i, i2);
        c2547a.m16772z0(attributeSet, i, i2);
        return c2547a;
    }

    /* renamed from: v0 */
    private C2604f m16776v0() {
        float width = ((float) (getBounds().width() - (this.f10860M * Math.sqrt(2.0d)))) / 2.0f;
        return new C2611j(new C2605g(this.f10860M), Math.min(Math.max(-m16780r0(), -width), width));
    }

    /* renamed from: x0 */
    private void m16774x0(Canvas canvas) {
        if (this.f10850A == null) {
            return;
        }
        Rect bounds = getBounds();
        int m16778t0 = (int) m16778t0(bounds);
        if (this.f10853D.m9325d() != null) {
            this.f10853D.m9324e().drawableState = getState();
            this.f10853D.m9319j(this.f10851B);
            this.f10853D.m9324e().setAlpha((int) (this.f10866S * 255.0f));
        }
        CharSequence charSequence = this.f10850A;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), m16778t0, this.f10853D.m9324e());
    }

    /* renamed from: y0 */
    private float m16773y0() {
        CharSequence charSequence = this.f10850A;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f10853D.m9323f(charSequence.toString());
    }

    /* renamed from: z0 */
    private void m16772z0(AttributeSet attributeSet, int i, int i2) {
        TypedArray m9304h = C4883n.m9304h(this.f10851B, attributeSet, C2559l.f11630q9, i, i2, new int[0]);
        this.f10860M = this.f10851B.getResources().getDimensionPixelSize(C2551d.f11000s0);
        setShapeAppearanceModel(m16608D().m16514v().m16482s(m16776v0()).m16488m());
        m16784C0(m9304h.getText(C2559l.f11696w9));
        m16783D0(C2587c.m16641f(this.f10851B, m9304h, C2559l.f11641r9));
        m16585a0(ColorStateList.valueOf(m9304h.getColor(C2559l.f11707x9, C2577a.m16673f(C1017a.m22022e(C2577a.m16676c(this.f10851B, 16842801, C2547a.class.getCanonicalName()), 229), C1017a.m22022e(C2577a.m16676c(this.f10851B, C2549b.f10909o, C2547a.class.getCanonicalName()), 153)))));
        m16563l0(ColorStateList.valueOf(C2577a.m16676c(this.f10851B, C2549b.f10913s, C2547a.class.getCanonicalName())));
        this.f10856I = m9304h.getDimensionPixelSize(C2559l.f11652s9, 0);
        this.f10857J = m9304h.getDimensionPixelSize(C2559l.f11674u9, 0);
        this.f10858K = m9304h.getDimensionPixelSize(C2559l.f11685v9, 0);
        this.f10859L = m9304h.getDimensionPixelSize(C2559l.f11663t9, 0);
        m9304h.recycle();
    }

    /* renamed from: A0 */
    public void m16786A0(View view) {
        if (view == null) {
            return;
        }
        m16782E0(view);
        view.addOnLayoutChangeListener(this.f10854G);
    }

    /* renamed from: B0 */
    public void m16785B0(float f) {
        this.f10865R = 1.2f;
        this.f10862O = f;
        this.f10863P = f;
        this.f10866S = C2560a.m16770b(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    /* renamed from: C0 */
    public void m16784C0(CharSequence charSequence) {
        if (!TextUtils.equals(this.f10850A, charSequence)) {
            this.f10850A = charSequence;
            this.f10853D.m9320i(true);
            invalidateSelf();
        }
    }

    /* renamed from: D0 */
    public void m16783D0(C2588d c2588d) {
        this.f10853D.m9321h(c2588d, this.f10851B);
    }

    @Override // com.google.android.material.internal.C4877k.AbstractC4879b
    /* renamed from: a */
    public void mo9316a() {
        invalidateSelf();
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.scale(this.f10862O, this.f10863P, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.f10865R));
        canvas.translate(m16780r0(), (float) (-((this.f10860M * Math.sqrt(2.0d)) - this.f10860M)));
        super.draw(canvas);
        m16774x0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.f10853D.m9324e().getTextSize(), this.f10858K);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.f10856I * 2) + m16773y0(), this.f10857J);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(m16608D().m16514v().m16482s(m16776v0()).m16488m());
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable, com.google.android.material.internal.C4877k.AbstractC4879b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: w0 */
    public void m16775w0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.f10854G);
    }
}
