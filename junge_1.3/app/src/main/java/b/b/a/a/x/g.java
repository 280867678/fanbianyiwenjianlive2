package b.b.a.a.x;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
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
import android.util.Log;
import b.b.a.a.x.k;
import b.b.a.a.x.m;
import java.util.BitSet;

/* loaded from: classes.dex */
public class g extends Drawable implements a.h.d.l.a, n {
    public static final String x = g.class.getSimpleName();
    public static final Paint y = new Paint(1);

    /* renamed from: b  reason: collision with root package name */
    public b f2342b;

    /* renamed from: c  reason: collision with root package name */
    public final m.f[] f2343c;

    /* renamed from: d  reason: collision with root package name */
    public final m.f[] f2344d;

    /* renamed from: e  reason: collision with root package name */
    public final BitSet f2345e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2346f;

    /* renamed from: g  reason: collision with root package name */
    public final Matrix f2347g;
    public final Path h;
    public final Path i;
    public final RectF j;
    public final RectF k;
    public final Region l;
    public final Region m;
    public j n;
    public final Paint o;
    public final Paint p;
    public final b.b.a.a.w.a q;
    public final k.a r;
    public final k s;
    public PorterDuffColorFilter t;
    public PorterDuffColorFilter u;
    public final RectF v;
    public boolean w;

    /* loaded from: classes.dex */
    public class a implements k.a {
        public a() {
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public j f2349a;

        /* renamed from: b  reason: collision with root package name */
        public b.b.a.a.o.a f2350b;

        /* renamed from: c  reason: collision with root package name */
        public ColorFilter f2351c;

        /* renamed from: d  reason: collision with root package name */
        public ColorStateList f2352d;

        /* renamed from: e  reason: collision with root package name */
        public ColorStateList f2353e;

        /* renamed from: f  reason: collision with root package name */
        public ColorStateList f2354f;

        /* renamed from: g  reason: collision with root package name */
        public ColorStateList f2355g;
        public PorterDuff.Mode h;
        public Rect i;
        public float j;
        public float k;
        public float l;
        public int m;
        public float n;
        public float o;
        public float p;
        public int q;
        public int r;
        public int s;
        public int t;
        public boolean u;
        public Paint.Style v;

        public b(b bVar) {
            this.f2352d = null;
            this.f2353e = null;
            this.f2354f = null;
            this.f2355g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f2349a = bVar.f2349a;
            this.f2350b = bVar.f2350b;
            this.l = bVar.l;
            this.f2351c = bVar.f2351c;
            this.f2352d = bVar.f2352d;
            this.f2353e = bVar.f2353e;
            this.h = bVar.h;
            this.f2355g = bVar.f2355g;
            this.m = bVar.m;
            this.j = bVar.j;
            this.s = bVar.s;
            this.q = bVar.q;
            this.u = bVar.u;
            this.k = bVar.k;
            this.n = bVar.n;
            this.o = bVar.o;
            this.p = bVar.p;
            this.r = bVar.r;
            this.t = bVar.t;
            this.f2354f = bVar.f2354f;
            this.v = bVar.v;
            if (bVar.i != null) {
                this.i = new Rect(bVar.i);
            }
        }

        public b(j jVar, b.b.a.a.o.a aVar) {
            this.f2352d = null;
            this.f2353e = null;
            this.f2354f = null;
            this.f2355g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f2349a = jVar;
            this.f2350b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f2346f = true;
            return gVar;
        }
    }

    public g() {
        this(new j());
    }

    public g(b bVar) {
        this.f2343c = new m.f[4];
        this.f2344d = new m.f[4];
        this.f2345e = new BitSet(8);
        this.f2347g = new Matrix();
        this.h = new Path();
        this.i = new Path();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new Region();
        this.m = new Region();
        Paint paint = new Paint(1);
        this.o = paint;
        Paint paint2 = new Paint(1);
        this.p = paint2;
        this.q = new b.b.a.a.w.a();
        this.s = new k();
        this.v = new RectF();
        this.w = true;
        this.f2342b = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = y;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        v();
        u(getState());
        this.r = new a();
    }

    public g(j jVar) {
        this(new b(jVar, null));
    }

    public final void b(RectF rectF, Path path) {
        c(rectF, path);
        if (this.f2342b.j != 1.0f) {
            this.f2347g.reset();
            Matrix matrix = this.f2347g;
            float f2 = this.f2342b.j;
            matrix.setScale(f2, f2, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f2347g);
        }
        path.computeBounds(this.v, true);
    }

    public final void c(RectF rectF, Path path) {
        k kVar = this.s;
        b bVar = this.f2342b;
        kVar.a(bVar.f2349a, bVar.k, rectF, this.r, path);
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        int color;
        int e2;
        if (colorStateList == null || mode == null) {
            return (!z || (e2 = e((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(e2, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = e(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f6, code lost:
        if ((r2 < 21 || (!r4.f2349a.d(h()) && !r12.h.isConvex() && r2 < 29)) != false) goto L_0x00f8;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d0  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r13) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.x.g.draw(android.graphics.Canvas):void");
    }

    public final int e(int i) {
        b bVar = this.f2342b;
        float f2 = bVar.o + bVar.p + bVar.n;
        b.b.a.a.o.a aVar = bVar.f2350b;
        if (aVar == null || !aVar.f2206a) {
            return i;
        }
        if (!(a.h.d.a.c(i, 255) == aVar.f2208c)) {
            return i;
        }
        float f3 = aVar.f2209d;
        float f4 = 0.0f;
        if (f3 > 0.0f && f2 > 0.0f) {
            f4 = Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return a.h.d.a.c(b.b.a.a.a.E(a.h.d.a.c(i, 255), aVar.f2207b, f4), Color.alpha(i));
    }

    public final void f(Canvas canvas) {
        if (this.f2345e.cardinality() > 0) {
            Log.w(x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f2342b.s != 0) {
            canvas.drawPath(this.h, this.q.f2332a);
        }
        for (int i = 0; i < 4; i++) {
            m.f fVar = this.f2343c[i];
            b.b.a.a.w.a aVar = this.q;
            int i2 = this.f2342b.r;
            Matrix matrix = m.f.f2400a;
            fVar.a(matrix, aVar, i2, canvas);
            this.f2344d[i].a(matrix, this.q, this.f2342b.r, canvas);
        }
        if (this.w) {
            int i3 = i();
            int j = j();
            canvas.translate(-i3, -j);
            canvas.drawPath(this.h, y);
            canvas.translate(i3, j);
        }
    }

    public final void g(Canvas canvas, Paint paint, Path path, j jVar, RectF rectF) {
        if (jVar.d(rectF)) {
            float a2 = jVar.f2362f.a(rectF) * this.f2342b.k;
            canvas.drawRoundRect(rectF, a2, a2, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2342b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.f2342b;
        if (bVar.q != 2) {
            if (bVar.f2349a.d(h())) {
                outline.setRoundRect(getBounds(), l() * this.f2342b.k);
                return;
            }
            b(h(), this.h);
            if (this.h.isConvex() || Build.VERSION.SDK_INT >= 29) {
                try {
                    outline.setConvexPath(this.h);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f2342b.i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.l.set(getBounds());
        b(h(), this.h);
        this.m.setPath(this.h, this.l);
        this.l.op(this.m, Region.Op.DIFFERENCE);
        return this.l;
    }

    public RectF h() {
        this.j.set(getBounds());
        return this.j;
    }

    public int i() {
        b bVar;
        double d2 = this.f2342b.s;
        double sin = Math.sin(Math.toRadians(bVar.t));
        Double.isNaN(d2);
        return (int) (sin * d2);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f2346f = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f2342b.f2355g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f2342b.f2354f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f2342b.f2353e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f2342b.f2352d) != null && colorStateList4.isStateful())));
    }

    public int j() {
        b bVar;
        double d2 = this.f2342b.s;
        double cos = Math.cos(Math.toRadians(bVar.t));
        Double.isNaN(d2);
        return (int) (cos * d2);
    }

    public final float k() {
        if (m()) {
            return this.p.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public float l() {
        return this.f2342b.f2349a.f2361e.a(h());
    }

    public final boolean m() {
        Paint.Style style = this.f2342b.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.p.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2342b = new b(this.f2342b);
        return this;
    }

    public void n(Context context) {
        this.f2342b.f2350b = new b.b.a.a.o.a(context);
        w();
    }

    public void o(float f2) {
        b bVar = this.f2342b;
        if (bVar.o != f2) {
            bVar.o = f2;
            w();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f2346f = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, b.b.a.a.r.n.b
    public boolean onStateChange(int[] iArr) {
        boolean z = u(iArr) || v();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public void p(ColorStateList colorStateList) {
        b bVar = this.f2342b;
        if (bVar.f2352d != colorStateList) {
            bVar.f2352d = colorStateList;
            onStateChange(getState());
        }
    }

    public void q(float f2) {
        b bVar = this.f2342b;
        if (bVar.k != f2) {
            bVar.k = f2;
            this.f2346f = true;
            invalidateSelf();
        }
    }

    public void r(float f2, int i) {
        this.f2342b.l = f2;
        invalidateSelf();
        t(ColorStateList.valueOf(i));
    }

    public void s(float f2, ColorStateList colorStateList) {
        this.f2342b.l = f2;
        invalidateSelf();
        t(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        b bVar = this.f2342b;
        if (bVar.m != i) {
            bVar.m = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2342b.f2351c = colorFilter;
        super.invalidateSelf();
    }

    @Override // b.b.a.a.x.n
    public void setShapeAppearanceModel(j jVar) {
        this.f2342b.f2349a = jVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTintList(ColorStateList colorStateList) {
        this.f2342b.f2355g = colorStateList;
        v();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f2342b;
        if (bVar.h != mode) {
            bVar.h = mode;
            v();
            super.invalidateSelf();
        }
    }

    public void t(ColorStateList colorStateList) {
        b bVar = this.f2342b;
        if (bVar.f2353e != colorStateList) {
            bVar.f2353e = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean u(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f2342b.f2352d == null || color2 == (colorForState2 = this.f2342b.f2352d.getColorForState(iArr, (color2 = this.o.getColor())))) {
            z = false;
        } else {
            this.o.setColor(colorForState2);
            z = true;
        }
        if (this.f2342b.f2353e == null || color == (colorForState = this.f2342b.f2353e.getColorForState(iArr, (color = this.p.getColor())))) {
            return z;
        }
        this.p.setColor(colorForState);
        return true;
    }

    public final boolean v() {
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        PorterDuffColorFilter porterDuffColorFilter2 = this.u;
        b bVar = this.f2342b;
        this.t = d(bVar.f2355g, bVar.h, this.o, true);
        b bVar2 = this.f2342b;
        this.u = d(bVar2.f2354f, bVar2.h, this.p, false);
        b bVar3 = this.f2342b;
        if (bVar3.u) {
            this.q.a(bVar3.f2355g.getColorForState(getState(), 0));
        }
        return !a.h.b.g.r(porterDuffColorFilter, this.t) || !a.h.b.g.r(porterDuffColorFilter2, this.u);
    }

    public final void w() {
        b bVar = this.f2342b;
        float f2 = bVar.o + bVar.p;
        bVar.r = (int) Math.ceil(0.75f * f2);
        this.f2342b.s = (int) Math.ceil(f2 * 0.25f);
        v();
        super.invalidateSelf();
    }
}
