package com.duoduo.ui.widgets;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class ScaleImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private Context f4590a;

    /* renamed from: b  reason: collision with root package name */
    private float f4591b;

    /* renamed from: c  reason: collision with root package name */
    private Matrix f4592c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f4593d;

    /* renamed from: e  reason: collision with root package name */
    private int f4594e;

    /* renamed from: f  reason: collision with root package name */
    private int f4595f;

    /* renamed from: g  reason: collision with root package name */
    private int f4596g;

    /* renamed from: h  reason: collision with root package name */
    private int f4597h;

    /* renamed from: i  reason: collision with root package name */
    private float f4598i;

    /* renamed from: j  reason: collision with root package name */
    private float f4599j;

    /* renamed from: k  reason: collision with root package name */
    private float f4600k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private int p;
    private GestureDetector q;
    private float r;
    private DialogInterface.OnDismissListener s;
    private float t;
    private final RectF u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        /* renamed from: ٌٌٌٌٌٍَََُِِِّّْٟٜٕٖ٘ٓٛٛ٘ٛٔ٘ٔٓٗٓٙٔٞٞٚٙٞٚ  reason: not valid java name and contains not printable characters */
        private static String m3661(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6935));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59517));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31939));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍٍٍٍٍٍٍٍََُُُْْٕٕٜٕٖٗ٘ٔٙٚ٘ٓ٘٘٘ٝٙٓٚٝٔٓٚ  reason: not valid java name and contains not printable characters */
        private static int m3662(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1342850379);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            ScaleImageView.this.a((int) motionEvent.getX(), (int) motionEvent.getY());
            ScaleImageView.this.a();
            return super.onDoubleTap(motionEvent);
        }
    }

    public ScaleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4591b = 8.0f;
        this.f4593d = new float[9];
        this.f4599j = 1.0f;
        this.t = CropImageView.DEFAULT_ASPECT_RATIO;
        this.u = new RectF();
        this.f4590a = context;
        e();
    }

    private float d() {
        int i2 = this.f4594e;
        int i3 = this.f4595f;
        return (float) Math.sqrt((i2 * i2) + (i3 * i3));
    }

    private void e() {
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f4592c = new Matrix();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            this.f4596g = drawable.getIntrinsicWidth();
            this.f4597h = drawable.getIntrinsicHeight();
        }
        this.q = new GestureDetector(this.f4590a, new a());
        this.r = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private boolean f() {
        return Build.VERSION.SDK_INT == 9;
    }

    private RectF g() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        this.u.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        getImageMatrix().mapRect(this.u);
        return this.u;
    }

    /* renamed from: ًٌٌٌٍٍٍٍََِّّْْْٕٟٕٕٕٕٖٔٗٔٙٚٔٚٞٚٚٚٙٗٚٚ٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m3659(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10929));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17854));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62128));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍَََِِِّّّّْْْٟٜٟٖٖٜٜٜٟ٘ٙٔٚٛٛٗٝٞٗٚٛ٘ٔٔ  reason: not valid java name and contains not printable characters */
    private static int m3660(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 942976387;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected float a(Matrix matrix, int i2) {
        matrix.getValues(this.f4593d);
        return this.f4593d[i2];
    }

    protected float b() {
        return a(this.f4592c, 0);
    }

    protected float c() {
        return a(this.f4592c, 5);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (f() || motionEvent.getAction() != 2) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.t == CropImageView.DEFAULT_ASPECT_RATIO) {
            this.t = this.f4598i;
        }
        if (b() - 1.0f < 0.01f || a(motionEvent)) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public float getTranslateX() {
        return a(this.f4592c, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
        if (r2 != 262) goto L_0x00e5;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.ui.widgets.ScaleImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        this.f4594e = i6;
        this.f4595f = i5 - i3;
        this.f4592c.reset();
        this.f4598i = i6 / this.f4596g;
        float f2 = this.f4598i;
        int i7 = this.f4597h;
        float f3 = f2 * i7;
        int i8 = this.f4595f;
        if (f3 > i8) {
            this.f4598i = i8 / i7;
        }
        a(this.f4598i, this.f4594e / 2, this.f4595f / 2);
        a();
        return super.setFrame(i2, i3, i4, i5);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        e();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        super.setImageResource(i2);
        e();
    }

    public void setOndismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.s = onDismissListener;
    }

    private void b(MotionEvent motionEvent) {
        DialogInterface.OnDismissListener onDismissListener;
        if (((int) a(this.o, motionEvent.getX(), this.p, motionEvent.getY())) < this.r && (onDismissListener = this.s) != null) {
            onDismissListener.onDismiss(null);
        }
    }

    protected void a(int i2, int i3) {
        float f2;
        float f3;
        if (this.f4591b == b() || Math.abs(b() - this.f4591b) <= 0.1f) {
            f3 = this.f4599j;
            f2 = b();
        } else {
            f3 = this.f4591b;
            f2 = b();
        }
        a(f3 / f2, i2, i3);
    }

    public void a(float f2, int i2, int i3) {
        if (b() * f2 >= this.f4599j) {
            if (f2 < 1.0f || b() * f2 <= this.f4591b) {
                this.f4592c.postScale(f2, f2);
                Matrix matrix = this.f4592c;
                int i4 = this.f4594e;
                int i5 = this.f4595f;
                matrix.postTranslate((-((i4 * f2) - i4)) / 2.0f, (-((i5 * f2) - i5)) / 2.0f);
                this.f4592c.postTranslate((-(i2 - (this.f4594e / 2))) * f2, CropImageView.DEFAULT_ASPECT_RATIO);
                this.f4592c.postTranslate(CropImageView.DEFAULT_ASPECT_RATIO, (-(i3 - (this.f4595f / 2))) * f2);
                setImageMatrix(this.f4592c);
            }
        }
    }

    public ScaleImageView(Context context) {
        super(context);
        this.f4591b = 8.0f;
        this.f4593d = new float[9];
        this.f4599j = 1.0f;
        this.t = CropImageView.DEFAULT_ASPECT_RATIO;
        this.u = new RectF();
        this.f4590a = context;
        e();
    }

    public void a() {
        int b2 = (int) (this.f4596g * b());
        int b3 = (int) (this.f4597h * b());
        if (getTranslateX() < (-(b2 - this.f4594e))) {
            this.f4592c.postTranslate(-((getTranslateX() + b2) - this.f4594e), CropImageView.DEFAULT_ASPECT_RATIO);
        }
        if (getTranslateX() > CropImageView.DEFAULT_ASPECT_RATIO) {
            this.f4592c.postTranslate(-getTranslateX(), CropImageView.DEFAULT_ASPECT_RATIO);
        }
        if (c() < (-(b3 - this.f4595f))) {
            this.f4592c.postTranslate(CropImageView.DEFAULT_ASPECT_RATIO, -((c() + b3) - this.f4595f));
        }
        if (c() > CropImageView.DEFAULT_ASPECT_RATIO) {
            this.f4592c.postTranslate(CropImageView.DEFAULT_ASPECT_RATIO, -c());
        }
        int i2 = this.f4594e;
        if (b2 < i2) {
            this.f4592c.postTranslate((i2 - b2) / 2, CropImageView.DEFAULT_ASPECT_RATIO);
        }
        int i3 = this.f4595f;
        if (b3 < i3) {
            this.f4592c.postTranslate(CropImageView.DEFAULT_ASPECT_RATIO, (i3 - b3) / 2);
        }
        setImageMatrix(this.f4592c);
    }

    private float a(float f2, float f3, float f4, float f5) {
        float f6 = f2 - f3;
        float f7 = f4 - f5;
        return (float) Math.sqrt((f6 * f6) + (f7 * f7));
    }

    private boolean a(MotionEvent motionEvent) {
        if (f()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        g();
        if (Math.abs(this.u.left) <= this.r) {
            return true;
        }
        if ((Math.abs(this.u.left) <= this.r || b() - this.t > 0.5f) && Math.abs(this.u.right - getWidth()) >= this.r) {
            return Math.abs(this.u.right - ((float) getWidth())) >= this.r && b() - this.t <= 0.5f;
        }
        return true;
    }
}
