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
import androidx.core.graphics.drawable.AbstractC0486b;
import java.util.BitSet;
import p006b.p028g.p037k.C1076c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p174s.C2580a;
import p063c.p118i.p119a.p166b.p179x.C2597a;
import p063c.p118i.p119a.p166b.p180y.C2614m;
import p063c.p118i.p119a.p166b.p180y.C2618n;
import p063c.p118i.p119a.p166b.p180y.C2622o;

/* renamed from: c.i.a.b.y.h */
/* loaded from: classes.dex */
public class C2606h extends Drawable implements AbstractC0486b, AbstractC2630p {

    /* renamed from: a */
    private static final String f11856a = C2606h.class.getSimpleName();

    /* renamed from: b */
    private static final Paint f11857b = new Paint(1);

    /* renamed from: c */
    private C2609c f11858c;

    /* renamed from: d */
    private final C2622o.AbstractC2629g[] f11859d;

    /* renamed from: e */
    private final C2622o.AbstractC2629g[] f11860e;

    /* renamed from: f */
    private final BitSet f11861f;

    /* renamed from: g */
    private boolean f11862g;

    /* renamed from: h */
    private final Matrix f11863h;

    /* renamed from: i */
    private final Path f11864i;

    /* renamed from: j */
    private final Path f11865j;

    /* renamed from: k */
    private final RectF f11866k;

    /* renamed from: l */
    private final RectF f11867l;

    /* renamed from: m */
    private final Region f11868m;

    /* renamed from: n */
    private final Region f11869n;

    /* renamed from: o */
    private C2614m f11870o;

    /* renamed from: p */
    private final Paint f11871p;

    /* renamed from: q */
    private final Paint f11872q;

    /* renamed from: r */
    private final C2597a f11873r;

    /* renamed from: s */
    private final C2618n.AbstractC2620b f11874s;

    /* renamed from: t */
    private final C2618n f11875t;

    /* renamed from: u */
    private PorterDuffColorFilter f11876u;

    /* renamed from: v */
    private PorterDuffColorFilter f11877v;

    /* renamed from: w */
    private final RectF f11878w;

    /* renamed from: x */
    private boolean f11879x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.y.h$a */
    /* loaded from: classes.dex */
    public class C2607a implements C2618n.AbstractC2620b {
        C2607a() {
            C2606h.this = r1;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2618n.AbstractC2620b
        /* renamed from: a */
        public void mo16459a(C2622o c2622o, Matrix matrix, int i) {
            C2606h.this.f11861f.set(i, c2622o.m16453e());
            C2606h.this.f11859d[i] = c2622o.m16452f(matrix);
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2618n.AbstractC2620b
        /* renamed from: b */
        public void mo16458b(C2622o c2622o, Matrix matrix, int i) {
            C2606h.this.f11861f.set(i + 4, c2622o.m16453e());
            C2606h.this.f11860e[i] = c2622o.m16452f(matrix);
        }
    }

    /* renamed from: c.i.a.b.y.h$b */
    /* loaded from: classes.dex */
    public class C2608b implements C2614m.AbstractC2617c {

        /* renamed from: a */
        final /* synthetic */ float f11881a;

        C2608b(float f) {
            C2606h.this = r1;
            this.f11881a = f;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2614m.AbstractC2617c
        /* renamed from: a */
        public AbstractC2601c mo16474a(AbstractC2601c abstractC2601c) {
            return abstractC2601c instanceof C2612k ? abstractC2601c : new C2600b(this.f11881a, abstractC2601c);
        }
    }

    /* renamed from: c.i.a.b.y.h$c */
    /* loaded from: classes.dex */
    public static final class C2609c extends Drawable.ConstantState {

        /* renamed from: a */
        public C2614m f11883a;

        /* renamed from: b */
        public C2580a f11884b;

        /* renamed from: c */
        public ColorFilter f11885c;

        /* renamed from: d */
        public ColorStateList f11886d;

        /* renamed from: e */
        public ColorStateList f11887e;

        /* renamed from: f */
        public ColorStateList f11888f;

        /* renamed from: g */
        public ColorStateList f11889g;

        /* renamed from: h */
        public PorterDuff.Mode f11890h;

        /* renamed from: i */
        public Rect f11891i;

        /* renamed from: j */
        public float f11892j;

        /* renamed from: k */
        public float f11893k;

        /* renamed from: l */
        public float f11894l;

        /* renamed from: m */
        public int f11895m;

        /* renamed from: n */
        public float f11896n;

        /* renamed from: o */
        public float f11897o;

        /* renamed from: p */
        public float f11898p;

        /* renamed from: q */
        public int f11899q;

        /* renamed from: r */
        public int f11900r;

        /* renamed from: s */
        public int f11901s;

        /* renamed from: t */
        public int f11902t;

        /* renamed from: u */
        public boolean f11903u;

        /* renamed from: v */
        public Paint.Style f11904v;

        public C2609c(C2609c c2609c) {
            this.f11886d = null;
            this.f11887e = null;
            this.f11888f = null;
            this.f11889g = null;
            this.f11890h = PorterDuff.Mode.SRC_IN;
            this.f11891i = null;
            this.f11892j = 1.0f;
            this.f11893k = 1.0f;
            this.f11895m = 255;
            this.f11896n = 0.0f;
            this.f11897o = 0.0f;
            this.f11898p = 0.0f;
            this.f11899q = 0;
            this.f11900r = 0;
            this.f11901s = 0;
            this.f11902t = 0;
            this.f11903u = false;
            this.f11904v = Paint.Style.FILL_AND_STROKE;
            this.f11883a = c2609c.f11883a;
            this.f11884b = c2609c.f11884b;
            this.f11894l = c2609c.f11894l;
            this.f11885c = c2609c.f11885c;
            this.f11886d = c2609c.f11886d;
            this.f11887e = c2609c.f11887e;
            this.f11890h = c2609c.f11890h;
            this.f11889g = c2609c.f11889g;
            this.f11895m = c2609c.f11895m;
            this.f11892j = c2609c.f11892j;
            this.f11901s = c2609c.f11901s;
            this.f11899q = c2609c.f11899q;
            this.f11903u = c2609c.f11903u;
            this.f11893k = c2609c.f11893k;
            this.f11896n = c2609c.f11896n;
            this.f11897o = c2609c.f11897o;
            this.f11898p = c2609c.f11898p;
            this.f11900r = c2609c.f11900r;
            this.f11902t = c2609c.f11902t;
            this.f11888f = c2609c.f11888f;
            this.f11904v = c2609c.f11904v;
            if (c2609c.f11891i != null) {
                this.f11891i = new Rect(c2609c.f11891i);
            }
        }

        public C2609c(C2614m c2614m, C2580a c2580a) {
            this.f11886d = null;
            this.f11887e = null;
            this.f11888f = null;
            this.f11889g = null;
            this.f11890h = PorterDuff.Mode.SRC_IN;
            this.f11891i = null;
            this.f11892j = 1.0f;
            this.f11893k = 1.0f;
            this.f11895m = 255;
            this.f11896n = 0.0f;
            this.f11897o = 0.0f;
            this.f11898p = 0.0f;
            this.f11899q = 0;
            this.f11900r = 0;
            this.f11901s = 0;
            this.f11902t = 0;
            this.f11903u = false;
            this.f11904v = Paint.Style.FILL_AND_STROKE;
            this.f11883a = c2614m;
            this.f11884b = c2580a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C2606h c2606h = new C2606h(this, null);
            c2606h.f11862g = true;
            return c2606h;
        }
    }

    public C2606h() {
        this(new C2614m());
    }

    public C2606h(Context context, AttributeSet attributeSet, int i, int i2) {
        this(C2614m.m16531e(context, attributeSet, i, i2).m16488m());
    }

    private C2606h(C2609c c2609c) {
        this.f11859d = new C2622o.AbstractC2629g[4];
        this.f11860e = new C2622o.AbstractC2629g[4];
        this.f11861f = new BitSet(8);
        this.f11863h = new Matrix();
        this.f11864i = new Path();
        this.f11865j = new Path();
        this.f11866k = new RectF();
        this.f11867l = new RectF();
        this.f11868m = new Region();
        this.f11869n = new Region();
        Paint paint = new Paint(1);
        this.f11871p = paint;
        Paint paint2 = new Paint(1);
        this.f11872q = paint2;
        this.f11873r = new C2597a();
        this.f11875t = Looper.getMainLooper().getThread() == Thread.currentThread() ? C2618n.m16463k() : new C2618n();
        this.f11878w = new RectF();
        this.f11879x = true;
        this.f11858c = c2609c;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f11857b;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        m16557o0();
        m16559n0(getState());
        this.f11874s = new C2607a();
    }

    /* synthetic */ C2606h(C2609c c2609c, C2607a c2607a) {
        this(c2609c);
    }

    public C2606h(C2614m c2614m) {
        this(new C2609c(c2614m, null));
    }

    /* renamed from: F */
    private float m16606F() {
        if (m16597O()) {
            return this.f11872q.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: M */
    private boolean m16599M() {
        C2609c c2609c = this.f11858c;
        int i = c2609c.f11899q;
        return i != 1 && c2609c.f11900r > 0 && (i == 2 || m16589W());
    }

    /* renamed from: N */
    private boolean m16598N() {
        Paint.Style style = this.f11858c.f11904v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* renamed from: O */
    private boolean m16597O() {
        Paint.Style style = this.f11858c.f11904v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f11872q.getStrokeWidth() > 0.0f;
    }

    /* renamed from: Q */
    private void m16595Q() {
        super.invalidateSelf();
    }

    /* renamed from: T */
    private void m16592T(Canvas canvas) {
        if (!m16599M()) {
            return;
        }
        canvas.save();
        m16590V(canvas);
        if (!this.f11879x) {
            m16560n(canvas);
        } else {
            int width = (int) (this.f11878w.width() - getBounds().width());
            int height = (int) (this.f11878w.height() - getBounds().height());
            if (width < 0 || height < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.f11878w.width()) + (this.f11858c.f11900r * 2) + width, ((int) this.f11878w.height()) + (this.f11858c.f11900r * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f = (getBounds().left - this.f11858c.f11900r) - width;
            float f2 = (getBounds().top - this.f11858c.f11900r) - height;
            canvas2.translate(-f, -f2);
            m16560n(canvas2);
            canvas.drawBitmap(createBitmap, f, f2, (Paint) null);
            createBitmap.recycle();
        }
        canvas.restore();
    }

    /* renamed from: U */
    private static int m16591U(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    /* renamed from: V */
    private void m16590V(Canvas canvas) {
        int m16611A = m16611A();
        int m16610B = m16610B();
        if (Build.VERSION.SDK_INT < 21 && this.f11879x) {
            Rect clipBounds = canvas.getClipBounds();
            int i = this.f11858c.f11900r;
            clipBounds.inset(-i, -i);
            clipBounds.offset(m16611A, m16610B);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(m16611A, m16610B);
    }

    /* renamed from: f */
    private PorterDuffColorFilter m16576f(Paint paint, boolean z) {
        int color;
        int m16564l;
        if (!z || (m16564l = m16564l((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(m16564l, PorterDuff.Mode.SRC_IN);
    }

    /* renamed from: g */
    private void m16574g(RectF rectF, Path path) {
        m16572h(rectF, path);
        if (this.f11858c.f11892j != 1.0f) {
            this.f11863h.reset();
            Matrix matrix = this.f11863h;
            float f = this.f11858c.f11892j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f11863h);
        }
        path.computeBounds(this.f11878w, true);
    }

    /* renamed from: i */
    private void m16570i() {
        C2614m m16511y = m16608D().m16511y(new C2608b(-m16606F()));
        this.f11870o = m16511y;
        this.f11875t.m16470d(m16511y, this.f11858c.f11893k, m16549v(), this.f11865j);
    }

    /* renamed from: j */
    private PorterDuffColorFilter m16568j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = m16564l(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* renamed from: k */
    private PorterDuffColorFilter m16566k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? m16576f(paint, z) : m16568j(colorStateList, mode, z);
    }

    /* renamed from: m */
    public static C2606h m16562m(Context context, float f) {
        int m16676c = C2577a.m16676c(context, C2549b.f10913s, C2606h.class.getSimpleName());
        C2606h c2606h = new C2606h();
        c2606h.m16596P(context);
        c2606h.m16585a0(ColorStateList.valueOf(m16676c));
        c2606h.m16586Z(f);
        return c2606h;
    }

    /* renamed from: n */
    private void m16560n(Canvas canvas) {
        if (this.f11861f.cardinality() > 0) {
            Log.w(f11856a, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f11858c.f11901s != 0) {
            canvas.drawPath(this.f11864i, this.f11873r.m16614c());
        }
        for (int i = 0; i < 4; i++) {
            this.f11859d[i].m16409b(this.f11873r, this.f11858c.f11900r, canvas);
            this.f11860e[i].m16409b(this.f11873r, this.f11858c.f11900r, canvas);
        }
        if (this.f11879x) {
            int m16611A = m16611A();
            int m16610B = m16610B();
            canvas.translate(-m16611A, -m16610B);
            canvas.drawPath(this.f11864i, f11857b);
            canvas.translate(m16611A, m16610B);
        }
    }

    /* renamed from: n0 */
    private boolean m16559n0(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f11858c.f11886d == null || color2 == (colorForState2 = this.f11858c.f11886d.getColorForState(iArr, (color2 = this.f11871p.getColor())))) {
            z = false;
        } else {
            this.f11871p.setColor(colorForState2);
            z = true;
        }
        if (this.f11858c.f11887e == null || color == (colorForState = this.f11858c.f11887e.getColorForState(iArr, (color = this.f11872q.getColor())))) {
            return z;
        }
        this.f11872q.setColor(colorForState);
        return true;
    }

    /* renamed from: o */
    private void m16558o(Canvas canvas) {
        m16554q(canvas, this.f11871p, this.f11864i, this.f11858c.f11883a, m16550u());
    }

    /* renamed from: o0 */
    private boolean m16557o0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f11876u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f11877v;
        C2609c c2609c = this.f11858c;
        this.f11876u = m16566k(c2609c.f11889g, c2609c.f11890h, this.f11871p, true);
        C2609c c2609c2 = this.f11858c;
        this.f11877v = m16566k(c2609c2.f11888f, c2609c2.f11890h, this.f11872q, false);
        C2609c c2609c3 = this.f11858c;
        if (c2609c3.f11903u) {
            this.f11873r.m16613d(c2609c3.f11889g.getColorForState(getState(), 0));
        }
        return !C1076c.m21856a(porterDuffColorFilter, this.f11876u) || !C1076c.m21856a(porterDuffColorFilter2, this.f11877v);
    }

    /* renamed from: p0 */
    private void m16555p0() {
        float m16600L = m16600L();
        this.f11858c.f11900r = (int) Math.ceil(0.75f * m16600L);
        this.f11858c.f11901s = (int) Math.ceil(m16600L * 0.25f);
        m16557o0();
        m16595Q();
    }

    /* renamed from: q */
    private void m16554q(Canvas canvas, Paint paint, Path path, C2614m c2614m, RectF rectF) {
        if (!c2614m.m16515u(rectF)) {
            canvas.drawPath(path, paint);
            return;
        }
        float mo16537a = c2614m.m16516t().mo16537a(rectF) * this.f11858c.f11893k;
        canvas.drawRoundRect(rectF, mo16537a, mo16537a, paint);
    }

    /* renamed from: r */
    private void m16553r(Canvas canvas) {
        m16554q(canvas, this.f11872q, this.f11865j, this.f11870o, m16549v());
    }

    /* renamed from: v */
    private RectF m16549v() {
        this.f11867l.set(m16550u());
        float m16606F = m16606F();
        this.f11867l.inset(m16606F, m16606F);
        return this.f11867l;
    }

    /* renamed from: A */
    public int m16611A() {
        C2609c c2609c = this.f11858c;
        return (int) (c2609c.f11901s * Math.sin(Math.toRadians(c2609c.f11902t)));
    }

    /* renamed from: B */
    public int m16610B() {
        C2609c c2609c = this.f11858c;
        return (int) (c2609c.f11901s * Math.cos(Math.toRadians(c2609c.f11902t)));
    }

    /* renamed from: C */
    public int m16609C() {
        return this.f11858c.f11900r;
    }

    /* renamed from: D */
    public C2614m m16608D() {
        return this.f11858c.f11883a;
    }

    /* renamed from: E */
    public ColorStateList m16607E() {
        return this.f11858c.f11887e;
    }

    /* renamed from: G */
    public float m16605G() {
        return this.f11858c.f11894l;
    }

    /* renamed from: H */
    public ColorStateList m16604H() {
        return this.f11858c.f11889g;
    }

    /* renamed from: I */
    public float m16603I() {
        return this.f11858c.f11883a.m16518r().mo16537a(m16550u());
    }

    /* renamed from: J */
    public float m16602J() {
        return this.f11858c.f11883a.m16516t().mo16537a(m16550u());
    }

    /* renamed from: K */
    public float m16601K() {
        return this.f11858c.f11898p;
    }

    /* renamed from: L */
    public float m16600L() {
        return m16548w() + m16601K();
    }

    /* renamed from: P */
    public void m16596P(Context context) {
        this.f11858c.f11884b = new C2580a(context);
        m16555p0();
    }

    /* renamed from: R */
    public boolean m16594R() {
        C2580a c2580a = this.f11858c.f11884b;
        return c2580a != null && c2580a.m16665d();
    }

    /* renamed from: S */
    public boolean m16593S() {
        return this.f11858c.f11883a.m16515u(m16550u());
    }

    /* renamed from: W */
    public boolean m16589W() {
        int i = Build.VERSION.SDK_INT;
        return i < 21 || (!m16593S() && !this.f11864i.isConvex() && i < 29);
    }

    /* renamed from: X */
    public void m16588X(float f) {
        setShapeAppearanceModel(this.f11858c.f11883a.m16513w(f));
    }

    /* renamed from: Y */
    public void m16587Y(AbstractC2601c abstractC2601c) {
        setShapeAppearanceModel(this.f11858c.f11883a.m16512x(abstractC2601c));
    }

    /* renamed from: Z */
    public void m16586Z(float f) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11897o != f) {
            c2609c.f11897o = f;
            m16555p0();
        }
    }

    /* renamed from: a0 */
    public void m16585a0(ColorStateList colorStateList) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11886d != colorStateList) {
            c2609c.f11886d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: b0 */
    public void m16583b0(float f) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11893k != f) {
            c2609c.f11893k = f;
            this.f11862g = true;
            invalidateSelf();
        }
    }

    /* renamed from: c0 */
    public void m16581c0(int i, int i2, int i3, int i4) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11891i == null) {
            c2609c.f11891i = new Rect();
        }
        this.f11858c.f11891i.set(i, i2, i3, i4);
        invalidateSelf();
    }

    /* renamed from: d0 */
    public void m16579d0(Paint.Style style) {
        this.f11858c.f11904v = style;
        m16595Q();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f11871p.setColorFilter(this.f11876u);
        int alpha = this.f11871p.getAlpha();
        this.f11871p.setAlpha(m16591U(alpha, this.f11858c.f11895m));
        this.f11872q.setColorFilter(this.f11877v);
        this.f11872q.setStrokeWidth(this.f11858c.f11894l);
        int alpha2 = this.f11872q.getAlpha();
        this.f11872q.setAlpha(m16591U(alpha2, this.f11858c.f11895m));
        if (this.f11862g) {
            m16570i();
            m16574g(m16550u(), this.f11864i);
            this.f11862g = false;
        }
        m16592T(canvas);
        if (m16598N()) {
            m16558o(canvas);
        }
        if (m16597O()) {
            m16553r(canvas);
        }
        this.f11871p.setAlpha(alpha);
        this.f11872q.setAlpha(alpha2);
    }

    /* renamed from: e0 */
    public void m16577e0(float f) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11896n != f) {
            c2609c.f11896n = f;
            m16555p0();
        }
    }

    /* renamed from: f0 */
    public void m16575f0(boolean z) {
        this.f11879x = z;
    }

    /* renamed from: g0 */
    public void m16573g0(int i) {
        this.f11873r.m16613d(i);
        this.f11858c.f11903u = false;
        m16595Q();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f11858c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f11858c.f11899q == 2) {
            return;
        }
        if (m16593S()) {
            outline.setRoundRect(getBounds(), m16603I() * this.f11858c.f11893k);
            return;
        }
        m16574g(m16550u(), this.f11864i);
        if (!this.f11864i.isConvex() && Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            outline.setConvexPath(this.f11864i);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f11858c.f11891i;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f11868m.set(getBounds());
        m16574g(m16550u(), this.f11864i);
        this.f11869n.setPath(this.f11864i, this.f11868m);
        this.f11868m.op(this.f11869n, Region.Op.DIFFERENCE);
        return this.f11868m;
    }

    /* renamed from: h */
    public final void m16572h(RectF rectF, Path path) {
        C2618n c2618n = this.f11875t;
        C2609c c2609c = this.f11858c;
        c2618n.m16469e(c2609c.f11883a, c2609c.f11893k, rectF, this.f11874s, path);
    }

    /* renamed from: h0 */
    public void m16571h0(int i) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11902t != i) {
            c2609c.f11902t = i;
            m16595Q();
        }
    }

    /* renamed from: i0 */
    public void m16569i0(int i) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11899q != i) {
            c2609c.f11899q = i;
            m16595Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f11862g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f11858c.f11889g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f11858c.f11888f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f11858c.f11887e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f11858c.f11886d) != null && colorStateList4.isStateful())));
    }

    /* renamed from: j0 */
    public void m16567j0(float f, int i) {
        m16561m0(f);
        m16563l0(ColorStateList.valueOf(i));
    }

    /* renamed from: k0 */
    public void m16565k0(float f, ColorStateList colorStateList) {
        m16561m0(f);
        m16563l0(colorStateList);
    }

    /* renamed from: l */
    public int m16564l(int i) {
        float m16600L = m16600L() + m16545z();
        C2580a c2580a = this.f11858c.f11884b;
        return c2580a != null ? c2580a.m16666c(i, m16600L) : i;
    }

    /* renamed from: l0 */
    public void m16563l0(ColorStateList colorStateList) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11887e != colorStateList) {
            c2609c.f11887e = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: m0 */
    public void m16561m0(float f) {
        this.f11858c.f11894l = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f11858c = new C2609c(this.f11858c);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f11862g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C4877k.AbstractC4879b
    public boolean onStateChange(int[] iArr) {
        boolean z = m16559n0(iArr) || m16557o0();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    /* renamed from: p */
    public void m16556p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m16554q(canvas, paint, path, this.f11858c.f11883a, rectF);
    }

    /* renamed from: s */
    public float m16552s() {
        return this.f11858c.f11883a.m16526j().mo16537a(m16550u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11895m != i) {
            c2609c.f11895m = i;
            m16595Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11858c.f11885c = colorFilter;
        m16595Q();
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2630p
    public void setShapeAppearanceModel(C2614m c2614m) {
        this.f11858c.f11883a = c2614m;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        this.f11858c.f11889g = colorStateList;
        m16557o0();
        m16595Q();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        C2609c c2609c = this.f11858c;
        if (c2609c.f11890h != mode) {
            c2609c.f11890h = mode;
            m16557o0();
            m16595Q();
        }
    }

    /* renamed from: t */
    public float m16551t() {
        return this.f11858c.f11883a.m16524l().mo16537a(m16550u());
    }

    /* renamed from: u */
    public RectF m16550u() {
        this.f11866k.set(getBounds());
        return this.f11866k;
    }

    /* renamed from: w */
    public float m16548w() {
        return this.f11858c.f11897o;
    }

    /* renamed from: x */
    public ColorStateList m16547x() {
        return this.f11858c.f11886d;
    }

    /* renamed from: y */
    public float m16546y() {
        return this.f11858c.f11893k;
    }

    /* renamed from: z */
    public float m16545z() {
        return this.f11858c.f11896n;
    }
}
