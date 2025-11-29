package com.faceunity.beautycontrolview.seekbar.internal.p161b;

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
import android.support.annotation.AbstractC0208af;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* renamed from: com.faceunity.beautycontrolview.seekbar.internal.b.b */
/* loaded from: classes4.dex */
public class C4721b extends AbstractC4724c implements Animatable {

    /* renamed from: d */
    private static final long f13824d = 16;

    /* renamed from: e */
    private static final int f13825e = 250;

    /* renamed from: h */
    private long f13831h;

    /* renamed from: l */
    private float f13835l;

    /* renamed from: m */
    private float f13836m;

    /* renamed from: n */
    private int f13837n;

    /* renamed from: o */
    private int f13838o;

    /* renamed from: p */
    private int f13839p;

    /* renamed from: q */
    private AbstractC4723a f13840q;

    /* renamed from: f */
    private float f13829f = 0.0f;

    /* renamed from: i */
    private boolean f13832i = false;

    /* renamed from: j */
    private boolean f13833j = false;

    /* renamed from: k */
    private int f13834k = 250;

    /* renamed from: a */
    Path f13826a = new Path();

    /* renamed from: b */
    RectF f13827b = new RectF();

    /* renamed from: c */
    Matrix f13828c = new Matrix();

    /* renamed from: r */
    private final Runnable f13841r = new Runnable() { // from class: com.faceunity.beautycontrolview.seekbar.internal.b.b.1
        @Override // java.lang.Runnable
        public void run() {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = uptimeMillis - C4721b.this.f13831h;
            if (j < C4721b.this.f13834k) {
                float interpolation = C4721b.this.f13830g.getInterpolation(((float) j) / C4721b.this.f13834k);
                C4721b bVar = C4721b.this;
                bVar.scheduleSelf(bVar.f13841r, uptimeMillis + 16);
                C4721b.this.m54947a(interpolation);
                return;
            }
            C4721b bVar2 = C4721b.this;
            bVar2.unscheduleSelf(bVar2.f13841r);
            C4721b.this.f13833j = false;
            C4721b.this.m54947a(1.0f);
            C4721b.this.m54934d();
        }
    };

    /* renamed from: g */
    private Interpolator f13830g = new AccelerateDecelerateInterpolator();

    /* renamed from: com.faceunity.beautycontrolview.seekbar.internal.b.b$a */
    /* loaded from: classes4.dex */
    public interface AbstractC4723a {
        /* renamed from: a */
        void mo54931a();

        /* renamed from: b */
        void mo54930b();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }

    public C4721b(@AbstractC0208af ColorStateList colorStateList, int i) {
        super(colorStateList);
        this.f13835l = i;
        this.f13838o = colorStateList.getColorForState(new int[]{16842910, 16842919}, colorStateList.getDefaultColor());
        this.f13839p = colorStateList.getDefaultColor();
    }

    /* renamed from: a */
    public void m54946a(int i) {
        this.f13837n = i;
    }

    /* renamed from: a */
    public void m54945a(int i, int i2) {
        this.f13838o = i;
        this.f13839p = i2;
    }

    @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.AbstractC4724c
    /* renamed from: a */
    void mo54922a(Canvas canvas, Paint paint) {
        if (!this.f13826a.isEmpty()) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(m54944a(this.f13838o, this.f13839p, this.f13829f));
            canvas.drawPath(this.f13826a, paint);
        }
    }

    /* renamed from: a */
    public Path m54948a() {
        return this.f13826a;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m54943a(rect);
    }

    /* renamed from: a */
    private void m54943a(Rect rect) {
        float f = this.f13829f;
        Path path = this.f13826a;
        RectF rectF = this.f13827b;
        Matrix matrix = this.f13828c;
        path.reset();
        int min = Math.min(rect.width(), rect.height());
        float f2 = this.f13835l;
        float f3 = f2 + ((min - f2) * f);
        float f4 = f3 / 2.0f;
        float f5 = 1.0f - f;
        float f6 = f4 * f5;
        rectF.set(rect.left, rect.top, rect.left + f3, rect.top + f3);
        path.addRoundRect(rectF, new float[]{f4, f4, f4, f4, f4, f4, f6, f6}, Path.Direction.CCW);
        matrix.reset();
        matrix.postRotate(-45.0f, rect.left + f4, rect.top + f4);
        matrix.postTranslate((rect.width() - f3) / 2.0f, 0.0f);
        matrix.postTranslate(0.0f, ((rect.bottom - f3) - this.f13837n) * f5);
        path.transform(matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m54947a(float f) {
        float f2 = this.f13836m;
        this.f13829f = f2 + (((this.f13832i ? 0.0f : 1.0f) - f2) * f);
        m54943a(getBounds());
        invalidateSelf();
    }

    /* renamed from: b */
    public void m54938b() {
        unscheduleSelf(this.f13841r);
        this.f13832i = false;
        float f = this.f13829f;
        if (f < 1.0f) {
            this.f13833j = true;
            this.f13836m = f;
            this.f13834k = (int) ((1.0f - f) * 250.0f);
            this.f13831h = SystemClock.uptimeMillis();
            scheduleSelf(this.f13841r, this.f13831h + 16);
            return;
        }
        m54934d();
    }

    /* renamed from: c */
    public void m54936c() {
        this.f13832i = true;
        unscheduleSelf(this.f13841r);
        float f = this.f13829f;
        if (f > 0.0f) {
            this.f13833j = true;
            this.f13836m = f;
            this.f13834k = 250 - ((int) ((1.0f - f) * 250.0f));
            this.f13831h = SystemClock.uptimeMillis();
            scheduleSelf(this.f13841r, this.f13831h + 16);
            return;
        }
        m54934d();
    }

    /* renamed from: a */
    public void m54942a(AbstractC4723a aVar) {
        this.f13840q = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m54934d() {
        AbstractC4723a aVar = this.f13840q;
        if (aVar == null) {
            return;
        }
        if (this.f13832i) {
            aVar.mo54931a();
        } else {
            aVar.mo54930b();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        unscheduleSelf(this.f13841r);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13833j;
    }

    /* renamed from: a */
    private static int m54944a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f) + (Color.alpha(i2) * f2)), (int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }
}
