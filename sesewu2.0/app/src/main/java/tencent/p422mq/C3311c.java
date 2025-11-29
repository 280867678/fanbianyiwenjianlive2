package tencent.p422mq;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p799z0.FastOutSlowInInterpolator;

/* compiled from: MaterialProgressDrawable.java */
/* renamed from: tencent.mq.c */
/* loaded from: classes.dex */
public class C3311c extends Drawable implements Animatable {

    /* renamed from: j */
    public static final Interpolator f13957j = new LinearInterpolator();

    /* renamed from: k */
    public static final Interpolator f13958k = new FastOutSlowInInterpolator();

    /* renamed from: l */
    public static final int[] f13959l = {-16777216};

    /* renamed from: a */
    public final List<Animation> f13960a = new ArrayList();

    /* renamed from: b */
    public final C3312a f13961b;

    /* renamed from: c */
    public float f13962c;

    /* renamed from: d */
    public View f13963d;

    /* renamed from: e */
    public Animation f13964e;

    /* renamed from: f */
    public float f13965f;

    /* renamed from: g */
    public float f13966g;

    /* renamed from: h */
    public float f13967h;

    /* renamed from: i */
    public boolean f13968i;

    /* compiled from: MaterialProgressDrawable.java */
    /* renamed from: tencent.mq.c$a */
    /* loaded from: classes.dex */
    public class C3312a {

        /* renamed from: b */
        public final Paint f13970b;

        /* renamed from: c */
        public final Paint f13971c;

        /* renamed from: i */
        public int[] f13977i;

        /* renamed from: j */
        public int f13978j;

        /* renamed from: k */
        public float f13979k;

        /* renamed from: l */
        public float f13980l;

        /* renamed from: m */
        public float f13981m;

        /* renamed from: n */
        public boolean f13982n;

        /* renamed from: o */
        public Path f13983o;

        /* renamed from: p */
        public float f13984p;

        /* renamed from: q */
        public double f13985q;

        /* renamed from: r */
        public int f13986r;

        /* renamed from: s */
        public int f13987s;

        /* renamed from: t */
        public int f13988t;

        /* renamed from: a */
        public final RectF f13969a = new RectF();

        /* renamed from: d */
        public float f13972d = 0.0f;

        /* renamed from: e */
        public float f13973e = 0.0f;

        /* renamed from: f */
        public float f13974f = 0.0f;

        /* renamed from: g */
        public float f13975g = 5.0f;

        /* renamed from: h */
        public float f13976h = 2.5f;

        public C3312a(C3311c cVar) {
            Paint paint = new Paint();
            this.f13970b = paint;
            Paint paint2 = new Paint();
            this.f13971c = paint2;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        /* renamed from: a */
        public void m6985a(int i) {
            this.f13978j = i;
            this.f13988t = this.f13977i[i];
        }
    }

    public C3311c(View view) {
        C3312a aVar = new C3312a(this);
        this.f13961b = aVar;
        this.f13963d = view;
        m6991a(f13959l);
        m6989c(40, 40, 8.75f, 2.5f, 10.0f, 5.0f);
        MaterialProgressDrawable aVar2 = new MaterialProgressDrawable(this, aVar);
        aVar2.setRepeatCount(-1);
        aVar2.setRepeatMode(1);
        aVar2.setInterpolator(f13957j);
        aVar2.setAnimationListener(new animationAnimation$AnimationListenerC3310b(this, aVar));
        this.f13964e = aVar2;
    }

    /* renamed from: a */
    public void m6991a(int... iArr) {
        C3312a aVar = this.f13961b;
        aVar.f13977i = iArr;
        aVar.m6985a(0);
    }

    /* renamed from: b */
    public void m6990b(float f) {
        this.f13961b.f13974f = f;
        invalidateSelf();
    }

    /* renamed from: c */
    public final void m6989c(int i, int i2, float f, float f2, float f3, float f4) {
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        this.f13966g = i * f5;
        this.f13967h = i2 * f5;
        this.f13961b.m6985a(0);
        float f6 = f2 * f5;
        this.f13961b.f13970b.setStrokeWidth(f6);
        C3312a aVar = this.f13961b;
        aVar.f13975g = f6;
        aVar.f13985q = f * f5;
        aVar.f13986r = (int) (f3 * f5);
        aVar.f13987s = (int) (f4 * f5);
        Objects.requireNonNull(aVar);
        float min = Math.min((int) this.f13966g, (int) this.f13967h);
        double d = aVar.f13985q;
        aVar.f13976h = (float) ((d <= 0.0d || min < 0.0f) ? Math.ceil(aVar.f13975g / 2.0f) : (min / 2.0f) - d);
        invalidateSelf();
    }

    /* renamed from: d */
    public void m6988d(float f, float f2) {
        C3312a aVar = this.f13961b;
        aVar.f13972d = f;
        aVar.f13973e = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int save = canvas.save();
        canvas.rotate(this.f13962c, bounds.exactCenterX(), bounds.exactCenterY());
        C3312a aVar = this.f13961b;
        RectF rectF = aVar.f13969a;
        rectF.set(bounds);
        float f = aVar.f13976h;
        rectF.inset(f, f);
        float f2 = aVar.f13972d;
        float f3 = aVar.f13974f;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((aVar.f13973e + f3) * 360.0f) - f4;
        if (f5 != 0.0f) {
            aVar.f13970b.setColor(aVar.f13988t);
            canvas.drawArc(rectF, f4, f5, false, aVar.f13970b);
        }
        if (aVar.f13982n) {
            Path path = aVar.f13983o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f13983o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float f6 = (((int) aVar.f13976h) / 2) * aVar.f13984p;
            float cos = (float) ((Math.cos(0.0d) * aVar.f13985q) + bounds.exactCenterX());
            double d = aVar.f13985q;
            aVar.f13983o.moveTo(0.0f, 0.0f);
            aVar.f13983o.lineTo(aVar.f13986r * aVar.f13984p, 0.0f);
            Path path3 = aVar.f13983o;
            float f7 = aVar.f13984p;
            path3.lineTo((aVar.f13986r * f7) / 2.0f, aVar.f13987s * f7);
            aVar.f13983o.offset(cos - f6, (float) ((Math.sin(0.0d) * d) + bounds.exactCenterY()));
            aVar.f13983o.close();
            aVar.f13971c.setColor(aVar.f13988t);
            canvas.rotate((f4 + f5) - 5.0f, bounds.exactCenterX(), bounds.exactCenterY());
            canvas.drawPath(aVar.f13983o, aVar.f13971c);
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: e */
    public void m6987e(boolean z) {
        C3312a aVar = this.f13961b;
        if (aVar.f13982n != z) {
            aVar.f13982n = z;
            invalidateSelf();
        }
    }

    /* renamed from: f */
    public void m6986f(float f, C3312a aVar) {
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = aVar.f13977i;
            int i = aVar.f13978j;
            int i2 = iArr[i];
            int i3 = iArr[(i + 1) % iArr.length];
            int i4 = (i2 >> 24) & NeuQuant.maxnetpos;
            int i5 = (i2 >> 16) & NeuQuant.maxnetpos;
            int i6 = (i2 >> 8) & NeuQuant.maxnetpos;
            int i7 = i2 & NeuQuant.maxnetpos;
            aVar.f13988t = ((i4 + ((int) ((((i3 >> 24) & NeuQuant.maxnetpos) - i4) * f2))) << 24) | ((i5 + ((int) ((((i3 >> 16) & NeuQuant.maxnetpos) - i5) * f2))) << 16) | ((i6 + ((int) ((((i3 >> 8) & NeuQuant.maxnetpos) - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & NeuQuant.maxnetpos) - i7))));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f13967h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.f13966g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        List<Animation> list = this.f13960a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Animation animation = list.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13961b.f13970b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f13964e.reset();
        C3312a aVar = this.f13961b;
        float f = aVar.f13972d;
        aVar.f13979k = f;
        float f2 = aVar.f13973e;
        aVar.f13980l = f2;
        aVar.f13981m = aVar.f13974f;
        if (f2 != f) {
            this.f13968i = true;
            this.f13964e.setDuration(666L);
            this.f13963d.startAnimation(this.f13964e);
            return;
        }
        aVar.m6985a(0);
        C3312a aVar2 = this.f13961b;
        aVar2.f13979k = 0.0f;
        aVar2.f13980l = 0.0f;
        aVar2.f13981m = 0.0f;
        aVar2.f13972d = 0.0f;
        aVar2.f13973e = 0.0f;
        aVar2.f13974f = 0.0f;
        this.f13964e.setDuration(1332L);
        this.f13963d.startAnimation(this.f13964e);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f13963d.clearAnimation();
        this.f13961b.m6985a(0);
        C3312a aVar = this.f13961b;
        aVar.f13979k = 0.0f;
        aVar.f13980l = 0.0f;
        aVar.f13981m = 0.0f;
        aVar.f13972d = 0.0f;
        aVar.f13973e = 0.0f;
        aVar.f13974f = 0.0f;
        m6987e(false);
        this.f13962c = 0.0f;
        invalidateSelf();
    }
}
