package com.google.android.material.p230i;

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
    private final Paint f24332a;

    /* renamed from: b */
    private final Matrix[] f24333b;

    /* renamed from: c */
    private final Matrix[] f24334c;

    /* renamed from: d */
    private final ShapePath[] f24335d;

    /* renamed from: e */
    private final Matrix f24336e;

    /* renamed from: f */
    private final Path f24337f;

    /* renamed from: g */
    private final PointF f24338g;

    /* renamed from: h */
    private final ShapePath f24339h;

    /* renamed from: i */
    private final Region f24340i;

    /* renamed from: j */
    private final Region f24341j;

    /* renamed from: k */
    private final float[] f24342k;

    /* renamed from: l */
    private final float[] f24343l;
    @Nullable

    /* renamed from: m */
    private ShapePathModel f24344m;

    /* renamed from: n */
    private boolean f24345n;

    /* renamed from: o */
    private boolean f24346o;

    /* renamed from: p */
    private float f24347p;

    /* renamed from: q */
    private int f24348q;

    /* renamed from: r */
    private int f24349r;

    /* renamed from: s */
    private int f24350s;

    /* renamed from: t */
    private int f24351t;

    /* renamed from: u */
    private float f24352u;

    /* renamed from: v */
    private float f24353v;

    /* renamed from: w */
    private Paint.Style f24354w;
    @Nullable

    /* renamed from: x */
    private PorterDuffColorFilter f24355x;

    /* renamed from: y */
    private PorterDuff.Mode f24356y;

    /* renamed from: z */
    private ColorStateList f24357z;

    /* renamed from: b */
    private static int m17406b(int i, int i2) {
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
        this.f24332a = new Paint();
        this.f24333b = new Matrix[4];
        this.f24334c = new Matrix[4];
        this.f24335d = new ShapePath[4];
        this.f24336e = new Matrix();
        this.f24337f = new Path();
        this.f24338g = new PointF();
        this.f24339h = new ShapePath();
        this.f24340i = new Region();
        this.f24341j = new Region();
        this.f24342k = new float[2];
        this.f24343l = new float[2];
        this.f24344m = null;
        this.f24345n = false;
        this.f24346o = false;
        this.f24347p = 1.0f;
        this.f24348q = ViewCompat.f5179s;
        this.f24349r = 5;
        this.f24350s = 10;
        this.f24351t = 255;
        this.f24352u = 1.0f;
        this.f24353v = 0.0f;
        this.f24354w = Paint.Style.FILL_AND_STROKE;
        this.f24356y = PorterDuff.Mode.SRC_IN;
        this.f24357z = null;
        this.f24344m = hVar;
        for (int i = 0; i < 4; i++) {
            this.f24333b[i] = new Matrix();
            this.f24334c[i] = new Matrix();
            this.f24335d[i] = new ShapePath();
        }
    }

    @Nullable
    /* renamed from: a */
    public ShapePathModel m17420a() {
        return this.f24344m;
    }

    /* renamed from: a */
    public void m17411a(ShapePathModel hVar) {
        this.f24344m = hVar;
        invalidateSelf();
    }

    /* renamed from: b */
    public ColorStateList m17409b() {
        return this.f24357z;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f24357z = colorStateList;
        m17388j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f24356y = mode;
        m17388j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(@ColorInt int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m43838to = 255) int i) {
        this.f24351t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f24332a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect bounds = getBounds();
        this.f24340i.set(bounds);
        m17404b(bounds.width(), bounds.height(), this.f24337f);
        this.f24341j.setPath(this.f24337f, this.f24340i);
        this.f24340i.op(this.f24341j, Region.Op.DIFFERENCE);
        return this.f24340i;
    }

    /* renamed from: a */
    public boolean m17417a(int i, int i2) {
        return getTransparentRegion().contains(i, i2);
    }

    /* renamed from: c */
    public boolean m17401c() {
        return this.f24345n;
    }

    /* renamed from: a */
    public void m17410a(boolean z) {
        this.f24345n = z;
        invalidateSelf();
    }

    /* renamed from: d */
    public float m17397d() {
        return this.f24347p;
    }

    /* renamed from: a */
    public void m17419a(float f) {
        this.f24347p = f;
        invalidateSelf();
    }

    /* renamed from: e */
    public int m17394e() {
        return this.f24349r;
    }

    /* renamed from: a */
    public void m17418a(int i) {
        this.f24349r = i;
        invalidateSelf();
    }

    /* renamed from: f */
    public int m17392f() {
        return this.f24350s;
    }

    /* renamed from: b */
    public void m17407b(int i) {
        this.f24350s = i;
        invalidateSelf();
    }

    /* renamed from: g */
    public float m17391g() {
        return this.f24352u;
    }

    /* renamed from: b */
    public void m17408b(float f) {
        this.f24352u = f;
        invalidateSelf();
    }

    /* renamed from: b */
    public void m17402b(boolean z) {
        this.f24346o = z;
        invalidateSelf();
    }

    /* renamed from: c */
    public void m17399c(int i) {
        this.f24348q = i;
        this.f24346o = false;
        invalidateSelf();
    }

    /* renamed from: h */
    public Paint.Style m17390h() {
        return this.f24354w;
    }

    /* renamed from: a */
    public void m17412a(Paint.Style style) {
        this.f24354w = style;
        invalidateSelf();
    }

    /* renamed from: i */
    public float m17389i() {
        return this.f24353v;
    }

    /* renamed from: c */
    public void m17400c(float f) {
        this.f24353v = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f24332a.setColorFilter(this.f24355x);
        int alpha = this.f24332a.getAlpha();
        this.f24332a.setAlpha(m17406b(alpha, this.f24351t));
        this.f24332a.setStrokeWidth(this.f24353v);
        this.f24332a.setStyle(this.f24354w);
        int i = this.f24349r;
        if (i > 0 && this.f24345n) {
            this.f24332a.setShadowLayer(this.f24350s, 0.0f, i, this.f24348q);
        }
        if (this.f24344m != null) {
            m17404b(canvas.getWidth(), canvas.getHeight(), this.f24337f);
            canvas.drawPath(this.f24337f, this.f24332a);
        } else {
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.f24332a);
        }
        this.f24332a.setAlpha(alpha);
    }

    /* renamed from: a */
    public void m17414a(int i, int i2, Path path) {
        path.rewind();
        if (this.f24344m != null) {
            for (int i3 = 0; i3 < 4; i3++) {
                m17416a(i3, i, i2);
                m17405b(i3, i, i2);
            }
            for (int i4 = 0; i4 < 4; i4++) {
                m17413a(i4, path);
                m17403b(i4, path);
            }
            path.close();
        }
    }

    /* renamed from: a */
    private void m17416a(int i, int i2, int i3) {
        m17415a(i, i2, i3, this.f24338g);
        m17396d(i).mo17387a(m17398c(i, i2, i3), this.f24347p, this.f24335d[i]);
        this.f24333b[i].reset();
        this.f24333b[i].setTranslate(this.f24338g.x, this.f24338g.y);
        this.f24333b[i].preRotate((float) Math.toDegrees(m17395d(((i - 1) + 4) % 4, i2, i3) + 1.5707964f));
    }

    /* renamed from: b */
    private void m17405b(int i, int i2, int i3) {
        this.f24342k[0] = this.f24335d[i].f24361c;
        this.f24342k[1] = this.f24335d[i].f24362d;
        this.f24333b[i].mapPoints(this.f24342k);
        float d = m17395d(i, i2, i3);
        this.f24334c[i].reset();
        Matrix matrix = this.f24334c[i];
        float[] fArr = this.f24342k;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f24334c[i].preRotate((float) Math.toDegrees(d));
    }

    /* renamed from: a */
    private void m17413a(int i, Path path) {
        this.f24342k[0] = this.f24335d[i].f24359a;
        this.f24342k[1] = this.f24335d[i].f24360b;
        this.f24333b[i].mapPoints(this.f24342k);
        if (i == 0) {
            float[] fArr = this.f24342k;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            float[] fArr2 = this.f24342k;
            path.lineTo(fArr2[0], fArr2[1]);
        }
        this.f24335d[i].m17383a(this.f24333b[i], path);
    }

    /* renamed from: b */
    private void m17403b(int i, Path path) {
        int i2 = (i + 1) % 4;
        this.f24342k[0] = this.f24335d[i].f24361c;
        this.f24342k[1] = this.f24335d[i].f24362d;
        this.f24333b[i].mapPoints(this.f24342k);
        this.f24343l[0] = this.f24335d[i2].f24359a;
        this.f24343l[1] = this.f24335d[i2].f24360b;
        this.f24333b[i2].mapPoints(this.f24343l);
        float[] fArr = this.f24342k;
        float f = fArr[0];
        float[] fArr2 = this.f24343l;
        this.f24339h.m17386a(0.0f, 0.0f);
        m17393e(i).mo17358a((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1]), this.f24347p, this.f24339h);
        this.f24339h.m17383a(this.f24334c[i], path);
    }

    /* renamed from: d */
    private CornerTreatment m17396d(int i) {
        switch (i) {
            case 1:
                return this.f24344m.m17373b();
            case 2:
                return this.f24344m.m17370c();
            case 3:
                return this.f24344m.m17367d();
            default:
                return this.f24344m.m17378a();
        }
    }

    /* renamed from: e */
    private EdgeTreatment m17393e(int i) {
        switch (i) {
            case 1:
                return this.f24344m.m17361f();
            case 2:
                return this.f24344m.m17360g();
            case 3:
                return this.f24344m.m17359h();
            default:
                return this.f24344m.m17364e();
        }
    }

    /* renamed from: a */
    private void m17415a(int i, int i2, int i3, PointF pointF) {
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
    private float m17398c(int i, int i2, int i3) {
        m17415a(((i - 1) + 4) % 4, i2, i3, this.f24338g);
        float f = this.f24338g.x;
        float f2 = this.f24338g.y;
        m17415a((i + 1) % 4, i2, i3, this.f24338g);
        float f3 = this.f24338g.x;
        float f4 = this.f24338g.y;
        m17415a(i, i2, i3, this.f24338g);
        float f5 = this.f24338g.x;
        float f6 = this.f24338g.y;
        float atan2 = ((float) Math.atan2(f2 - f6, f - f5)) - ((float) Math.atan2(f4 - f6, f3 - f5));
        return atan2 < 0.0f ? (float) (atan2 + 6.283185307179586d) : atan2;
    }

    /* renamed from: d */
    private float m17395d(int i, int i2, int i3) {
        m17415a(i, i2, i3, this.f24338g);
        float f = this.f24338g.x;
        float f2 = this.f24338g.y;
        m17415a((i + 1) % 4, i2, i3, this.f24338g);
        return (float) Math.atan2(this.f24338g.y - f2, this.f24338g.x - f);
    }

    /* renamed from: b */
    private void m17404b(int i, int i2, Path path) {
        m17414a(i, i2, path);
        if (this.f24352u != 1.0f) {
            this.f24336e.reset();
            Matrix matrix = this.f24336e;
            float f = this.f24352u;
            matrix.setScale(f, f, i / 2, i2 / 2);
            path.transform(this.f24336e);
        }
    }

    /* renamed from: j */
    private void m17388j() {
        ColorStateList colorStateList = this.f24357z;
        if (colorStateList == null || this.f24356y == null) {
            this.f24355x = null;
            return;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        this.f24355x = new PorterDuffColorFilter(colorForState, this.f24356y);
        if (this.f24346o) {
            this.f24348q = colorForState;
        }
    }
}
