package tencent.p516pr;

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
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import tencent.p485or.C4209e;

/* compiled from: MaterialProgressDrawable.java */
/* renamed from: tencent.pr.a */
/* loaded from: classes.dex */
public class C4382a extends Drawable implements Animatable {

    /* renamed from: o */
    public static final Interpolator f17325o = new LinearInterpolator();

    /* renamed from: p */
    public static final Interpolator f17326p = new C4384b(null);

    /* renamed from: q */
    public static final Interpolator f17327q = new C4387e(null);

    /* renamed from: r */
    public static final Interpolator f17328r = new AccelerateDecelerateInterpolator();

    /* renamed from: a */
    public final int[] f17329a;

    /* renamed from: b */
    public final ArrayList<Animation> f17330b = new ArrayList<>();

    /* renamed from: c */
    public final C4386d f17331c;

    /* renamed from: d */
    public final Drawable.Callback f17332d;

    /* renamed from: e */
    public float f17333e;

    /* renamed from: f */
    public Resources f17334f;

    /* renamed from: g */
    public View f17335g;

    /* renamed from: h */
    public Animation f17336h;

    /* renamed from: i */
    public float f17337i;

    /* renamed from: j */
    public double f17338j;

    /* renamed from: k */
    public double f17339k;

    /* renamed from: l */
    public Animation f17340l;

    /* renamed from: m */
    public int f17341m;

    /* renamed from: n */
    public ShapeDrawable f17342n;

    /* compiled from: MaterialProgressDrawable.java */
    /* renamed from: tencent.pr.a$a */
    /* loaded from: classes.dex */
    public class C4383a implements Drawable.Callback {
        public C4383a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C4382a.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            C4382a.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C4382a.this.unscheduleSelf(runnable);
        }
    }

    /* compiled from: MaterialProgressDrawable.java */
    /* renamed from: tencent.pr.a$b */
    /* loaded from: classes.dex */
    public static class C4384b extends AccelerateDecelerateInterpolator {
        public C4384b(C4383a aVar) {
        }

        @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return super.getInterpolation(Math.max(0.0f, (f - 0.5f) * 2.0f));
        }
    }

    /* compiled from: MaterialProgressDrawable.java */
    /* renamed from: tencent.pr.a$c */
    /* loaded from: classes.dex */
    public class C4385c extends OvalShape {

        /* renamed from: a */
        public RadialGradient f17343a;

        /* renamed from: b */
        public int f17344b;

        /* renamed from: c */
        public Paint f17345c = new Paint();

        /* renamed from: d */
        public int f17346d;

        public C4385c(int i, int i2) {
            this.f17344b = i;
            this.f17346d = i2;
            float f = this.f17346d / 2;
            RadialGradient radialGradient = new RadialGradient(f, f, this.f17344b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f17343a = radialGradient;
            this.f17345c.setShader(radialGradient);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = C4382a.this.getBounds().width() / 2;
            float height = C4382a.this.getBounds().height() / 2;
            canvas.drawCircle(width, height, (this.f17346d / 2) + this.f17344b, this.f17345c);
            canvas.drawCircle(width, height, this.f17346d / 2, paint);
        }
    }

    /* compiled from: MaterialProgressDrawable.java */
    /* renamed from: tencent.pr.a$d */
    /* loaded from: classes.dex */
    public static class C4386d {

        /* renamed from: b */
        public final Paint f17348b;

        /* renamed from: c */
        public final Paint f17349c;

        /* renamed from: d */
        public final Drawable.Callback f17350d;

        /* renamed from: e */
        public final Paint f17351e;

        /* renamed from: k */
        public int[] f17357k;

        /* renamed from: l */
        public int f17358l;

        /* renamed from: m */
        public float f17359m;

        /* renamed from: n */
        public float f17360n;

        /* renamed from: o */
        public float f17361o;

        /* renamed from: p */
        public boolean f17362p;

        /* renamed from: q */
        public Path f17363q;

        /* renamed from: r */
        public float f17364r;

        /* renamed from: s */
        public double f17365s;

        /* renamed from: t */
        public int f17366t;

        /* renamed from: u */
        public int f17367u;

        /* renamed from: v */
        public int f17368v;

        /* renamed from: w */
        public int f17369w;

        /* renamed from: a */
        public final RectF f17347a = new RectF();

        /* renamed from: f */
        public float f17352f = 0.0f;

        /* renamed from: g */
        public float f17353g = 0.0f;

        /* renamed from: h */
        public float f17354h = 0.0f;

        /* renamed from: i */
        public float f17355i = 5.0f;

        /* renamed from: j */
        public float f17356j = 2.5f;

        public C4386d(Drawable.Callback callback) {
            Paint paint = new Paint();
            this.f17348b = paint;
            Paint paint2 = new Paint();
            this.f17349c = paint2;
            Paint paint3 = new Paint();
            this.f17351e = paint3;
            this.f17350d = callback;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setAntiAlias(true);
        }

        /* renamed from: a */
        public final void m4894a() {
            this.f17350d.invalidateDrawable(null);
        }

        /* renamed from: b */
        public void m4893b() {
            this.f17359m = 0.0f;
            this.f17360n = 0.0f;
            this.f17361o = 0.0f;
            this.f17352f = 0.0f;
            m4894a();
            this.f17353g = 0.0f;
            m4894a();
            this.f17354h = 0.0f;
            m4894a();
        }

        /* renamed from: c */
        public void m4892c(boolean z) {
            if (this.f17362p != z) {
                this.f17362p = z;
                m4894a();
            }
        }

        /* renamed from: d */
        public void m4891d() {
            this.f17359m = this.f17352f;
            this.f17360n = this.f17353g;
            this.f17361o = this.f17354h;
        }
    }

    /* compiled from: MaterialProgressDrawable.java */
    /* renamed from: tencent.pr.a$e */
    /* loaded from: classes.dex */
    public static class C4387e extends AccelerateDecelerateInterpolator {
        public C4387e(C4383a aVar) {
        }

        @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return super.getInterpolation(Math.min(1.0f, f * 2.0f));
        }
    }

    public C4382a(Context context, View view) {
        int[] iArr = {-3591113, -13149199, -536002, -13327536};
        this.f17329a = iArr;
        C4383a aVar = new C4383a();
        this.f17332d = aVar;
        this.f17335g = view;
        this.f17334f = context.getResources();
        C4386d dVar = new C4386d(aVar);
        this.f17331c = dVar;
        dVar.f17357k = iArr;
        dVar.f17358l = 0;
        m4895a(40.0d, 40.0d, 8.75d, 2.5d, 10.0f, 5.0f);
        C4388b bVar = new C4388b(this, dVar);
        bVar.setInterpolator(f17328r);
        bVar.setDuration(666L);
        bVar.setAnimationListener(new animationAnimation$AnimationListenerC4389c(this, dVar));
        C4390d dVar2 = new C4390d(this, dVar);
        dVar2.setRepeatCount(-1);
        dVar2.setRepeatMode(1);
        dVar2.setInterpolator(f17325o);
        dVar2.setDuration(1333L);
        dVar2.setAnimationListener(new animationAnimation$AnimationListenerC4391e(this, dVar));
        this.f17340l = bVar;
        this.f17336h = dVar2;
    }

    /* renamed from: a */
    public final void m4895a(double d, double d2, double d3, double d4, float f, float f2) {
        C4386d dVar = this.f17331c;
        float f3 = this.f17334f.getDisplayMetrics().density;
        double d5 = f3;
        this.f17338j = d * d5;
        this.f17339k = d2 * d5;
        float f4 = ((float) d4) * f3;
        dVar.f17355i = f4;
        dVar.f17348b.setStrokeWidth(f4);
        dVar.m4894a();
        dVar.f17365s = d3 * d5;
        dVar.f17358l = 0;
        dVar.f17366t = (int) (f * f3);
        dVar.f17367u = (int) (f2 * f3);
        float min = Math.min((int) this.f17338j, (int) this.f17339k);
        double d6 = dVar.f17365s;
        dVar.f17356j = (float) ((d6 <= 0.0d || min < 0.0f) ? Math.ceil(dVar.f17355i / 2.0f) : (min / 2.0f) - d6);
        double d7 = this.f17338j;
        C4209e.m5275d(this.f17335g.getContext());
        int b = C4209e.m5277b(1.75f);
        int b2 = C4209e.m5277b(0.0f);
        int b3 = C4209e.m5277b(3.5f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new C4385c(b3, (int) d7));
        this.f17342n = shapeDrawable;
        this.f17335g.setLayerType(1, shapeDrawable.getPaint());
        this.f17342n.getPaint().setShadowLayer(b3, b2, b, 503316480);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.f17342n;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(this.f17341m);
            this.f17342n.draw(canvas);
        }
        Rect bounds = getBounds();
        int save = canvas.save();
        canvas.rotate(this.f17333e, bounds.exactCenterX(), bounds.exactCenterY());
        C4386d dVar = this.f17331c;
        dVar.f17351e.setColor(dVar.f17369w);
        dVar.f17351e.setAlpha(dVar.f17368v);
        canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), bounds.width() / 2, dVar.f17351e);
        RectF rectF = dVar.f17347a;
        rectF.set(bounds);
        float f = dVar.f17356j;
        rectF.inset(f, f);
        float f2 = dVar.f17352f;
        float f3 = dVar.f17354h;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((dVar.f17353g + f3) * 360.0f) - f4;
        dVar.f17348b.setColor(dVar.f17357k[dVar.f17358l]);
        dVar.f17348b.setAlpha(dVar.f17368v);
        canvas.drawArc(rectF, f4, f5, false, dVar.f17348b);
        if (dVar.f17362p) {
            Path path = dVar.f17363q;
            if (path == null) {
                Path path2 = new Path();
                dVar.f17363q = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float f6 = (((int) dVar.f17356j) / 2) * dVar.f17364r;
            float cos = (float) ((Math.cos(0.0d) * dVar.f17365s) + bounds.exactCenterX());
            float sin = (float) ((Math.sin(0.0d) * dVar.f17365s) + bounds.exactCenterY());
            dVar.f17363q.moveTo(0.0f, 0.0f);
            dVar.f17363q.lineTo(dVar.f17366t * dVar.f17364r, 0.0f);
            Path path3 = dVar.f17363q;
            float f7 = dVar.f17364r;
            path3.lineTo((dVar.f17366t * f7) / 2.0f, dVar.f17367u * f7);
            dVar.f17363q.offset(cos - f6, sin);
            dVar.f17363q.close();
            dVar.f17349c.setColor(dVar.f17357k[dVar.f17358l]);
            dVar.f17349c.setAlpha(dVar.f17368v);
            canvas.rotate((f4 + f5) - 5.0f, bounds.exactCenterX(), bounds.exactCenterY());
            canvas.drawPath(dVar.f17363q, dVar.f17349c);
        }
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f17331c.f17368v;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f17339k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.f17338j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ArrayList<Animation> arrayList = this.f17330b;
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
        this.f17331c.f17368v = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        C4386d dVar = this.f17331c;
        dVar.f17348b.setColorFilter(colorFilter);
        dVar.m4894a();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f17336h.reset();
        this.f17331c.m4891d();
        C4386d dVar = this.f17331c;
        if (dVar.f17353g != dVar.f17352f) {
            this.f17335g.startAnimation(this.f17340l);
            return;
        }
        dVar.f17358l = 0;
        dVar.m4893b();
        this.f17335g.startAnimation(this.f17336h);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f17335g.clearAnimation();
        this.f17333e = 0.0f;
        invalidateSelf();
        this.f17331c.m4892c(false);
        C4386d dVar = this.f17331c;
        dVar.f17358l = 0;
        dVar.m4893b();
    }
}
