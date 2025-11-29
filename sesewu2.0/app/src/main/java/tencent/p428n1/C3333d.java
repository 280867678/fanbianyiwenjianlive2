package tencent.p428n1;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p799z0.FastOutSlowInInterpolator;

/* compiled from: CircularProgressDrawable.java */
/* renamed from: tencent.n1.d */
/* loaded from: classes.dex */
public class C3333d extends Drawable implements Animatable {

    /* renamed from: g */
    public static final Interpolator f14150g = new LinearInterpolator();

    /* renamed from: h */
    public static final Interpolator f14151h = new FastOutSlowInInterpolator();

    /* renamed from: i */
    public static final int[] f14152i = {-16777216};

    /* renamed from: a */
    public final C3334a f14153a;

    /* renamed from: b */
    public float f14154b;

    /* renamed from: c */
    public Resources f14155c;

    /* renamed from: d */
    public Animator f14156d;

    /* renamed from: e */
    public float f14157e;

    /* renamed from: f */
    public boolean f14158f;

    /* compiled from: CircularProgressDrawable.java */
    /* renamed from: tencent.n1.d$a */
    /* loaded from: classes.dex */
    public static class C3334a {

        /* renamed from: b */
        public final Paint f14160b;

        /* renamed from: c */
        public final Paint f14161c;

        /* renamed from: d */
        public final Paint f14162d;

        /* renamed from: i */
        public int[] f14167i;

        /* renamed from: j */
        public int f14168j;

        /* renamed from: k */
        public float f14169k;

        /* renamed from: l */
        public float f14170l;

        /* renamed from: m */
        public float f14171m;

        /* renamed from: n */
        public boolean f14172n;

        /* renamed from: o */
        public Path f14173o;

        /* renamed from: q */
        public float f14175q;

        /* renamed from: r */
        public int f14176r;

        /* renamed from: s */
        public int f14177s;

        /* renamed from: u */
        public int f14179u;

        /* renamed from: a */
        public final RectF f14159a = new RectF();

        /* renamed from: e */
        public float f14163e = 0.0f;

        /* renamed from: f */
        public float f14164f = 0.0f;

        /* renamed from: g */
        public float f14165g = 0.0f;

        /* renamed from: h */
        public float f14166h = 5.0f;

        /* renamed from: p */
        public float f14174p = 1.0f;

        /* renamed from: t */
        public int f14178t = NeuQuant.maxnetpos;

        public C3334a() {
            Paint paint = new Paint();
            this.f14160b = paint;
            Paint paint2 = new Paint();
            this.f14161c = paint2;
            Paint paint3 = new Paint();
            this.f14162d = paint3;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* renamed from: a */
        public void m6905a(int i) {
            this.f14168j = i;
            this.f14179u = this.f14167i[i];
        }

        /* renamed from: b */
        public void m6904b(boolean z) {
            if (this.f14172n != z) {
                this.f14172n = z;
            }
        }
    }

    public C3333d(Context context) {
        Objects.requireNonNull(context);
        this.f14155c = context.getResources();
        C3334a aVar = new C3334a();
        this.f14153a = aVar;
        aVar.f14167i = f14152i;
        aVar.m6905a(0);
        aVar.f14166h = 2.5f;
        aVar.f14160b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new CircularProgressDrawable(this, aVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f14150g);
        ofFloat.addListener(new C3332c(this, aVar));
        this.f14156d = ofFloat;
    }

    /* renamed from: a */
    public void m6909a(float f, C3334a aVar, boolean z) {
        float f2;
        float f3;
        if (this.f14158f) {
            m6906d(f, aVar);
            float floor = (float) (Math.floor(aVar.f14171m / 0.8f) + 1.0d);
            float f4 = aVar.f14169k;
            float f5 = aVar.f14170l;
            aVar.f14163e = (((f5 - 0.01f) - f4) * f) + f4;
            aVar.f14164f = f5;
            float f6 = aVar.f14171m;
            aVar.f14165g = outline.m3639a(floor, f6, f, f6);
        } else if (f != 1.0f || z) {
            float f7 = aVar.f14171m;
            if (f < 0.5f) {
                f2 = aVar.f14169k;
                f3 = (f14151h.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f2;
            } else {
                float f8 = aVar.f14169k + 0.79f;
                f2 = f8 - (((1.0f - f14151h.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f3 = f8;
            }
            aVar.f14163e = f2;
            aVar.f14164f = f3;
            aVar.f14165g = (0.20999998f * f) + f7;
            this.f14154b = (f + this.f14157e) * 216.0f;
        }
    }

    /* renamed from: b */
    public final void m6908b(float f, float f2, float f3, float f4) {
        C3334a aVar = this.f14153a;
        float f5 = this.f14155c.getDisplayMetrics().density;
        float f6 = f2 * f5;
        aVar.f14166h = f6;
        aVar.f14160b.setStrokeWidth(f6);
        aVar.f14175q = f * f5;
        aVar.m6905a(0);
        aVar.f14176r = (int) (f3 * f5);
        aVar.f14177s = (int) (f4 * f5);
    }

    /* renamed from: c */
    public void m6907c(int i) {
        if (i == 0) {
            m6908b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m6908b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* renamed from: d */
    public void m6906d(float f, C3334a aVar) {
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = aVar.f14167i;
            int i = aVar.f14168j;
            int i2 = iArr[i];
            int i3 = iArr[(i + 1) % iArr.length];
            int i4 = (i2 >> 24) & NeuQuant.maxnetpos;
            int i5 = (i2 >> 16) & NeuQuant.maxnetpos;
            int i6 = (i2 >> 8) & NeuQuant.maxnetpos;
            int i7 = i2 & NeuQuant.maxnetpos;
            aVar.f14179u = ((i4 + ((int) ((((i3 >> 24) & NeuQuant.maxnetpos) - i4) * f2))) << 24) | ((i5 + ((int) ((((i3 >> 16) & NeuQuant.maxnetpos) - i5) * f2))) << 16) | ((i6 + ((int) ((((i3 >> 8) & NeuQuant.maxnetpos) - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & NeuQuant.maxnetpos) - i7))));
            return;
        }
        aVar.f14179u = aVar.f14167i[aVar.f14168j];
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f14154b, bounds.exactCenterX(), bounds.exactCenterY());
        C3334a aVar = this.f14153a;
        RectF rectF = aVar.f14159a;
        float f = aVar.f14175q;
        float f2 = (aVar.f14166h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((aVar.f14176r * aVar.f14174p) / 2.0f, aVar.f14166h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = aVar.f14163e;
        float f4 = aVar.f14165g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((aVar.f14164f + f4) * 360.0f) - f5;
        aVar.f14160b.setColor(aVar.f14179u);
        aVar.f14160b.setAlpha(aVar.f14178t);
        float f7 = aVar.f14166h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aVar.f14162d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, aVar.f14160b);
        if (aVar.f14172n) {
            Path path = aVar.f14173o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f14173o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            aVar.f14173o.moveTo(0.0f, 0.0f);
            aVar.f14173o.lineTo(aVar.f14176r * aVar.f14174p, 0.0f);
            Path path3 = aVar.f14173o;
            float f9 = aVar.f14174p;
            path3.lineTo((aVar.f14176r * f9) / 2.0f, aVar.f14177s * f9);
            aVar.f14173o.offset((rectF.centerX() + (Math.min(rectF.width(), rectF.height()) / 2.0f)) - ((aVar.f14176r * aVar.f14174p) / 2.0f), (aVar.f14166h / 2.0f) + rectF.centerY());
            aVar.f14173o.close();
            aVar.f14161c.setColor(aVar.f14179u);
            aVar.f14161c.setAlpha(aVar.f14178t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(aVar.f14173o, aVar.f14161c);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f14153a.f14178t;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14156d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f14153a.f14178t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f14153a.f14160b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f14156d.cancel();
        C3334a aVar = this.f14153a;
        float f = aVar.f14163e;
        aVar.f14169k = f;
        float f2 = aVar.f14164f;
        aVar.f14170l = f2;
        aVar.f14171m = aVar.f14165g;
        if (f2 != f) {
            this.f14158f = true;
            this.f14156d.setDuration(666L);
            this.f14156d.start();
            return;
        }
        aVar.m6905a(0);
        C3334a aVar2 = this.f14153a;
        aVar2.f14169k = 0.0f;
        aVar2.f14170l = 0.0f;
        aVar2.f14171m = 0.0f;
        aVar2.f14163e = 0.0f;
        aVar2.f14164f = 0.0f;
        aVar2.f14165g = 0.0f;
        this.f14156d.setDuration(1332L);
        this.f14156d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14156d.cancel();
        this.f14154b = 0.0f;
        this.f14153a.m6904b(false);
        this.f14153a.m6905a(0);
        C3334a aVar = this.f14153a;
        aVar.f14169k = 0.0f;
        aVar.f14170l = 0.0f;
        aVar.f14171m = 0.0f;
        aVar.f14163e = 0.0f;
        aVar.f14164f = 0.0f;
        aVar.f14165g = 0.0f;
        invalidateSelf();
    }
}
