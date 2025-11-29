package p063c.p120j.p121a.p168b.p182y;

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
import p006b.p028g.p037k.C1084c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p176s.C2604a;
import p063c.p120j.p121a.p168b.p181x.C2621a;
import p063c.p120j.p121a.p168b.p182y.C2638m;
import p063c.p120j.p121a.p168b.p182y.C2642n;
import p063c.p120j.p121a.p168b.p182y.C2646o;

/* renamed from: c.j.a.b.y.h */
/* loaded from: classes.dex */
public class C2630h extends Drawable implements AbstractC0486b, AbstractC2654p {

    /* renamed from: a */
    private static final String f11884a = C2630h.class.getSimpleName();

    /* renamed from: b */
    private static final Paint f11885b = new Paint(1);

    /* renamed from: c */
    private C2633c f11886c;

    /* renamed from: d */
    private final C2646o.AbstractC2653g[] f11887d;

    /* renamed from: e */
    private final C2646o.AbstractC2653g[] f11888e;

    /* renamed from: f */
    private final BitSet f11889f;

    /* renamed from: g */
    private boolean f11890g;

    /* renamed from: h */
    private final Matrix f11891h;

    /* renamed from: i */
    private final Path f11892i;

    /* renamed from: j */
    private final Path f11893j;

    /* renamed from: k */
    private final RectF f11894k;

    /* renamed from: l */
    private final RectF f11895l;

    /* renamed from: m */
    private final Region f11896m;

    /* renamed from: n */
    private final Region f11897n;

    /* renamed from: o */
    private C2638m f11898o;

    /* renamed from: p */
    private final Paint f11899p;

    /* renamed from: q */
    private final Paint f11900q;

    /* renamed from: r */
    private final C2621a f11901r;

    /* renamed from: s */
    private final C2642n.AbstractC2644b f11902s;

    /* renamed from: t */
    private final C2642n f11903t;

    /* renamed from: u */
    private PorterDuffColorFilter f11904u;

    /* renamed from: v */
    private PorterDuffColorFilter f11905v;

    /* renamed from: w */
    private final RectF f11906w;

    /* renamed from: x */
    private boolean f11907x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.b.y.h$a */
    /* loaded from: classes.dex */
    public class C2631a implements C2642n.AbstractC2644b {
        C2631a() {
            C2630h.this = r1;
        }

        @Override // p063c.p120j.p121a.p168b.p182y.C2642n.AbstractC2644b
        /* renamed from: a */
        public void mo17466a(C2646o c2646o, Matrix matrix, int i) {
            C2630h.this.f11889f.set(i, c2646o.m17460e());
            C2630h.this.f11887d[i] = c2646o.m17459f(matrix);
        }

        @Override // p063c.p120j.p121a.p168b.p182y.C2642n.AbstractC2644b
        /* renamed from: b */
        public void mo17465b(C2646o c2646o, Matrix matrix, int i) {
            C2630h.this.f11889f.set(i + 4, c2646o.m17460e());
            C2630h.this.f11888e[i] = c2646o.m17459f(matrix);
        }
    }

    /* renamed from: c.j.a.b.y.h$b */
    /* loaded from: classes.dex */
    public class C2632b implements C2638m.AbstractC2641c {

        /* renamed from: a */
        final /* synthetic */ float f11909a;

        C2632b(float f) {
            C2630h.this = r1;
            this.f11909a = f;
        }

        @Override // p063c.p120j.p121a.p168b.p182y.C2638m.AbstractC2641c
        /* renamed from: a */
        public AbstractC2625c mo17481a(AbstractC2625c abstractC2625c) {
            return abstractC2625c instanceof C2636k ? abstractC2625c : new C2624b(this.f11909a, abstractC2625c);
        }
    }

    /* renamed from: c.j.a.b.y.h$c */
    /* loaded from: classes.dex */
    public static final class C2633c extends Drawable.ConstantState {

        /* renamed from: a */
        public C2638m f11911a;

        /* renamed from: b */
        public C2604a f11912b;

        /* renamed from: c */
        public ColorFilter f11913c;

        /* renamed from: d */
        public ColorStateList f11914d;

        /* renamed from: e */
        public ColorStateList f11915e;

        /* renamed from: f */
        public ColorStateList f11916f;

        /* renamed from: g */
        public ColorStateList f11917g;

        /* renamed from: h */
        public PorterDuff.Mode f11918h;

        /* renamed from: i */
        public Rect f11919i;

        /* renamed from: j */
        public float f11920j;

        /* renamed from: k */
        public float f11921k;

        /* renamed from: l */
        public float f11922l;

        /* renamed from: m */
        public int f11923m;

        /* renamed from: n */
        public float f11924n;

        /* renamed from: o */
        public float f11925o;

        /* renamed from: p */
        public float f11926p;

        /* renamed from: q */
        public int f11927q;

        /* renamed from: r */
        public int f11928r;

        /* renamed from: s */
        public int f11929s;

        /* renamed from: t */
        public int f11930t;

        /* renamed from: u */
        public boolean f11931u;

        /* renamed from: v */
        public Paint.Style f11932v;

        public C2633c(C2633c c2633c) {
            this.f11914d = null;
            this.f11915e = null;
            this.f11916f = null;
            this.f11917g = null;
            this.f11918h = PorterDuff.Mode.SRC_IN;
            this.f11919i = null;
            this.f11920j = 1.0f;
            this.f11921k = 1.0f;
            this.f11923m = 255;
            this.f11924n = 0.0f;
            this.f11925o = 0.0f;
            this.f11926p = 0.0f;
            this.f11927q = 0;
            this.f11928r = 0;
            this.f11929s = 0;
            this.f11930t = 0;
            this.f11931u = false;
            this.f11932v = Paint.Style.FILL_AND_STROKE;
            this.f11911a = c2633c.f11911a;
            this.f11912b = c2633c.f11912b;
            this.f11922l = c2633c.f11922l;
            this.f11913c = c2633c.f11913c;
            this.f11914d = c2633c.f11914d;
            this.f11915e = c2633c.f11915e;
            this.f11918h = c2633c.f11918h;
            this.f11917g = c2633c.f11917g;
            this.f11923m = c2633c.f11923m;
            this.f11920j = c2633c.f11920j;
            this.f11929s = c2633c.f11929s;
            this.f11927q = c2633c.f11927q;
            this.f11931u = c2633c.f11931u;
            this.f11921k = c2633c.f11921k;
            this.f11924n = c2633c.f11924n;
            this.f11925o = c2633c.f11925o;
            this.f11926p = c2633c.f11926p;
            this.f11928r = c2633c.f11928r;
            this.f11930t = c2633c.f11930t;
            this.f11916f = c2633c.f11916f;
            this.f11932v = c2633c.f11932v;
            if (c2633c.f11919i != null) {
                this.f11919i = new Rect(c2633c.f11919i);
            }
        }

        public C2633c(C2638m c2638m, C2604a c2604a) {
            this.f11914d = null;
            this.f11915e = null;
            this.f11916f = null;
            this.f11917g = null;
            this.f11918h = PorterDuff.Mode.SRC_IN;
            this.f11919i = null;
            this.f11920j = 1.0f;
            this.f11921k = 1.0f;
            this.f11923m = 255;
            this.f11924n = 0.0f;
            this.f11925o = 0.0f;
            this.f11926p = 0.0f;
            this.f11927q = 0;
            this.f11928r = 0;
            this.f11929s = 0;
            this.f11930t = 0;
            this.f11931u = false;
            this.f11932v = Paint.Style.FILL_AND_STROKE;
            this.f11911a = c2638m;
            this.f11912b = c2604a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C2630h c2630h = new C2630h(this, null);
            c2630h.f11890g = true;
            return c2630h;
        }
    }

    public C2630h() {
        this(new C2638m());
    }

    public C2630h(Context context, AttributeSet attributeSet, int i, int i2) {
        this(C2638m.m17538e(context, attributeSet, i, i2).m17495m());
    }

    private C2630h(C2633c c2633c) {
        this.f11887d = new C2646o.AbstractC2653g[4];
        this.f11888e = new C2646o.AbstractC2653g[4];
        this.f11889f = new BitSet(8);
        this.f11891h = new Matrix();
        this.f11892i = new Path();
        this.f11893j = new Path();
        this.f11894k = new RectF();
        this.f11895l = new RectF();
        this.f11896m = new Region();
        this.f11897n = new Region();
        Paint paint = new Paint(1);
        this.f11899p = paint;
        Paint paint2 = new Paint(1);
        this.f11900q = paint2;
        this.f11901r = new C2621a();
        this.f11903t = Looper.getMainLooper().getThread() == Thread.currentThread() ? C2642n.m17470k() : new C2642n();
        this.f11906w = new RectF();
        this.f11907x = true;
        this.f11886c = c2633c;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f11885b;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        m17564o0();
        m17566n0(getState());
        this.f11902s = new C2631a();
    }

    /* synthetic */ C2630h(C2633c c2633c, C2631a c2631a) {
        this(c2633c);
    }

    public C2630h(C2638m c2638m) {
        this(new C2633c(c2638m, null));
    }

    /* renamed from: F */
    private float m17613F() {
        if (m17604O()) {
            return this.f11900q.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: M */
    private boolean m17606M() {
        C2633c c2633c = this.f11886c;
        int i = c2633c.f11927q;
        return i != 1 && c2633c.f11928r > 0 && (i == 2 || m17596W());
    }

    /* renamed from: N */
    private boolean m17605N() {
        Paint.Style style = this.f11886c.f11932v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* renamed from: O */
    private boolean m17604O() {
        Paint.Style style = this.f11886c.f11932v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f11900q.getStrokeWidth() > 0.0f;
    }

    /* renamed from: Q */
    private void m17602Q() {
        super.invalidateSelf();
    }

    /* renamed from: T */
    private void m17599T(Canvas canvas) {
        if (!m17606M()) {
            return;
        }
        canvas.save();
        m17597V(canvas);
        if (!this.f11907x) {
            m17567n(canvas);
        } else {
            int width = (int) (this.f11906w.width() - getBounds().width());
            int height = (int) (this.f11906w.height() - getBounds().height());
            if (width < 0 || height < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.f11906w.width()) + (this.f11886c.f11928r * 2) + width, ((int) this.f11906w.height()) + (this.f11886c.f11928r * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f = (getBounds().left - this.f11886c.f11928r) - width;
            float f2 = (getBounds().top - this.f11886c.f11928r) - height;
            canvas2.translate(-f, -f2);
            m17567n(canvas2);
            canvas.drawBitmap(createBitmap, f, f2, (Paint) null);
            createBitmap.recycle();
        }
        canvas.restore();
    }

    /* renamed from: U */
    private static int m17598U(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    /* renamed from: V */
    private void m17597V(Canvas canvas) {
        int m17618A = m17618A();
        int m17617B = m17617B();
        if (Build.VERSION.SDK_INT < 21 && this.f11907x) {
            Rect clipBounds = canvas.getClipBounds();
            int i = this.f11886c.f11928r;
            clipBounds.inset(-i, -i);
            clipBounds.offset(m17618A, m17617B);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(m17618A, m17617B);
    }

    /* renamed from: f */
    private PorterDuffColorFilter m17583f(Paint paint, boolean z) {
        int color;
        int m17571l;
        if (!z || (m17571l = m17571l((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(m17571l, PorterDuff.Mode.SRC_IN);
    }

    /* renamed from: g */
    private void m17581g(RectF rectF, Path path) {
        m17579h(rectF, path);
        if (this.f11886c.f11920j != 1.0f) {
            this.f11891h.reset();
            Matrix matrix = this.f11891h;
            float f = this.f11886c.f11920j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f11891h);
        }
        path.computeBounds(this.f11906w, true);
    }

    /* renamed from: i */
    private void m17577i() {
        C2638m m17518y = m17615D().m17518y(new C2632b(-m17613F()));
        this.f11898o = m17518y;
        this.f11903t.m17477d(m17518y, this.f11886c.f11921k, m17556v(), this.f11893j);
    }

    /* renamed from: j */
    private PorterDuffColorFilter m17575j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = m17571l(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* renamed from: k */
    private PorterDuffColorFilter m17573k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? m17583f(paint, z) : m17575j(colorStateList, mode, z);
    }

    /* renamed from: m */
    public static C2630h m17569m(Context context, float f) {
        int m17683c = C2601a.m17683c(context, C2573b.f10941s, C2630h.class.getSimpleName());
        C2630h c2630h = new C2630h();
        c2630h.m17603P(context);
        c2630h.m17592a0(ColorStateList.valueOf(m17683c));
        c2630h.m17593Z(f);
        return c2630h;
    }

    /* renamed from: n */
    private void m17567n(Canvas canvas) {
        if (this.f11889f.cardinality() > 0) {
            Log.w(f11884a, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f11886c.f11929s != 0) {
            canvas.drawPath(this.f11892i, this.f11901r.m17621c());
        }
        for (int i = 0; i < 4; i++) {
            this.f11887d[i].m17416b(this.f11901r, this.f11886c.f11928r, canvas);
            this.f11888e[i].m17416b(this.f11901r, this.f11886c.f11928r, canvas);
        }
        if (this.f11907x) {
            int m17618A = m17618A();
            int m17617B = m17617B();
            canvas.translate(-m17618A, -m17617B);
            canvas.drawPath(this.f11892i, f11885b);
            canvas.translate(m17618A, m17617B);
        }
    }

    /* renamed from: n0 */
    private boolean m17566n0(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f11886c.f11914d == null || color2 == (colorForState2 = this.f11886c.f11914d.getColorForState(iArr, (color2 = this.f11899p.getColor())))) {
            z = false;
        } else {
            this.f11899p.setColor(colorForState2);
            z = true;
        }
        if (this.f11886c.f11915e == null || color == (colorForState = this.f11886c.f11915e.getColorForState(iArr, (color = this.f11900q.getColor())))) {
            return z;
        }
        this.f11900q.setColor(colorForState);
        return true;
    }

    /* renamed from: o */
    private void m17565o(Canvas canvas) {
        m17561q(canvas, this.f11899p, this.f11892i, this.f11886c.f11911a, m17557u());
    }

    /* renamed from: o0 */
    private boolean m17564o0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f11904u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f11905v;
        C2633c c2633c = this.f11886c;
        this.f11904u = m17573k(c2633c.f11917g, c2633c.f11918h, this.f11899p, true);
        C2633c c2633c2 = this.f11886c;
        this.f11905v = m17573k(c2633c2.f11916f, c2633c2.f11918h, this.f11900q, false);
        C2633c c2633c3 = this.f11886c;
        if (c2633c3.f11931u) {
            this.f11901r.m17620d(c2633c3.f11917g.getColorForState(getState(), 0));
        }
        return !C1084c.m22901a(porterDuffColorFilter, this.f11904u) || !C1084c.m22901a(porterDuffColorFilter2, this.f11905v);
    }

    /* renamed from: p0 */
    private void m17562p0() {
        float m17607L = m17607L();
        this.f11886c.f11928r = (int) Math.ceil(0.75f * m17607L);
        this.f11886c.f11929s = (int) Math.ceil(m17607L * 0.25f);
        m17564o0();
        m17602Q();
    }

    /* renamed from: q */
    private void m17561q(Canvas canvas, Paint paint, Path path, C2638m c2638m, RectF rectF) {
        if (!c2638m.m17522u(rectF)) {
            canvas.drawPath(path, paint);
            return;
        }
        float mo17544a = c2638m.m17523t().mo17544a(rectF) * this.f11886c.f11921k;
        canvas.drawRoundRect(rectF, mo17544a, mo17544a, paint);
    }

    /* renamed from: r */
    private void m17560r(Canvas canvas) {
        m17561q(canvas, this.f11900q, this.f11893j, this.f11898o, m17556v());
    }

    /* renamed from: v */
    private RectF m17556v() {
        this.f11895l.set(m17557u());
        float m17613F = m17613F();
        this.f11895l.inset(m17613F, m17613F);
        return this.f11895l;
    }

    /* renamed from: A */
    public int m17618A() {
        C2633c c2633c = this.f11886c;
        return (int) (c2633c.f11929s * Math.sin(Math.toRadians(c2633c.f11930t)));
    }

    /* renamed from: B */
    public int m17617B() {
        C2633c c2633c = this.f11886c;
        return (int) (c2633c.f11929s * Math.cos(Math.toRadians(c2633c.f11930t)));
    }

    /* renamed from: C */
    public int m17616C() {
        return this.f11886c.f11928r;
    }

    /* renamed from: D */
    public C2638m m17615D() {
        return this.f11886c.f11911a;
    }

    /* renamed from: E */
    public ColorStateList m17614E() {
        return this.f11886c.f11915e;
    }

    /* renamed from: G */
    public float m17612G() {
        return this.f11886c.f11922l;
    }

    /* renamed from: H */
    public ColorStateList m17611H() {
        return this.f11886c.f11917g;
    }

    /* renamed from: I */
    public float m17610I() {
        return this.f11886c.f11911a.m17525r().mo17544a(m17557u());
    }

    /* renamed from: J */
    public float m17609J() {
        return this.f11886c.f11911a.m17523t().mo17544a(m17557u());
    }

    /* renamed from: K */
    public float m17608K() {
        return this.f11886c.f11926p;
    }

    /* renamed from: L */
    public float m17607L() {
        return m17555w() + m17608K();
    }

    /* renamed from: P */
    public void m17603P(Context context) {
        this.f11886c.f11912b = new C2604a(context);
        m17562p0();
    }

    /* renamed from: R */
    public boolean m17601R() {
        C2604a c2604a = this.f11886c.f11912b;
        return c2604a != null && c2604a.m17672d();
    }

    /* renamed from: S */
    public boolean m17600S() {
        return this.f11886c.f11911a.m17522u(m17557u());
    }

    /* renamed from: W */
    public boolean m17596W() {
        int i = Build.VERSION.SDK_INT;
        return i < 21 || (!m17600S() && !this.f11892i.isConvex() && i < 29);
    }

    /* renamed from: X */
    public void m17595X(float f) {
        setShapeAppearanceModel(this.f11886c.f11911a.m17520w(f));
    }

    /* renamed from: Y */
    public void m17594Y(AbstractC2625c abstractC2625c) {
        setShapeAppearanceModel(this.f11886c.f11911a.m17519x(abstractC2625c));
    }

    /* renamed from: Z */
    public void m17593Z(float f) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11925o != f) {
            c2633c.f11925o = f;
            m17562p0();
        }
    }

    /* renamed from: a0 */
    public void m17592a0(ColorStateList colorStateList) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11914d != colorStateList) {
            c2633c.f11914d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: b0 */
    public void m17590b0(float f) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11921k != f) {
            c2633c.f11921k = f;
            this.f11890g = true;
            invalidateSelf();
        }
    }

    /* renamed from: c0 */
    public void m17588c0(int i, int i2, int i3, int i4) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11919i == null) {
            c2633c.f11919i = new Rect();
        }
        this.f11886c.f11919i.set(i, i2, i3, i4);
        invalidateSelf();
    }

    /* renamed from: d0 */
    public void m17586d0(Paint.Style style) {
        this.f11886c.f11932v = style;
        m17602Q();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f11899p.setColorFilter(this.f11904u);
        int alpha = this.f11899p.getAlpha();
        this.f11899p.setAlpha(m17598U(alpha, this.f11886c.f11923m));
        this.f11900q.setColorFilter(this.f11905v);
        this.f11900q.setStrokeWidth(this.f11886c.f11922l);
        int alpha2 = this.f11900q.getAlpha();
        this.f11900q.setAlpha(m17598U(alpha2, this.f11886c.f11923m));
        if (this.f11890g) {
            m17577i();
            m17581g(m17557u(), this.f11892i);
            this.f11890g = false;
        }
        m17599T(canvas);
        if (m17605N()) {
            m17565o(canvas);
        }
        if (m17604O()) {
            m17560r(canvas);
        }
        this.f11899p.setAlpha(alpha);
        this.f11900q.setAlpha(alpha2);
    }

    /* renamed from: e0 */
    public void m17584e0(float f) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11924n != f) {
            c2633c.f11924n = f;
            m17562p0();
        }
    }

    /* renamed from: f0 */
    public void m17582f0(boolean z) {
        this.f11907x = z;
    }

    /* renamed from: g0 */
    public void m17580g0(int i) {
        this.f11901r.m17620d(i);
        this.f11886c.f11931u = false;
        m17602Q();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f11886c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f11886c.f11927q == 2) {
            return;
        }
        if (m17600S()) {
            outline.setRoundRect(getBounds(), m17610I() * this.f11886c.f11921k);
            return;
        }
        m17581g(m17557u(), this.f11892i);
        if (!this.f11892i.isConvex() && Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            outline.setConvexPath(this.f11892i);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f11886c.f11919i;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f11896m.set(getBounds());
        m17581g(m17557u(), this.f11892i);
        this.f11897n.setPath(this.f11892i, this.f11896m);
        this.f11896m.op(this.f11897n, Region.Op.DIFFERENCE);
        return this.f11896m;
    }

    /* renamed from: h */
    public final void m17579h(RectF rectF, Path path) {
        C2642n c2642n = this.f11903t;
        C2633c c2633c = this.f11886c;
        c2642n.m17476e(c2633c.f11911a, c2633c.f11921k, rectF, this.f11902s, path);
    }

    /* renamed from: h0 */
    public void m17578h0(int i) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11930t != i) {
            c2633c.f11930t = i;
            m17602Q();
        }
    }

    /* renamed from: i0 */
    public void m17576i0(int i) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11927q != i) {
            c2633c.f11927q = i;
            m17602Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f11890g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f11886c.f11917g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f11886c.f11916f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f11886c.f11915e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f11886c.f11914d) != null && colorStateList4.isStateful())));
    }

    /* renamed from: j0 */
    public void m17574j0(float f, int i) {
        m17568m0(f);
        m17570l0(ColorStateList.valueOf(i));
    }

    /* renamed from: k0 */
    public void m17572k0(float f, ColorStateList colorStateList) {
        m17568m0(f);
        m17570l0(colorStateList);
    }

    /* renamed from: l */
    public int m17571l(int i) {
        float m17607L = m17607L() + m17552z();
        C2604a c2604a = this.f11886c.f11912b;
        return c2604a != null ? c2604a.m17673c(i, m17607L) : i;
    }

    /* renamed from: l0 */
    public void m17570l0(ColorStateList colorStateList) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11915e != colorStateList) {
            c2633c.f11915e = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: m0 */
    public void m17568m0(float f) {
        this.f11886c.f11922l = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f11886c = new C2633c(this.f11886c);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f11890g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C4950k.AbstractC4952b
    public boolean onStateChange(int[] iArr) {
        boolean z = m17566n0(iArr) || m17564o0();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    /* renamed from: p */
    public void m17563p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m17561q(canvas, paint, path, this.f11886c.f11911a, rectF);
    }

    /* renamed from: s */
    public float m17559s() {
        return this.f11886c.f11911a.m17533j().mo17544a(m17557u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11923m != i) {
            c2633c.f11923m = i;
            m17602Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11886c.f11913c = colorFilter;
        m17602Q();
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2654p
    public void setShapeAppearanceModel(C2638m c2638m) {
        this.f11886c.f11911a = c2638m;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        this.f11886c.f11917g = colorStateList;
        m17564o0();
        m17602Q();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        C2633c c2633c = this.f11886c;
        if (c2633c.f11918h != mode) {
            c2633c.f11918h = mode;
            m17564o0();
            m17602Q();
        }
    }

    /* renamed from: t */
    public float m17558t() {
        return this.f11886c.f11911a.m17531l().mo17544a(m17557u());
    }

    /* renamed from: u */
    public RectF m17557u() {
        this.f11894k.set(getBounds());
        return this.f11894k;
    }

    /* renamed from: w */
    public float m17555w() {
        return this.f11886c.f11925o;
    }

    /* renamed from: x */
    public ColorStateList m17554x() {
        return this.f11886c.f11914d;
    }

    /* renamed from: y */
    public float m17553y() {
        return this.f11886c.f11921k;
    }

    /* renamed from: z */
    public float m17552z() {
        return this.f11886c.f11924n;
    }
}
