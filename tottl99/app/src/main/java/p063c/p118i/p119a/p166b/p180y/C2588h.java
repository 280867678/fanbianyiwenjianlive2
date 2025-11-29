package p063c.p118i.p119a.p166b.p180y;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.graphics.drawable.AbstractC0475b;
import java.util.BitSet;
import p006b.p028g.p037k.C1058c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p174s.C2562a;
import p063c.p118i.p119a.p166b.p179x.C2579a;
import p063c.p118i.p119a.p166b.p180y.C2596m;
import p063c.p118i.p119a.p166b.p180y.C2600n;
import p063c.p118i.p119a.p166b.p180y.C2604o;

/* renamed from: c.i.a.b.y.h */
/* loaded from: classes.dex */
public class C2588h extends Drawable implements AbstractC0475b, AbstractC2612p {

    /* renamed from: a */
    private static final String f11850a = C2588h.class.getSimpleName();

    /* renamed from: b */
    private static final Paint f11851b = new Paint(1);

    /* renamed from: c */
    private C2591c f11852c;

    /* renamed from: d */
    private final C2604o.AbstractC2611g[] f11853d;

    /* renamed from: e */
    private final C2604o.AbstractC2611g[] f11854e;

    /* renamed from: f */
    private final BitSet f11855f;

    /* renamed from: g */
    private boolean f11856g;

    /* renamed from: h */
    private final Matrix f11857h;

    /* renamed from: i */
    private final Path f11858i;

    /* renamed from: j */
    private final Path f11859j;

    /* renamed from: k */
    private final RectF f11860k;

    /* renamed from: l */
    private final RectF f11861l;

    /* renamed from: m */
    private final Region f11862m;

    /* renamed from: n */
    private final Region f11863n;

    /* renamed from: o */
    private C2596m f11864o;

    /* renamed from: p */
    private final Paint f11865p;

    /* renamed from: q */
    private final Paint f11866q;

    /* renamed from: r */
    private final C2579a f11867r;

    /* renamed from: s */
    private final C2600n.AbstractC2602b f11868s;

    /* renamed from: t */
    private final C2600n f11869t;

    /* renamed from: u */
    private PorterDuffColorFilter f11870u;

    /* renamed from: v */
    private PorterDuffColorFilter f11871v;

    /* renamed from: w */
    private final RectF f11872w;

    /* renamed from: x */
    private boolean f11873x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.y.h$a */
    /* loaded from: classes.dex */
    public class C2589a implements C2600n.AbstractC2602b {
        C2589a() {
            C2588h.this = r1;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2600n.AbstractC2602b
        /* renamed from: a */
        public void mo9336a(C2604o c2604o, Matrix matrix, int i) {
            C2588h.this.f11855f.set(i, c2604o.mo9387e());
            C2588h.this.f11853d[i] = c2604o.mo9388f(matrix);
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2600n.AbstractC2602b
        /* renamed from: b */
        public void mo9337b(C2604o c2604o, Matrix matrix, int i) {
            C2588h.this.f11855f.set(i + 4, c2604o.mo9387e());
            C2588h.this.f11854e[i] = c2604o.mo9388f(matrix);
        }
    }

    /* renamed from: c.i.a.b.y.h$b */
    /* loaded from: classes.dex */
    public class C2590b implements C2596m.AbstractC2599c {

        /* renamed from: a */
        final /* synthetic */ float f11875a;

        C2590b(float f) {
            C2588h.this = r1;
            this.f11875a = f;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2596m.AbstractC2599c
        /* renamed from: a */
        public AbstractC2583c mo9338a(AbstractC2583c abstractC2583c) {
            return abstractC2583c instanceof C2594k ? abstractC2583c : new C2582b(this.f11875a, abstractC2583c);
        }
    }

    /* renamed from: c.i.a.b.y.h$c */
    /* loaded from: classes.dex */
    public static final class C2591c extends Drawable.ConstantState {

        /* renamed from: a */
        public C2596m f11877a;

        /* renamed from: b */
        public C2562a f11878b;

        /* renamed from: c */
        public ColorFilter f11879c;

        /* renamed from: d */
        public ColorStateList f11880d;

        /* renamed from: e */
        public ColorStateList f11881e;

        /* renamed from: f */
        public ColorStateList f11882f;

        /* renamed from: g */
        public ColorStateList f11883g;

        /* renamed from: h */
        public PorterDuff.Mode f11884h;

        /* renamed from: i */
        public Rect f11885i;

        /* renamed from: j */
        public float f11886j;

        /* renamed from: k */
        public float f11887k;

        /* renamed from: l */
        public float f11888l;

        /* renamed from: m */
        public int f11889m;

        /* renamed from: n */
        public float f11890n;

        /* renamed from: o */
        public float f11891o;

        /* renamed from: p */
        public float f11892p;

        /* renamed from: q */
        public int f11893q;

        /* renamed from: r */
        public int f11894r;

        /* renamed from: s */
        public int f11895s;

        /* renamed from: t */
        public int f11896t;

        /* renamed from: u */
        public boolean f11897u;

        /* renamed from: v */
        public Paint.Style f11898v;

        public C2591c(C2591c c2591c) {
            this.f11880d = null;
            this.f11881e = null;
            this.f11882f = null;
            this.f11883g = null;
            this.f11884h = PorterDuff.Mode.SRC_IN;
            this.f11885i = null;
            this.f11886j = 1.0f;
            this.f11887k = 1.0f;
            this.f11889m = 255;
            this.f11890n = 0.0f;
            this.f11891o = 0.0f;
            this.f11892p = 0.0f;
            this.f11893q = 0;
            this.f11894r = 0;
            this.f11895s = 0;
            this.f11896t = 0;
            this.f11897u = false;
            this.f11898v = Paint.Style.FILL_AND_STROKE;
            this.f11877a = c2591c.f11877a;
            this.f11878b = c2591c.f11878b;
            this.f11888l = c2591c.f11888l;
            this.f11879c = c2591c.f11879c;
            this.f11880d = c2591c.f11880d;
            this.f11881e = c2591c.f11881e;
            this.f11884h = c2591c.f11884h;
            this.f11883g = c2591c.f11883g;
            this.f11889m = c2591c.f11889m;
            this.f11886j = c2591c.f11886j;
            this.f11895s = c2591c.f11895s;
            this.f11893q = c2591c.f11893q;
            this.f11897u = c2591c.f11897u;
            this.f11887k = c2591c.f11887k;
            this.f11890n = c2591c.f11890n;
            this.f11891o = c2591c.f11891o;
            this.f11892p = c2591c.f11892p;
            this.f11894r = c2591c.f11894r;
            this.f11896t = c2591c.f11896t;
            this.f11882f = c2591c.f11882f;
            this.f11898v = c2591c.f11898v;
            if (c2591c.f11885i != null) {
                this.f11885i = new Rect(c2591c.f11885i);
            }
        }

        public C2591c(C2596m c2596m, C2562a c2562a) {
            this.f11880d = null;
            this.f11881e = null;
            this.f11882f = null;
            this.f11883g = null;
            this.f11884h = PorterDuff.Mode.SRC_IN;
            this.f11885i = null;
            this.f11886j = 1.0f;
            this.f11887k = 1.0f;
            this.f11889m = 255;
            this.f11890n = 0.0f;
            this.f11891o = 0.0f;
            this.f11892p = 0.0f;
            this.f11893q = 0;
            this.f11894r = 0;
            this.f11895s = 0;
            this.f11896t = 0;
            this.f11897u = false;
            this.f11898v = Paint.Style.FILL_AND_STROKE;
            this.f11877a = c2596m;
            this.f11878b = c2562a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C2588h c2588h = new C2588h(this, null);
            c2588h.f11856g = true;
            return c2588h;
        }
    }

    public C2588h() {
        this(new C2596m());
    }

    public C2588h(Context context, AttributeSet attributeSet, int i, int i2) {
        this(C2596m.m12908e(context, attributeSet, i, i2).mo9370m());
    }

    private C2588h(C2591c c2591c) {
        this.f11853d = new C2604o.AbstractC2611g[4];
        this.f11854e = new C2604o.AbstractC2611g[4];
        this.f11855f = new BitSet(8);
        this.f11857h = new Matrix();
        this.f11858i = new Path();
        this.f11859j = new Path();
        this.f11860k = new RectF();
        this.f11861l = new RectF();
        this.f11862m = new Region();
        this.f11863n = new Region();
        Paint paint = new Paint(1);
        this.f11865p = paint;
        Paint paint2 = new Paint(1);
        this.f11866q = paint2;
        this.f11867r = new C2579a();
        this.f11869t = Looper.getMainLooper().getThread() == Thread.currentThread() ? C2600n.m12974k() : new C2600n();
        this.f11872w = new RectF();
        this.f11873x = true;
        this.f11852c = c2591c;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f11851b;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        m12845o0();
        m12843n0(getState());
        this.f11868s = new C2589a();
    }

    /* synthetic */ C2588h(C2591c c2591c, C2589a c2589a) {
        this(c2591c);
    }

    public C2588h(C2596m c2596m) {
        this(new C2591c(c2596m, null));
    }

    /* renamed from: F */
    private float m12824F() {
        if (m12827O()) {
            return this.f11866q.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: M */
    private boolean m12825M() {
        C2591c c2591c = this.f11852c;
        int i = c2591c.f11893q;
        return i != 1 && c2591c.f11894r > 0 && (i == 2 || mo9299W());
    }

    /* renamed from: N */
    private boolean m12826N() {
        Paint.Style style = this.f11852c.f11898v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* renamed from: O */
    private boolean m12827O() {
        Paint.Style style = this.f11852c.f11898v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f11866q.getStrokeWidth() > 0.0f;
    }

    /* renamed from: Q */
    private void m12828Q() {
        super.invalidateSelf();
    }

    /* renamed from: T */
    private void m12829T(Canvas canvas) {
        if (!m12825M()) {
            return;
        }
        canvas.save();
        m12831V(canvas);
        if (!this.f11873x) {
            m12842n(canvas);
        } else {
            int width = (int) (this.f11872w.width() - getBounds().width());
            int height = (int) (this.f11872w.height() - getBounds().height());
            if (width < 0 || height < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.f11872w.width()) + (this.f11852c.f11894r * 2) + width, ((int) this.f11872w.height()) + (this.f11852c.f11894r * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f = (getBounds().left - this.f11852c.f11894r) - width;
            float f2 = (getBounds().top - this.f11852c.f11894r) - height;
            canvas2.translate(-f, -f2);
            m12842n(canvas2);
            canvas.drawBitmap(createBitmap, f, f2, (Paint) null);
            createBitmap.recycle();
        }
        canvas.restore();
    }

    /* renamed from: U */
    private static int m12830U(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    /* renamed from: V */
    private void m12831V(Canvas canvas) {
        int mo9285A = mo9285A();
        int mo9286B = mo9286B();
        if (Build.VERSION.SDK_INT < 21 && this.f11873x) {
            Rect clipBounds = canvas.getClipBounds();
            int i = this.f11852c.f11894r;
            clipBounds.inset(-i, -i);
            clipBounds.offset(mo9285A, mo9286B);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(mo9285A, mo9286B);
    }

    /* renamed from: f */
    private PorterDuffColorFilter m12836f(Paint paint, boolean z) {
        int color;
        int mo9322l;
        if (!z || (mo9322l = mo9322l((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(mo9322l, PorterDuff.Mode.SRC_IN);
    }

    /* renamed from: g */
    private void m12837g(RectF rectF, Path path) {
        mo9315h(rectF, path);
        if (this.f11852c.f11886j != 1.0f) {
            this.f11857h.reset();
            Matrix matrix = this.f11857h;
            float f = this.f11852c.f11886j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f11857h);
        }
        path.computeBounds(this.f11872w, true);
    }

    /* renamed from: i */
    private void m12838i() {
        C2596m mo9359y = mo9288D().mo9359y(new C2590b(-m12824F()));
        this.f11864o = mo9359y;
        this.f11869t.mo9383d(mo9359y, this.f11852c.f11887k, m12849v(), this.f11859j);
    }

    /* renamed from: j */
    private PorterDuffColorFilter m12839j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = mo9322l(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* renamed from: k */
    private PorterDuffColorFilter m12840k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? m12836f(paint, z) : m12839j(colorStateList, mode, z);
    }

    /* renamed from: m */
    public static C2588h m12841m(Context context, float f) {
        int m12740c = C2559a.m12740c(context, C2531b.f10907s, C2588h.class.getSimpleName());
        C2588h c2588h = new C2588h();
        c2588h.mo9296P(context);
        c2588h.mo9303a0(ColorStateList.valueOf(m12740c));
        c2588h.mo9302Z(f);
        return c2588h;
    }

    /* renamed from: n */
    private void m12842n(Canvas canvas) {
        if (this.f11855f.cardinality() > 0) {
            Log.w(f11850a, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f11852c.f11895s != 0) {
            canvas.drawPath(this.f11858i, this.f11867r.mo9271c());
        }
        for (int i = 0; i < 4; i++) {
            this.f11853d[i].mo9399b(this.f11867r, this.f11852c.f11894r, canvas);
            this.f11854e[i].mo9399b(this.f11867r, this.f11852c.f11894r, canvas);
        }
        if (this.f11873x) {
            int mo9285A = mo9285A();
            int mo9286B = mo9286B();
            canvas.translate(-mo9285A, -mo9286B);
            canvas.drawPath(this.f11858i, f11851b);
            canvas.translate(mo9285A, mo9286B);
        }
    }

    /* renamed from: n0 */
    private boolean m12843n0(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f11852c.f11880d == null || color2 == (colorForState2 = this.f11852c.f11880d.getColorForState(iArr, (color2 = this.f11865p.getColor())))) {
            z = false;
        } else {
            this.f11865p.setColor(colorForState2);
            z = true;
        }
        if (this.f11852c.f11881e == null || color == (colorForState = this.f11852c.f11881e.getColorForState(iArr, (color = this.f11866q.getColor())))) {
            return z;
        }
        this.f11866q.setColor(colorForState);
        return true;
    }

    /* renamed from: o */
    private void m12844o(Canvas canvas) {
        m12847q(canvas, this.f11865p, this.f11858i, this.f11852c.f11877a, mo9331u());
    }

    /* renamed from: o0 */
    private boolean m12845o0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f11870u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f11871v;
        C2591c c2591c = this.f11852c;
        this.f11870u = m12840k(c2591c.f11883g, c2591c.f11884h, this.f11865p, true);
        C2591c c2591c2 = this.f11852c;
        this.f11871v = m12840k(c2591c2.f11882f, c2591c2.f11884h, this.f11866q, false);
        C2591c c2591c3 = this.f11852c;
        if (c2591c3.f11897u) {
            this.f11867r.mo9272d(c2591c3.f11883g.getColorForState(getState(), 0));
        }
        return !C1058c.m5954a(porterDuffColorFilter, this.f11870u) || !C1058c.m5954a(porterDuffColorFilter2, this.f11871v);
    }

    /* renamed from: p0 */
    private void m12846p0() {
        float mo9295L = mo9295L();
        this.f11852c.f11894r = (int) Math.ceil(0.75f * mo9295L);
        this.f11852c.f11895s = (int) Math.ceil(mo9295L * 0.25f);
        m12845o0();
        m12828Q();
    }

    /* renamed from: q */
    private void m12847q(Canvas canvas, Paint paint, Path path, C2596m c2596m, RectF rectF) {
        if (!c2596m.mo9355u(rectF)) {
            canvas.drawPath(path, paint);
            return;
        }
        float mo9276a = c2596m.mo9354t().mo9276a(rectF) * this.f11852c.f11887k;
        canvas.drawRoundRect(rectF, mo9276a, mo9276a, paint);
    }

    /* renamed from: r */
    private void m12848r(Canvas canvas) {
        m12847q(canvas, this.f11866q, this.f11859j, this.f11864o, m12849v());
    }

    /* renamed from: v */
    private RectF m12849v() {
        this.f11861l.set(mo9331u());
        float m12824F = m12824F();
        this.f11861l.inset(m12824F, m12824F);
        return this.f11861l;
    }

    /* renamed from: A */
    public int mo9285A() {
        C2591c c2591c = this.f11852c;
        return (int) (c2591c.f11895s * Math.sin(Math.toRadians(c2591c.f11896t)));
    }

    /* renamed from: B */
    public int mo9286B() {
        C2591c c2591c = this.f11852c;
        return (int) (c2591c.f11895s * Math.cos(Math.toRadians(c2591c.f11896t)));
    }

    /* renamed from: C */
    public int mo9287C() {
        return this.f11852c.f11894r;
    }

    /* renamed from: D */
    public C2596m mo9288D() {
        return this.f11852c.f11877a;
    }

    /* renamed from: E */
    public ColorStateList mo9289E() {
        return this.f11852c.f11881e;
    }

    /* renamed from: G */
    public float mo9290G() {
        return this.f11852c.f11888l;
    }

    /* renamed from: H */
    public ColorStateList mo9291H() {
        return this.f11852c.f11883g;
    }

    /* renamed from: I */
    public float mo9292I() {
        return this.f11852c.f11877a.mo9352r().mo9276a(mo9331u());
    }

    /* renamed from: J */
    public float mo9293J() {
        return this.f11852c.f11877a.mo9354t().mo9276a(mo9331u());
    }

    /* renamed from: K */
    public float mo9294K() {
        return this.f11852c.f11892p;
    }

    /* renamed from: L */
    public float mo9295L() {
        return mo9332w() + mo9294K();
    }

    /* renamed from: P */
    public void mo9296P(Context context) {
        this.f11852c.f11878b = new C2562a(context);
        m12846p0();
    }

    /* renamed from: R */
    public boolean mo9297R() {
        C2562a c2562a = this.f11852c.f11878b;
        return c2562a != null && c2562a.mo9237d();
    }

    /* renamed from: S */
    public boolean mo9298S() {
        return this.f11852c.f11877a.mo9355u(mo9331u());
    }

    /* renamed from: W */
    public boolean mo9299W() {
        int i = Build.VERSION.SDK_INT;
        return i < 21 || (!mo9298S() && !this.f11858i.isConvex() && i < 29);
    }

    /* renamed from: X */
    public void mo9300X(float f) {
        setShapeAppearanceModel(this.f11852c.f11877a.mo9357w(f));
    }

    /* renamed from: Y */
    public void mo9301Y(AbstractC2583c abstractC2583c) {
        setShapeAppearanceModel(this.f11852c.f11877a.mo9358x(abstractC2583c));
    }

    /* renamed from: Z */
    public void mo9302Z(float f) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11891o != f) {
            c2591c.f11891o = f;
            m12846p0();
        }
    }

    /* renamed from: a0 */
    public void mo9303a0(ColorStateList colorStateList) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11880d != colorStateList) {
            c2591c.f11880d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: b0 */
    public void mo9304b0(float f) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11887k != f) {
            c2591c.f11887k = f;
            this.f11856g = true;
            invalidateSelf();
        }
    }

    /* renamed from: c0 */
    public void mo9305c0(int i, int i2, int i3, int i4) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11885i == null) {
            c2591c.f11885i = new Rect();
        }
        this.f11852c.f11885i.set(i, i2, i3, i4);
        invalidateSelf();
    }

    /* renamed from: d0 */
    public void mo9306d0(Paint.Style style) {
        this.f11852c.f11898v = style;
        m12828Q();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f11865p.setColorFilter(this.f11870u);
        int alpha = this.f11865p.getAlpha();
        this.f11865p.setAlpha(m12830U(alpha, this.f11852c.f11889m));
        this.f11866q.setColorFilter(this.f11871v);
        this.f11866q.setStrokeWidth(this.f11852c.f11888l);
        int alpha2 = this.f11866q.getAlpha();
        this.f11866q.setAlpha(m12830U(alpha2, this.f11852c.f11889m));
        if (this.f11856g) {
            m12838i();
            m12837g(mo9331u(), this.f11858i);
            this.f11856g = false;
        }
        m12829T(canvas);
        if (m12826N()) {
            m12844o(canvas);
        }
        if (m12827O()) {
            m12848r(canvas);
        }
        this.f11865p.setAlpha(alpha);
        this.f11866q.setAlpha(alpha2);
    }

    /* renamed from: e0 */
    public void mo9307e0(float f) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11890n != f) {
            c2591c.f11890n = f;
            m12846p0();
        }
    }

    /* renamed from: f0 */
    public void mo9308f0(boolean z) {
        this.f11873x = z;
    }

    /* renamed from: g0 */
    public void mo9309g0(int i) {
        this.f11867r.mo9272d(i);
        this.f11852c.f11897u = false;
        m12828Q();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f11852c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f11852c.f11893q == 2) {
            return;
        }
        if (mo9298S()) {
            outline.setRoundRect(getBounds(), mo9292I() * this.f11852c.f11887k);
            return;
        }
        m12837g(mo9331u(), this.f11858i);
        if (!this.f11858i.isConvex() && Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            outline.setConvexPath(this.f11858i);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f11852c.f11885i;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f11862m.set(getBounds());
        m12837g(mo9331u(), this.f11858i);
        this.f11863n.setPath(this.f11858i, this.f11862m);
        this.f11862m.op(this.f11863n, Region.Op.DIFFERENCE);
        return this.f11862m;
    }

    /* renamed from: h */
    public final void mo9315h(RectF rectF, Path path) {
        C2600n c2600n = this.f11869t;
        C2591c c2591c = this.f11852c;
        c2600n.mo9384e(c2591c.f11877a, c2591c.f11887k, rectF, this.f11868s, path);
    }

    /* renamed from: h0 */
    public void mo9316h0(int i) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11896t != i) {
            c2591c.f11896t = i;
            m12828Q();
        }
    }

    /* renamed from: i0 */
    public void mo9317i0(int i) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11893q != i) {
            c2591c.f11893q = i;
            m12828Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f11856g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f11852c.f11883g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f11852c.f11882f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f11852c.f11881e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f11852c.f11880d) != null && colorStateList4.isStateful())));
    }

    /* renamed from: j0 */
    public void mo9320j0(float f, int i) {
        mo9324m0(f);
        mo9323l0(ColorStateList.valueOf(i));
    }

    /* renamed from: k0 */
    public void mo9321k0(float f, ColorStateList colorStateList) {
        mo9324m0(f);
        mo9323l0(colorStateList);
    }

    /* renamed from: l */
    public int mo9322l(int i) {
        float mo9295L = mo9295L() + mo9335z();
        C2562a c2562a = this.f11852c.f11878b;
        return c2562a != null ? c2562a.mo9236c(i, mo9295L) : i;
    }

    /* renamed from: l0 */
    public void mo9323l0(ColorStateList colorStateList) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11881e != colorStateList) {
            c2591c.f11881e = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: m0 */
    public void mo9324m0(float f) {
        this.f11852c.f11888l = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f11852c = new C2591c(this.f11852c);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f11856g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C4853k.AbstractC4855b
    public boolean onStateChange(int[] iArr) {
        boolean z = m12843n0(iArr) || m12845o0();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    /* renamed from: p */
    public void mo9326p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m12847q(canvas, paint, path, this.f11852c.f11877a, rectF);
    }

    /* renamed from: s */
    public float mo9327s() {
        return this.f11852c.f11877a.mo9345j().mo9276a(mo9331u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11889m != i) {
            c2591c.f11889m = i;
            m12828Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11852c.f11879c = colorFilter;
        m12828Q();
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2612p
    public void setShapeAppearanceModel(C2596m c2596m) {
        this.f11852c.f11877a = c2596m;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintList(ColorStateList colorStateList) {
        this.f11852c.f11883g = colorStateList;
        m12845o0();
        m12828Q();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintMode(PorterDuff.Mode mode) {
        C2591c c2591c = this.f11852c;
        if (c2591c.f11884h != mode) {
            c2591c.f11884h = mode;
            m12845o0();
            m12828Q();
        }
    }

    /* renamed from: t */
    public float mo9330t() {
        return this.f11852c.f11877a.mo9347l().mo9276a(mo9331u());
    }

    /* renamed from: u */
    public RectF mo9331u() {
        this.f11860k.set(getBounds());
        return this.f11860k;
    }

    /* renamed from: w */
    public float mo9332w() {
        return this.f11852c.f11891o;
    }

    /* renamed from: x */
    public ColorStateList mo9333x() {
        return this.f11852c.f11880d;
    }

    /* renamed from: y */
    public float mo9334y() {
        return this.f11852c.f11887k;
    }

    /* renamed from: z */
    public float mo9335z() {
        return this.f11852c.f11890n;
    }
}
