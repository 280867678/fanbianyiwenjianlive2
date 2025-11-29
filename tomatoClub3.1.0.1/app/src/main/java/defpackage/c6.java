package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* compiled from: MarkerDrawable.java */
/* renamed from: c6  reason: default package */
/* loaded from: classes.dex */
public class c6 extends d6 implements Animatable {
    private long g;
    private float k;
    private float l;
    private int m;
    private int n;
    private int o;
    private b s;
    private float e = 0.0f;
    private boolean h = false;
    private boolean i = false;
    private int j = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
    Path p = new Path();

    /* renamed from: q  reason: collision with root package name */
    RectF f18q = new RectF();
    Matrix r = new Matrix();
    private final Runnable t = new a();
    private Interpolator f = new AccelerateDecelerateInterpolator();

    /* compiled from: MarkerDrawable.java */
    /* renamed from: c6$a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = uptimeMillis - c6.this.g;
            if (j < c6.this.j) {
                float interpolation = c6.this.f.getInterpolation(((float) j) / c6.this.j);
                c6 c6Var = c6.this;
                c6Var.scheduleSelf(c6Var.t, uptimeMillis + 16);
                c6.this.a(interpolation);
                return;
            }
            c6 c6Var2 = c6.this;
            c6Var2.unscheduleSelf(c6Var2.t);
            c6.this.i = false;
            c6.this.a(1.0f);
            c6.this.d();
        }
    }

    /* compiled from: MarkerDrawable.java */
    /* renamed from: c6$b */
    /* loaded from: classes.dex */
    public interface b {
        void a();

        void b();
    }

    public c6(@NonNull ColorStateList colorStateList, int i) {
        super(colorStateList);
        this.k = i;
        this.n = colorStateList.getColorForState(new int[]{16842910, 16842919}, colorStateList.getDefaultColor());
        this.o = colorStateList.getDefaultColor();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        a(rect);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        unscheduleSelf(this.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        b bVar = this.s;
        if (bVar == null) {
            return;
        }
        if (this.h) {
            bVar.a();
        } else {
            bVar.b();
        }
    }

    public void b(int i) {
        this.m = i;
    }

    public Path c() {
        return this.p;
    }

    public void b() {
        unscheduleSelf(this.t);
        this.h = false;
        float f = this.e;
        if (f < 1.0f) {
            this.i = true;
            this.l = f;
            this.j = (int) ((1.0f - f) * 250.0f);
            this.g = SystemClock.uptimeMillis();
            scheduleSelf(this.t, this.g + 16);
            return;
        }
        d();
    }

    public void a(int i, int i2) {
        this.n = i;
        this.o = i2;
    }

    @Override // defpackage.d6
    void a(Canvas canvas, Paint paint) {
        if (!this.p.isEmpty()) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(a(this.n, this.o, this.e));
            canvas.drawPath(this.p, paint);
        }
    }

    private void a(Rect rect) {
        float f = this.e;
        Path path = this.p;
        RectF rectF = this.f18q;
        Matrix matrix = this.r;
        path.reset();
        int min = Math.min(rect.width(), rect.height());
        float f2 = this.k;
        float f3 = f2 + ((min - f2) * f);
        float f4 = f3 / 2.0f;
        float f5 = 1.0f - f;
        float f6 = f4 * f5;
        float[] fArr = {f4, f4, f4, f4, f4, f4, f6, f6};
        int i = rect.left;
        int i2 = rect.top;
        rectF.set(i, i2, i + f3, i2 + f3);
        path.addRoundRect(rectF, fArr, Path.Direction.CCW);
        matrix.reset();
        matrix.postRotate(-45.0f, rect.left + f4, rect.top + f4);
        matrix.postTranslate((rect.width() - f3) / 2.0f, 0.0f);
        matrix.postTranslate(0.0f, ((rect.bottom - f3) - this.m) * f5);
        path.transform(matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f) {
        float f2 = this.l;
        this.e = f2 + (((this.h ? 0.0f : 1.0f) - f2) * f);
        a(getBounds());
        invalidateSelf();
    }

    public void a() {
        this.h = true;
        unscheduleSelf(this.t);
        float f = this.e;
        if (f > 0.0f) {
            this.i = true;
            this.l = f;
            this.j = 250 - ((int) ((1.0f - f) * 250.0f));
            this.g = SystemClock.uptimeMillis();
            scheduleSelf(this.t, this.g + 16);
            return;
        }
        d();
    }

    public void a(b bVar) {
        this.s = bVar;
    }

    private static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f) + (Color.alpha(i2) * f2)), (int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }
}
