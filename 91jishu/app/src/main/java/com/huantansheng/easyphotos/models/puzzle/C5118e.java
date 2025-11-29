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
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.e */
/* loaded from: classes.dex */
public class C5118e {

    /* renamed from: a */
    private static Xfermode f19849a = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);

    /* renamed from: b */
    private Drawable f19850b;

    /* renamed from: c */
    private Matrix f19851c;

    /* renamed from: e */
    private AbstractC5112a f19853e;

    /* renamed from: i */
    private float f19857i;

    /* renamed from: j */
    private float f19858j;

    /* renamed from: l */
    private final PointF f19860l;

    /* renamed from: n */
    private ValueAnimator f19862n;

    /* renamed from: o */
    private int f19863o = IjkMediaCodecInfo.RANK_SECURE;

    /* renamed from: d */
    private Matrix f19852d = new Matrix();

    /* renamed from: f */
    private Rect f19854f = new Rect(0, 0, m8249r(), m8252o());

    /* renamed from: g */
    private float[] f19855g = {0.0f, 0.0f, m8249r(), 0.0f, m8249r(), m8252o(), 0.0f, m8252o()};

    /* renamed from: h */
    private float[] f19856h = new float[8];

    /* renamed from: k */
    private final RectF f19859k = new RectF();

    /* renamed from: m */
    private final PointF f19861m = new PointF();

    /* renamed from: p */
    private Matrix f19864p = new Matrix();

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.e$a */
    /* loaded from: classes.dex */
    public class C5119a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ float f19865a;

        /* renamed from: b */
        final /* synthetic */ float f19866b;

        /* renamed from: c */
        final /* synthetic */ View f19867c;

        C5119a(float f, float f2, View view) {
            C5118e.this = r1;
            this.f19865a = f;
            this.f19866b = f2;
            this.f19867c = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C5118e.this.m8270H(this.f19865a * ((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f19866b * ((Float) valueAnimator.getAnimatedValue()).floatValue());
            this.f19867c.invalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.e$b */
    /* loaded from: classes.dex */
    public class C5120b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ float f19869a;

        /* renamed from: b */
        final /* synthetic */ float f19870b;

        /* renamed from: c */
        final /* synthetic */ float f19871c;

        /* renamed from: d */
        final /* synthetic */ float f19872d;

        /* renamed from: e */
        final /* synthetic */ PointF f19873e;

        /* renamed from: f */
        final /* synthetic */ View f19874f;

        C5120b(float f, float f2, float f3, float f4, PointF pointF, View view) {
            C5118e.this = r1;
            this.f19869a = f;
            this.f19870b = f2;
            this.f19871c = f3;
            this.f19872d = f4;
            this.f19873e = pointF;
            this.f19874f = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float f = this.f19869a;
            float f2 = (((this.f19870b - f) * floatValue) + f) / f;
            float f3 = this.f19871c * floatValue;
            float f4 = this.f19872d * floatValue;
            C5118e.this.m8268J(f2, f2, this.f19873e);
            C5118e.this.m8241z(f3, f4);
            this.f19874f.invalidate();
        }
    }

    public C5118e(Drawable drawable, AbstractC5112a abstractC5112a, Matrix matrix) {
        this.f19850b = drawable;
        this.f19853e = abstractC5112a;
        this.f19851c = matrix;
        this.f19860l = new PointF(abstractC5112a.mo8193n(), abstractC5112a.mo8197j());
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f19862n = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
    }

    /* renamed from: J */
    public void m8268J(float f, float f2, PointF pointF) {
        this.f19851c.set(this.f19852d);
        m8242y(f, f2, pointF);
    }

    /* renamed from: b */
    private void m8265b(View view, float f, float f2) {
        this.f19862n.end();
        this.f19862n.removeAllUpdateListeners();
        this.f19862n.addUpdateListener(new C5119a(f, f2, view));
        this.f19862n.setDuration(this.f19863o);
        this.f19862n.start();
    }

    /* renamed from: h */
    private void m8259h(Canvas canvas, int i, boolean z) {
        if (!(this.f19850b instanceof BitmapDrawable)) {
            canvas.save();
            if (z) {
                canvas.clipPath(this.f19853e.mo8202e());
            }
            canvas.concat(this.f19851c);
            this.f19850b.setBounds(this.f19854f);
            this.f19850b.setAlpha(i);
            this.f19850b.draw(canvas);
            canvas.restore();
            return;
        }
        int saveLayer = canvas.saveLayer(null, null, 31);
        Bitmap bitmap = ((BitmapDrawable) this.f19850b).getBitmap();
        Paint paint = ((BitmapDrawable) this.f19850b).getPaint();
        paint.setColor(-1);
        paint.setAlpha(i);
        if (z) {
            canvas.drawPath(this.f19853e.mo8202e(), paint);
            paint.setXfermode(f19849a);
        }
        canvas.drawBitmap(bitmap, this.f19851c, paint);
        paint.setXfermode(null);
        canvas.restoreToCount(saveLayer);
    }

    /* renamed from: k */
    private RectF m8256k() {
        this.f19851c.mapRect(this.f19859k, new RectF(this.f19854f));
        return this.f19859k;
    }

    /* renamed from: l */
    private PointF m8255l() {
        m8256k();
        this.f19861m.x = this.f19859k.centerX();
        this.f19861m.y = this.f19859k.centerY();
        return this.f19861m;
    }

    /* renamed from: q */
    private float m8250q() {
        return C5115c.m8282g(this.f19851c);
    }

    /* renamed from: A */
    public void m8277A() {
        this.f19852d.set(this.f19851c);
    }

    /* renamed from: B */
    public void m8276B(Matrix matrix) {
        this.f19851c.set(matrix);
        m8246u(null);
    }

    /* renamed from: C */
    public void m8275C(int i) {
        this.f19863o = i;
    }

    /* renamed from: D */
    public void m8274D(AbstractC5112a abstractC5112a) {
        this.f19853e = abstractC5112a;
    }

    /* renamed from: E */
    public void m8273E(Drawable drawable) {
        this.f19850b = drawable;
        this.f19854f = new Rect(0, 0, m8249r(), m8252o());
        this.f19855g = new float[]{0.0f, 0.0f, m8249r(), 0.0f, m8249r(), m8252o(), 0.0f, m8252o()};
    }

    /* renamed from: F */
    public void m8272F(float f) {
        this.f19857i = f;
    }

    /* renamed from: G */
    public void m8271G(float f) {
        this.f19858j = f;
    }

    /* renamed from: H */
    public void m8270H(float f, float f2) {
        this.f19851c.set(this.f19852d);
        m8241z(f, f2);
    }

    /* renamed from: I */
    public void m8269I(MotionEvent motionEvent, AbstractC5113b abstractC5113b) {
        float x = (motionEvent.getX() - this.f19857i) / 2.0f;
        float y = (motionEvent.getY() - this.f19858j) / 2.0f;
        if (!m8264c()) {
            AbstractC5112a m8257j = m8257j();
            float m8280i = C5115c.m8280i(this) / m8250q();
            m8242y(m8280i, m8280i, m8257j.mo8203d());
            m8277A();
            this.f19857i = motionEvent.getX();
            this.f19858j = motionEvent.getY();
        }
        if (abstractC5113b.mo8177k() == AbstractC5113b.EnumC5114a.HORIZONTAL) {
            m8270H(0.0f, y);
        } else if (abstractC5113b.mo8177k() == AbstractC5113b.EnumC5114a.VERTICAL) {
            m8270H(x, 0.0f);
        }
        RectF m8256k = m8256k();
        AbstractC5112a m8257j2 = m8257j();
        float mo8195l = m8256k.top > m8257j2.mo8195l() ? m8257j2.mo8195l() - m8256k.top : 0.0f;
        if (m8256k.bottom < m8257j2.mo8192o()) {
            mo8195l = m8257j2.mo8192o() - m8256k.bottom;
        }
        float mo8198i = m8256k.left > m8257j2.mo8198i() ? m8257j2.mo8198i() - m8256k.left : 0.0f;
        if (m8256k.right < m8257j2.mo8194m()) {
            mo8198i = m8257j2.mo8194m() - m8256k.right;
        }
        if (mo8198i == 0.0f && mo8195l == 0.0f) {
            return;
        }
        this.f19857i = motionEvent.getX();
        this.f19858j = motionEvent.getY();
        m8241z(mo8198i, mo8195l);
        m8277A();
    }

    /* renamed from: K */
    public void m8267K(float f, float f2, PointF pointF, float f3, float f4) {
        this.f19851c.set(this.f19852d);
        m8241z(f3, f4);
        m8242y(f, f2, pointF);
    }

    /* renamed from: c */
    public boolean m8264c() {
        return C5115c.m8282g(this.f19851c) >= C5115c.m8280i(this);
    }

    /* renamed from: d */
    public boolean m8263d(float f, float f2) {
        return this.f19853e.mo8196k(f, f2);
    }

    /* renamed from: e */
    public boolean m8262e(AbstractC5113b abstractC5113b) {
        return this.f19853e.mo8200g(abstractC5113b);
    }

    /* renamed from: f */
    public void m8261f(Canvas canvas) {
        m8259h(canvas, 255, true);
    }

    /* renamed from: g */
    public void m8260g(Canvas canvas, int i) {
        m8259h(canvas, i, false);
    }

    /* renamed from: i */
    public void m8258i(View view, boolean z) {
        if (m8247t()) {
            return;
        }
        m8277A();
        float m8250q = m8250q();
        float m8280i = C5115c.m8280i(this);
        PointF pointF = new PointF();
        pointF.set(m8255l());
        this.f19864p.set(this.f19851c);
        float f = m8280i / m8250q;
        this.f19864p.postScale(f, f, pointF.x, pointF.y);
        RectF rectF = new RectF(this.f19854f);
        this.f19864p.mapRect(rectF);
        float f2 = 0.0f;
        float mo8198i = rectF.left > this.f19853e.mo8198i() ? this.f19853e.mo8198i() - rectF.left : 0.0f;
        if (rectF.top > this.f19853e.mo8195l()) {
            f2 = this.f19853e.mo8195l() - rectF.top;
        }
        if (rectF.right < this.f19853e.mo8194m()) {
            mo8198i = this.f19853e.mo8194m() - rectF.right;
        }
        float f3 = mo8198i;
        float mo8192o = rectF.bottom < this.f19853e.mo8192o() ? this.f19853e.mo8192o() - rectF.bottom : f2;
        this.f19862n.end();
        this.f19862n.removeAllUpdateListeners();
        this.f19862n.addUpdateListener(new C5120b(m8250q, m8280i, f3, mo8192o, pointF, view));
        this.f19862n.setDuration(z ? 0L : this.f19863o);
        this.f19862n.start();
    }

    /* renamed from: j */
    public AbstractC5112a m8257j() {
        return this.f19853e;
    }

    /* renamed from: m */
    public float[] m8254m() {
        this.f19851c.mapPoints(this.f19856h, this.f19855g);
        return this.f19856h;
    }

    /* renamed from: n */
    public Drawable m8253n() {
        return this.f19850b;
    }

    /* renamed from: o */
    public int m8252o() {
        return this.f19850b.getIntrinsicHeight();
    }

    /* renamed from: p */
    public float m8251p() {
        return C5115c.m8283f(this.f19851c);
    }

    /* renamed from: r */
    public int m8249r() {
        return this.f19850b.getIntrinsicWidth();
    }

    /* renamed from: s */
    public boolean m8248s() {
        return this.f19862n.isRunning();
    }

    /* renamed from: t */
    public boolean m8247t() {
        RectF m8256k = m8256k();
        return m8256k.left <= this.f19853e.mo8198i() && m8256k.top <= this.f19853e.mo8195l() && m8256k.right >= this.f19853e.mo8194m() && m8256k.bottom >= this.f19853e.mo8192o();
    }

    /* renamed from: u */
    public void m8246u(View view) {
        if (m8247t()) {
            return;
        }
        m8277A();
        RectF m8256k = m8256k();
        float f = 0.0f;
        float mo8198i = m8256k.left > this.f19853e.mo8198i() ? this.f19853e.mo8198i() - m8256k.left : 0.0f;
        if (m8256k.top > this.f19853e.mo8195l()) {
            f = this.f19853e.mo8195l() - m8256k.top;
        }
        if (m8256k.right < this.f19853e.mo8194m()) {
            mo8198i = this.f19853e.mo8194m() - m8256k.right;
        }
        if (m8256k.bottom < this.f19853e.mo8192o()) {
            f = this.f19853e.mo8192o() - m8256k.bottom;
        }
        if (view == null) {
            m8241z(mo8198i, f);
        } else {
            m8265b(view, mo8198i, f);
        }
    }

    /* renamed from: v */
    public void m8245v() {
        this.f19851c.postScale(-1.0f, 1.0f, this.f19853e.mo8193n(), this.f19853e.mo8197j());
    }

    /* renamed from: w */
    public void m8244w() {
        this.f19851c.postScale(1.0f, -1.0f, this.f19853e.mo8193n(), this.f19853e.mo8197j());
    }

    /* renamed from: x */
    public void m8243x(float f) {
        this.f19851c.postRotate(f, this.f19853e.mo8193n(), this.f19853e.mo8197j());
        float m8280i = C5115c.m8280i(this);
        if (m8250q() < m8280i) {
            PointF pointF = new PointF();
            pointF.set(m8255l());
            m8242y(m8280i / m8250q(), m8280i / m8250q(), pointF);
        }
        if (!C5115c.m8279j(this, m8251p())) {
            float[] m8288a = C5115c.m8288a(this);
            m8241z(-(m8288a[0] + m8288a[2]), -(m8288a[1] + m8288a[3]));
        }
    }

    /* renamed from: y */
    void m8242y(float f, float f2, PointF pointF) {
        this.f19851c.postScale(f, f2, pointF.x, pointF.y);
    }

    /* renamed from: z */
    void m8241z(float f, float f2) {
        this.f19851c.postTranslate(f, f2);
    }
}
