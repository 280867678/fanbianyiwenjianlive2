package com.google.android.material.p210i;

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
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.e */
/* loaded from: classes.dex */
public class MaterialShapeDrawable extends Drawable implements TintAwareDrawable {

    /* renamed from: a */
    private final Paint f22306a;

    /* renamed from: b */
    private final Matrix[] f22307b;

    /* renamed from: c */
    private final Matrix[] f22308c;

    /* renamed from: d */
    private final ShapePath[] f22309d;

    /* renamed from: e */
    private final Matrix f22310e;

    /* renamed from: f */
    private final Path f22311f;

    /* renamed from: g */
    private final PointF f22312g;

    /* renamed from: h */
    private final ShapePath f22313h;

    /* renamed from: i */
    private final Region f22314i;

    /* renamed from: j */
    private final Region f22315j;

    /* renamed from: k */
    private final float[] f22316k;

    /* renamed from: l */
    private final float[] f22317l;
    @Nullable

    /* renamed from: m */
    private ShapePathModel f22318m;

    /* renamed from: n */
    private boolean f22319n;

    /* renamed from: o */
    private boolean f22320o;

    /* renamed from: p */
    private float f22321p;

    /* renamed from: q */
    private int f22322q;

    /* renamed from: r */
    private int f22323r;

    /* renamed from: s */
    private int f22324s;

    /* renamed from: t */
    private int f22325t;

    /* renamed from: u */
    private float f22326u;

    /* renamed from: v */
    private float f22327v;

    /* renamed from: w */
    private Paint.Style f22328w;
    @Nullable

    /* renamed from: x */
    private PorterDuffColorFilter f22329x;

    /* renamed from: y */
    private PorterDuff.Mode f22330y;

    /* renamed from: z */
    private ColorStateList f22331z;

    /* renamed from: b */
    private static int m14821b(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public MaterialShapeDrawable() {
        this(null);
    }

    public MaterialShapeDrawable(@Nullable ShapePathModel hVar) {
        this.f22306a = new Paint();
        this.f22307b = new Matrix[4];
        this.f22308c = new Matrix[4];
        this.f22309d = new ShapePath[4];
        this.f22310e = new Matrix();
        this.f22311f = new Path();
        this.f22312g = new PointF();
        this.f22313h = new ShapePath();
        this.f22314i = new Region();
        this.f22315j = new Region();
        this.f22316k = new float[2];
        this.f22317l = new float[2];
        this.f22318m = null;
        this.f22319n = false;
        this.f22320o = false;
        this.f22321p = 1.0f;
        this.f22322q = ViewCompat.f3799s;
        this.f22323r = 5;
        this.f22324s = 10;
        this.f22325t = 255;
        this.f22326u = 1.0f;
        this.f22327v = 0.0f;
        this.f22328w = Paint.Style.FILL_AND_STROKE;
        this.f22330y = PorterDuff.Mode.SRC_IN;
        this.f22331z = null;
        this.f22318m = hVar;
        for (int i = 0; i < 4; i++) {
            this.f22307b[i] = new Matrix();
            this.f22308c[i] = new Matrix();
            this.f22309d[i] = new ShapePath();
        }
    }

    @Nullable
    /* renamed from: a */
    public ShapePathModel m14835a() {
        return this.f22318m;
    }

    /* renamed from: a */
    public void m14826a(ShapePathModel hVar) {
        this.f22318m = hVar;
        invalidateSelf();
    }

    /* renamed from: b */
    public ColorStateList m14824b() {
        return this.f22331z;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f22331z = colorStateList;
        m14803j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f22330y = mode;
        m14803j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(@ColorInt int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m38905to = 255) int i) {
        this.f22325t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f22306a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect bounds = getBounds();
        this.f22314i.set(bounds);
        m14819b(bounds.width(), bounds.height(), this.f22311f);
        this.f22315j.setPath(this.f22311f, this.f22314i);
        this.f22314i.op(this.f22315j, Region.Op.DIFFERENCE);
        return this.f22314i;
    }

    /* renamed from: a */
    public boolean m14832a(int i, int i2) {
        return getTransparentRegion().contains(i, i2);
    }

    /* renamed from: c */
    public boolean m14816c() {
        return this.f22319n;
    }

    /* renamed from: a */
    public void m14825a(boolean z) {
        this.f22319n = z;
        invalidateSelf();
    }

    /* renamed from: d */
    public float m14812d() {
        return this.f22321p;
    }

    /* renamed from: a */
    public void m14834a(float f) {
        this.f22321p = f;
        invalidateSelf();
    }

    /* renamed from: e */
    public int m14809e() {
        return this.f22323r;
    }

    /* renamed from: a */
    public void m14833a(int i) {
        this.f22323r = i;
        invalidateSelf();
    }

    /* renamed from: f */
    public int m14807f() {
        return this.f22324s;
    }

    /* renamed from: b */
    public void m14822b(int i) {
        this.f22324s = i;
        invalidateSelf();
    }

    /* renamed from: g */
    public float m14806g() {
        return this.f22326u;
    }

    /* renamed from: b */
    public void m14823b(float f) {
        this.f22326u = f;
        invalidateSelf();
    }

    /* renamed from: b */
    public void m14817b(boolean z) {
        this.f22320o = z;
        invalidateSelf();
    }

    /* renamed from: c */
    public void m14814c(int i) {
        this.f22322q = i;
        this.f22320o = false;
        invalidateSelf();
    }

    /* renamed from: h */
    public Paint.Style m14805h() {
        return this.f22328w;
    }

    /* renamed from: a */
    public void m14827a(Paint.Style style) {
        this.f22328w = style;
        invalidateSelf();
    }

    /* renamed from: i */
    public float m14804i() {
        return this.f22327v;
    }

    /* renamed from: c */
    public void m14815c(float f) {
        this.f22327v = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f22306a.setColorFilter(this.f22329x);
        int alpha = this.f22306a.getAlpha();
        this.f22306a.setAlpha(m14821b(alpha, this.f22325t));
        this.f22306a.setStrokeWidth(this.f22327v);
        this.f22306a.setStyle(this.f22328w);
        int i = this.f22323r;
        if (i > 0 && this.f22319n) {
            this.f22306a.setShadowLayer(this.f22324s, 0.0f, i, this.f22322q);
        }
        if (this.f22318m != null) {
            m14819b(canvas.getWidth(), canvas.getHeight(), this.f22311f);
            canvas.drawPath(this.f22311f, this.f22306a);
        } else {
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.f22306a);
        }
        this.f22306a.setAlpha(alpha);
    }

    /* renamed from: a */
    public void m14829a(int i, int i2, Path path) {
        path.rewind();
        if (this.f22318m != null) {
            for (int i3 = 0; i3 < 4; i3++) {
                m14831a(i3, i, i2);
                m14820b(i3, i, i2);
            }
            for (int i4 = 0; i4 < 4; i4++) {
                m14828a(i4, path);
                m14818b(i4, path);
            }
            path.close();
        }
    }

    /* renamed from: a */
    private void m14831a(int i, int i2, int i3) {
        m14830a(i, i2, i3, this.f22312g);
        m14811d(i).mo14802a(m14813c(i, i2, i3), this.f22321p, this.f22309d[i]);
        this.f22307b[i].reset();
        this.f22307b[i].setTranslate(this.f22312g.x, this.f22312g.y);
        this.f22307b[i].preRotate((float) Math.toDegrees(m14810d(((i - 1) + 4) % 4, i2, i3) + 1.5707964f));
    }

    /* renamed from: b */
    private void m14820b(int i, int i2, int i3) {
        this.f22316k[0] = this.f22309d[i].f22335c;
        this.f22316k[1] = this.f22309d[i].f22336d;
        this.f22307b[i].mapPoints(this.f22316k);
        float d = m14810d(i, i2, i3);
        this.f22308c[i].reset();
        Matrix matrix = this.f22308c[i];
        float[] fArr = this.f22316k;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f22308c[i].preRotate((float) Math.toDegrees(d));
    }

    /* renamed from: a */
    private void m14828a(int i, Path path) {
        this.f22316k[0] = this.f22309d[i].f22333a;
        this.f22316k[1] = this.f22309d[i].f22334b;
        this.f22307b[i].mapPoints(this.f22316k);
        if (i == 0) {
            float[] fArr = this.f22316k;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            float[] fArr2 = this.f22316k;
            path.lineTo(fArr2[0], fArr2[1]);
        }
        this.f22309d[i].m14798a(this.f22307b[i], path);
    }

    /* renamed from: b */
    private void m14818b(int i, Path path) {
        int i2 = (i + 1) % 4;
        this.f22316k[0] = this.f22309d[i].f22335c;
        this.f22316k[1] = this.f22309d[i].f22336d;
        this.f22307b[i].mapPoints(this.f22316k);
        this.f22317l[0] = this.f22309d[i2].f22333a;
        this.f22317l[1] = this.f22309d[i2].f22334b;
        this.f22307b[i2].mapPoints(this.f22317l);
        float[] fArr = this.f22316k;
        float f = fArr[0];
        float[] fArr2 = this.f22317l;
        this.f22313h.m14801a(0.0f, 0.0f);
        m14808e(i).mo14773a((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1]), this.f22321p, this.f22313h);
        this.f22313h.m14798a(this.f22308c[i], path);
    }

    /* renamed from: d */
    private CornerTreatment m14811d(int i) {
        switch (i) {
            case 1:
                return this.f22318m.m14788b();
            case 2:
                return this.f22318m.m14785c();
            case 3:
                return this.f22318m.m14782d();
            default:
                return this.f22318m.m14793a();
        }
    }

    /* renamed from: e */
    private EdgeTreatment m14808e(int i) {
        switch (i) {
            case 1:
                return this.f22318m.m14776f();
            case 2:
                return this.f22318m.m14775g();
            case 3:
                return this.f22318m.m14774h();
            default:
                return this.f22318m.m14779e();
        }
    }

    /* renamed from: a */
    private void m14830a(int i, int i2, int i3, PointF pointF) {
        switch (i) {
            case 1:
                pointF.set(i2, 0.0f);
                return;
            case 2:
                pointF.set(i2, i3);
                return;
            case 3:
                pointF.set(0.0f, i3);
                return;
            default:
                pointF.set(0.0f, 0.0f);
                return;
        }
    }

    /* renamed from: c */
    private float m14813c(int i, int i2, int i3) {
        m14830a(((i - 1) + 4) % 4, i2, i3, this.f22312g);
        float f = this.f22312g.x;
        float f2 = this.f22312g.y;
        m14830a((i + 1) % 4, i2, i3, this.f22312g);
        float f3 = this.f22312g.x;
        float f4 = this.f22312g.y;
        m14830a(i, i2, i3, this.f22312g);
        float f5 = this.f22312g.x;
        float f6 = this.f22312g.y;
        float atan2 = ((float) Math.atan2(f2 - f6, f - f5)) - ((float) Math.atan2(f4 - f6, f3 - f5));
        return atan2 < 0.0f ? (float) (atan2 + 6.283185307179586d) : atan2;
    }

    /* renamed from: d */
    private float m14810d(int i, int i2, int i3) {
        m14830a(i, i2, i3, this.f22312g);
        float f = this.f22312g.x;
        float f2 = this.f22312g.y;
        m14830a((i + 1) % 4, i2, i3, this.f22312g);
        return (float) Math.atan2(this.f22312g.y - f2, this.f22312g.x - f);
    }

    /* renamed from: b */
    private void m14819b(int i, int i2, Path path) {
        m14829a(i, i2, path);
        if (this.f22326u != 1.0f) {
            this.f22310e.reset();
            Matrix matrix = this.f22310e;
            float f = this.f22326u;
            matrix.setScale(f, f, i / 2, i2 / 2);
            path.transform(this.f22310e);
        }
    }

    /* renamed from: j */
    private void m14803j() {
        ColorStateList colorStateList = this.f22331z;
        if (colorStateList == null || this.f22330y == null) {
            this.f22329x = null;
            return;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        this.f22329x = new PorterDuffColorFilter(colorForState, this.f22330y);
        if (this.f22320o) {
            this.f22322q = colorForState;
        }
    }
}
