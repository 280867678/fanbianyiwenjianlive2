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
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.e */
/* loaded from: classes.dex */
public class C5191e {

    /* renamed from: a */
    private static Xfermode f20022a = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);

    /* renamed from: b */
    private Drawable f20023b;

    /* renamed from: c */
    private Matrix f20024c;

    /* renamed from: e */
    private AbstractC5185a f20026e;

    /* renamed from: i */
    private float f20030i;

    /* renamed from: j */
    private float f20031j;

    /* renamed from: l */
    private final PointF f20033l;

    /* renamed from: n */
    private ValueAnimator f20035n;

    /* renamed from: o */
    private int f20036o = IjkMediaCodecInfo.RANK_SECURE;

    /* renamed from: d */
    private Matrix f20025d = new Matrix();

    /* renamed from: f */
    private Rect f20027f = new Rect(0, 0, m9159r(), m9162o());

    /* renamed from: g */
    private float[] f20028g = {0.0f, 0.0f, m9159r(), 0.0f, m9159r(), m9162o(), 0.0f, m9162o()};

    /* renamed from: h */
    private float[] f20029h = new float[8];

    /* renamed from: k */
    private final RectF f20032k = new RectF();

    /* renamed from: m */
    private final PointF f20034m = new PointF();

    /* renamed from: p */
    private Matrix f20037p = new Matrix();

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.e$a */
    /* loaded from: classes.dex */
    public class C5192a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ float f20038a;

        /* renamed from: b */
        final /* synthetic */ float f20039b;

        /* renamed from: c */
        final /* synthetic */ View f20040c;

        C5192a(float f, float f2, View view) {
            C5191e.this = r1;
            this.f20038a = f;
            this.f20039b = f2;
            this.f20040c = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C5191e.this.m9180H(this.f20038a * ((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f20039b * ((Float) valueAnimator.getAnimatedValue()).floatValue());
            this.f20040c.invalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.e$b */
    /* loaded from: classes.dex */
    public class C5193b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ float f20042a;

        /* renamed from: b */
        final /* synthetic */ float f20043b;

        /* renamed from: c */
        final /* synthetic */ float f20044c;

        /* renamed from: d */
        final /* synthetic */ float f20045d;

        /* renamed from: e */
        final /* synthetic */ PointF f20046e;

        /* renamed from: f */
        final /* synthetic */ View f20047f;

        C5193b(float f, float f2, float f3, float f4, PointF pointF, View view) {
            C5191e.this = r1;
            this.f20042a = f;
            this.f20043b = f2;
            this.f20044c = f3;
            this.f20045d = f4;
            this.f20046e = pointF;
            this.f20047f = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float f = this.f20042a;
            float f2 = (((this.f20043b - f) * floatValue) + f) / f;
            float f3 = this.f20044c * floatValue;
            float f4 = this.f20045d * floatValue;
            C5191e.this.m9178J(f2, f2, this.f20046e);
            C5191e.this.m9151z(f3, f4);
            this.f20047f.invalidate();
        }
    }

    public C5191e(Drawable drawable, AbstractC5185a abstractC5185a, Matrix matrix) {
        this.f20023b = drawable;
        this.f20026e = abstractC5185a;
        this.f20024c = matrix;
        this.f20033l = new PointF(abstractC5185a.mo9103n(), abstractC5185a.mo9107j());
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f20035n = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
    }

    /* renamed from: J */
    public void m9178J(float f, float f2, PointF pointF) {
        this.f20024c.set(this.f20025d);
        m9152y(f, f2, pointF);
    }

    /* renamed from: b */
    private void m9175b(View view, float f, float f2) {
        this.f20035n.end();
        this.f20035n.removeAllUpdateListeners();
        this.f20035n.addUpdateListener(new C5192a(f, f2, view));
        this.f20035n.setDuration(this.f20036o);
        this.f20035n.start();
    }

    /* renamed from: h */
    private void m9169h(Canvas canvas, int i, boolean z) {
        if (!(this.f20023b instanceof BitmapDrawable)) {
            canvas.save();
            if (z) {
                canvas.clipPath(this.f20026e.mo9112e());
            }
            canvas.concat(this.f20024c);
            this.f20023b.setBounds(this.f20027f);
            this.f20023b.setAlpha(i);
            this.f20023b.draw(canvas);
            canvas.restore();
            return;
        }
        int saveLayer = canvas.saveLayer(null, null, 31);
        Bitmap bitmap = ((BitmapDrawable) this.f20023b).getBitmap();
        Paint paint = ((BitmapDrawable) this.f20023b).getPaint();
        paint.setColor(-1);
        paint.setAlpha(i);
        if (z) {
            canvas.drawPath(this.f20026e.mo9112e(), paint);
            paint.setXfermode(f20022a);
        }
        canvas.drawBitmap(bitmap, this.f20024c, paint);
        paint.setXfermode(null);
        canvas.restoreToCount(saveLayer);
    }

    /* renamed from: k */
    private RectF m9166k() {
        this.f20024c.mapRect(this.f20032k, new RectF(this.f20027f));
        return this.f20032k;
    }

    /* renamed from: l */
    private PointF m9165l() {
        m9166k();
        this.f20034m.x = this.f20032k.centerX();
        this.f20034m.y = this.f20032k.centerY();
        return this.f20034m;
    }

    /* renamed from: q */
    private float m9160q() {
        return C5188c.m9192g(this.f20024c);
    }

    /* renamed from: A */
    public void m9187A() {
        this.f20025d.set(this.f20024c);
    }

    /* renamed from: B */
    public void m9186B(Matrix matrix) {
        this.f20024c.set(matrix);
        m9156u(null);
    }

    /* renamed from: C */
    public void m9185C(int i) {
        this.f20036o = i;
    }

    /* renamed from: D */
    public void m9184D(AbstractC5185a abstractC5185a) {
        this.f20026e = abstractC5185a;
    }

    /* renamed from: E */
    public void m9183E(Drawable drawable) {
        this.f20023b = drawable;
        this.f20027f = new Rect(0, 0, m9159r(), m9162o());
        this.f20028g = new float[]{0.0f, 0.0f, m9159r(), 0.0f, m9159r(), m9162o(), 0.0f, m9162o()};
    }

    /* renamed from: F */
    public void m9182F(float f) {
        this.f20030i = f;
    }

    /* renamed from: G */
    public void m9181G(float f) {
        this.f20031j = f;
    }

    /* renamed from: H */
    public void m9180H(float f, float f2) {
        this.f20024c.set(this.f20025d);
        m9151z(f, f2);
    }

    /* renamed from: I */
    public void m9179I(MotionEvent motionEvent, AbstractC5186b abstractC5186b) {
        float x = (motionEvent.getX() - this.f20030i) / 2.0f;
        float y = (motionEvent.getY() - this.f20031j) / 2.0f;
        if (!m9174c()) {
            AbstractC5185a m9167j = m9167j();
            float m9190i = C5188c.m9190i(this) / m9160q();
            m9152y(m9190i, m9190i, m9167j.mo9113d());
            m9187A();
            this.f20030i = motionEvent.getX();
            this.f20031j = motionEvent.getY();
        }
        if (abstractC5186b.mo9087k() == AbstractC5186b.EnumC5187a.HORIZONTAL) {
            m9180H(0.0f, y);
        } else if (abstractC5186b.mo9087k() == AbstractC5186b.EnumC5187a.VERTICAL) {
            m9180H(x, 0.0f);
        }
        RectF m9166k = m9166k();
        AbstractC5185a m9167j2 = m9167j();
        float mo9105l = m9166k.top > m9167j2.mo9105l() ? m9167j2.mo9105l() - m9166k.top : 0.0f;
        if (m9166k.bottom < m9167j2.mo9102o()) {
            mo9105l = m9167j2.mo9102o() - m9166k.bottom;
        }
        float mo9108i = m9166k.left > m9167j2.mo9108i() ? m9167j2.mo9108i() - m9166k.left : 0.0f;
        if (m9166k.right < m9167j2.mo9104m()) {
            mo9108i = m9167j2.mo9104m() - m9166k.right;
        }
        if (mo9108i == 0.0f && mo9105l == 0.0f) {
            return;
        }
        this.f20030i = motionEvent.getX();
        this.f20031j = motionEvent.getY();
        m9151z(mo9108i, mo9105l);
        m9187A();
    }

    /* renamed from: K */
    public void m9177K(float f, float f2, PointF pointF, float f3, float f4) {
        this.f20024c.set(this.f20025d);
        m9151z(f3, f4);
        m9152y(f, f2, pointF);
    }

    /* renamed from: c */
    public boolean m9174c() {
        return C5188c.m9192g(this.f20024c) >= C5188c.m9190i(this);
    }

    /* renamed from: d */
    public boolean m9173d(float f, float f2) {
        return this.f20026e.mo9106k(f, f2);
    }

    /* renamed from: e */
    public boolean m9172e(AbstractC5186b abstractC5186b) {
        return this.f20026e.mo9110g(abstractC5186b);
    }

    /* renamed from: f */
    public void m9171f(Canvas canvas) {
        m9169h(canvas, 255, true);
    }

    /* renamed from: g */
    public void m9170g(Canvas canvas, int i) {
        m9169h(canvas, i, false);
    }

    /* renamed from: i */
    public void m9168i(View view, boolean z) {
        if (m9157t()) {
            return;
        }
        m9187A();
        float m9160q = m9160q();
        float m9190i = C5188c.m9190i(this);
        PointF pointF = new PointF();
        pointF.set(m9165l());
        this.f20037p.set(this.f20024c);
        float f = m9190i / m9160q;
        this.f20037p.postScale(f, f, pointF.x, pointF.y);
        RectF rectF = new RectF(this.f20027f);
        this.f20037p.mapRect(rectF);
        float f2 = 0.0f;
        float mo9108i = rectF.left > this.f20026e.mo9108i() ? this.f20026e.mo9108i() - rectF.left : 0.0f;
        if (rectF.top > this.f20026e.mo9105l()) {
            f2 = this.f20026e.mo9105l() - rectF.top;
        }
        if (rectF.right < this.f20026e.mo9104m()) {
            mo9108i = this.f20026e.mo9104m() - rectF.right;
        }
        float f3 = mo9108i;
        float mo9102o = rectF.bottom < this.f20026e.mo9102o() ? this.f20026e.mo9102o() - rectF.bottom : f2;
        this.f20035n.end();
        this.f20035n.removeAllUpdateListeners();
        this.f20035n.addUpdateListener(new C5193b(m9160q, m9190i, f3, mo9102o, pointF, view));
        this.f20035n.setDuration(z ? 0L : this.f20036o);
        this.f20035n.start();
    }

    /* renamed from: j */
    public AbstractC5185a m9167j() {
        return this.f20026e;
    }

    /* renamed from: m */
    public float[] m9164m() {
        this.f20024c.mapPoints(this.f20029h, this.f20028g);
        return this.f20029h;
    }

    /* renamed from: n */
    public Drawable m9163n() {
        return this.f20023b;
    }

    /* renamed from: o */
    public int m9162o() {
        return this.f20023b.getIntrinsicHeight();
    }

    /* renamed from: p */
    public float m9161p() {
        return C5188c.m9193f(this.f20024c);
    }

    /* renamed from: r */
    public int m9159r() {
        return this.f20023b.getIntrinsicWidth();
    }

    /* renamed from: s */
    public boolean m9158s() {
        return this.f20035n.isRunning();
    }

    /* renamed from: t */
    public boolean m9157t() {
        RectF m9166k = m9166k();
        return m9166k.left <= this.f20026e.mo9108i() && m9166k.top <= this.f20026e.mo9105l() && m9166k.right >= this.f20026e.mo9104m() && m9166k.bottom >= this.f20026e.mo9102o();
    }

    /* renamed from: u */
    public void m9156u(View view) {
        if (m9157t()) {
            return;
        }
        m9187A();
        RectF m9166k = m9166k();
        float f = 0.0f;
        float mo9108i = m9166k.left > this.f20026e.mo9108i() ? this.f20026e.mo9108i() - m9166k.left : 0.0f;
        if (m9166k.top > this.f20026e.mo9105l()) {
            f = this.f20026e.mo9105l() - m9166k.top;
        }
        if (m9166k.right < this.f20026e.mo9104m()) {
            mo9108i = this.f20026e.mo9104m() - m9166k.right;
        }
        if (m9166k.bottom < this.f20026e.mo9102o()) {
            f = this.f20026e.mo9102o() - m9166k.bottom;
        }
        if (view == null) {
            m9151z(mo9108i, f);
        } else {
            m9175b(view, mo9108i, f);
        }
    }

    /* renamed from: v */
    public void m9155v() {
        this.f20024c.postScale(-1.0f, 1.0f, this.f20026e.mo9103n(), this.f20026e.mo9107j());
    }

    /* renamed from: w */
    public void m9154w() {
        this.f20024c.postScale(1.0f, -1.0f, this.f20026e.mo9103n(), this.f20026e.mo9107j());
    }

    /* renamed from: x */
    public void m9153x(float f) {
        this.f20024c.postRotate(f, this.f20026e.mo9103n(), this.f20026e.mo9107j());
        float m9190i = C5188c.m9190i(this);
        if (m9160q() < m9190i) {
            PointF pointF = new PointF();
            pointF.set(m9165l());
            m9152y(m9190i / m9160q(), m9190i / m9160q(), pointF);
        }
        if (!C5188c.m9189j(this, m9161p())) {
            float[] m9198a = C5188c.m9198a(this);
            m9151z(-(m9198a[0] + m9198a[2]), -(m9198a[1] + m9198a[3]));
        }
    }

    /* renamed from: y */
    void m9152y(float f, float f2, PointF pointF) {
        this.f20024c.postScale(f, f2, pointF.x, pointF.y);
    }

    /* renamed from: z */
    void m9151z(float f, float f2) {
        this.f20024c.postTranslate(f, f2);
    }
}
