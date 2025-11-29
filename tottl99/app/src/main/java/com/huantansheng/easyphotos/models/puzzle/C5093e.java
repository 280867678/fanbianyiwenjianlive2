package com.huantansheng.easyphotos.models.puzzle;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.e */
/* loaded from: classes.dex */
public class C5093e {

    /* renamed from: a */
    private static Xfermode f19836a = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);

    /* renamed from: b */
    private Drawable f19837b;

    /* renamed from: c */
    private Matrix f19838c;

    /* renamed from: e */
    private AbstractC5087a f19840e;

    /* renamed from: i */
    private float f19844i;

    /* renamed from: j */
    private float f19845j;

    /* renamed from: l */
    private final PointF f19847l;

    /* renamed from: n */
    private ValueAnimator f19849n;

    /* renamed from: o */
    private int f19850o = IjkMediaCodecInfo.RANK_SECURE;

    /* renamed from: d */
    private Matrix f19839d = new Matrix();

    /* renamed from: f */
    private Rect f19841f = new Rect(0, 0, mo18604r(), mo18602o());

    /* renamed from: g */
    private float[] f19842g = {0.0f, 0.0f, mo18604r(), 0.0f, mo18604r(), mo18602o(), 0.0f, mo18602o()};

    /* renamed from: h */
    private float[] f19843h = new float[8];

    /* renamed from: k */
    private final RectF f19846k = new RectF();

    /* renamed from: m */
    private final PointF f19848m = new PointF();

    /* renamed from: p */
    private Matrix f19851p = new Matrix();

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.e$a */
    /* loaded from: classes.dex */
    public class C5094a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ float f19852a;

        /* renamed from: b */
        final /* synthetic */ float f19853b;

        /* renamed from: c */
        final /* synthetic */ View f19854c;

        C5094a(float f, float f2, View view) {
            C5093e.this = r1;
            this.f19852a = f;
            this.f19853b = f2;
            this.f19854c = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C5093e.this.mo18590H(this.f19852a * ((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f19853b * ((Float) valueAnimator.getAnimatedValue()).floatValue());
            this.f19854c.invalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.e$b */
    /* loaded from: classes.dex */
    public class C5095b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ float f19856a;

        /* renamed from: b */
        final /* synthetic */ float f19857b;

        /* renamed from: c */
        final /* synthetic */ float f19858c;

        /* renamed from: d */
        final /* synthetic */ float f19859d;

        /* renamed from: e */
        final /* synthetic */ PointF f19860e;

        /* renamed from: f */
        final /* synthetic */ View f19861f;

        C5095b(float f, float f2, float f3, float f4, PointF pointF, View view) {
            C5093e.this = r1;
            this.f19856a = f;
            this.f19857b = f2;
            this.f19858c = f3;
            this.f19859d = f4;
            this.f19860e = pointF;
            this.f19861f = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float f = this.f19856a;
            float f2 = (((this.f19857b - f) * floatValue) + f) / f;
            float f3 = this.f19858c * floatValue;
            float f4 = this.f19859d * floatValue;
            C5093e.this.m22875J(f2, f2, this.f19860e);
            C5093e.this.mo18612z(f3, f4);
            this.f19861f.invalidate();
        }
    }

    public C5093e(Drawable drawable, AbstractC5087a abstractC5087a, Matrix matrix) {
        this.f19837b = drawable;
        this.f19840e = abstractC5087a;
        this.f19838c = matrix;
        this.f19847l = new PointF(abstractC5087a.mo18553n(), abstractC5087a.mo18549j());
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f19849n = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
    }

    /* renamed from: J */
    public void m22875J(float f, float f2, PointF pointF) {
        this.f19838c.set(this.f19839d);
        mo18611y(f, f2, pointF);
    }

    /* renamed from: b */
    private void m22877b(View view, float f, float f2) {
        this.f19849n.end();
        this.f19849n.removeAllUpdateListeners();
        this.f19849n.addUpdateListener(new C5094a(f, f2, view));
        this.f19849n.setDuration(this.f19850o);
        this.f19849n.start();
    }

    /* renamed from: h */
    private void m22878h(Canvas canvas, int i, boolean z) {
        if (!(this.f19837b instanceof BitmapDrawable)) {
            canvas.save();
            if (z) {
                canvas.clipPath(this.f19840e.mo18544e());
            }
            canvas.concat(this.f19838c);
            this.f19837b.setBounds(this.f19841f);
            this.f19837b.setAlpha(i);
            this.f19837b.draw(canvas);
            canvas.restore();
            return;
        }
        int saveLayer = canvas.saveLayer(null, null, 31);
        Bitmap bitmap = ((BitmapDrawable) this.f19837b).getBitmap();
        Paint paint = ((BitmapDrawable) this.f19837b).getPaint();
        paint.setColor(-1);
        paint.setAlpha(i);
        if (z) {
            canvas.drawPath(this.f19840e.mo18544e(), paint);
            paint.setXfermode(f19836a);
        }
        canvas.drawBitmap(bitmap, this.f19838c, paint);
        paint.setXfermode(null);
        canvas.restoreToCount(saveLayer);
    }

    /* renamed from: k */
    private RectF m22879k() {
        this.f19838c.mapRect(this.f19846k, new RectF(this.f19841f));
        return this.f19846k;
    }

    /* renamed from: l */
    private PointF m22880l() {
        m22879k();
        this.f19848m.x = this.f19846k.centerX();
        this.f19848m.y = this.f19846k.centerY();
        return this.f19848m;
    }

    /* renamed from: q */
    private float m22881q() {
        return C5090c.m22860g(this.f19838c);
    }

    /* renamed from: A */
    public void mo18583A() {
        this.f19839d.set(this.f19838c);
    }

    /* renamed from: B */
    public void mo18584B(Matrix matrix) {
        this.f19838c.set(matrix);
        mo18607u(null);
    }

    /* renamed from: C */
    public void mo18585C(int i) {
        this.f19850o = i;
    }

    /* renamed from: D */
    public void mo18586D(AbstractC5087a abstractC5087a) {
        this.f19840e = abstractC5087a;
    }

    /* renamed from: E */
    public void mo18587E(Drawable drawable) {
        this.f19837b = drawable;
        this.f19841f = new Rect(0, 0, mo18604r(), mo18602o());
        this.f19842g = new float[]{0.0f, 0.0f, mo18604r(), 0.0f, mo18604r(), mo18602o(), 0.0f, mo18602o()};
    }

    /* renamed from: F */
    public void mo18588F(float f) {
        this.f19844i = f;
    }

    /* renamed from: G */
    public void mo18589G(float f) {
        this.f19845j = f;
    }

    /* renamed from: H */
    public void mo18590H(float f, float f2) {
        this.f19838c.set(this.f19839d);
        mo18612z(f, f2);
    }

    /* renamed from: I */
    public void mo18591I(MotionEvent motionEvent, AbstractC5088b abstractC5088b) {
        float x = (motionEvent.getX() - this.f19844i) / 2.0f;
        float y = (motionEvent.getY() - this.f19845j) / 2.0f;
        if (!mo18593c()) {
            AbstractC5087a mo18599j = mo18599j();
            float m22862i = C5090c.m22862i(this) / m22881q();
            mo18611y(m22862i, m22862i, mo18599j.mo18543d());
            mo18583A();
            this.f19844i = motionEvent.getX();
            this.f19845j = motionEvent.getY();
        }
        if (abstractC5088b.mo18565k() == AbstractC5088b.EnumC5089a.HORIZONTAL) {
            mo18590H(0.0f, y);
        } else if (abstractC5088b.mo18565k() == AbstractC5088b.EnumC5089a.VERTICAL) {
            mo18590H(x, 0.0f);
        }
        RectF m22879k = m22879k();
        AbstractC5087a mo18599j2 = mo18599j();
        float mo18551l = m22879k.top > mo18599j2.mo18551l() ? mo18599j2.mo18551l() - m22879k.top : 0.0f;
        if (m22879k.bottom < mo18599j2.mo18554o()) {
            mo18551l = mo18599j2.mo18554o() - m22879k.bottom;
        }
        float mo18548i = m22879k.left > mo18599j2.mo18548i() ? mo18599j2.mo18548i() - m22879k.left : 0.0f;
        if (m22879k.right < mo18599j2.mo18552m()) {
            mo18548i = mo18599j2.mo18552m() - m22879k.right;
        }
        if (mo18548i == 0.0f && mo18551l == 0.0f) {
            return;
        }
        this.f19844i = motionEvent.getX();
        this.f19845j = motionEvent.getY();
        mo18612z(mo18548i, mo18551l);
        mo18583A();
    }

    /* renamed from: K */
    public void mo18592K(float f, float f2, PointF pointF, float f3, float f4) {
        this.f19838c.set(this.f19839d);
        mo18612z(f3, f4);
        mo18611y(f, f2, pointF);
    }

    /* renamed from: c */
    public boolean mo18593c() {
        return C5090c.m22860g(this.f19838c) >= C5090c.m22862i(this);
    }

    /* renamed from: d */
    public boolean mo18594d(float f, float f2) {
        return this.f19840e.mo18550k(f, f2);
    }

    /* renamed from: e */
    public boolean mo18595e(AbstractC5088b abstractC5088b) {
        return this.f19840e.mo18546g(abstractC5088b);
    }

    /* renamed from: f */
    public void mo18596f(Canvas canvas) {
        m22878h(canvas, 255, true);
    }

    /* renamed from: g */
    public void mo18597g(Canvas canvas, int i) {
        m22878h(canvas, i, false);
    }

    /* renamed from: i */
    public void mo18598i(View view, boolean z) {
        if (mo18606t()) {
            return;
        }
        mo18583A();
        float m22881q = m22881q();
        float m22862i = C5090c.m22862i(this);
        PointF pointF = new PointF();
        pointF.set(m22880l());
        this.f19851p.set(this.f19838c);
        float f = m22862i / m22881q;
        this.f19851p.postScale(f, f, pointF.x, pointF.y);
        RectF rectF = new RectF(this.f19841f);
        this.f19851p.mapRect(rectF);
        float f2 = 0.0f;
        float mo18548i = rectF.left > this.f19840e.mo18548i() ? this.f19840e.mo18548i() - rectF.left : 0.0f;
        if (rectF.top > this.f19840e.mo18551l()) {
            f2 = this.f19840e.mo18551l() - rectF.top;
        }
        if (rectF.right < this.f19840e.mo18552m()) {
            mo18548i = this.f19840e.mo18552m() - rectF.right;
        }
        float f3 = mo18548i;
        float mo18554o = rectF.bottom < this.f19840e.mo18554o() ? this.f19840e.mo18554o() - rectF.bottom : f2;
        this.f19849n.end();
        this.f19849n.removeAllUpdateListeners();
        this.f19849n.addUpdateListener(new C5095b(m22881q, m22862i, f3, mo18554o, pointF, view));
        this.f19849n.setDuration(z ? 0L : this.f19850o);
        this.f19849n.start();
    }

    /* renamed from: j */
    public AbstractC5087a mo18599j() {
        return this.f19840e;
    }

    /* renamed from: m */
    public float[] mo18600m() {
        this.f19838c.mapPoints(this.f19843h, this.f19842g);
        return this.f19843h;
    }

    /* renamed from: n */
    public Drawable mo18601n() {
        return this.f19837b;
    }

    /* renamed from: o */
    public int mo18602o() {
        return this.f19837b.getIntrinsicHeight();
    }

    /* renamed from: p */
    public float mo18603p() {
        return C5090c.m22859f(this.f19838c);
    }

    /* renamed from: r */
    public int mo18604r() {
        return this.f19837b.getIntrinsicWidth();
    }

    /* renamed from: s */
    public boolean mo18605s() {
        return this.f19849n.isRunning();
    }

    /* renamed from: t */
    public boolean mo18606t() {
        RectF m22879k = m22879k();
        return m22879k.left <= this.f19840e.mo18548i() && m22879k.top <= this.f19840e.mo18551l() && m22879k.right >= this.f19840e.mo18552m() && m22879k.bottom >= this.f19840e.mo18554o();
    }

    /* renamed from: u */
    public void mo18607u(View view) {
        if (mo18606t()) {
            return;
        }
        mo18583A();
        RectF m22879k = m22879k();
        float f = 0.0f;
        float mo18548i = m22879k.left > this.f19840e.mo18548i() ? this.f19840e.mo18548i() - m22879k.left : 0.0f;
        if (m22879k.top > this.f19840e.mo18551l()) {
            f = this.f19840e.mo18551l() - m22879k.top;
        }
        if (m22879k.right < this.f19840e.mo18552m()) {
            mo18548i = this.f19840e.mo18552m() - m22879k.right;
        }
        if (m22879k.bottom < this.f19840e.mo18554o()) {
            f = this.f19840e.mo18554o() - m22879k.bottom;
        }
        if (view == null) {
            mo18612z(mo18548i, f);
        } else {
            m22877b(view, mo18548i, f);
        }
    }

    /* renamed from: v */
    public void mo18608v() {
        this.f19838c.postScale(-1.0f, 1.0f, this.f19840e.mo18553n(), this.f19840e.mo18549j());
    }

    /* renamed from: w */
    public void mo18609w() {
        this.f19838c.postScale(1.0f, -1.0f, this.f19840e.mo18553n(), this.f19840e.mo18549j());
    }

    /* renamed from: x */
    public void mo18610x(float f) {
        this.f19838c.postRotate(f, this.f19840e.mo18553n(), this.f19840e.mo18549j());
        float m22862i = C5090c.m22862i(this);
        if (m22881q() < m22862i) {
            PointF pointF = new PointF();
            pointF.set(m22880l());
            mo18611y(m22862i / m22881q(), m22862i / m22881q(), pointF);
        }
        if (!C5090c.m22863j(this, mo18603p())) {
            float[] m22854a = C5090c.m22854a(this);
            mo18612z(-(m22854a[0] + m22854a[2]), -(m22854a[1] + m22854a[3]));
        }
    }

    /* renamed from: y */
    void mo18611y(float f, float f2, PointF pointF) {
        this.f19838c.postScale(f, f2, pointF.x, pointF.y);
    }

    /* renamed from: z */
    void mo18612z(float f, float f2) {
        this.f19838c.postTranslate(f, f2);
    }
}
