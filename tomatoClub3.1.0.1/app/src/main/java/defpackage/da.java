package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* compiled from: Sprite.java */
/* renamed from: da  reason: default package */
/* loaded from: classes.dex */
public abstract class da extends Drawable implements ValueAnimator.AnimatorUpdateListener, Animatable, Drawable.Callback {
    private float d;
    private float e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private float l;
    private float m;
    private ValueAnimator n;
    private static final Rect s = new Rect();
    public static final Property<da, Integer> t = new c("rotateX");
    public static final Property<da, Integer> u = new d("rotate");
    public static final Property<da, Integer> v = new e("rotateY");
    public static final Property<da, Float> w = new h("translateXPercentage");
    public static final Property<da, Float> x = new i("translateYPercentage");
    public static final Property<da, Float> y = new k("scaleY");
    public static final Property<da, Float> z = new a("scale");
    public static final Property<da, Integer> A = new b("alpha");
    private float a = 1.0f;
    private float b = 1.0f;
    private float c = 1.0f;
    private int o = 255;
    protected Rect p = s;

    /* renamed from: q  reason: collision with root package name */
    private Camera f268q = new Camera();
    private Matrix r = new Matrix();

    /* compiled from: Sprite.java */
    /* renamed from: da$a */
    /* loaded from: classes.dex */
    static class a extends p9<da> {
        a(String str) {
            super(str);
        }

        public void a(da daVar, float f) {
            daVar.c(f);
        }

        /* renamed from: a */
        public Float get(da daVar) {
            return Float.valueOf(daVar.h());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$b */
    /* loaded from: classes.dex */
    static class b extends q9<da> {
        b(String str) {
            super(str);
        }

        public void a(da daVar, int i) {
            daVar.setAlpha(i);
        }

        /* renamed from: a */
        public Integer get(da daVar) {
            return Integer.valueOf(daVar.getAlpha());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$c */
    /* loaded from: classes.dex */
    static class c extends q9<da> {
        c(String str) {
            super(str);
        }

        public void a(da daVar, int i) {
            daVar.d(i);
        }

        /* renamed from: a */
        public Integer get(da daVar) {
            return Integer.valueOf(daVar.f());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$d */
    /* loaded from: classes.dex */
    static class d extends q9<da> {
        d(String str) {
            super(str);
        }

        public void a(da daVar, int i) {
            daVar.c(i);
        }

        /* renamed from: a */
        public Integer get(da daVar) {
            return Integer.valueOf(daVar.e());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$e */
    /* loaded from: classes.dex */
    static class e extends q9<da> {
        e(String str) {
            super(str);
        }

        public void a(da daVar, int i) {
            daVar.e(i);
        }

        /* renamed from: a */
        public Integer get(da daVar) {
            return Integer.valueOf(daVar.g());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$f */
    /* loaded from: classes.dex */
    static class f extends q9<da> {
        f(String str) {
            super(str);
        }

        public void a(da daVar, int i) {
            daVar.f(i);
        }

        /* renamed from: a */
        public Integer get(da daVar) {
            return Integer.valueOf(daVar.k());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$g */
    /* loaded from: classes.dex */
    static class g extends q9<da> {
        g(String str) {
            super(str);
        }

        public void a(da daVar, int i) {
            daVar.g(i);
        }

        /* renamed from: a */
        public Integer get(da daVar) {
            return Integer.valueOf(daVar.m());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$h */
    /* loaded from: classes.dex */
    static class h extends p9<da> {
        h(String str) {
            super(str);
        }

        public void a(da daVar, float f) {
            daVar.f(f);
        }

        /* renamed from: a */
        public Float get(da daVar) {
            return Float.valueOf(daVar.l());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$i */
    /* loaded from: classes.dex */
    static class i extends p9<da> {
        i(String str) {
            super(str);
        }

        public void a(da daVar, float f) {
            daVar.g(f);
        }

        /* renamed from: a */
        public Float get(da daVar) {
            return Float.valueOf(daVar.n());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$j */
    /* loaded from: classes.dex */
    static class j extends p9<da> {
        j(String str) {
            super(str);
        }

        public void a(da daVar, float f) {
            daVar.d(f);
        }

        /* renamed from: a */
        public Float get(da daVar) {
            return Float.valueOf(daVar.i());
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: da$k */
    /* loaded from: classes.dex */
    static class k extends p9<da> {
        k(String str) {
            super(str);
        }

        public void a(da daVar, float f) {
            daVar.e(f);
        }

        /* renamed from: a */
        public Float get(da daVar) {
            return Float.valueOf(daVar.j());
        }
    }

    static {
        new f("translateX");
        new g("translateY");
        new j("scaleX");
    }

    public abstract int a();

    public void a(float f2) {
        this.d = f2;
    }

    protected abstract void a(Canvas canvas);

    public void b(float f2) {
        this.e = f2;
    }

    public abstract void b(int i2);

    public void c(int i2) {
        this.k = i2;
    }

    public void d(float f2) {
        this.b = f2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int k2 = k();
        if (k2 == 0) {
            k2 = (int) (getBounds().width() * l());
        }
        int m = m();
        if (m == 0) {
            m = (int) (getBounds().height() * n());
        }
        canvas.translate(k2, m);
        canvas.scale(i(), j(), c(), d());
        canvas.rotate(e(), c(), d());
        if (!(f() == 0 && g() == 0)) {
            this.f268q.save();
            this.f268q.rotateX(f());
            this.f268q.rotateY(g());
            this.f268q.getMatrix(this.r);
            this.r.preTranslate(-c(), -d());
            this.r.postTranslate(c(), d());
            this.f268q.restore();
            canvas.concat(this.r);
        }
        a(canvas);
    }

    public int e() {
        return this.k;
    }

    public void f(float f2) {
        this.l = f2;
    }

    public void g(float f2) {
        this.m = f2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float h() {
        return this.a;
    }

    public float i() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return o9.a(this.n);
    }

    public float j() {
        return this.c;
    }

    public int k() {
        return this.i;
    }

    public float l() {
        return this.l;
    }

    public int m() {
        return this.j;
    }

    public float n() {
        return this.m;
    }

    public ValueAnimator o() {
        if (this.n == null) {
            this.n = p();
        }
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(this);
            this.n.setStartDelay(this.f);
        }
        return this.n;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    public abstract ValueAnimator p();

    public void q() {
        this.a = 1.0f;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0.0f;
        this.m = 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.o = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!o9.b(this.n)) {
            this.n = o();
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                o9.a((Animator) valueAnimator);
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (o9.b(this.n)) {
            this.n.removeAllUpdateListeners();
            this.n.end();
            q();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    public da a(int i2) {
        this.f = i2;
        return this;
    }

    public void b(Rect rect) {
        a(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void c(float f2) {
        this.a = f2;
        d(f2);
        e(f2);
    }

    public void d(int i2) {
        this.g = i2;
    }

    public void e(float f2) {
        this.c = f2;
    }

    public void f(int i2) {
        this.i = i2;
    }

    public void g(int i2) {
        this.j = i2;
    }

    public void a(int i2, int i3, int i4, int i5) {
        this.p = new Rect(i2, i3, i4, i5);
        a(b().centerX());
        b(b().centerY());
    }

    public Rect b() {
        return this.p;
    }

    public float d() {
        return this.e;
    }

    public void e(int i2) {
        this.h = i2;
    }

    public int f() {
        return this.g;
    }

    public int g() {
        return this.h;
    }

    public float c() {
        return this.d;
    }

    public Rect a(Rect rect) {
        int min = Math.min(rect.width(), rect.height());
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        int i2 = min / 2;
        return new Rect(centerX - i2, centerY - i2, centerX + i2, centerY + i2);
    }
}
