package com.p392yw.game.floatmenu;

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
    private static final String f25791a = DotImageView.class.getSimpleName();

    /* renamed from: b */
    private Paint f25792b;

    /* renamed from: c */
    private Paint f25793c;

    /* renamed from: e */
    private float f25795e;

    /* renamed from: h */
    private Bitmap f25798h;

    /* renamed from: o */
    private float f25805o;

    /* renamed from: p */
    private ValueAnimator f25806p;

    /* renamed from: s */
    private Camera f25809s;

    /* renamed from: w */
    private Matrix f25813w;

    /* renamed from: x */
    private boolean f25814x;

    /* renamed from: d */
    private String f25794d = null;

    /* renamed from: f */
    private float f25796f = 1.0f;

    /* renamed from: g */
    private boolean f25797g = false;

    /* renamed from: i */
    private final int f25799i = m29781g(25.0f);

    /* renamed from: j */
    private final int f25800j = m29781g(20.0f);

    /* renamed from: k */
    private final int f25801k = m29781g(6.0f);

    /* renamed from: l */
    private final int f25802l = m29781g(3.0f);

    /* renamed from: m */
    private final int f25803m = m29781g(10.0f);

    /* renamed from: n */
    private boolean f25804n = false;

    /* renamed from: q */
    private LinearInterpolator f25807q = new LinearInterpolator();

    /* renamed from: r */
    public boolean f25808r = true;

    /* renamed from: t */
    private boolean f25810t = false;

    /* renamed from: u */
    private int f25811u = 0;

    /* renamed from: v */
    private int f25812v = 0;

    /* renamed from: y */
    private int f25815y = -1728053248;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$a */
    /* loaded from: classes2.dex */
    public class C6856a implements ValueAnimator.AnimatorUpdateListener {
        C6856a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DotImageView.this.f25795e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DotImageView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$b */
    /* loaded from: classes2.dex */
    public class C6857b implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ int f25817a;

        C6857b(int i) {
            this.f25817a = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            DotImageView.this.f25795e = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DotImageView.this.f25797g = true;
            DotImageView.this.m29785k(this.f25817a);
            DotImageView.this.f25795e = 0.0f;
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
    public class C6858c implements ValueAnimator.AnimatorUpdateListener {
        C6858c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DotImageView.this.f25796f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DotImageView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.DotImageView$d */
    /* loaded from: classes2.dex */
    public class C6859d implements Animator.AnimatorListener {
        C6859d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DotImageView.this.f25804n = false;
            DotImageView.this.f25814x = false;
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
        m29784j();
    }

    public DotImageView(Context context, Bitmap bitmap) {
        super(context);
        this.f25798h = bitmap;
        m29784j();
    }

    public DotImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m29784j();
    }

    public DotImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m29784j();
    }

    /* renamed from: g */
    private int m29781g(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: h */
    private float m29782h(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height() / 1.1f;
    }

    /* renamed from: i */
    private float m29783i(String str, Paint paint) {
        return paint.measureText(str);
    }

    /* renamed from: j */
    private void m29784j() {
        Paint paint = new Paint();
        this.f25792b = paint;
        paint.setAntiAlias(true);
        this.f25792b.setTextSize(m29786n(10.0f));
        this.f25792b.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f25793c = paint2;
        paint2.setAntiAlias(true);
        this.f25793c.setStyle(Paint.Style.FILL);
        this.f25793c.setColor(this.f25815y);
        this.f25809s = new Camera();
        this.f25813w = new Matrix();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m29785k(int i) {
        if (i <= 0) {
            this.f25794d = null;
            return;
        }
        String valueOf = String.valueOf(i);
        if (TextUtils.equals(this.f25794d, valueOf)) {
            return;
        }
        this.f25794d = valueOf;
        invalidate();
    }

    /* renamed from: n */
    private int m29786n(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public int getStatus() {
        return this.f25811u;
    }

    /* renamed from: l */
    public void mo24507l(int i, Animator.AnimatorListener animatorListener) {
        if (!this.f25797g) {
            mo24509o(i, animatorListener);
        } else {
            m29785k(i);
        }
    }

    /* renamed from: m */
    public void mo24508m(boolean z, float f, boolean z2) {
        this.f25804n = z;
        this.f25814x = z2;
        if (f > 0.0f && f != this.f25805o) {
            this.f25805o = f;
        }
        if (!z || this.f25811u != 0) {
            return;
        }
        ValueAnimator valueAnimator = this.f25806p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 6.0f, 12.0f, 0.0f);
        this.f25806p = ofFloat;
        ofFloat.setInterpolator(this.f25807q);
        this.f25806p.addUpdateListener(new C6858c());
        this.f25806p.addListener(new C6859d());
        this.f25806p.setDuration(1000L);
        this.f25806p.start();
    }

    /* renamed from: o */
    public void mo24509o(int i, Animator.AnimatorListener animatorListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.6f, 1.0f, 0.6f);
        ofFloat.setInterpolator(this.f25807q);
        ofFloat.setDuration(3000L);
        ofFloat.addUpdateListener(new C6856a());
        ofFloat.addListener(animatorListener);
        ofFloat.addListener(new C6857b(i));
        ofFloat.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x016a, code lost:
        if (r9.f25810t != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x016c, code lost:
        r9.f25792b.setColor(-1);
        r1 = r9.f25794d;
        r0 = r0 + r9.f25803m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01a5, code lost:
        if (r9.f25810t != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01a7, code lost:
        r9.f25792b.setColor(-1);
        r1 = r9.f25794d;
        r0 = r0 - r9.f25803m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01c6, code lost:
        if (r9.f25810t != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01db, code lost:
        if (r9.f25810t != false) goto L36;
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
        this.f25809s.save();
        int i = this.f25811u;
        if (i == 0) {
            if (this.f25812v != 0) {
                canvas.restore();
                this.f25809s.restore();
            }
            if (this.f25804n) {
                float f3 = this.f25805o;
                canvas.scale(f3 + 1.0f, f3 + 1.0f, getWidth() / 2, getHeight() / 2);
                if (this.f25814x) {
                    this.f25809s.save();
                    this.f25809s.rotateX(this.f25805o * 720.0f);
                    this.f25809s.getMatrix(this.f25813w);
                    this.f25813w.preTranslate((-getWidth()) / 2, (-getHeight()) / 2);
                    this.f25813w.postTranslate(getWidth() / 2, getHeight() / 2);
                    canvas.concat(this.f25813w);
                    this.f25809s.restore();
                } else {
                    canvas.rotate(this.f25796f * 60.0f, getWidth() / 2, getHeight() / 2);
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
        if (!this.f25804n) {
            if (this.f25808r) {
                this.f25793c.setColor(this.f25815y);
                canvas.drawCircle(width, height, this.f25799i, this.f25793c);
                this.f25792b.setColor(-1711276033);
            } else {
                this.f25792b.setColor(-1);
            }
            float f4 = this.f25795e;
            if (f4 != 0.0f) {
                this.f25792b.setAlpha((int) (f4 * 255.0f));
            }
            canvas.drawCircle(width, height, this.f25800j, this.f25792b);
        }
        canvas.restore();
        this.f25792b.setColor(-1);
        canvas.drawBitmap(this.f25798h, (int) (width - (this.f25798h.getWidth() / 2)), (int) (height - (this.f25798h.getHeight() / 2)), this.f25792b);
        if (!TextUtils.isEmpty(this.f25794d)) {
            int i2 = this.f25810t ? this.f25801k : this.f25802l;
            this.f25792b.setColor(-65536);
            int i3 = this.f25811u;
            if (i3 == 1) {
                int i4 = this.f25803m;
                canvas.drawCircle(i4 + width, height - i4, i2, this.f25792b);
            } else if (i3 == 2) {
                int i5 = this.f25803m;
                canvas.drawCircle(width - i5, height - i5, i2, this.f25792b);
            } else {
                int i6 = this.f25812v;
                if (i6 == 1) {
                    int i7 = this.f25803m;
                    canvas.drawCircle(i7 + width, height - i7, i2, this.f25792b);
                } else if (i6 == 2) {
                    int i8 = this.f25803m;
                    canvas.drawCircle(width - i8, height - i8, i2, this.f25792b);
                }
            }
            canvas.drawText(str, f2 - (m29783i(str, this.f25792b) / 2.0f), (height - this.f25803m) + (m29782h(this.f25794d, this.f25792b) / 2.0f), this.f25792b);
        }
        this.f25812v = this.f25811u;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f25799i * 2;
        setMeasuredDimension(i3, i3);
    }

    public void setBgColor(int i) {
        this.f25815y = i;
    }

    public void setBitmap(Bitmap bitmap) {
        this.f25798h = bitmap;
    }

    public void setDrawDarkBg(boolean z) {
        this.f25808r = z;
        invalidate();
    }

    public void setDrawNum(boolean z) {
        this.f25810t = z;
    }

    public void setStatus(int i) {
        this.f25811u = i;
        this.f25804n = false;
        if (i != 0) {
            setDrawNum(this.f25810t);
            this.f25808r = true;
        }
        invalidate();
    }
}
