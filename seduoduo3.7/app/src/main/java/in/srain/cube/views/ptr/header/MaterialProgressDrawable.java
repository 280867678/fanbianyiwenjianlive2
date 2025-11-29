package in.srain.cube.views.ptr.header;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import in.srain.cube.views.ptr.util.PtrLocalDisplay;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class MaterialProgressDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    public static final Interpolator f35399a = new LinearInterpolator();

    /* renamed from: b */
    public static final Interpolator f35400b = new EndCurveInterpolator();

    /* renamed from: c */
    public static final Interpolator f35401c = new StartCurveInterpolator();

    /* renamed from: d */
    public static final Interpolator f35402d = new AccelerateDecelerateInterpolator();

    /* renamed from: i */
    public float f35407i;

    /* renamed from: j */
    public Resources f35408j;

    /* renamed from: k */
    public View f35409k;

    /* renamed from: l */
    public Animation f35410l;

    /* renamed from: m */
    public float f35411m;

    /* renamed from: n */
    public double f35412n;

    /* renamed from: o */
    public double f35413o;

    /* renamed from: p */
    public Animation f35414p;

    /* renamed from: q */
    public int f35415q;

    /* renamed from: r */
    public ShapeDrawable f35416r;

    /* renamed from: e */
    public final int[] f35403e = {-3591113, -13149199, -536002, -13327536};

    /* renamed from: f */
    public final ArrayList<Animation> f35404f = new ArrayList<>();

    /* renamed from: h */
    public final Drawable.Callback f35406h = new Drawable.Callback() { // from class: in.srain.cube.views.ptr.header.MaterialProgressDrawable.1
        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            MaterialProgressDrawable.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            MaterialProgressDrawable.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            MaterialProgressDrawable.this.unscheduleSelf(runnable);
        }
    };

    /* renamed from: g */
    public final Ring f35405g = new Ring(this.f35406h);

    /* loaded from: classes2.dex */
    private static class EndCurveInterpolator extends AccelerateDecelerateInterpolator {
        public EndCurveInterpolator() {
        }

        @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return super.getInterpolation(Math.max(0.0f, (f - 0.5f) * 2.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class OvalShadow extends OvalShape {

        /* renamed from: a */
        public RadialGradient f35421a;

        /* renamed from: b */
        public int f35422b;

        /* renamed from: c */
        public Paint f35423c = new Paint();

        /* renamed from: d */
        public int f35424d;

        public OvalShadow(int i, int i2) {
            this.f35422b = i;
            this.f35424d = i2;
            int i3 = this.f35424d;
            this.f35421a = new RadialGradient(i3 / 2, i3 / 2, this.f35422b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f35423c.setShader(this.f35421a);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = MaterialProgressDrawable.this.getBounds().width() / 2;
            float height = MaterialProgressDrawable.this.getBounds().height() / 2;
            canvas.drawCircle(width, height, (this.f35424d / 2) + this.f35422b, this.f35423c);
            canvas.drawCircle(width, height, this.f35424d / 2, paint);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class Ring {

        /* renamed from: d */
        public final Drawable.Callback f35428d;

        /* renamed from: k */
        public int[] f35435k;

        /* renamed from: l */
        public int f35436l;

        /* renamed from: m */
        public float f35437m;

        /* renamed from: n */
        public float f35438n;

        /* renamed from: o */
        public float f35439o;

        /* renamed from: p */
        public boolean f35440p;

        /* renamed from: q */
        public Path f35441q;

        /* renamed from: r */
        public float f35442r;

        /* renamed from: s */
        public double f35443s;

        /* renamed from: t */
        public int f35444t;

        /* renamed from: u */
        public int f35445u;

        /* renamed from: v */
        public int f35446v;

        /* renamed from: w */
        public int f35447w;

        /* renamed from: a */
        public final RectF f35425a = new RectF();

        /* renamed from: b */
        public final Paint f35426b = new Paint();

        /* renamed from: c */
        public final Paint f35427c = new Paint();

        /* renamed from: e */
        public final Paint f35429e = new Paint();

        /* renamed from: f */
        public float f35430f = 0.0f;

        /* renamed from: g */
        public float f35431g = 0.0f;

        /* renamed from: h */
        public float f35432h = 0.0f;

        /* renamed from: i */
        public float f35433i = 5.0f;

        /* renamed from: j */
        public float f35434j = 2.5f;

        public Ring(Drawable.Callback callback) {
            this.f35428d = callback;
            this.f35426b.setStrokeCap(Paint.Cap.SQUARE);
            this.f35426b.setAntiAlias(true);
            this.f35426b.setStyle(Paint.Style.STROKE);
            this.f35427c.setStyle(Paint.Style.FILL);
            this.f35427c.setAntiAlias(true);
            this.f35429e.setAntiAlias(true);
        }

        /* renamed from: a */
        public void m5851a(float f, float f2) {
            this.f35444t = (int) f;
            this.f35445u = (int) f2;
        }

        /* renamed from: b */
        public void m5841b(int i) {
            this.f35447w = i;
        }

        /* renamed from: c */
        public void m5838c(int i) {
            this.f35436l = i;
        }

        /* renamed from: d */
        public float m5837d() {
            return this.f35430f;
        }

        /* renamed from: e */
        public void m5834e(float f) {
            this.f35433i = f;
            this.f35426b.setStrokeWidth(f);
            m5829j();
        }

        /* renamed from: f */
        public float m5833f() {
            return this.f35439o;
        }

        /* renamed from: g */
        public float m5832g() {
            return this.f35437m;
        }

        /* renamed from: h */
        public float m5831h() {
            return this.f35433i;
        }

        /* renamed from: i */
        public void m5830i() {
            this.f35436l = (this.f35436l + 1) % this.f35435k.length;
        }

        /* renamed from: j */
        public final void m5829j() {
            this.f35428d.invalidateDrawable(null);
        }

        /* renamed from: k */
        public void m5828k() {
            this.f35437m = 0.0f;
            this.f35438n = 0.0f;
            this.f35439o = 0.0f;
            m5836d(0.0f);
            m5842b(0.0f);
            m5839c(0.0f);
        }

        /* renamed from: l */
        public void m5827l() {
            this.f35437m = this.f35430f;
            this.f35438n = this.f35431g;
            this.f35439o = this.f35432h;
        }

        /* renamed from: b */
        public void m5842b(float f) {
            this.f35431g = f;
            m5829j();
        }

        /* renamed from: c */
        public float m5840c() {
            return this.f35431g;
        }

        /* renamed from: d */
        public void m5836d(float f) {
            this.f35430f = f;
            m5829j();
        }

        /* renamed from: a */
        public void m5847a(Canvas canvas, Rect rect) {
            this.f35429e.setColor(this.f35447w);
            this.f35429e.setAlpha(this.f35446v);
            canvas.drawCircle(rect.exactCenterX(), rect.exactCenterY(), rect.width() / 2, this.f35429e);
            RectF rectF = this.f35425a;
            rectF.set(rect);
            float f = this.f35434j;
            rectF.inset(f, f);
            float f2 = this.f35430f;
            float f3 = this.f35432h;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.f35431g + f3) * 360.0f) - f4;
            this.f35426b.setColor(this.f35435k[this.f35436l]);
            this.f35426b.setAlpha(this.f35446v);
            canvas.drawArc(rectF, f4, f5, false, this.f35426b);
            m5848a(canvas, f4, f5, rect);
        }

        /* renamed from: c */
        public void m5839c(float f) {
            this.f35432h = f;
            m5829j();
        }

        /* renamed from: b */
        public double m5843b() {
            return this.f35443s;
        }

        /* renamed from: e */
        public float m5835e() {
            return this.f35438n;
        }

        /* renamed from: a */
        public final void m5848a(Canvas canvas, float f, float f2, Rect rect) {
            if (this.f35440p) {
                Path path = this.f35441q;
                if (path == null) {
                    this.f35441q = new Path();
                    this.f35441q.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = (((int) this.f35434j) / 2) * this.f35442r;
                float sin = (float) ((this.f35443s * Math.sin(0.0d)) + rect.exactCenterY());
                this.f35441q.moveTo(0.0f, 0.0f);
                this.f35441q.lineTo(this.f35444t * this.f35442r, 0.0f);
                Path path2 = this.f35441q;
                float f4 = this.f35442r;
                path2.lineTo((this.f35444t * f4) / 2.0f, this.f35445u * f4);
                this.f35441q.offset(((float) ((this.f35443s * Math.cos(0.0d)) + rect.exactCenterX())) - f3, sin);
                this.f35441q.close();
                this.f35427c.setColor(this.f35435k[this.f35436l]);
                this.f35427c.setAlpha(this.f35446v);
                canvas.rotate((f + f2) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.f35441q, this.f35427c);
            }
        }

        /* renamed from: a */
        public void m5844a(int[] iArr) {
            this.f35435k = iArr;
            m5838c(0);
        }

        /* renamed from: a */
        public void m5846a(ColorFilter colorFilter) {
            this.f35426b.setColorFilter(colorFilter);
            m5829j();
        }

        /* renamed from: a */
        public int m5854a() {
            return this.f35446v;
        }

        /* renamed from: a */
        public void m5850a(int i) {
            this.f35446v = i;
        }

        /* renamed from: a */
        public void m5849a(int i, int i2) {
            float min = Math.min(i, i2);
            double d = this.f35443s;
            this.f35434j = (float) ((d <= 0.0d || min < 0.0f) ? Math.ceil(this.f35433i / 2.0f) : (min / 2.0f) - d);
        }

        /* renamed from: a */
        public void m5853a(double d) {
            this.f35443s = d;
        }

        /* renamed from: a */
        public void m5845a(boolean z) {
            if (this.f35440p != z) {
                this.f35440p = z;
                m5829j();
            }
        }

        /* renamed from: a */
        public void m5852a(float f) {
            if (f != this.f35442r) {
                this.f35442r = f;
                m5829j();
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class StartCurveInterpolator extends AccelerateDecelerateInterpolator {
        public StartCurveInterpolator() {
        }

        @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return super.getInterpolation(Math.min(1.0f, f * 2.0f));
        }
    }

    public MaterialProgressDrawable(Context context, View view) {
        this.f35409k = view;
        this.f35408j = context.getResources();
        this.f35405g.m5844a(this.f35403e);
        m5859b(1);
        m5857c();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.f35416r;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(this.f35415q);
            this.f35416r.draw(canvas);
        }
        Rect bounds = getBounds();
        int save = canvas.save();
        canvas.rotate(this.f35407i, bounds.exactCenterX(), bounds.exactCenterY());
        this.f35405g.m5847a(canvas, bounds);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f35405g.m5854a();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f35413o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.f35412n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ArrayList<Animation> arrayList = this.f35404f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animation animation = arrayList.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f35405g.m5850a(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f35405g.m5846a(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f35410l.reset();
        this.f35405g.m5827l();
        if (this.f35405g.m5840c() != this.f35405g.m5837d()) {
            this.f35409k.startAnimation(this.f35414p);
            return;
        }
        this.f35405g.m5838c(0);
        this.f35405g.m5828k();
        this.f35409k.startAnimation(this.f35410l);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f35409k.clearAnimation();
        m5856c(0.0f);
        this.f35405g.m5845a(false);
        this.f35405g.m5838c(0);
        this.f35405g.m5828k();
    }

    /* renamed from: c */
    public void m5856c(float f) {
        this.f35407i = f;
        invalidateSelf();
    }

    /* renamed from: b */
    public void m5859b(int i) {
        if (i == 0) {
            m5869a(56.0d, 56.0d, 12.5d, 3.0d, 12.0f, 6.0f);
        } else {
            m5869a(40.0d, 40.0d, 8.75d, 2.5d, 10.0f, 5.0f);
        }
    }

    /* renamed from: a */
    public final void m5869a(double d, double d2, double d3, double d4, float f, float f2) {
        Ring ring = this.f35405g;
        float f3 = this.f35408j.getDisplayMetrics().density;
        double d5 = f3;
        this.f35412n = d * d5;
        this.f35413o = d2 * d5;
        ring.m5834e(((float) d4) * f3);
        ring.m5853a(d3 * d5);
        ring.m5838c(0);
        ring.m5851a(f * f3, f2 * f3);
        ring.m5849a((int) this.f35412n, (int) this.f35413o);
        m5870a(this.f35412n);
    }

    /* renamed from: c */
    public final void m5857c() {
        final Ring ring = this.f35405g;
        Animation animation = new Animation() { // from class: in.srain.cube.views.ptr.header.MaterialProgressDrawable.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                float floor = (float) (Math.floor(ring.m5833f() / 0.8f) + 1.0d);
                ring.m5836d(ring.m5832g() + ((ring.m5835e() - ring.m5832g()) * f));
                ring.m5839c(ring.m5833f() + ((floor - ring.m5833f()) * f));
                ring.m5852a(1.0f - f);
            }
        };
        animation.setInterpolator(f35402d);
        animation.setDuration(666L);
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: in.srain.cube.views.ptr.header.MaterialProgressDrawable.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation2) {
                ring.m5830i();
                ring.m5827l();
                ring.m5845a(false);
                MaterialProgressDrawable.this.f35409k.startAnimation(MaterialProgressDrawable.this.f35410l);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation2) {
            }
        });
        Animation animation2 = new Animation() { // from class: in.srain.cube.views.ptr.header.MaterialProgressDrawable.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                float radians = (float) Math.toRadians(ring.m5831h() / (ring.m5843b() * 6.283185307179586d));
                float e = ring.m5835e();
                float g = ring.m5832g();
                float f2 = ring.m5833f();
                ring.m5842b(e + ((0.8f - radians) * MaterialProgressDrawable.f35401c.getInterpolation(f)));
                ring.m5836d(g + (MaterialProgressDrawable.f35400b.getInterpolation(f) * 0.8f));
                ring.m5839c(f2 + (0.25f * f));
                MaterialProgressDrawable.this.m5856c((f * 144.0f) + ((MaterialProgressDrawable.this.f35411m / 5.0f) * 720.0f));
            }
        };
        animation2.setRepeatCount(-1);
        animation2.setRepeatMode(1);
        animation2.setInterpolator(f35399a);
        animation2.setDuration(1333L);
        animation2.setAnimationListener(new Animation.AnimationListener() { // from class: in.srain.cube.views.ptr.header.MaterialProgressDrawable.5
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation3) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation3) {
                ring.m5827l();
                ring.m5830i();
                Ring ring2 = ring;
                ring2.m5836d(ring2.m5840c());
                MaterialProgressDrawable materialProgressDrawable = MaterialProgressDrawable.this;
                materialProgressDrawable.f35411m = (materialProgressDrawable.f35411m + 1.0f) % 5.0f;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation3) {
                MaterialProgressDrawable.this.f35411m = 0.0f;
            }
        });
        this.f35414p = animation;
        this.f35410l = animation2;
    }

    /* renamed from: b */
    public void m5860b(float f) {
        this.f35405g.m5839c(f);
    }

    /* renamed from: a */
    public final void m5870a(double d) {
        PtrLocalDisplay.m5759a(this.f35409k.getContext());
        int a = PtrLocalDisplay.m5760a(1.75f);
        int a2 = PtrLocalDisplay.m5760a(0.0f);
        int a3 = PtrLocalDisplay.m5760a(3.5f);
        this.f35416r = new ShapeDrawable(new OvalShadow(a3, (int) d));
        if (Build.VERSION.SDK_INT >= 11) {
            this.f35409k.setLayerType(1, this.f35416r.getPaint());
        }
        this.f35416r.getPaint().setShadowLayer(a3, a2, a, 503316480);
    }

    /* renamed from: a */
    public void m5863a(boolean z) {
        this.f35405g.m5845a(z);
    }

    /* renamed from: a */
    public void m5868a(float f) {
        this.f35405g.m5852a(f);
    }

    /* renamed from: a */
    public void m5867a(float f, float f2) {
        this.f35405g.m5836d(f);
        this.f35405g.m5842b(f2);
    }

    /* renamed from: a */
    public void m5866a(int i) {
        this.f35415q = i;
        this.f35405g.m5841b(i);
    }

    /* renamed from: a */
    public void m5862a(int... iArr) {
        this.f35405g.m5844a(iArr);
        this.f35405g.m5838c(0);
    }
}
