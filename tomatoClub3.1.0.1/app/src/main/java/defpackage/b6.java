package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* compiled from: AlmostRippleDrawable.java */
/* renamed from: b6  reason: default package */
/* loaded from: classes.dex */
public class b6 extends d6 implements Animatable {
    private long g;
    private float k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private float e = 0.0f;
    private boolean h = false;
    private boolean i = false;
    private int j = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;

    /* renamed from: q  reason: collision with root package name */
    private final Runnable f15q = new a();
    private Interpolator f = new AccelerateDecelerateInterpolator();

    /* compiled from: AlmostRippleDrawable.java */
    /* renamed from: b6$a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = uptimeMillis - b6.this.g;
            if (j < b6.this.j) {
                float interpolation = b6.this.f.getInterpolation(((float) j) / b6.this.j);
                b6 b6Var = b6.this;
                b6Var.scheduleSelf(b6Var.f15q, uptimeMillis + 16);
                b6.this.a(interpolation);
                return;
            }
            b6 b6Var2 = b6.this;
            b6Var2.unscheduleSelf(b6Var2.f15q);
            b6.this.i = false;
            b6.this.a(1.0f);
        }
    }

    public b6(@NonNull ColorStateList colorStateList) {
        super(colorStateList);
        b(colorStateList);
    }

    private int b(int i) {
        return (i * 100) >> 8;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.i;
    }

    @Override // defpackage.d6, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        boolean z = false;
        for (int i : getState()) {
            if (i == 16842919) {
                z = true;
            }
        }
        super.setState(iArr);
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        for (int i2 : iArr) {
            if (i2 == 16842908) {
                z4 = true;
            } else if (i2 == 16842919) {
                z3 = true;
            } else if (i2 == 16842910) {
                z2 = false;
            }
        }
        if (z2) {
            unscheduleSelf(this.f15q);
            this.o = this.n;
            this.p = 0;
            this.e = 0.5f;
            invalidateSelf();
        } else if (z3) {
            b();
            int i3 = this.l;
            this.p = i3;
            this.o = i3;
        } else if (z) {
            int i4 = this.l;
            this.p = i4;
            this.o = i4;
            a();
        } else if (z4) {
            this.o = this.m;
            this.p = 0;
            this.e = 1.0f;
            invalidateSelf();
        } else {
            this.o = 0;
            this.p = 0;
            this.e = 0.0f;
            invalidateSelf();
        }
        return true;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
    }

    public void b(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.m = colorStateList.getColorForState(new int[]{16842910, 16842908}, defaultColor);
        this.l = colorStateList.getColorForState(new int[]{16842910, 16842919}, defaultColor);
        this.n = colorStateList.getColorForState(new int[]{-16842910}, defaultColor);
        this.m = a(130, this.m);
        this.l = a(130, this.l);
        this.n = a(130, this.n);
    }

    private static int a(int i, int i2) {
        return Color.argb((Color.alpha(i2) * (i + (i >> 7))) >> 8, Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    @Override // defpackage.d6
    public void a(Canvas canvas, Paint paint) {
        Rect bounds = getBounds();
        int min = Math.min(bounds.width(), bounds.height());
        float f = this.e;
        int i = this.o;
        int i2 = this.p;
        float f2 = min / 2;
        float f3 = f2 * f;
        if (f > 0.0f) {
            if (i2 != 0) {
                paint.setColor(i2);
                paint.setAlpha(b(Color.alpha(i2)));
                canvas.drawCircle(bounds.centerX(), bounds.centerY(), f2, paint);
            }
            if (i != 0) {
                paint.setColor(i);
                paint.setAlpha(a(Color.alpha(i)));
                canvas.drawCircle(bounds.centerX(), bounds.centerY(), f3, paint);
            }
        }
    }

    public void b() {
        unscheduleSelf(this.f15q);
        float f = this.e;
        if (f < 1.0f) {
            this.h = false;
            this.i = true;
            this.k = f;
            this.j = (int) ((1.0f - ((this.k - 0.0f) / 1.0f)) * 250.0f);
            this.g = SystemClock.uptimeMillis();
            scheduleSelf(this.f15q, this.g + 16);
        }
    }

    public void a() {
        unscheduleSelf(this.f15q);
        float f = this.e;
        if (f > 0.0f) {
            this.h = true;
            this.i = true;
            this.k = f;
            this.j = (int) ((1.0f - ((this.k - 1.0f) / (-1.0f))) * 250.0f);
            this.g = SystemClock.uptimeMillis();
            scheduleSelf(this.f15q, this.g + 16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f) {
        float f2 = this.k;
        this.e = f2 + (((this.h ? 0.0f : 1.0f) - f2) * f);
        invalidateSelf();
    }
}
