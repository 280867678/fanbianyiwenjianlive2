package a.b.i.i;

import a.b.a.h0;
import a.b.a.k;
import a.b.a.x;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.support.design.internal.b;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: MaterialShapeDrawable.java */
@b("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class e extends Drawable implements android.support.v4.graphics.drawable.e {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f162a;

    /* renamed from: b  reason: collision with root package name */
    private final Matrix[] f163b;

    /* renamed from: c  reason: collision with root package name */
    private final Matrix[] f164c;

    /* renamed from: d  reason: collision with root package name */
    private final g[] f165d;

    /* renamed from: e  reason: collision with root package name */
    private final Matrix f166e;

    /* renamed from: f  reason: collision with root package name */
    private final Path f167f;

    /* renamed from: g  reason: collision with root package name */
    private final PointF f168g;

    /* renamed from: h  reason: collision with root package name */
    private final g f169h;

    /* renamed from: i  reason: collision with root package name */
    private final Region f170i;

    /* renamed from: j  reason: collision with root package name */
    private final Region f171j;

    /* renamed from: k  reason: collision with root package name */
    private final float[] f172k;
    private final float[] l;
    @h0
    private h m;
    private boolean n;
    private boolean o;
    private float p;
    private int q;
    private int r;
    private int s;
    private int t;
    private float u;
    private float v;
    private Paint.Style w;
    @h0
    private PorterDuffColorFilter x;
    private PorterDuff.Mode y;
    private ColorStateList z;

    public e() {
        this(null);
    }

    private static int b(int i2, int i3) {
        return (i2 * (i3 + (i3 >>> 7))) >>> 8;
    }

    private void j() {
        ColorStateList colorStateList = this.z;
        if (colorStateList == null || this.y == null) {
            this.x = null;
            return;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        this.x = new PorterDuffColorFilter(colorForState, this.y);
        if (this.o) {
            this.q = colorForState;
        }
    }

    public void a(h hVar) {
        this.m = hVar;
        invalidateSelf();
    }

    public void b(int i2) {
        this.r = i2;
        invalidateSelf();
    }

    public void c(int i2) {
        this.s = i2;
        invalidateSelf();
    }

    public int d() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f162a.setColorFilter(this.x);
        int alpha = this.f162a.getAlpha();
        this.f162a.setAlpha(b(alpha, this.t));
        this.f162a.setStrokeWidth(this.v);
        this.f162a.setStyle(this.w);
        int i2 = this.r;
        if (i2 > 0 && this.n) {
            this.f162a.setShadowLayer(this.s, CropImageView.DEFAULT_ASPECT_RATIO, i2, this.q);
        }
        if (this.m != null) {
            b(canvas.getWidth(), canvas.getHeight(), this.f167f);
            canvas.drawPath(this.f167f, this.f162a);
        } else {
            canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, canvas.getWidth(), canvas.getHeight(), this.f162a);
        }
        this.f162a.setAlpha(alpha);
    }

    public int e() {
        return this.s;
    }

    @h0
    public h f() {
        return this.m;
    }

    public float g() {
        return this.v;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect bounds = getBounds();
        this.f170i.set(bounds);
        b(bounds.width(), bounds.height(), this.f167f);
        this.f171j.setPath(this.f167f, this.f170i);
        this.f170i.op(this.f171j, Region.Op.DIFFERENCE);
        return this.f170i;
    }

    public ColorStateList h() {
        return this.z;
    }

    public boolean i() {
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@x(from = 0, to = 255) int i2) {
        this.t = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@h0 ColorFilter colorFilter) {
        this.f162a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@k int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.z = colorStateList;
        j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.y = mode;
        j();
        invalidateSelf();
    }

    public e(@h0 h hVar) {
        this.f162a = new Paint();
        this.f163b = new Matrix[4];
        this.f164c = new Matrix[4];
        this.f165d = new g[4];
        this.f166e = new Matrix();
        this.f167f = new Path();
        this.f168g = new PointF();
        this.f169h = new g();
        this.f170i = new Region();
        this.f171j = new Region();
        this.f172k = new float[2];
        this.l = new float[2];
        this.m = null;
        this.n = false;
        this.o = false;
        this.p = 1.0f;
        this.q = -16777216;
        this.r = 5;
        this.s = 10;
        this.t = ISdkLite.REGION_UNSET;
        this.u = 1.0f;
        this.v = CropImageView.DEFAULT_ASPECT_RATIO;
        this.w = Paint.Style.FILL_AND_STROKE;
        this.y = PorterDuff.Mode.SRC_IN;
        this.z = null;
        this.m = hVar;
        for (int i2 = 0; i2 < 4; i2++) {
            this.f163b[i2] = new Matrix();
            this.f164c[i2] = new Matrix();
            this.f165d[i2] = new g();
        }
    }

    private void d(int i2, int i3, int i4) {
        float[] fArr = this.f172k;
        g[] gVarArr = this.f165d;
        fArr[0] = gVarArr[i2].f176c;
        fArr[1] = gVarArr[i2].f177d;
        this.f163b[i2].mapPoints(fArr);
        float b2 = b(i2, i3, i4);
        this.f164c[i2].reset();
        Matrix matrix = this.f164c[i2];
        float[] fArr2 = this.f172k;
        matrix.setTranslate(fArr2[0], fArr2[1]);
        this.f164c[i2].preRotate((float) Math.toDegrees(b2));
    }

    private c e(int i2) {
        if (i2 == 1) {
            return this.m.e();
        }
        if (i2 == 2) {
            return this.m.a();
        }
        if (i2 != 3) {
            return this.m.f();
        }
        return this.m.d();
    }

    public boolean a(int i2, int i3) {
        return getTransparentRegion().contains(i2, i3);
    }

    public void b(float f2) {
        this.u = f2;
        invalidateSelf();
    }

    public float c() {
        return this.u;
    }

    public void a(boolean z) {
        this.n = z;
        invalidateSelf();
    }

    public void c(float f2) {
        this.v = f2;
        invalidateSelf();
    }

    public void b(boolean z) {
        this.o = z;
        invalidateSelf();
    }

    private void c(int i2, int i3, int i4) {
        a(i2, i3, i4, this.f168g);
        d(i2).a(a(i2, i3, i4), this.p, this.f165d[i2]);
        this.f163b[i2].reset();
        Matrix matrix = this.f163b[i2];
        PointF pointF = this.f168g;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f163b[i2].preRotate((float) Math.toDegrees(b(((i2 - 1) + 4) % 4, i3, i4) + 1.5707964f));
    }

    public float a() {
        return this.p;
    }

    public void a(float f2) {
        this.p = f2;
        invalidateSelf();
    }

    public Paint.Style b() {
        return this.w;
    }

    private void b(int i2, Path path) {
        int i3 = (i2 + 1) % 4;
        float[] fArr = this.f172k;
        g[] gVarArr = this.f165d;
        fArr[0] = gVarArr[i2].f176c;
        fArr[1] = gVarArr[i2].f177d;
        this.f163b[i2].mapPoints(fArr);
        float[] fArr2 = this.l;
        g[] gVarArr2 = this.f165d;
        fArr2[0] = gVarArr2[i3].f174a;
        fArr2[1] = gVarArr2[i3].f175b;
        this.f163b[i3].mapPoints(fArr2);
        float[] fArr3 = this.f172k;
        float f2 = fArr3[0];
        float[] fArr4 = this.l;
        this.f169h.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        e(i2).a((float) Math.hypot(f2 - fArr4[0], fArr3[1] - fArr4[1]), this.p, this.f169h);
        this.f169h.a(this.f164c[i2], path);
    }

    private a d(int i2) {
        if (i2 == 1) {
            return this.m.h();
        }
        if (i2 == 2) {
            return this.m.c();
        }
        if (i2 != 3) {
            return this.m.g();
        }
        return this.m.b();
    }

    public void a(int i2) {
        this.q = i2;
        this.o = false;
        invalidateSelf();
    }

    public void a(Paint.Style style) {
        this.w = style;
        invalidateSelf();
    }

    public void a(int i2, int i3, Path path) {
        path.rewind();
        if (this.m != null) {
            for (int i4 = 0; i4 < 4; i4++) {
                c(i4, i2, i3);
                d(i4, i2, i3);
            }
            for (int i5 = 0; i5 < 4; i5++) {
                a(i5, path);
                b(i5, path);
            }
            path.close();
        }
    }

    private float b(int i2, int i3, int i4) {
        a(i2, i3, i4, this.f168g);
        PointF pointF = this.f168g;
        float f2 = pointF.x;
        float f3 = pointF.y;
        a((i2 + 1) % 4, i3, i4, pointF);
        PointF pointF2 = this.f168g;
        return (float) Math.atan2(pointF2.y - f3, pointF2.x - f2);
    }

    private void a(int i2, Path path) {
        float[] fArr = this.f172k;
        g[] gVarArr = this.f165d;
        fArr[0] = gVarArr[i2].f174a;
        fArr[1] = gVarArr[i2].f175b;
        this.f163b[i2].mapPoints(fArr);
        if (i2 == 0) {
            float[] fArr2 = this.f172k;
            path.moveTo(fArr2[0], fArr2[1]);
        } else {
            float[] fArr3 = this.f172k;
            path.lineTo(fArr3[0], fArr3[1]);
        }
        this.f165d[i2].a(this.f163b[i2], path);
    }

    private void a(int i2, int i3, int i4, PointF pointF) {
        if (i2 == 1) {
            pointF.set(i3, CropImageView.DEFAULT_ASPECT_RATIO);
        } else if (i2 == 2) {
            pointF.set(i3, i4);
        } else if (i2 != 3) {
            pointF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        } else {
            pointF.set(CropImageView.DEFAULT_ASPECT_RATIO, i4);
        }
    }

    private void b(int i2, int i3, Path path) {
        a(i2, i3, path);
        if (this.u != 1.0f) {
            this.f166e.reset();
            Matrix matrix = this.f166e;
            float f2 = this.u;
            matrix.setScale(f2, f2, i2 / 2, i3 / 2);
            path.transform(this.f166e);
        }
    }

    private float a(int i2, int i3, int i4) {
        float f2;
        a(((i2 - 1) + 4) % 4, i3, i4, this.f168g);
        PointF pointF = this.f168g;
        float f3 = pointF.x;
        float f4 = pointF.y;
        a((i2 + 1) % 4, i3, i4, pointF);
        PointF pointF2 = this.f168g;
        float f5 = pointF2.x;
        float f6 = pointF2.y;
        a(i2, i3, i4, pointF2);
        PointF pointF3 = this.f168g;
        float f7 = pointF3.x;
        float atan2 = ((float) Math.atan2(f4 - f2, f3 - f7)) - ((float) Math.atan2(f6 - pointF3.y, f5 - f7));
        if (atan2 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            return atan2;
        }
        double d2 = atan2;
        Double.isNaN(d2);
        return (float) (d2 + 6.283185307179586d);
    }
}
