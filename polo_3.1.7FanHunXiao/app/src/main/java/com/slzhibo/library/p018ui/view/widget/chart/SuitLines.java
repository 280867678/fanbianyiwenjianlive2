package com.slzhibo.library.p018ui.view.widget.chart;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.model.LYModelDataEntity;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p067e.p304t.p305a.p316h.p328f.p352k.p367m.C5819b;
import p067e.p304t.p305a.p316h.p328f.p352k.p367m.Unit;

/* renamed from: com.slzhibo.library.ui.view.widget.chart.SuitLines */
/* loaded from: classes2.dex */
public class SuitLines extends View {

    /* renamed from: A */
    public float f8401A;

    /* renamed from: B */
    public float f8402B;

    /* renamed from: C */
    public float f8403C;

    /* renamed from: D */
    public int f8404D;

    /* renamed from: E */
    public float f8405E;

    /* renamed from: F */
    public VelocityTracker f8406F;

    /* renamed from: G */
    public Scroller f8407G;

    /* renamed from: H */
    public EdgeEffect f8408H;

    /* renamed from: I */
    public EdgeEffect f8409I;

    /* renamed from: J */
    public boolean f8410J;

    /* renamed from: K */
    public boolean f8411K;

    /* renamed from: L */
    public boolean f8412L;

    /* renamed from: M */
    public int f8413M;

    /* renamed from: N */
    public boolean f8414N;

    /* renamed from: O */
    public boolean f8415O;

    /* renamed from: P */
    public boolean f8416P;

    /* renamed from: Q */
    public int[] f8417Q;

    /* renamed from: R */
    public float f8418R;

    /* renamed from: S */
    public int f8419S;

    /* renamed from: T */
    public int f8420T;

    /* renamed from: U */
    public boolean f8421U;

    /* renamed from: V */
    public List<Unit> f8422V;

    /* renamed from: W */
    public boolean f8423W;

    /* renamed from: b */
    public Handler f8424b;

    /* renamed from: c */
    public RectF f8425c;

    /* renamed from: d */
    public Paint f8426d;

    /* renamed from: e */
    public Paint f8427e;

    /* renamed from: f */
    public Paint f8428f;

    /* renamed from: g */
    public int f8429g;

    /* renamed from: h */
    public int f8430h;

    /* renamed from: i */
    public float f8431i;

    /* renamed from: j */
    public List<Paint> f8432j;

    /* renamed from: k */
    public List<Path> f8433k;

    /* renamed from: l */
    public Path f8434l;

    /* renamed from: m */
    public Path f8435m;

    /* renamed from: n */
    public Paint f8436n;

    /* renamed from: o */
    public Map<Integer, List<Unit>> f8437o;

    /* renamed from: p */
    public List<ValueAnimator> f8438p;

    /* renamed from: q */
    public ValueAnimator f8439q;

    /* renamed from: r */
    public boolean f8440r;

    /* renamed from: s */
    public int f8441s;

    /* renamed from: t */
    public int f8442t;

    /* renamed from: u */
    public int f8443u;

    /* renamed from: v */
    public Bitmap f8444v;

    /* renamed from: w */
    public Bitmap f8445w;

    /* renamed from: x */
    public float[] f8446x;

    /* renamed from: y */
    public float f8447y;

    /* renamed from: z */
    public float f8448z;

    /* renamed from: com.slzhibo.library.ui.view.widget.chart.SuitLines$a */
    /* loaded from: classes2.dex */
    public class RunnableC2881a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Unit f8449b;

        public RunnableC2881a(Unit aVar) {
            this.f8449b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SuitLines.this.f8422V.add(this.f8449b);
            SuitLines.this.m14152b();
            SuitLines.this.m14145d();
            SuitLines.this.f8416P = true;
            SuitLines.this.invalidate();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.chart.SuitLines$b */
    /* loaded from: classes2.dex */
    public class RunnableC2882b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Map f8451b;

        public RunnableC2882b(Map map) {
            this.f8451b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            SuitLines suitLines = SuitLines.this;
            suitLines.m14153a((Map<Integer, List<Unit>>) this.f8451b, (List<Paint>) Arrays.asList(suitLines.m14163a()), false);
        }
    }

    public SuitLines(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f8407G.computeScrollOffset()) {
            m14151b(this.f8407G.getCurrX() - this.f8448z);
            this.f8448z = this.f8407G.getCurrX();
            if (this.f8412L) {
                if (!this.f8410J && m14136l()) {
                    this.f8410J = true;
                    this.f8408H.onAbsorb((int) this.f8407G.getCurrVelocity());
                } else if (!this.f8411K && m14135m()) {
                    this.f8411K = true;
                    this.f8409I.onAbsorb((int) this.f8407G.getCurrVelocity());
                }
            }
            postInvalidate();
            return;
        }
        this.f8410J = false;
        this.f8411K = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (!this.f8437o.isEmpty() && this.f8412L) {
            if (!this.f8408H.isFinished()) {
                canvas.save();
                canvas.rotate(-90.0f);
                RectF rectF = this.f8425c;
                canvas.translate(-rectF.bottom, rectF.left);
                this.f8408H.setSize((int) this.f8425c.height(), (int) this.f8425c.height());
                if (this.f8408H.draw(canvas)) {
                    postInvalidate();
                }
                canvas.restore();
            }
            if (!this.f8409I.isFinished()) {
                canvas.save();
                canvas.rotate(90.0f);
                RectF rectF2 = this.f8425c;
                canvas.translate(rectF2.top, -rectF2.right);
                this.f8409I.setSize((int) this.f8425c.height(), (int) this.f8425c.height());
                if (this.f8409I.draw(canvas)) {
                    postInvalidate();
                }
                canvas.restore();
            }
        }
    }

    /* renamed from: e */
    public final void m14143e() {
        this.f8424b.removeCallbacksAndMessages(null);
        this.f8407G.abortAnimation();
        ValueAnimator valueAnimator = this.f8439q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f8439q.removeAllUpdateListeners();
            this.f8439q.cancel();
            this.f8428f.setAlpha(100);
            this.f8439q = null;
        }
        if (!this.f8438p.isEmpty()) {
            for (int i = 0; i < this.f8438p.size(); i++) {
                this.f8438p.get(i).removeAllUpdateListeners();
                if (this.f8438p.get(i).isRunning()) {
                    this.f8438p.get(i).cancel();
                }
            }
            this.f8438p.clear();
        }
        if (!this.f8437o.isEmpty()) {
            for (List<Unit> list : this.f8437o.values()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    list.get(i2).m2691a();
                }
            }
        }
        for (int i3 = 0; i3 < this.f8433k.size(); i3++) {
            this.f8433k.get(i3).reset();
        }
        invalidate();
    }

    /* renamed from: f */
    public void m14142f() {
        this.f8423W = false;
        this.f8434l.reset();
        this.f8422V.clear();
        this.f8401A = 0.0f;
        this.f8403C = 0.0f;
        invalidate();
    }

    /* renamed from: g */
    public final int[] m14141g() {
        int i;
        int i2;
        float f = this.f8401A;
        if (f == 0.0f) {
            i = Math.min(this.f8437o.get(0).size() - 1, this.f8441s - 1);
            i2 = 0;
        } else if (Math.abs(f) == this.f8403C) {
            int size = this.f8437o.get(0).size() - 1;
            i2 = (size - this.f8441s) + 1;
            i = size;
        } else {
            i2 = (int) (Math.abs(this.f8401A) / this.f8447y);
            i = this.f8441s + i2;
        }
        return new int[]{i2, i};
    }

    public LYModelDataEntity.Data getCustomLYModelDataEntity() {
        int i;
        LYModelDataEntity.Data data = new LYModelDataEntity.Data();
        StringBuffer stringBuffer = new StringBuffer();
        List<Unit> list = this.f8422V;
        if (list == null || list.size() <= 0) {
            i = 0;
        } else {
            List<Unit> list2 = this.f8422V;
            i = new BigDecimal(Math.abs(list2.get(list2.size() - 1).m2685e().x)).divide(new BigDecimal(this.f8425c.width() * 3.0f), 2, 4).multiply(new BigDecimal(30)).intValue();
            if (i == 0) {
                i = 1;
            }
            int i2 = i * 2;
            int size = this.f8422V.size() % i2 == 0 ? this.f8422V.size() / i2 : (this.f8422V.size() / i2) + 1;
            for (int i3 = 0; i3 < this.f8422V.size(); i3 += size) {
                stringBuffer.append(this.f8422V.get(i3).m2688b());
                stringBuffer.append(",");
            }
        }
        if (TextUtils.isEmpty(stringBuffer)) {
            return data;
        }
        data.waveBand = stringBuffer.substring(0, stringBuffer.length() - 1);
        data.duration = String.valueOf(i);
        return data;
    }

    public int getCustomTime() {
        List<Unit> list = this.f8422V;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        List<Unit> list2 = this.f8422V;
        int intValue = new BigDecimal(Math.abs(list2.get(list2.size() - 1).m2685e().x)).divide(new BigDecimal(this.f8425c.width() * 3.0f), 2, 4).multiply(new BigDecimal(30)).intValue();
        if (intValue == 0) {
            return 1;
        }
        return intValue;
    }

    /* renamed from: h */
    public final int[] m14140h() {
        int i;
        int i2;
        float f = this.f8401A;
        if (f == 0.0f) {
            i = this.f8422V.size() - 1;
            i2 = 0;
        } else if (Math.abs(f) == this.f8403C) {
            int size = this.f8422V.size() - 1;
            i2 = (int) (size - (this.f8425c.width() / this.f8447y));
            i = size;
        } else {
            i2 = (int) (Math.abs(this.f8401A) / this.f8447y);
            i = (int) (i2 + (this.f8425c.width() / this.f8447y));
        }
        return new int[]{i2, i};
    }

    /* renamed from: i */
    public boolean m14139i() {
        List<Unit> list = this.f8422V;
        return list != null && list.size() > 0;
    }

    /* renamed from: j */
    public final void m14138j() {
        VelocityTracker velocityTracker = this.f8406F;
        if (velocityTracker == null) {
            this.f8406F = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: k */
    public final void m14137k() {
        Bitmap bitmap = this.f8444v;
        if (bitmap != null) {
            bitmap.recycle();
            this.f8444v = null;
        }
        Bitmap bitmap2 = this.f8445w;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f8445w = null;
        }
    }

    /* renamed from: l */
    public final boolean m14136l() {
        return this.f8401A == 0.0f && this.f8405E > 0.0f;
    }

    /* renamed from: m */
    public final boolean m14135m() {
        return Math.abs(this.f8401A) == Math.abs(this.f8403C) && this.f8405E < 0.0f;
    }

    /* renamed from: n */
    public boolean m14134n() {
        return this.f8426d.getStyle() == Paint.Style.FILL;
    }

    /* renamed from: o */
    public final void m14133o() {
        VelocityTracker velocityTracker = this.f8406F;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8406F = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f8421U) {
            if (!this.f8422V.isEmpty()) {
                canvas.save();
                RectF rectF = this.f8425c;
                canvas.clipRect(rectF.left, rectF.top, rectF.right, rectF.bottom);
                canvas.translate(this.f8401A, 0.0f);
                this.f8417Q = m14140h();
                int[] iArr = this.f8417Q;
                m14149b(canvas, iArr[0], iArr[1]);
                this.f8402B = this.f8401A;
                this.f8416P = false;
                canvas.restore();
            }
        } else if (!this.f8437o.isEmpty()) {
            canvas.save();
            RectF rectF2 = this.f8425c;
            canvas.clipRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
            canvas.translate(this.f8401A, 0.0f);
            if (!this.f8433k.isEmpty() && !this.f8416P && !this.f8440r) {
                float f = this.f8402B;
                float f2 = this.f8401A;
                if (f == f2 || m14162a(f2)) {
                    m14160a(canvas);
                    int i = (this.f8402B > this.f8401A ? 1 : (this.f8402B == this.f8401A ? 0 : -1));
                    this.f8402B = this.f8401A;
                    this.f8416P = false;
                    canvas.restore();
                }
            }
            this.f8417Q = m14141g();
            int[] iArr2 = this.f8417Q;
            m14159a(canvas, iArr2[0], iArr2[1]);
            int i2 = (this.f8402B > this.f8401A ? 1 : (this.f8402B == this.f8401A ? 0 : -1));
            this.f8402B = this.f8401A;
            this.f8416P = false;
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m14152b();
        if (!this.f8437o.isEmpty()) {
            m14147c();
        }
        if (!this.f8422V.isEmpty()) {
            m14145d();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f8421U) {
            if (this.f8422V.isEmpty() || this.f8440r) {
                m14133o();
                return false;
            }
        } else if (this.f8437o.isEmpty() || this.f8440r) {
            m14133o();
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    this.f8405E = motionEvent.getX() - this.f8448z;
                    m14151b(this.f8405E);
                    this.f8448z = motionEvent.getX();
                    this.f8406F.addMovement(motionEvent);
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        this.f8448z = motionEvent.getX(0);
                    } else if (actionMasked == 6) {
                        int pointerId = motionEvent.getPointerId(0);
                        for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                            if (motionEvent.getPointerId(i) <= pointerId) {
                                pointerId = motionEvent.getPointerId(i);
                            }
                        }
                        if (motionEvent.getPointerId(motionEvent.getActionIndex()) == pointerId) {
                            pointerId = motionEvent.getPointerId(motionEvent.getActionIndex() + 1);
                        }
                        this.f8448z = motionEvent.getX(motionEvent.findPointerIndex(pointerId));
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
            this.f8406F.addMovement(motionEvent);
            this.f8406F.computeCurrentVelocity(1000, this.f8404D);
            int xVelocity = (int) this.f8406F.getXVelocity();
            this.f8406F.clear();
            if (m14136l() || m14135m()) {
                this.f8408H.onRelease();
                this.f8409I.onRelease();
            } else {
                this.f8407G.fling((int) motionEvent.getX(), (int) motionEvent.getY(), xVelocity / 2, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
                invalidate();
            }
            this.f8448z = motionEvent.getX();
            return super.onTouchEvent(motionEvent);
        }
        this.f8448z = motionEvent.getX();
        motionEvent.getY();
        this.f8407G.abortAnimation();
        m14138j();
        this.f8406F.addMovement(motionEvent);
        super.onTouchEvent(motionEvent);
        return true;
    }

    /* renamed from: p */
    public final void m14132p() {
        m14137k();
        this.f8401A = 0.0f;
        this.f8447y = 0.0f;
        this.f8417Q = null;
        this.f8437o.clear();
    }

    public void setDynamicMode(boolean z) {
        this.f8421U = z;
        if (z) {
            m14143e();
            m14132p();
            this.f8447y = (((this.f8425c.width() * 3.0f) + this.f8425c.left) / 30.0f) / 30.0f;
            List<Unit> list = this.f8422V;
            if (list != null && list.size() > 0) {
                List<Unit> list2 = this.f8422V;
                this.f8403C = (Math.abs(list2.get(list2.size() - 1).m2685e().x) - this.f8425c.width()) - this.f8425c.left;
                return;
            }
            return;
        }
        Map<Integer, List<Unit>> map = this.f8437o;
        if (map != null && map.get(0) != null) {
            this.f8403C = (Math.abs(this.f8437o.get(0).get(this.f8437o.get(0).size() - 1).m2685e().x) - this.f8425c.width()) - this.f8425c.left;
        }
    }

    public void setEdgeEffectColor(int i) {
        this.f8412L = true;
        this.f8413M = i;
        C5819b.m2681a(this.f8408H, this.f8413M);
        C5819b.m2681a(this.f8409I, this.f8413M);
        postInvalidate();
    }

    public void setLineStyle(int i) {
        this.f8420T = i;
        this.f8426d.setPathEffect(this.f8420T == 1 ? new DashPathEffect(new float[]{C5819b.m2684a(3.0f), C5819b.m2684a(6.0f)}, 0.0f) : null);
        if (!this.f8437o.isEmpty()) {
            for (int i2 = 0; i2 < this.f8432j.size(); i2++) {
                this.f8416P = true;
                this.f8432j.get(i2).setPathEffect(this.f8426d.getPathEffect());
            }
            postInvalidate();
        }
    }

    public void setMinAndMaxOfY(float f, float f2) {
        float[] fArr = this.f8446x;
        fArr[0] = f;
        fArr[1] = f2;
    }

    public SuitLines(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m14151b(float f) {
        float f2 = 0.0f;
        if (this.f8403C > 0.0f) {
            this.f8401A += f;
            float f3 = this.f8401A;
            if (f3 <= 0.0f) {
                float abs = Math.abs(f3);
                float f4 = this.f8403C;
                f2 = abs > f4 ? -f4 : this.f8401A;
            }
            this.f8401A = f2;
            invalidate();
        }
    }

    /* renamed from: c */
    public final void m14147c() {
        float[] fArr = this.f8446x;
        float abs = Math.abs(fArr[1] - fArr[0]);
        this.f8447y = this.f8425c.width() / (this.f8441s - 1);
        float strokeWidth = this.f8432j.get(0).getStrokeWidth() / 2.0f;
        for (int i = 0; i < this.f8437o.get(0).size(); i++) {
            for (int i2 = 0; i2 < this.f8437o.size(); i2++) {
                float floatValue = new BigDecimal("1").subtract(new BigDecimal(Float.toString(this.f8437o.get(Integer.valueOf(i2)).get(i).m2686d())).subtract(new BigDecimal(Float.toString(this.f8446x[0]))).divide(new BigDecimal(Float.toString(abs)), 2, 1)).floatValue();
                Unit aVar = this.f8437o.get(Integer.valueOf(i2)).get(i);
                RectF rectF = this.f8425c;
                aVar.m2690a(new PointF(rectF.left + (this.f8447y * i), rectF.top + (rectF.height() * floatValue) + (floatValue == 0.0f ? strokeWidth : floatValue == 1.0f ? -strokeWidth : 0.0f)));
                if (i == this.f8437o.get(0).size() - 1) {
                    this.f8403C = (Math.abs(this.f8437o.get(Integer.valueOf(i2)).get(i).m2685e().x) - this.f8425c.width()) - this.f8425c.left;
                }
            }
        }
        RectF rectF2 = this.f8425c;
        float f = rectF2.top;
        float height = rectF2.height();
        float[] fArr2 = this.f8446x;
        this.f8418R = f + ((height * fArr2[1]) / (fArr2[1] - fArr2[0]));
    }

    /* renamed from: d */
    public final void m14145d() {
        float[] fArr = this.f8446x;
        float abs = Math.abs(fArr[1] - fArr[0]);
        this.f8447y = (((this.f8425c.width() * 3.0f) + this.f8425c.left) / 30.0f) / 30.0f;
        Log.i("meme", "calcUnitXYDynamic...realBetween = " + this.f8447y);
        float strokeWidth = this.f8426d.getStrokeWidth() / 2.0f;
        for (int i = 0; i < this.f8422V.size(); i++) {
            float floatValue = new BigDecimal("1").subtract(new BigDecimal(Float.toString(this.f8422V.get(i).m2686d())).subtract(new BigDecimal(Float.toString(this.f8446x[0]))).divide(new BigDecimal(Float.toString(abs)), 2, 1)).floatValue();
            Unit aVar = this.f8422V.get(i);
            RectF rectF = this.f8425c;
            aVar.m2690a(new PointF(rectF.left + (this.f8447y * i), rectF.top + (rectF.height() * floatValue) + (floatValue == 0.0f ? strokeWidth : floatValue == 1.0f ? -strokeWidth : 0.0f)));
            if (i == this.f8422V.size() - 1) {
                this.f8403C = (Math.abs(this.f8422V.get(i).m2685e().x) - this.f8425c.width()) - this.f8425c.left;
                if (Math.abs(this.f8422V.get(i).m2685e().x) >= (this.f8425c.width() * 3.0f) + this.f8425c.left) {
                    this.f8423W = true;
                }
                if (this.f8403C > 0.0f) {
                    m14151b(-this.f8447y);
                }
            }
        }
        RectF rectF2 = this.f8425c;
        float f = rectF2.top;
        float height = rectF2.height();
        float[] fArr2 = this.f8446x;
        this.f8418R = f + ((height * fArr2[1]) / (fArr2[1] - fArr2[0]));
    }

    public SuitLines(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8424b = new Handler(Looper.getMainLooper());
        new LinearInterpolator();
        new OvershootInterpolator(3.0f);
        this.f8426d = new Paint(1);
        this.f8427e = new Paint(1);
        this.f8428f = new Paint(1);
        this.f8429g = -65536;
        this.f8430h = -7829368;
        this.f8431i = 8.0f;
        this.f8432j = new ArrayList();
        this.f8433k = new ArrayList();
        this.f8434l = new Path();
        this.f8435m = new Path();
        this.f8436n = new Paint(1);
        this.f8437o = new HashMap();
        this.f8438p = new ArrayList();
        this.f8441s = 20;
        this.f8442t = 4;
        this.f8443u = 5;
        this.f8446x = new float[2];
        this.f8412L = true;
        this.f8413M = -7829368;
        this.f8415O = true;
        this.f8419S = 0;
        this.f8420T = 0;
        this.f8422V = new ArrayList();
        m14161a(context, attributeSet);
        this.f8442t = C5819b.m2684a(this.f8442t);
        this.f8404D = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ViewConfiguration.get(context).getScaledEdgeSlop();
        this.f8407G = new Scroller(context);
        this.f8408H = new EdgeEffect(context);
        this.f8409I = new EdgeEffect(context);
        setEdgeEffectColor(this.f8413M);
        this.f8426d.setColor(this.f8430h);
        this.f8426d.setStyle(Paint.Style.STROKE);
        this.f8426d.setStrokeWidth(C5819b.m2684a(2.0f));
        this.f8436n.setStyle(Paint.Style.STROKE);
        this.f8436n.setStrokeWidth(C5819b.m2684a(5.0f));
        setLineStyle(0);
        this.f8427e.setTextSize(C5819b.m2683a(this.f8431i, getContext()));
        this.f8427e.setColor(this.f8430h);
        this.f8428f.setTextSize(C5819b.m2683a(12.0f, getContext()));
        this.f8428f.setColor(this.f8429g);
        this.f8428f.setStyle(Paint.Style.STROKE);
        this.f8428f.setStrokeWidth(2.0f);
        this.f8428f.setTextAlign(Paint.Align.CENTER);
        new Paint();
    }

    /* renamed from: a */
    public final void m14161a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.suitlines);
        this.f8431i = obtainStyledAttributes.getFloat(R$styleable.suitlines_fq_xySize, this.f8431i);
        this.f8430h = obtainStyledAttributes.getColor(R$styleable.suitlines_fq_xyColor, this.f8430h);
        this.f8419S = obtainStyledAttributes.getInt(R$styleable.suitlines_fq_lineType, 0);
        this.f8420T = obtainStyledAttributes.getInt(R$styleable.suitlines_fq_lineStyle, 0);
        this.f8412L = obtainStyledAttributes.getBoolean(R$styleable.suitlines_fq_needEdgeEffect, this.f8412L);
        this.f8413M = obtainStyledAttributes.getColor(R$styleable.suitlines_fq_colorEdgeEffect, this.f8413M);
        this.f8415O = obtainStyledAttributes.getBoolean(R$styleable.suitlines_fq_needClickHint, this.f8415O);
        this.f8429g = obtainStyledAttributes.getColor(R$styleable.suitlines_fq_colorHint, this.f8429g);
        this.f8441s = obtainStyledAttributes.getInt(R$styleable.suitlines_fq_maxOfVisible, this.f8441s);
        this.f8443u = obtainStyledAttributes.getInt(R$styleable.suitlines_fq_countOfY, this.f8443u);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final void m14149b(Canvas canvas, int i, int i2) {
        this.f8434l.reset();
        for (int i3 = i; i3 <= i2; i3++) {
            Unit aVar = this.f8422V.get(i3);
            float f = this.f8418R;
            float c = f - ((f - aVar.m2685e().y) * aVar.m2687c());
            if (i3 == i) {
                this.f8434l.moveTo(aVar.m2685e().x, c);
            } else {
                int i4 = this.f8419S;
                if (i4 == 1) {
                    this.f8434l.lineTo(aVar.m2685e().x, c);
                } else if (i4 == 0) {
                    Unit aVar2 = this.f8422V.get(i3 - 1);
                    this.f8434l.quadTo((aVar2.m2685e().x + aVar.m2685e().x) / 2.0f, (aVar2.m2685e().y + c) / 2.0f, aVar.m2685e().x, c);
                }
                if (!this.f8414N && m14134n() && i3 == i2) {
                    this.f8434l.lineTo(aVar.m2685e().x, this.f8425c.bottom);
                    this.f8434l.lineTo(this.f8422V.get(i).m2685e().x, this.f8425c.bottom);
                    this.f8434l.close();
                }
            }
        }
        m14150b(canvas);
    }

    /* renamed from: a */
    public final boolean m14162a(float f) {
        return this.f8417Q != null && this.f8437o.get(0).get(this.f8417Q[0]).m2685e().x <= this.f8425c.left - f && this.f8437o.get(0).get(this.f8417Q[1]).m2685e().x >= this.f8425c.right - f;
    }

    /* renamed from: a */
    public final void m14159a(Canvas canvas, int i, int i2) {
        for (int i3 = 0; i3 < this.f8433k.size(); i3++) {
            this.f8433k.get(i3).reset();
        }
        for (int i4 = i; i4 <= i2; i4++) {
            for (int i5 = 0; i5 < this.f8437o.size(); i5++) {
                Unit aVar = this.f8437o.get(Integer.valueOf(i5)).get(i4);
                float f = this.f8418R;
                float c = f - ((f - aVar.m2685e().y) * aVar.m2687c());
                if (i4 == i) {
                    this.f8433k.get(i5).moveTo(aVar.m2685e().x, c);
                } else {
                    int i6 = this.f8419S;
                    if (i6 == 1) {
                        this.f8433k.get(i5).lineTo(aVar.m2685e().x, c);
                    } else if (i6 == 0) {
                        Unit aVar2 = this.f8437o.get(Integer.valueOf(i5)).get(i4 - 1);
                        float f2 = this.f8418R;
                        this.f8433k.get(i5).cubicTo((aVar2.m2685e().x + aVar.m2685e().x) / 2.0f, f2 - ((f2 - aVar2.m2685e().y) * aVar2.m2687c()), (aVar2.m2685e().x + aVar.m2685e().x) / 2.0f, c, aVar.m2685e().x, c);
                    }
                    if (!this.f8414N && m14134n() && i4 == i2) {
                        this.f8433k.get(i5).lineTo(aVar.m2685e().x, this.f8425c.bottom);
                        this.f8433k.get(i5).lineTo(this.f8437o.get(Integer.valueOf(i5)).get(i).m2685e().x, this.f8425c.bottom);
                        this.f8433k.get(i5).close();
                    }
                }
            }
        }
        m14160a(canvas);
    }

    /* renamed from: b */
    public final void m14150b(Canvas canvas) {
        canvas.drawPath(this.f8434l, this.f8426d);
    }

    /* renamed from: b */
    public final void m14152b() {
        float max = Math.max(this.f8427e.measureText("00"), Math.max(this.f8427e.measureText(String.valueOf(this.f8446x[0])), this.f8427e.measureText(String.valueOf(this.f8446x[1]))));
        RectF rectF = new RectF(getPaddingLeft() + this.f8442t, getPaddingTop() + this.f8442t, (getMeasuredWidth() - getPaddingRight()) - this.f8442t, getMeasuredHeight() - getPaddingBottom());
        float f = rectF.left;
        float f2 = rectF.top;
        int i = this.f8442t;
        RectF rectF2 = new RectF(f, f2, max + f + i, rectF.bottom - (i * 2));
        this.f8425c = new RectF(rectF2.right + 1.0f, rectF2.top, rectF.right, rectF2.bottom);
        Log.i("meme", "linesArea = " + this.f8425c);
    }

    /* renamed from: a */
    public final void m14160a(Canvas canvas) {
        boolean z;
        for (int i = 0; i < this.f8437o.size(); i++) {
            if (!m14134n() || !(z = this.f8414N)) {
                canvas.drawPath(this.f8433k.get(i), this.f8432j.get(i));
            } else if (z) {
                this.f8436n.setColor(C5819b.m2682a((LinearGradient) this.f8432j.get(i).getShader()));
                canvas.save();
                RectF rectF = this.f8425c;
                float f = rectF.left;
                float f2 = this.f8401A;
                canvas.clipRect(f - f2, rectF.top, rectF.right - f2, rectF.bottom);
                canvas.drawPath(this.f8433k.get(i), this.f8436n);
                canvas.restore();
                this.f8435m.set(this.f8433k.get(i));
                this.f8435m.lineTo(this.f8437o.get(Integer.valueOf(i)).get(this.f8417Q[1]).m2685e().x, this.f8425c.bottom);
                this.f8435m.lineTo(this.f8437o.get(Integer.valueOf(i)).get(this.f8417Q[0]).m2685e().x, this.f8425c.bottom);
                this.f8435m.close();
                canvas.drawPath(this.f8435m, this.f8432j.get(i));
                this.f8435m.reset();
            }
        }
    }

    /* renamed from: a */
    public final Paint m14163a() {
        Paint paint = new Paint();
        paint.set(this.f8426d);
        return paint;
    }

    /* renamed from: a */
    public final void m14153a(Map<Integer, List<Unit>> map, List<Paint> list, boolean z) {
        m14143e();
        m14132p();
        if (map.isEmpty()) {
            invalidate();
        } else if (map.size() == list.size()) {
            this.f8432j.clear();
            this.f8432j.addAll(list);
            if (map.size() != this.f8433k.size()) {
                this.f8433k.clear();
                for (int i = 0; i < map.size(); i++) {
                    this.f8433k.add(new Path());
                }
            }
            this.f8437o.putAll(map);
            m14152b();
            m14147c();
            this.f8416P = true;
            invalidate();
        } else {
            throw new IllegalArgumentException("线的数量应该和画笔数量对应");
        }
    }

    /* renamed from: a */
    public void m14155a(Unit aVar) {
        if (this.f8421U && !this.f8423W) {
            this.f8424b.post(new RunnableC2881a(aVar));
        }
    }

    /* renamed from: a */
    public void m14154a(List<Unit> list) {
        if (list != null && !list.isEmpty()) {
            HashMap hashMap = new HashMap();
            hashMap.put(0, list);
            this.f8424b.post(new RunnableC2882b(hashMap));
        }
    }
}
