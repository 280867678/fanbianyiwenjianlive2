package com.duoduo.ui.widgets;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.support.v4.content.c;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import com.duoduo.util.u0.b;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class AlbumCoverView extends View implements ValueAnimator.AnimatorUpdateListener {
    private static final float A = -25.0f;
    private static final long x = 50;
    private static final float y = 0.5f;
    private static final float z = 0.0f;

    /* renamed from: a  reason: collision with root package name */
    private Handler f4380a;

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f4381b;

    /* renamed from: c  reason: collision with root package name */
    private Bitmap f4382c;

    /* renamed from: d  reason: collision with root package name */
    private Bitmap f4383d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f4384e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f4385f;

    /* renamed from: g  reason: collision with root package name */
    private int f4386g;

    /* renamed from: h  reason: collision with root package name */
    private int f4387h;

    /* renamed from: i  reason: collision with root package name */
    private Matrix f4388i;

    /* renamed from: j  reason: collision with root package name */
    private Matrix f4389j;

    /* renamed from: k  reason: collision with root package name */
    private Matrix f4390k;
    private ValueAnimator l;
    private ValueAnimator m;
    private float n;
    private float o;
    private boolean p;
    private Point q;
    private Point r;
    private Point s;
    private Point t;
    private Point u;
    private Point v;
    private Runnable w;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        /* renamed from: ًًٌٌٌََََُُِِّّٖٟٖٕٙٗٓٝٓ٘ٚٛٔٞٓٝٙٞٚٚٝٗٗٝ٘  reason: not valid java name and contains not printable characters */
        private static String m3521(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22784));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32370));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64801));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌَََََُُِِِِّّْْٟٕٕٟٟٜٜٖٟٜٜٙٙٔٝٝٚ٘ٝٝٚٝٙٚ  reason: not valid java name and contains not printable characters */
        private static int m3522(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 433510750;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AlbumCoverView.this.p) {
                AlbumCoverView.this.n += AlbumCoverView.y;
                if (AlbumCoverView.this.n >= 360.0f) {
                    AlbumCoverView.this.n = CropImageView.DEFAULT_ASPECT_RATIO;
                }
                AlbumCoverView.this.invalidate();
            }
            AlbumCoverView.this.f4380a.postDelayed(this, AlbumCoverView.x);
        }
    }

    public AlbumCoverView(Context context) {
        this(context, null);
    }

    private void d() {
        this.f4384e = c.c(getContext(), m3519(1929646009));
        this.f4385f = c.c(getContext(), m3519(1929646015));
        this.f4381b = BitmapFactory.decodeResource(getResources(), m3519(1929646005));
        Bitmap bitmap = this.f4381b;
        double c2 = c();
        Double.isNaN(c2);
        double c3 = c();
        Double.isNaN(c3);
        this.f4381b = b.a(bitmap, (int) (c2 * 0.75d), (int) (c3 * 0.75d));
        this.f4382c = f.a();
        this.f4383d = BitmapFactory.decodeResource(getResources(), m3519(1929646006));
        Bitmap bitmap2 = this.f4383d;
        double c4 = c();
        Double.isNaN(c4);
        double c5 = c();
        Double.isNaN(c5);
        this.f4383d = b.a(bitmap2, (int) (c4 * 0.25d), (int) (c5 * 0.375d));
        this.f4386g = a(1.0f);
        this.f4387h = a(1.0f);
        this.l = ValueAnimator.ofFloat(A, CropImageView.DEFAULT_ASPECT_RATIO);
        this.l.setDuration(300L);
        this.l.addUpdateListener(this);
        this.m = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, A);
        this.m.setDuration(300L);
        this.m.addUpdateListener(this);
    }

    private void e() {
        int height = this.f4383d.getHeight() / 2;
        this.q.x = (getWidth() - this.f4381b.getWidth()) / 2;
        this.q.y = height;
        this.r.x = (getWidth() - this.f4382c.getWidth()) / 2;
        this.r.y = ((this.f4381b.getHeight() - this.f4382c.getHeight()) / 2) + height;
        this.s.x = (getWidth() / 2) - (this.f4383d.getWidth() / 6);
        this.s.y = (-this.f4383d.getWidth()) / 6;
        this.t.x = getWidth() / 2;
        this.t.y = (this.f4381b.getHeight() / 2) + height;
        Point point = this.u;
        Point point2 = this.t;
        point.x = point2.x;
        point.y = point2.y;
        Point point3 = this.v;
        point3.x = point2.x;
        point3.y = 0;
    }

    /* renamed from: ًًًًًٌٌََُِّْْْٖٜٟٜٖٕٜٛٙٗٞٛٞٛٗٝٔٓٝٝ٘ٙٓٚ٘  reason: not valid java name and contains not printable characters */
    private static int m3519(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-363331828);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٍََُِِِّْٜٜٕٖٖٟٕٖٕ٘ٙٓٙٞٚٝٝٗٝٛٓٝٓٔٗ  reason: not valid java name and contains not printable characters */
    private static String m3520(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24688));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61246));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13860));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f4384e.setBounds(0, 0, getWidth(), this.f4386g);
        this.f4384e.draw(canvas);
        Drawable drawable = this.f4385f;
        Point point = this.q;
        int i2 = point.x;
        int i3 = this.f4387h;
        drawable.setBounds(i2 - i3, point.y - i3, i2 + this.f4381b.getWidth() + this.f4387h, this.q.y + this.f4381b.getHeight() + this.f4387h);
        this.f4385f.draw(canvas);
        Matrix matrix = this.f4388i;
        float f2 = this.n;
        Point point2 = this.t;
        matrix.setRotate(f2, point2.x, point2.y);
        Matrix matrix2 = this.f4388i;
        Point point3 = this.q;
        matrix2.preTranslate(point3.x, point3.y);
        canvas.drawBitmap(this.f4381b, this.f4388i, null);
        Matrix matrix3 = this.f4389j;
        float f3 = this.n;
        Point point4 = this.u;
        matrix3.setRotate(f3, point4.x, point4.y);
        Matrix matrix4 = this.f4389j;
        Point point5 = this.r;
        matrix4.preTranslate(point5.x, point5.y);
        canvas.drawBitmap(this.f4382c, this.f4389j, null);
        Matrix matrix5 = this.f4390k;
        float f4 = this.o;
        Point point6 = this.v;
        matrix5.setRotate(f4, point6.x, point6.y);
        Matrix matrix6 = this.f4390k;
        Point point7 = this.s;
        matrix6.preTranslate(point7.x, point7.y);
        canvas.drawBitmap(this.f4383d, this.f4390k, null);
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        e();
    }

    public void setCoverBitmap(Bitmap bitmap) {
        this.f4382c = bitmap;
        this.n = CropImageView.DEFAULT_ASPECT_RATIO;
        invalidate();
    }

    public AlbumCoverView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int c() {
        return ((WindowManager) getContext().getSystemService(m3520("怇\uef57㙊ﾛ怟\uef49").intern())).getDefaultDisplay().getWidth();
    }

    public void b() {
        if (!this.p) {
            this.p = true;
            this.f4380a.post(this.w);
            this.l.start();
        }
    }

    public AlbumCoverView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4380a = new Handler();
        this.f4388i = new Matrix();
        this.f4389j = new Matrix();
        this.f4390k = new Matrix();
        this.n = CropImageView.DEFAULT_ASPECT_RATIO;
        this.o = CropImageView.DEFAULT_ASPECT_RATIO;
        this.p = false;
        this.q = new Point();
        this.r = new Point();
        this.s = new Point();
        this.t = new Point();
        this.u = new Point();
        this.v = new Point();
        this.w = new a();
        d();
    }

    public void a(boolean z2) {
        this.o = z2 ? CropImageView.DEFAULT_ASPECT_RATIO : A;
        invalidate();
    }

    public void a() {
        if (this.p) {
            this.p = false;
            this.f4380a.removeCallbacks(this.w);
            this.m.start();
        }
    }

    private int a(float f2) {
        return (int) ((f2 * getContext().getResources().getDisplayMetrics().density) + y);
    }
}
