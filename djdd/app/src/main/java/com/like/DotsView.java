package com.like;

import a.b.a.k;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class DotsView extends View {
    public static final Property<DotsView, Float> DOTS_PROGRESS = new a(Float.class, m4539("\u1cbb쌫㘝ﾌ\u1c8f쌶㘆ﾘ\u1cad쌡㘚ﾌ").intern());
    private static final int s = 7;
    private static final int t = 51;

    /* renamed from: a  reason: collision with root package name */
    private int f5503a;

    /* renamed from: b  reason: collision with root package name */
    private int f5504b;

    /* renamed from: c  reason: collision with root package name */
    private int f5505c;

    /* renamed from: d  reason: collision with root package name */
    private int f5506d;

    /* renamed from: e  reason: collision with root package name */
    private int f5507e;

    /* renamed from: f  reason: collision with root package name */
    private int f5508f;

    /* renamed from: g  reason: collision with root package name */
    private final Paint[] f5509g;

    /* renamed from: h  reason: collision with root package name */
    private int f5510h;

    /* renamed from: i  reason: collision with root package name */
    private int f5511i;

    /* renamed from: j  reason: collision with root package name */
    private float f5512j;

    /* renamed from: k  reason: collision with root package name */
    private float f5513k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private ArgbEvaluator r;

    /* loaded from: classes.dex */
    static class a extends Property<DotsView, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: ًًًًٍٍٍَُّٕٖٖٖٜٓٗٙٗٙٝ٘ٓٝٝٓٛٞٝٔٗٓٚٗٔٞٙٗٝٝ  reason: not valid java name and contains not printable characters */
        private static int m4541(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 311955711;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍََُُُِِّّْْٕٟٟٕٟٖٜٜٟٕٞٚٙٛٓٝٓٗٙٚٛ٘ٗٝ  reason: not valid java name and contains not printable characters */
        private static String m4542(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17407));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49339));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54123));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: a */
        public Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        /* renamed from: a */
        public void set(DotsView dotsView, Float f2) {
            dotsView.setCurrentProgress(f2.floatValue());
        }
    }

    public DotsView(Context context) {
        super(context);
        this.f5503a = -16121;
        this.f5504b = -26624;
        this.f5505c = -43230;
        this.f5506d = -769226;
        this.f5507e = 0;
        this.f5508f = 0;
        this.f5509g = new Paint[4];
        this.m = CropImageView.DEFAULT_ASPECT_RATIO;
        this.n = CropImageView.DEFAULT_ASPECT_RATIO;
        this.o = CropImageView.DEFAULT_ASPECT_RATIO;
        this.p = CropImageView.DEFAULT_ASPECT_RATIO;
        this.q = CropImageView.DEFAULT_ASPECT_RATIO;
        this.r = new ArgbEvaluator();
        a();
    }

    private void a() {
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.f5509g;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint();
                this.f5509g[i2].setStyle(Paint.Style.FILL);
                i2++;
            } else {
                return;
            }
        }
    }

    private void b(Canvas canvas) {
        for (int i2 = 0; i2 < 7; i2++) {
            double d2 = this.f5510h;
            double d3 = this.n;
            double d4 = i2 * 51;
            Double.isNaN(d4);
            double d5 = (d4 * 3.141592653589793d) / 180.0d;
            double cos = Math.cos(d5);
            Double.isNaN(d3);
            Double.isNaN(d2);
            double d6 = this.f5511i;
            double d7 = this.n;
            double sin = Math.sin(d5);
            Double.isNaN(d7);
            Double.isNaN(d6);
            float f2 = this.o;
            Paint[] paintArr = this.f5509g;
            canvas.drawCircle((int) (d2 + (d3 * cos)), (int) (d6 + (d7 * sin)), f2, paintArr[i2 % paintArr.length]);
        }
    }

    private void c() {
        float f2 = this.m;
        if (f2 < 0.5f) {
            float a2 = (float) e.a(f2, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f5509g[0].setColor(((Integer) this.r.evaluate(a2, Integer.valueOf(this.f5503a), Integer.valueOf(this.f5504b))).intValue());
            this.f5509g[1].setColor(((Integer) this.r.evaluate(a2, Integer.valueOf(this.f5504b), Integer.valueOf(this.f5505c))).intValue());
            this.f5509g[2].setColor(((Integer) this.r.evaluate(a2, Integer.valueOf(this.f5505c), Integer.valueOf(this.f5506d))).intValue());
            this.f5509g[3].setColor(((Integer) this.r.evaluate(a2, Integer.valueOf(this.f5506d), Integer.valueOf(this.f5503a))).intValue());
            return;
        }
        float a3 = (float) e.a(f2, 0.5d, 1.0d, 0.0d, 1.0d);
        this.f5509g[0].setColor(((Integer) this.r.evaluate(a3, Integer.valueOf(this.f5504b), Integer.valueOf(this.f5505c))).intValue());
        this.f5509g[1].setColor(((Integer) this.r.evaluate(a3, Integer.valueOf(this.f5505c), Integer.valueOf(this.f5506d))).intValue());
        this.f5509g[2].setColor(((Integer) this.r.evaluate(a3, Integer.valueOf(this.f5506d), Integer.valueOf(this.f5503a))).intValue());
        this.f5509g[3].setColor(((Integer) this.r.evaluate(a3, Integer.valueOf(this.f5503a), Integer.valueOf(this.f5504b))).intValue());
    }

    private void d() {
        float f2 = this.m;
        if (f2 < 0.3f) {
            this.q = (float) e.a(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f5513k);
        } else {
            this.q = this.f5513k;
        }
        float f3 = this.m;
        if (f3 == CropImageView.DEFAULT_ASPECT_RATIO) {
            this.p = CropImageView.DEFAULT_ASPECT_RATIO;
        } else if (f3 < 0.2d) {
            this.p = this.l;
        } else if (f3 < 0.5d) {
            double d2 = f3;
            float f4 = this.l;
            double d3 = f4;
            Double.isNaN(d3);
            this.p = (float) e.a(d2, 0.20000000298023224d, 0.5d, f4, d3 * 0.3d);
        } else {
            this.p = (float) e.a(f3, 0.5d, 1.0d, this.l * 0.3f, 0.0d);
        }
    }

    private void e() {
        float f2;
        float f3 = this.m;
        if (f3 < 0.3f) {
            this.n = (float) e.a(f3, 0.0d, 0.30000001192092896d, 0.0d, this.f5512j * 0.8f);
        } else {
            this.n = (float) e.a(f3, 0.30000001192092896d, 1.0d, 0.8f * f2, this.f5512j);
        }
        float f4 = this.m;
        if (f4 == CropImageView.DEFAULT_ASPECT_RATIO) {
            this.o = CropImageView.DEFAULT_ASPECT_RATIO;
        } else if (f4 < 0.7d) {
            this.o = this.l;
        } else {
            this.o = (float) e.a(f4, 0.699999988079071d, 1.0d, this.l, 0.0d);
        }
    }

    /* renamed from: ًٍٍٍَََََُُِِِِّّْْْٖٖٕٟٟٕٔٛٔٔ٘ٓٓٔٞٚٚٓٔٚ  reason: not valid java name and contains not printable characters */
    private static String m4539(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7391));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49988));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13929));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٍٍٍٍََََُُِْٟٟٟٕٜٖٖٖٟٜٔٚٛٚٛٔٔٔٗ٘ٓٙٗٓ  reason: not valid java name and contains not printable characters */
    private static int m4540(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1245280307;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public float getCurrentProgress() {
        return this.m;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int i4;
        super.onMeasure(i2, i3);
        int i5 = this.f5507e;
        if (i5 != 0 && (i4 = this.f5508f) != 0) {
            setMeasuredDimension(i5, i4);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        int i6 = i2 / 2;
        this.f5510h = i6;
        this.f5511i = i3 / 2;
        this.l = 5.0f;
        this.f5512j = i6 - (this.l * 2.0f);
        this.f5513k = this.f5512j * 0.8f;
    }

    public void setColors(@k int i2, @k int i3) {
        this.f5503a = i2;
        this.f5504b = i3;
        this.f5505c = i2;
        this.f5506d = i3;
        invalidate();
    }

    public void setCurrentProgress(float f2) {
        this.m = f2;
        d();
        e();
        c();
        b();
        postInvalidate();
    }

    public void setSize(int i2, int i3) {
        this.f5507e = i2;
        this.f5508f = i3;
        invalidate();
    }

    private void a(Canvas canvas) {
        int i2 = 0;
        while (i2 < 7) {
            double d2 = this.f5510h;
            double d3 = this.q;
            double d4 = (i2 * 51) - 10;
            Double.isNaN(d4);
            double d5 = (d4 * 3.141592653589793d) / 180.0d;
            double cos = Math.cos(d5);
            Double.isNaN(d3);
            Double.isNaN(d2);
            double d6 = this.f5511i;
            double d7 = this.q;
            double sin = Math.sin(d5);
            Double.isNaN(d7);
            Double.isNaN(d6);
            float f2 = this.p;
            Paint[] paintArr = this.f5509g;
            i2++;
            canvas.drawCircle((int) (d2 + (d3 * cos)), (int) (d6 + (d7 * sin)), f2, paintArr[i2 % paintArr.length]);
        }
    }

    private void b() {
        int a2 = (int) e.a((float) e.a(this.m, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f5509g[0].setAlpha(a2);
        this.f5509g[1].setAlpha(a2);
        this.f5509g[2].setAlpha(a2);
        this.f5509g[3].setAlpha(a2);
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5503a = -16121;
        this.f5504b = -26624;
        this.f5505c = -43230;
        this.f5506d = -769226;
        this.f5507e = 0;
        this.f5508f = 0;
        this.f5509g = new Paint[4];
        this.m = CropImageView.DEFAULT_ASPECT_RATIO;
        this.n = CropImageView.DEFAULT_ASPECT_RATIO;
        this.o = CropImageView.DEFAULT_ASPECT_RATIO;
        this.p = CropImageView.DEFAULT_ASPECT_RATIO;
        this.q = CropImageView.DEFAULT_ASPECT_RATIO;
        this.r = new ArgbEvaluator();
        a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5503a = -16121;
        this.f5504b = -26624;
        this.f5505c = -43230;
        this.f5506d = -769226;
        this.f5507e = 0;
        this.f5508f = 0;
        this.f5509g = new Paint[4];
        this.m = CropImageView.DEFAULT_ASPECT_RATIO;
        this.n = CropImageView.DEFAULT_ASPECT_RATIO;
        this.o = CropImageView.DEFAULT_ASPECT_RATIO;
        this.p = CropImageView.DEFAULT_ASPECT_RATIO;
        this.q = CropImageView.DEFAULT_ASPECT_RATIO;
        this.r = new ArgbEvaluator();
        a();
    }
}
