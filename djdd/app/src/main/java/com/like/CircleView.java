package com.like;

import a.b.a.k;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class CircleView extends View {
    public static final Property<CircleView, Float> INNER_CIRCLE_RADIUS_PROGRESS = new a(Float.class, m4533("첡\u180f趉ﾚ첺ᠢ趎ﾍ첫᠍趂ﾭ첩᠅趎ﾊ첻ᠱ趕ﾐ첯᠓趂ﾌ첻").intern());
    public static final Property<CircleView, Float> OUTER_CIRCLE_RADIUS_PROGRESS = new b(Float.class, m4533("첧᠔趓ﾚ첺ᠢ趎ﾍ첫᠍趂ﾭ첩᠅趎ﾊ첻ᠱ趕ﾐ첯᠓趂ﾌ첻").intern());

    /* renamed from: f  reason: collision with root package name */
    private Bitmap f5497f;

    /* renamed from: g  reason: collision with root package name */
    private Canvas f5498g;
    private int l;

    /* renamed from: a  reason: collision with root package name */
    private int f5492a = -43230;

    /* renamed from: b  reason: collision with root package name */
    private int f5493b = -16121;

    /* renamed from: c  reason: collision with root package name */
    private ArgbEvaluator f5494c = new ArgbEvaluator();

    /* renamed from: d  reason: collision with root package name */
    private Paint f5495d = new Paint();

    /* renamed from: e  reason: collision with root package name */
    private Paint f5496e = new Paint();

    /* renamed from: h  reason: collision with root package name */
    private float f5499h = CropImageView.DEFAULT_ASPECT_RATIO;

    /* renamed from: i  reason: collision with root package name */
    private float f5500i = CropImageView.DEFAULT_ASPECT_RATIO;

    /* renamed from: j  reason: collision with root package name */
    private int f5501j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f5502k = 0;

    /* loaded from: classes.dex */
    static class a extends Property<CircleView, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: ًٌٍٍٍََُُُِِّْٖٖٟٖٖٔٞ٘ٓٚٙٔٚٓٛٔٗٚٞٛٗٛٙٝٙٛ  reason: not valid java name and contains not printable characters */
        private static String m4535(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59089));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5698));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18276));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍََََُُُِّّّٟٜٝٓٓ٘ٞٙٞٓٛٗ٘ٙٓٞٓٓٛٚٙٚٞٝٞٙ  reason: not valid java name and contains not printable characters */
        private static int m4536(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1076153341);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getInnerCircleRadiusProgress());
        }

        /* renamed from: a */
        public void set(CircleView circleView, Float f2) {
            circleView.setInnerCircleRadiusProgress(f2.floatValue());
        }
    }

    /* loaded from: classes.dex */
    static class b extends Property<CircleView, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: ٌٍٍٍٍََََََُِِِِّّّْٟٟ٘ٝٔٚٗٛٔٞٛٗٙٞٛٛٓٝٗٝ  reason: not valid java name and contains not printable characters */
        private static int m4537(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 608349985;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًٌٌٍَُُِِِِِِّّْْٕٟٜٟٕٚٗٞٚٙٝٛٝٝٔٝٙٔٔ  reason: not valid java name and contains not printable characters */
        private static String m4538(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29898));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16197));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 3088));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getOuterCircleRadiusProgress());
        }

        /* renamed from: a */
        public void set(CircleView circleView, Float f2) {
            circleView.setOuterCircleRadiusProgress(f2.floatValue());
        }
    }

    public CircleView(Context context) {
        super(context);
        a();
    }

    private void a() {
        this.f5495d.setStyle(Paint.Style.FILL);
        this.f5496e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    private void b() {
        this.f5495d.setColor(((Integer) this.f5494c.evaluate((float) e.a((float) e.a(this.f5499h, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f5492a), Integer.valueOf(this.f5493b))).intValue());
    }

    /* renamed from: ًٌٌٍََُُّّْْٜٖٟٜٜٗٔٞٝٓٓٞٔٔٞٗٚٙٛٗٔ٘ٗٙٙٞٙ٘  reason: not valid java name and contains not printable characters */
    private static String m4533(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52424));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6241));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36327));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌَََُُِّّّْْْْٟٕٖٕٙٛٙٓٗٗٝٙٚٞٔٝٔٞٝٞٛٚ  reason: not valid java name and contains not printable characters */
    private static int m4534(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-722332774);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public float getInnerCircleRadiusProgress() {
        return this.f5500i;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f5499h;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f5498g.drawColor(16777215, PorterDuff.Mode.CLEAR);
        this.f5498g.drawCircle(getWidth() / 2, getHeight() / 2, this.f5499h * this.l, this.f5495d);
        this.f5498g.drawCircle(getWidth() / 2, getHeight() / 2, this.f5500i * this.l, this.f5496e);
        canvas.drawBitmap(this.f5497f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (Paint) null);
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int i4;
        super.onMeasure(i2, i3);
        int i5 = this.f5501j;
        if (i5 != 0 && (i4 = this.f5502k) != 0) {
            setMeasuredDimension(i5, i4);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.l = i2 / 2;
        this.f5497f = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f5498g = new Canvas(this.f5497f);
    }

    public void setEndColor(@k int i2) {
        this.f5493b = i2;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f2) {
        this.f5500i = f2;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f2) {
        this.f5499h = f2;
        b();
        postInvalidate();
    }

    public void setSize(int i2, int i3) {
        this.f5501j = i2;
        this.f5502k = i3;
        invalidate();
    }

    public void setStartColor(@k int i2) {
        this.f5492a = i2;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }
}
