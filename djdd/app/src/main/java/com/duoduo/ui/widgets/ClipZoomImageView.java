package com.duoduo.ui.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class ClipZoomImageView extends ImageView implements ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener {
    public static float SCALE_MAX = 4.0f;
    private static float o = 2.0f;

    /* renamed from: a  reason: collision with root package name */
    private float f4415a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4416b;

    /* renamed from: c  reason: collision with root package name */
    private final float[] f4417c;

    /* renamed from: d  reason: collision with root package name */
    private ScaleGestureDetector f4418d;

    /* renamed from: e  reason: collision with root package name */
    private final Matrix f4419e;

    /* renamed from: f  reason: collision with root package name */
    private GestureDetector f4420f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4421g;

    /* renamed from: h  reason: collision with root package name */
    private int f4422h;

    /* renamed from: i  reason: collision with root package name */
    private float f4423i;

    /* renamed from: j  reason: collision with root package name */
    private float f4424j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f4425k;
    private int l;
    private int m;
    private int n;

    /* loaded from: classes.dex */
    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        /* renamed from: ًًٌََُُُُِّّّْْٕٟٜٟٕٖٜٟٜٝٞٚ٘ٓٓٞٛٓٝٝٙٗٓٓٓ  reason: not valid java name and contains not printable characters */
        private static String m3541(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57068));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21080));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61785));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍَُِِّّّّْْْْْٖٜٕٟٟٚٝٞٔٓٙٝٗٔٙٓٞٚٔٔٞ  reason: not valid java name and contains not printable characters */
        private static int m3542(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1795392952);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (ClipZoomImageView.this.f4421g) {
                return true;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (ClipZoomImageView.this.getScale() < ClipZoomImageView.o) {
                ClipZoomImageView clipZoomImageView = ClipZoomImageView.this;
                clipZoomImageView.postDelayed(new b(ClipZoomImageView.o, x, y), 16L);
                ClipZoomImageView.this.f4421g = true;
            } else {
                ClipZoomImageView clipZoomImageView2 = ClipZoomImageView.this;
                clipZoomImageView2.postDelayed(new b(clipZoomImageView2.f4415a, x, y), 16L);
                ClipZoomImageView.this.f4421g = true;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    private class b implements Runnable {

        /* renamed from: f  reason: collision with root package name */
        static final float f4427f = 1.07f;

        /* renamed from: g  reason: collision with root package name */
        static final float f4428g = 0.93f;

        /* renamed from: a  reason: collision with root package name */
        private float f4429a;

        /* renamed from: b  reason: collision with root package name */
        private float f4430b;

        /* renamed from: c  reason: collision with root package name */
        private float f4431c;

        /* renamed from: d  reason: collision with root package name */
        private float f4432d;

        public b(float f2, float f3, float f4) {
            this.f4429a = f2;
            this.f4431c = f3;
            this.f4432d = f4;
            if (ClipZoomImageView.this.getScale() < this.f4429a) {
                this.f4430b = f4427f;
            } else {
                this.f4430b = f4428g;
            }
        }

        /* renamed from: ًًًٌٍٍَُِّْْٟٖٖٕٟٜٖٖٜٕٜٖٜٛٓ٘ٞٙٚٚٓٗٙٛٝٝٞٓ  reason: not valid java name and contains not printable characters */
        private static int m3543(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 807771379;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍََِِِّْْٜٕٕٜٕٟٖٟٟٖٕٜٝٝٔٓٗٙٝٝٛٛٔٝٛٛٛٚ  reason: not valid java name and contains not printable characters */
        private static String m3544(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49267));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29095));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14509));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            Matrix matrix = ClipZoomImageView.this.f4419e;
            float f2 = this.f4430b;
            matrix.postScale(f2, f2, this.f4431c, this.f4432d);
            ClipZoomImageView.this.c();
            ClipZoomImageView clipZoomImageView = ClipZoomImageView.this;
            clipZoomImageView.setImageMatrix(clipZoomImageView.f4419e);
            float scale = ClipZoomImageView.this.getScale();
            if ((this.f4430b <= 1.0f || scale >= this.f4429a) && (this.f4430b >= 1.0f || this.f4429a >= scale)) {
                float f3 = this.f4429a / scale;
                ClipZoomImageView.this.f4419e.postScale(f3, f3, this.f4431c, this.f4432d);
                ClipZoomImageView.this.c();
                ClipZoomImageView clipZoomImageView2 = ClipZoomImageView.this;
                clipZoomImageView2.setImageMatrix(clipZoomImageView2.f4419e);
                ClipZoomImageView.this.f4421g = false;
                return;
            }
            ClipZoomImageView.this.postDelayed(this, 16L);
        }
    }

    public ClipZoomImageView(Context context) {
        this(context, null);
    }

    /* renamed from: ًٌٌٌٍَِِِِّْْْْْْْْٕٟٟٕٜٜٙٙ٘ٔٔٞٙٔٗٔٚ٘ٓٚٚ  reason: not valid java name and contains not printable characters */
    private static int m3539(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 728045976;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍٍٍُُُُْْٜٟٖٟٕٟٟٞٔٚٞٚٛٔٔٞٚٔٓٚٗٗٓٙٛٔٚ٘ٙٛ  reason: not valid java name and contains not printable characters */
    private static String m3540(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43003));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57728));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13492));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public final float getScale() {
        this.f4419e.getValues(this.f4417c);
        return this.f4417c[0];
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Drawable drawable;
        if (this.f4416b && (drawable = getDrawable()) != null) {
            this.n = (getHeight() - (getWidth() - (this.m * 2))) / 2;
            int width = getWidth();
            int height = getHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float width2 = (intrinsicWidth >= getWidth() - (this.m * 2) || intrinsicHeight <= getHeight() - (this.n * 2)) ? 1.0f : ((getWidth() * 1.0f) - (this.m * 2)) / intrinsicWidth;
            if (intrinsicHeight < getHeight() - (this.n * 2) && intrinsicWidth > getWidth() - (this.m * 2)) {
                width2 = ((getHeight() * 1.0f) - (this.n * 2)) / intrinsicHeight;
            }
            if (intrinsicWidth < getWidth() - (this.m * 2) && intrinsicHeight < getHeight() - (this.n * 2)) {
                width2 = Math.max(((getWidth() * 1.0f) - (this.m * 2)) / intrinsicWidth, ((getHeight() * 1.0f) - (this.n * 2)) / intrinsicHeight);
            }
            this.f4415a = width2;
            float f2 = this.f4415a;
            o = 2.0f * f2;
            SCALE_MAX = f2 * 4.0f;
            this.f4419e.postTranslate((width - intrinsicWidth) / 2, (height - intrinsicHeight) / 2);
            this.f4419e.postScale(width2, width2, getWidth() / 2, getHeight() / 2);
            setImageMatrix(this.f4419e);
            this.f4416b = false;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scale = getScale();
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (getDrawable() == null) {
            return true;
        }
        if ((scale < SCALE_MAX && scaleFactor > 1.0f) || (scale > this.f4415a && scaleFactor < 1.0f)) {
            float f2 = this.f4415a;
            if (scaleFactor * scale < f2) {
                scaleFactor = f2 / scale;
            }
            float f3 = SCALE_MAX;
            if (scaleFactor * scale > f3) {
                scaleFactor = f3 / scale;
            }
            this.f4419e.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            c();
            setImageMatrix(this.f4419e);
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
        if (r10 != 3) goto L_0x009d;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
        /*
            r9 = this;
            android.view.GestureDetector r10 = r9.f4420f
            boolean r10 = r10.onTouchEvent(r11)
            r0 = 1
            if (r10 == 0) goto L_0x000a
            return r0
        L_0x000a:
            android.view.ScaleGestureDetector r10 = r9.f4418d
            r10.onTouchEvent(r11)
            int r10 = r11.getPointerCount()
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        L_0x0018:
            if (r3 >= r10) goto L_0x0027
            float r6 = r11.getX(r3)
            float r4 = r4 + r6
            float r6 = r11.getY(r3)
            float r5 = r5 + r6
            int r3 = r3 + 1
            goto L_0x0018
        L_0x0027:
            float r3 = (float) r10
            float r4 = r4 / r3
            float r5 = r5 / r3
            int r3 = r9.l
            if (r10 == r3) goto L_0x0034
            r9.f4425k = r1
            r9.f4423i = r4
            r9.f4424j = r5
        L_0x0034:
            r9.l = r10
            int r10 = r11.getAction()
            if (r10 == r0) goto L_0x009b
            r11 = 2
            if (r10 == r11) goto L_0x0043
            r11 = 3
            if (r10 == r11) goto L_0x009b
            goto L_0x009d
        L_0x0043:
            float r10 = r9.f4423i
            float r10 = r4 - r10
            float r1 = r9.f4424j
            float r1 = r5 - r1
            boolean r3 = r9.f4425k
            if (r3 != 0) goto L_0x0055
            boolean r3 = r9.a(r10, r1)
            r9.f4425k = r3
        L_0x0055:
            boolean r3 = r9.f4425k
            if (r3 == 0) goto L_0x0096
            android.graphics.drawable.Drawable r3 = r9.getDrawable()
            if (r3 == 0) goto L_0x0096
            android.graphics.RectF r3 = r9.d()
            float r6 = r3.width()
            int r7 = r9.getWidth()
            int r8 = r9.m
            int r8 = r8 * 2
            int r7 = r7 - r8
            float r7 = (float) r7
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 > 0) goto L_0x0076
            r10 = 0
        L_0x0076:
            float r3 = r3.height()
            int r6 = r9.getHeight()
            int r7 = r9.n
            int r7 = r7 * 2
            int r6 = r6 - r7
            float r11 = (float) r6
            int r11 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r11 > 0) goto L_0x0089
            r1 = 0
        L_0x0089:
            android.graphics.Matrix r11 = r9.f4419e
            r11.postTranslate(r10, r1)
            r9.c()
            android.graphics.Matrix r10 = r9.f4419e
            r9.setImageMatrix(r10)
        L_0x0096:
            r9.f4423i = r4
            r9.f4424j = r5
            goto L_0x009d
        L_0x009b:
            r9.l = r1
        L_0x009d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.ui.widgets.ClipZoomImageView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setHorizontalPadding(int i2) {
        this.m = i2;
    }

    public ClipZoomImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4415a = 1.0f;
        this.f4416b = true;
        this.f4417c = new float[9];
        this.f4418d = null;
        this.f4419e = new Matrix();
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f4420f = new GestureDetector(context, new a());
        this.f4418d = new ScaleGestureDetector(context, this);
        setOnTouchListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        float f2;
        RectF d2 = d();
        int width = getWidth();
        int height = getHeight();
        double width2 = d2.width();
        Double.isNaN(width2);
        int i2 = this.m;
        float f3 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (width2 + 0.01d >= width - (i2 * 2)) {
            float f4 = d2.left;
            f2 = f4 > ((float) i2) ? (-f4) + i2 : CropImageView.DEFAULT_ASPECT_RATIO;
            float f5 = d2.right;
            int i3 = this.m;
            if (f5 < width - i3) {
                f2 = (width - i3) - f5;
            }
        } else {
            f2 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        double height2 = d2.height();
        Double.isNaN(height2);
        int i4 = this.n;
        if (height2 + 0.01d >= height - (i4 * 2)) {
            float f6 = d2.top;
            if (f6 > i4) {
                f3 = (-f6) + i4;
            }
            float f7 = d2.bottom;
            int i5 = this.n;
            if (f7 < height - i5) {
                f3 = (height - i5) - f7;
            }
        }
        this.f4419e.postTranslate(f2, f3);
    }

    private RectF d() {
        Matrix matrix = this.f4419e;
        RectF rectF = new RectF();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(rectF);
        }
        return rectF;
    }

    public Bitmap a() {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        draw(new Canvas(createBitmap));
        return Bitmap.createBitmap(createBitmap, this.m, this.n, getWidth() - (this.m * 2), getWidth() - (this.m * 2));
    }

    private boolean a(float f2, float f3) {
        return Math.sqrt((double) ((f2 * f2) + (f3 * f3))) >= ((double) this.f4422h);
    }
}
