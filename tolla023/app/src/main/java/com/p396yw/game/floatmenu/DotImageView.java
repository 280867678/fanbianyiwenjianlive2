package com.p396yw.game.floatmenu;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* renamed from: com.yw.game.floatmenu.DotImageView */
/* loaded from: classes2.dex */
public class DotImageView extends View {

    /* renamed from: a */
    private static final String f29398a = DotImageView.class.getSimpleName();

    /* renamed from: b */
    private Paint f29399b;

    /* renamed from: c */
    private Paint f29400c;

    /* renamed from: e */
    private float f29402e;

    /* renamed from: h */
    private Bitmap f29405h;

    /* renamed from: o */
    private float f29412o;

    /* renamed from: p */
    private ValueAnimator f29413p;

    /* renamed from: s */
    private Camera f29416s;

    /* renamed from: w */
    private Matrix f29420w;

    /* renamed from: x */
    private boolean f29421x;

    /* renamed from: d */
    private String f29401d = null;

    /* renamed from: f */
    private float f29403f = 1.0f;

    /* renamed from: g */
    private boolean f29404g = false;

    /* renamed from: i */
    private final int f29406i = m2696g(25.0f);

    /* renamed from: j */
    private final int f29407j = m2696g(20.0f);

    /* renamed from: k */
    private final int f29408k = m2696g(6.0f);

    /* renamed from: l */
    private final int f29409l = m2696g(3.0f);

    /* renamed from: m */
    private final int f29410m = m2696g(10.0f);

    /* renamed from: n */
    private boolean f29411n = false;

    /* renamed from: q */
    private LinearInterpolator f29414q = new LinearInterpolator();

    /* renamed from: r */
    public boolean f29415r = true;

    /* renamed from: t */
    private boolean f29417t = false;

    /* renamed from: u */
    private int f29418u = 0;

    /* renamed from: v */
    private int f29419v = 0;

    /* renamed from: y */
    private int f29422y = -1728053248;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$a */
    /* loaded from: classes2.dex */
    public class C7225a implements ValueAnimator.AnimatorUpdateListener {
        C7225a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DotImageView.this.f29402e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DotImageView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$b */
    /* loaded from: classes2.dex */
    public class C7226b implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ int f29424a;

        C7226b(int i) {
            this.f29424a = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            DotImageView.this.f29402e = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DotImageView.this.f29404g = true;
            DotImageView.this.m2692k(this.f29424a);
            DotImageView.this.f29402e = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$c */
    /* loaded from: classes2.dex */
    public class C7227c implements ValueAnimator.AnimatorUpdateListener {
        C7227c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DotImageView.this.f29403f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DotImageView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$d */
    /* loaded from: classes2.dex */
    public class C7228d implements Animator.AnimatorListener {
        C7228d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DotImageView.this.f29411n = false;
            DotImageView.this.f29421x = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public DotImageView(Context context) {
        super(context);
        m2693j();
    }

    public DotImageView(Context context, Bitmap bitmap) {
        super(context);
        this.f29405h = bitmap;
        m2693j();
    }

    public DotImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m2693j();
    }

    public DotImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m2693j();
    }

    /* renamed from: g */
    private int m2696g(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: h */
    private float m2695h(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height() / 1.1f;
    }

    /* renamed from: i */
    private float m2694i(String str, Paint paint) {
        return paint.measureText(str);
    }

    /* renamed from: j */
    private void m2693j() {
        Paint paint = new Paint();
        this.f29399b = paint;
        paint.setAntiAlias(true);
        this.f29399b.setTextSize(m2689n(10.0f));
        this.f29399b.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f29400c = paint2;
        paint2.setAntiAlias(true);
        this.f29400c.setStyle(Paint.Style.FILL);
        this.f29400c.setColor(this.f29422y);
        this.f29416s = new Camera();
        this.f29420w = new Matrix();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m2692k(int i) {
        if (i <= 0) {
            this.f29401d = null;
            return;
        }
        String valueOf = String.valueOf(i);
        if (TextUtils.equals(this.f29401d, valueOf)) {
            return;
        }
        this.f29401d = valueOf;
        invalidate();
    }

    /* renamed from: n */
    private int m2689n(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public int getStatus() {
        return this.f29418u;
    }

    /* renamed from: l */
    public void m2691l(int i, Animator.AnimatorListener animatorListener) {
        if (!this.f29404g) {
            m2688o(i, animatorListener);
        } else {
            m2692k(i);
        }
    }

    /* renamed from: m */
    public void m2690m(boolean z, float f, boolean z2) {
        this.f29411n = z;
        this.f29421x = z2;
        if (f > 0.0f && f != this.f29412o) {
            this.f29412o = f;
        }
        if (!z || this.f29418u != 0) {
            return;
        }
        ValueAnimator valueAnimator = this.f29413p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 6.0f, 12.0f, 0.0f);
        this.f29413p = ofFloat;
        ofFloat.setInterpolator(this.f29414q);
        this.f29413p.addUpdateListener(new C7227c());
        this.f29413p.addListener(new C7228d());
        this.f29413p.setDuration(1000L);
        this.f29413p.start();
    }

    /* renamed from: o */
    public void m2688o(int i, Animator.AnimatorListener animatorListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.6f, 1.0f, 0.6f);
        ofFloat.setInterpolator(this.f29414q);
        ofFloat.setDuration(3000L);
        ofFloat.addUpdateListener(new C7225a());
        ofFloat.addListener(animatorListener);
        ofFloat.addListener(new C7226b(i));
        ofFloat.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x016a, code lost:
        if (r9.f29417t != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x016c, code lost:
        r9.f29399b.setColor(-1);
        r1 = r9.f29401d;
        r0 = r0 + r9.f29410m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01a5, code lost:
        if (r9.f29417t != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01a7, code lost:
        r9.f29399b.setColor(-1);
        r1 = r9.f29401d;
        r0 = r0 - r9.f29410m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01c6, code lost:
        if (r9.f29417t != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01db, code lost:
        if (r9.f29417t != false) goto L36;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDraw(Canvas canvas) {
        float f;
        String str;
        float f2;
        super.onDraw(canvas);
        float width = getWidth() / 2;
        float height = getHeight() / 2;
        canvas.save();
        this.f29416s.save();
        int i = this.f29418u;
        if (i == 0) {
            if (this.f29419v != 0) {
                canvas.restore();
                this.f29416s.restore();
            }
            if (this.f29411n) {
                float f3 = this.f29412o;
                canvas.scale(f3 + 1.0f, f3 + 1.0f, getWidth() / 2, getHeight() / 2);
                if (this.f29421x) {
                    this.f29416s.save();
                    this.f29416s.rotateX(this.f29412o * 720.0f);
                    this.f29416s.getMatrix(this.f29420w);
                    this.f29420w.preTranslate((-getWidth()) / 2, (-getHeight()) / 2);
                    this.f29420w.postTranslate(getWidth() / 2, getHeight() / 2);
                    canvas.concat(this.f29420w);
                    this.f29416s.restore();
                } else {
                    canvas.rotate(this.f29403f * 60.0f, getWidth() / 2, getHeight() / 2);
                }
            }
        } else {
            if (i == 1) {
                canvas.translate((-getWidth()) * 0.4f, 0.0f);
                f = -45.0f;
            } else if (i == 2) {
                canvas.translate(getWidth() * 0.4f, 0.0f);
                f = 45.0f;
            }
            canvas.rotate(f, getWidth() / 2, getHeight() / 2);
        }
        canvas.save();
        if (!this.f29411n) {
            if (this.f29415r) {
                this.f29400c.setColor(this.f29422y);
                canvas.drawCircle(width, height, this.f29406i, this.f29400c);
                this.f29399b.setColor(-1711276033);
            } else {
                this.f29399b.setColor(-1);
            }
            float f4 = this.f29402e;
            if (f4 != 0.0f) {
                this.f29399b.setAlpha((int) (f4 * 255.0f));
            }
            canvas.drawCircle(width, height, this.f29407j, this.f29399b);
        }
        canvas.restore();
        this.f29399b.setColor(-1);
        canvas.drawBitmap(this.f29405h, (int) (width - (this.f29405h.getWidth() / 2)), (int) (height - (this.f29405h.getHeight() / 2)), this.f29399b);
        if (!TextUtils.isEmpty(this.f29401d)) {
            int i2 = this.f29417t ? this.f29408k : this.f29409l;
            this.f29399b.setColor(-65536);
            int i3 = this.f29418u;
            if (i3 == 1) {
                int i4 = this.f29410m;
                canvas.drawCircle(i4 + width, height - i4, i2, this.f29399b);
            } else if (i3 == 2) {
                int i5 = this.f29410m;
                canvas.drawCircle(width - i5, height - i5, i2, this.f29399b);
            } else {
                int i6 = this.f29419v;
                if (i6 == 1) {
                    int i7 = this.f29410m;
                    canvas.drawCircle(i7 + width, height - i7, i2, this.f29399b);
                } else if (i6 == 2) {
                    int i8 = this.f29410m;
                    canvas.drawCircle(width - i8, height - i8, i2, this.f29399b);
                }
            }
            canvas.drawText(str, f2 - (m2694i(str, this.f29399b) / 2.0f), (height - this.f29410m) + (m2695h(this.f29401d, this.f29399b) / 2.0f), this.f29399b);
        }
        this.f29419v = this.f29418u;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f29406i * 2;
        setMeasuredDimension(i3, i3);
    }

    public void setBgColor(int i) {
        this.f29422y = i;
    }

    public void setBitmap(Bitmap bitmap) {
        this.f29405h = bitmap;
    }

    public void setDrawDarkBg(boolean z) {
        this.f29415r = z;
        invalidate();
    }

    public void setDrawNum(boolean z) {
        this.f29417t = z;
    }

    public void setStatus(int i) {
        this.f29418u = i;
        this.f29411n = false;
        if (i != 0) {
            setDrawNum(this.f29417t);
            this.f29415r = true;
        }
        invalidate();
    }
}
