package com.p391yw.game.floatmenu;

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
    private static final String f28640a = DotImageView.class.getSimpleName();

    /* renamed from: b */
    private Paint f28641b;

    /* renamed from: c */
    private Paint f28642c;

    /* renamed from: e */
    private float f28644e;

    /* renamed from: h */
    private Bitmap f28647h;

    /* renamed from: o */
    private float f28654o;

    /* renamed from: p */
    private ValueAnimator f28655p;

    /* renamed from: s */
    private Camera f28658s;

    /* renamed from: w */
    private Matrix f28662w;

    /* renamed from: x */
    private boolean f28663x;

    /* renamed from: d */
    private String f28643d = null;

    /* renamed from: f */
    private float f28645f = 1.0f;

    /* renamed from: g */
    private boolean f28646g = false;

    /* renamed from: i */
    private final int f28648i = m2567g(25.0f);

    /* renamed from: j */
    private final int f28649j = m2567g(20.0f);

    /* renamed from: k */
    private final int f28650k = m2567g(6.0f);

    /* renamed from: l */
    private final int f28651l = m2567g(3.0f);

    /* renamed from: m */
    private final int f28652m = m2567g(10.0f);

    /* renamed from: n */
    private boolean f28653n = false;

    /* renamed from: q */
    private LinearInterpolator f28656q = new LinearInterpolator();

    /* renamed from: r */
    public boolean f28657r = true;

    /* renamed from: t */
    private boolean f28659t = false;

    /* renamed from: u */
    private int f28660u = 0;

    /* renamed from: v */
    private int f28661v = 0;

    /* renamed from: y */
    private int f28664y = -1728053248;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$a */
    /* loaded from: classes2.dex */
    public class C6883a implements ValueAnimator.AnimatorUpdateListener {
        C6883a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DotImageView.this.f28644e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DotImageView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$b */
    /* loaded from: classes2.dex */
    public class C6884b implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ int f28666a;

        C6884b(int i) {
            this.f28666a = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            DotImageView.this.f28644e = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DotImageView.this.f28646g = true;
            DotImageView.this.m2563k(this.f28666a);
            DotImageView.this.f28644e = 0.0f;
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
    public class C6885c implements ValueAnimator.AnimatorUpdateListener {
        C6885c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DotImageView.this.f28645f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DotImageView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$d */
    /* loaded from: classes2.dex */
    public class C6886d implements Animator.AnimatorListener {
        C6886d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DotImageView.this.f28653n = false;
            DotImageView.this.f28663x = false;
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
        m2564j();
    }

    public DotImageView(Context context, Bitmap bitmap) {
        super(context);
        this.f28647h = bitmap;
        m2564j();
    }

    public DotImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m2564j();
    }

    public DotImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m2564j();
    }

    /* renamed from: g */
    private int m2567g(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: h */
    private float m2566h(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height() / 1.1f;
    }

    /* renamed from: i */
    private float m2565i(String str, Paint paint) {
        return paint.measureText(str);
    }

    /* renamed from: j */
    private void m2564j() {
        Paint paint = new Paint();
        this.f28641b = paint;
        paint.setAntiAlias(true);
        this.f28641b.setTextSize(m2560n(10.0f));
        this.f28641b.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f28642c = paint2;
        paint2.setAntiAlias(true);
        this.f28642c.setStyle(Paint.Style.FILL);
        this.f28642c.setColor(this.f28664y);
        this.f28658s = new Camera();
        this.f28662w = new Matrix();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m2563k(int i) {
        if (i <= 0) {
            this.f28643d = null;
            return;
        }
        String valueOf = String.valueOf(i);
        if (TextUtils.equals(this.f28643d, valueOf)) {
            return;
        }
        this.f28643d = valueOf;
        invalidate();
    }

    /* renamed from: n */
    private int m2560n(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public int getStatus() {
        return this.f28660u;
    }

    /* renamed from: l */
    public void m2562l(int i, Animator.AnimatorListener animatorListener) {
        if (!this.f28646g) {
            m2559o(i, animatorListener);
        } else {
            m2563k(i);
        }
    }

    /* renamed from: m */
    public void m2561m(boolean z, float f, boolean z2) {
        this.f28653n = z;
        this.f28663x = z2;
        if (f > 0.0f && f != this.f28654o) {
            this.f28654o = f;
        }
        if (!z || this.f28660u != 0) {
            return;
        }
        ValueAnimator valueAnimator = this.f28655p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 6.0f, 12.0f, 0.0f);
        this.f28655p = ofFloat;
        ofFloat.setInterpolator(this.f28656q);
        this.f28655p.addUpdateListener(new C6885c());
        this.f28655p.addListener(new C6886d());
        this.f28655p.setDuration(1000L);
        this.f28655p.start();
    }

    /* renamed from: o */
    public void m2559o(int i, Animator.AnimatorListener animatorListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.6f, 1.0f, 0.6f);
        ofFloat.setInterpolator(this.f28656q);
        ofFloat.setDuration(3000L);
        ofFloat.addUpdateListener(new C6883a());
        ofFloat.addListener(animatorListener);
        ofFloat.addListener(new C6884b(i));
        ofFloat.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x016a, code lost:
        if (r9.f28659t != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x016c, code lost:
        r9.f28641b.setColor(-1);
        r1 = r9.f28643d;
        r0 = r0 + r9.f28652m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01a5, code lost:
        if (r9.f28659t != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01a7, code lost:
        r9.f28641b.setColor(-1);
        r1 = r9.f28643d;
        r0 = r0 - r9.f28652m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01c6, code lost:
        if (r9.f28659t != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01db, code lost:
        if (r9.f28659t != false) goto L36;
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
        this.f28658s.save();
        int i = this.f28660u;
        if (i == 0) {
            if (this.f28661v != 0) {
                canvas.restore();
                this.f28658s.restore();
            }
            if (this.f28653n) {
                float f3 = this.f28654o;
                canvas.scale(f3 + 1.0f, f3 + 1.0f, getWidth() / 2, getHeight() / 2);
                if (this.f28663x) {
                    this.f28658s.save();
                    this.f28658s.rotateX(this.f28654o * 720.0f);
                    this.f28658s.getMatrix(this.f28662w);
                    this.f28662w.preTranslate((-getWidth()) / 2, (-getHeight()) / 2);
                    this.f28662w.postTranslate(getWidth() / 2, getHeight() / 2);
                    canvas.concat(this.f28662w);
                    this.f28658s.restore();
                } else {
                    canvas.rotate(this.f28645f * 60.0f, getWidth() / 2, getHeight() / 2);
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
        if (!this.f28653n) {
            if (this.f28657r) {
                this.f28642c.setColor(this.f28664y);
                canvas.drawCircle(width, height, this.f28648i, this.f28642c);
                this.f28641b.setColor(-1711276033);
            } else {
                this.f28641b.setColor(-1);
            }
            float f4 = this.f28644e;
            if (f4 != 0.0f) {
                this.f28641b.setAlpha((int) (f4 * 255.0f));
            }
            canvas.drawCircle(width, height, this.f28649j, this.f28641b);
        }
        canvas.restore();
        this.f28641b.setColor(-1);
        canvas.drawBitmap(this.f28647h, (int) (width - (this.f28647h.getWidth() / 2)), (int) (height - (this.f28647h.getHeight() / 2)), this.f28641b);
        if (!TextUtils.isEmpty(this.f28643d)) {
            int i2 = this.f28659t ? this.f28650k : this.f28651l;
            this.f28641b.setColor(-65536);
            int i3 = this.f28660u;
            if (i3 == 1) {
                int i4 = this.f28652m;
                canvas.drawCircle(i4 + width, height - i4, i2, this.f28641b);
            } else if (i3 == 2) {
                int i5 = this.f28652m;
                canvas.drawCircle(width - i5, height - i5, i2, this.f28641b);
            } else {
                int i6 = this.f28661v;
                if (i6 == 1) {
                    int i7 = this.f28652m;
                    canvas.drawCircle(i7 + width, height - i7, i2, this.f28641b);
                } else if (i6 == 2) {
                    int i8 = this.f28652m;
                    canvas.drawCircle(width - i8, height - i8, i2, this.f28641b);
                }
            }
            canvas.drawText(str, f2 - (m2565i(str, this.f28641b) / 2.0f), (height - this.f28652m) + (m2566h(this.f28643d, this.f28641b) / 2.0f), this.f28641b);
        }
        this.f28661v = this.f28660u;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f28648i * 2;
        setMeasuredDimension(i3, i3);
    }

    public void setBgColor(int i) {
        this.f28664y = i;
    }

    public void setBitmap(Bitmap bitmap) {
        this.f28647h = bitmap;
    }

    public void setDrawDarkBg(boolean z) {
        this.f28657r = z;
        invalidate();
    }

    public void setDrawNum(boolean z) {
        this.f28659t = z;
    }

    public void setStatus(int i) {
        this.f28660u = i;
        this.f28653n = false;
        if (i != 0) {
            setDrawNum(this.f28659t);
            this.f28657r = true;
        }
        invalidate();
    }
}
