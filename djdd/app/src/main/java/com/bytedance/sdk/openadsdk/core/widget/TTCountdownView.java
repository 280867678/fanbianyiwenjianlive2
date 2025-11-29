package com.bytedance.sdk.openadsdk.core.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class TTCountdownView extends View {
    private boolean A;

    /* renamed from: a  reason: collision with root package name */
    private int f2722a;

    /* renamed from: b  reason: collision with root package name */
    private int f2723b;

    /* renamed from: c  reason: collision with root package name */
    private int f2724c;

    /* renamed from: d  reason: collision with root package name */
    private int f2725d;

    /* renamed from: e  reason: collision with root package name */
    private float f2726e;

    /* renamed from: f  reason: collision with root package name */
    private float f2727f;

    /* renamed from: g  reason: collision with root package name */
    private float f2728g;

    /* renamed from: h  reason: collision with root package name */
    private int f2729h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f2730i;

    /* renamed from: j  reason: collision with root package name */
    private float f2731j;

    /* renamed from: k  reason: collision with root package name */
    private float f2732k;
    private float l;
    private String m;
    private boolean n;
    private Paint o;
    private Paint p;
    private Paint q;
    private Paint r;
    private float s;
    private float t;
    private RectF u;
    private a v;
    private AnimatorSet w;
    private ValueAnimator x;
    private ValueAnimator y;
    private ValueAnimator z;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٌٍٍَُُِِِّّْٜٖٖٕٕٗٛٙٝٛٙٛٛٓٛٔ٘ٛٝٓٚٗٔٛ  reason: not valid java name and contains not printable characters */
        private static int m1825(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-387873320);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌٌٍٍََُُُِّْٟٖٕٕٟٕٞٞٗٚٔٛٞٝ٘ٛٙٙٞ٘ٙٛ  reason: not valid java name and contains not printable characters */
        private static String m1826(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23108));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44201));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35400));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void b();
    }

    public TTCountdownView(Context context) {
        this(context, null);
    }

    private void c() {
        this.o = new Paint(1);
        this.o.setColor(this.f2722a);
        this.o.setStrokeWidth(this.f2726e);
        this.o.setAntiAlias(true);
        this.o.setStyle(Paint.Style.STROKE);
        this.p = new Paint(1);
        this.p.setColor(this.f2724c);
        this.p.setAntiAlias(true);
        this.p.setStrokeWidth(this.f2726e);
        this.p.setStyle(Paint.Style.FILL);
        this.q = new Paint(1);
        this.q.setColor(this.f2723b);
        this.q.setAntiAlias(true);
        this.q.setStrokeWidth(this.f2726e / 2.0f);
        this.q.setStyle(Paint.Style.STROKE);
        this.r = new Paint(1);
        this.r.setColor(this.f2725d);
        this.q.setAntiAlias(true);
        this.r.setTextSize(this.f2727f);
        this.r.setTextAlign(Paint.Align.CENTER);
    }

    private void d() {
        float f2 = this.f2728g;
        this.u = new RectF(-f2, -f2, f2, f2);
    }

    private int e() {
        return (int) ((((this.f2726e / 2.0f) + this.f2728g) * 2.0f) + a(4.0f));
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.y = null;
        }
        this.y = ValueAnimator.ofFloat(this.s, CropImageView.DEFAULT_ASPECT_RATIO);
        this.y.setInterpolator(new LinearInterpolator());
        this.y.setDuration(a(this.s, this.f2731j) * 1000.0f);
        this.y.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.3
            /* renamed from: ًٌٌٍَََََُُُِِّْْٟٟٜٟٞٞٙٙٝٛ٘ٓ٘ٙٔٔٓٔٗٞ٘ٛٝ  reason: not valid java name and contains not printable characters */
            private static String m1823(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 47737));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 53295));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 39910));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًًٌُُِِِّْْٕٖٕٖٟٕٜٚٓٞٓٔٔٗ٘ٝٝٙٝ٘ٗٓٗٙٙٔ  reason: not valid java name and contains not printable characters */
            private static int m1824(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1238220833);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownView.this.s = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownView.this.postInvalidate();
            }
        });
        return this.y;
    }

    private ValueAnimator getNumAnim() {
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x = null;
        }
        this.x = ValueAnimator.ofFloat(this.t, CropImageView.DEFAULT_ASPECT_RATIO);
        this.x.setInterpolator(new LinearInterpolator());
        this.x.setDuration(a(this.t, this.f2732k) * 1000.0f);
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.2
            /* renamed from: ٌٍٍََِِِِّّْْْْْٜٕٜٖٜٖٖٟٕٕٞٙٛٙٙٚٗٓٛٗٞٙٙٗ  reason: not valid java name and contains not printable characters */
            private static String m1821(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 14565));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 48207));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 62941));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٌٌٍٍٍٍٍٍََََََْْْٜٕٟٜٜٟٜٜٕٙٓٔٞٛٚٝٚٚ  reason: not valid java name and contains not printable characters */
            private static int m1822(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1268700850);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownView.this.t = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownView.this.postInvalidate();
            }
        });
        return this.x;
    }

    /* renamed from: ًًٌٌٌٍٍٍٍٍََُُِِّْْْْٟٟٕٕٜٕٟٟٖٔ٘ٔٓٝٓٗٙٚٓ  reason: not valid java name and contains not printable characters */
    private static int m1817(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2033867017);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًًٌٌٍٍَُِِِِّّّٟٕٟٟٕٜٕٕٖٟٓٛٔ٘ٙٔٔٚٚٔٛ  reason: not valid java name and contains not printable characters */
    private static String m1818(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31306));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49861));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1534));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public float a(float f2, float f3) {
        return f2 * f3;
    }

    public float a(float f2, int i2) {
        return i2 * f2;
    }

    public a getCountdownListener() {
        return this.v;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        b();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        if (mode != 1073741824) {
            size = e();
        }
        if (mode2 != 1073741824) {
            size2 = e();
        }
        setMeasuredDimension(size, size2);
    }

    public void setCountDownTime(int i2) {
        float f2 = i2;
        this.f2732k = f2;
        this.f2731j = f2;
        b();
    }

    public void setCountdownListener(a aVar) {
        this.v = aVar;
    }

    public TTCountdownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTCountdownView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2722a = Color.parseColor(m1818("穩슣֝ﾚ穲슧\u05c8").intern());
        this.f2723b = Color.parseColor(m1818("穩슣\u05ceﾙ空슣\u05ce").intern());
        this.f2724c = Color.parseColor(m1818("穩슣֘ﾙ稬슣֘").intern());
        this.f2725d = Color.parseColor(m1818("穩싲֝\uffc8稩싲֝").intern());
        this.f2726e = 2.0f;
        this.f2727f = 12.0f;
        this.f2728g = 18.0f;
        this.f2729h = 270;
        this.f2730i = false;
        this.f2731j = 5.0f;
        this.f2732k = 5.0f;
        this.l = 0.8f;
        this.m = m1818("\uf7b9䴂").intern();
        this.n = false;
        this.s = 1.0f;
        this.t = 1.0f;
        this.A = false;
        this.f2726e = a(2.0f);
        this.f2728g = a(18.0f);
        this.f2727f = b(12.0f);
        this.f2729h %= 360;
        c();
        d();
    }

    private void b(Canvas canvas) {
        float f2;
        canvas.save();
        float a2 = a(this.s, 360);
        if (this.f2730i) {
            f2 = this.f2729h - a2;
        } else {
            f2 = this.f2729h;
        }
        canvas.drawCircle(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, this.f2728g, this.p);
        canvas.drawCircle(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, this.f2728g, this.q);
        canvas.drawArc(this.u, f2, a2, false, this.o);
        canvas.restore();
    }

    private void a(Canvas canvas) {
        String str;
        canvas.save();
        Paint.FontMetrics fontMetrics = this.r.getFontMetrics();
        if (this.n) {
            str = "" + ((int) Math.ceil(a(this.t, this.f2732k)));
        } else {
            str = this.m;
        }
        if (TextUtils.isEmpty(str)) {
            str = m1818("\uf7b9䴂").intern();
        }
        canvas.drawText(str, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.r);
        canvas.restore();
    }

    public void a() {
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.w.cancel();
            this.w = null;
        }
        this.w = new AnimatorSet();
        this.w.playTogether(getNumAnim(), getArcAnim());
        this.w.setInterpolator(new LinearInterpolator());
        this.w.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.1
            /* renamed from: ًًًٌَُّّّْْْْْٜٟٜٕٜٖٖٕٟٔٗٙٓٛٓٚٞٞٞٓٛٛٚٙٝٗ  reason: not valid java name and contains not printable characters */
            private static String m1819(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 37983));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 28442));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 6040));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٍٍٍٍَََِِِِِْْٖٕٖٟٕٕٜٜٕٛ٘٘ٚٔٔٔٙٛٞٙٙٞٔٙٞ  reason: not valid java name and contains not printable characters */
            private static int m1820(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-123329404);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TTCountdownView.this.A = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TTCountdownView.this.A) {
                    TTCountdownView.this.A = false;
                } else if (TTCountdownView.this.v != null) {
                    TTCountdownView.this.v.b();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (TTCountdownView.this.v != null) {
                    TTCountdownView.this.v.a();
                }
            }
        });
        this.w.start();
    }

    public void b() {
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.w = null;
        }
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.z = null;
        }
        ValueAnimator valueAnimator2 = this.x;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.x = null;
        }
        ValueAnimator valueAnimator3 = this.y;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.y = null;
        }
        this.s = 1.0f;
        this.t = 1.0f;
        invalidate();
    }

    private float a(float f2) {
        return TypedValue.applyDimension(1, f2, getResources().getDisplayMetrics());
    }

    private float b(float f2) {
        return TypedValue.applyDimension(2, f2, getResources().getDisplayMetrics());
    }
}
