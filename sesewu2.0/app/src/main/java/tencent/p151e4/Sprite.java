package tencent.p151e4;

import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p087c4.FloatProperty;
import tencent.p087c4.IntProperty;

/* renamed from: tencent.e4.f */
/* loaded from: classes.dex */
public abstract class Sprite extends Drawable implements ValueAnimator.AnimatorUpdateListener, Animatable, Drawable.Callback {

    /* renamed from: d */
    public float f8221d;

    /* renamed from: e */
    public float f8222e;

    /* renamed from: f */
    public int f8223f;

    /* renamed from: g */
    public int f8224g;

    /* renamed from: h */
    public int f8225h;

    /* renamed from: i */
    public int f8226i;

    /* renamed from: j */
    public int f8227j;

    /* renamed from: k */
    public int f8228k;

    /* renamed from: l */
    public float f8229l;

    /* renamed from: m */
    public float f8230m;

    /* renamed from: n */
    public ValueAnimator f8231n;

    /* renamed from: s */
    public static final Rect f8210s = new Rect();

    /* renamed from: t */
    public static final Property<Sprite, Integer> f8211t = new C1699c("rotateX");

    /* renamed from: u */
    public static final Property<Sprite, Integer> f8212u = new C1700d("rotate");

    /* renamed from: v */
    public static final Property<Sprite, Integer> f8213v = new C1701e("rotateY");

    /* renamed from: w */
    public static final Property<Sprite, Float> f8214w = new C1704h("translateXPercentage");

    /* renamed from: x */
    public static final Property<Sprite, Float> f8215x = new C1705i("translateYPercentage");

    /* renamed from: y */
    public static final Property<Sprite, Float> f8216y = new C1707k("scaleY");

    /* renamed from: z */
    public static final Property<Sprite, Float> f8217z = new C1697a("scale");

    /* renamed from: A */
    public static final Property<Sprite, Integer> f8209A = new C1698b("alpha");

    /* renamed from: a */
    public float f8218a = 1.0f;

    /* renamed from: b */
    public float f8219b = 1.0f;

    /* renamed from: c */
    public float f8220c = 1.0f;

    /* renamed from: o */
    public int f8232o = NeuQuant.maxnetpos;

    /* renamed from: p */
    public Rect f8233p = f8210s;

    /* renamed from: q */
    public Camera f8234q = new Camera();

    /* renamed from: r */
    public Matrix f8235r = new Matrix();

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$a */
    /* loaded from: classes.dex */
    public static class C1697a extends FloatProperty<Sprite> {
        public C1697a(String str) {
            super(str);
        }

        @Override // tencent.p087c4.FloatProperty
        /* renamed from: a */
        public void mo8943a(Sprite fVar, float f) {
            Sprite fVar2 = fVar;
            fVar2.f8218a = f;
            fVar2.f8219b = f;
            fVar2.f8220c = f;
        }

        @Override // android.util.Property
        public Float get(Object obj) {
            return Float.valueOf(((Sprite) obj).f8218a);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$b */
    /* loaded from: classes.dex */
    public static class C1698b extends IntProperty<Sprite> {
        public C1698b(String str) {
            super(str);
        }

        @Override // tencent.p087c4.IntProperty
        /* renamed from: a */
        public void mo8944a(Sprite fVar, int i) {
            fVar.setAlpha(i);
        }

        @Override // android.util.Property
        public Integer get(Object obj) {
            return Integer.valueOf(((Sprite) obj).f8232o);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$c */
    /* loaded from: classes.dex */
    public static class C1699c extends IntProperty<Sprite> {
        public C1699c(String str) {
            super(str);
        }

        @Override // tencent.p087c4.IntProperty
        /* renamed from: a */
        public void mo8944a(Sprite fVar, int i) {
            fVar.f8224g = i;
        }

        @Override // android.util.Property
        public Integer get(Object obj) {
            return Integer.valueOf(((Sprite) obj).f8224g);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$d */
    /* loaded from: classes.dex */
    public static class C1700d extends IntProperty<Sprite> {
        public C1700d(String str) {
            super(str);
        }

        @Override // tencent.p087c4.IntProperty
        /* renamed from: a */
        public void mo8944a(Sprite fVar, int i) {
            fVar.f8228k = i;
        }

        @Override // android.util.Property
        public Integer get(Object obj) {
            return Integer.valueOf(((Sprite) obj).f8228k);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$e */
    /* loaded from: classes.dex */
    public static class C1701e extends IntProperty<Sprite> {
        public C1701e(String str) {
            super(str);
        }

        @Override // tencent.p087c4.IntProperty
        /* renamed from: a */
        public void mo8944a(Sprite fVar, int i) {
            fVar.f8225h = i;
        }

        @Override // android.util.Property
        public Integer get(Object obj) {
            return Integer.valueOf(((Sprite) obj).f8225h);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$f */
    /* loaded from: classes.dex */
    public static class C1702f extends IntProperty<Sprite> {
        public C1702f(String str) {
            super(str);
        }

        @Override // tencent.p087c4.IntProperty
        /* renamed from: a */
        public void mo8944a(Sprite fVar, int i) {
            fVar.f8226i = i;
        }

        @Override // android.util.Property
        public Integer get(Object obj) {
            return Integer.valueOf(((Sprite) obj).f8226i);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$g */
    /* loaded from: classes.dex */
    public static class C1703g extends IntProperty<Sprite> {
        public C1703g(String str) {
            super(str);
        }

        @Override // tencent.p087c4.IntProperty
        /* renamed from: a */
        public void mo8944a(Sprite fVar, int i) {
            fVar.f8227j = i;
        }

        @Override // android.util.Property
        public Integer get(Object obj) {
            return Integer.valueOf(((Sprite) obj).f8227j);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$h */
    /* loaded from: classes.dex */
    public static class C1704h extends FloatProperty<Sprite> {
        public C1704h(String str) {
            super(str);
        }

        @Override // tencent.p087c4.FloatProperty
        /* renamed from: a */
        public void mo8943a(Sprite fVar, float f) {
            fVar.f8229l = f;
        }

        @Override // android.util.Property
        public Float get(Object obj) {
            return Float.valueOf(((Sprite) obj).f8229l);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$i */
    /* loaded from: classes.dex */
    public static class C1705i extends FloatProperty<Sprite> {
        public C1705i(String str) {
            super(str);
        }

        @Override // tencent.p087c4.FloatProperty
        /* renamed from: a */
        public void mo8943a(Sprite fVar, float f) {
            fVar.f8230m = f;
        }

        @Override // android.util.Property
        public Float get(Object obj) {
            return Float.valueOf(((Sprite) obj).f8230m);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$j */
    /* loaded from: classes.dex */
    public static class C1706j extends FloatProperty<Sprite> {
        public C1706j(String str) {
            super(str);
        }

        @Override // tencent.p087c4.FloatProperty
        /* renamed from: a */
        public void mo8943a(Sprite fVar, float f) {
            fVar.f8219b = f;
        }

        @Override // android.util.Property
        public Float get(Object obj) {
            return Float.valueOf(((Sprite) obj).f8219b);
        }
    }

    /* compiled from: Sprite.java */
    /* renamed from: tencent.e4.f$k */
    /* loaded from: classes.dex */
    public static class C1707k extends FloatProperty<Sprite> {
        public C1707k(String str) {
            super(str);
        }

        @Override // tencent.p087c4.FloatProperty
        /* renamed from: a */
        public void mo8943a(Sprite fVar, float f) {
            fVar.f8220c = f;
        }

        @Override // android.util.Property
        public Float get(Object obj) {
            return Float.valueOf(((Sprite) obj).f8220c);
        }
    }

    static {
        new C1702f("translateX");
        new C1703g("translateY");
        new C1706j("scaleX");
    }

    /* renamed from: a */
    public Rect m8947a(Rect rect) {
        int min = Math.min(rect.width(), rect.height());
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        int i = min / 2;
        return new Rect(centerX - i, centerY - i, centerX + i, centerY + i);
    }

    /* renamed from: b */
    public abstract void mo8942b(Canvas canvas);

    /* renamed from: c */
    public abstract int mo8941c();

    /* renamed from: d */
    public abstract ValueAnimator mo8727d();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i = this.f8226i;
        if (i == 0) {
            i = (int) (getBounds().width() * this.f8229l);
        }
        int i2 = this.f8227j;
        if (i2 == 0) {
            i2 = (int) (getBounds().height() * this.f8230m);
        }
        canvas.translate(i, i2);
        canvas.scale(this.f8219b, this.f8220c, this.f8221d, this.f8222e);
        canvas.rotate(this.f8228k, this.f8221d, this.f8222e);
        if (!(this.f8224g == 0 && this.f8225h == 0)) {
            this.f8234q.save();
            this.f8234q.rotateX(this.f8224g);
            this.f8234q.rotateY(this.f8225h);
            this.f8234q.getMatrix(this.f8235r);
            this.f8235r.preTranslate(-this.f8221d, -this.f8222e);
            this.f8235r.postTranslate(this.f8221d, this.f8222e);
            this.f8234q.restore();
            canvas.concat(this.f8235r);
        }
        mo8942b(canvas);
    }

    /* renamed from: e */
    public abstract void mo8940e(int i);

    /* renamed from: f */
    public void m8946f(int i, int i2, int i3, int i4) {
        Rect rect = new Rect(i, i2, i3, i4);
        this.f8233p = rect;
        this.f8221d = rect.centerX();
        this.f8222e = this.f8233p.centerY();
    }

    /* renamed from: g */
    public void m8945g(float f) {
        this.f8218a = f;
        this.f8219b = f;
        this.f8220c = f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f8232o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ValueAnimator valueAnimator = this.f8231n;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m8946f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f8232o = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        ValueAnimator valueAnimator = this.f8231n;
        if (!(valueAnimator != null && valueAnimator.isStarted())) {
            if (this.f8231n == null) {
                this.f8231n = mo8727d();
            }
            ValueAnimator valueAnimator2 = this.f8231n;
            if (valueAnimator2 != null) {
                valueAnimator2.addUpdateListener(this);
                this.f8231n.setStartDelay(this.f8223f);
            }
            ValueAnimator valueAnimator3 = this.f8231n;
            this.f8231n = valueAnimator3;
            if (valueAnimator3 != null) {
                if (!valueAnimator3.isStarted()) {
                    valueAnimator3.start();
                }
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        ValueAnimator valueAnimator = this.f8231n;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.f8231n.removeAllUpdateListeners();
            this.f8231n.end();
            this.f8218a = 1.0f;
            this.f8224g = 0;
            this.f8225h = 0;
            this.f8226i = 0;
            this.f8227j = 0;
            this.f8228k = 0;
            this.f8229l = 0.0f;
            this.f8230m = 0.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
