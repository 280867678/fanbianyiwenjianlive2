package android.support.design.p022g;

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
import android.support.p025v4.graphics.drawable.TintAwareDrawable;

/* renamed from: android.support.design.g.c */
/* loaded from: classes.dex */
public class MaterialShapeDrawable extends Drawable implements TintAwareDrawable {

    /* renamed from: a */
    private final Paint f938a;

    /* renamed from: b */
    private final Matrix[] f939b;

    /* renamed from: c */
    private final Matrix[] f940c;

    /* renamed from: d */
    private final ShapePath[] f941d;

    /* renamed from: e */
    private final Matrix f942e;

    /* renamed from: f */
    private final Path f943f;

    /* renamed from: g */
    private final PointF f944g;

    /* renamed from: h */
    private final ShapePath f945h;

    /* renamed from: i */
    private final Region f946i;

    /* renamed from: j */
    private final Region f947j;

    /* renamed from: k */
    private final float[] f948k;

    /* renamed from: l */
    private final float[] f949l;

    /* renamed from: m */
    private ShapePathModel f950m;

    /* renamed from: n */
    private boolean f951n;

    /* renamed from: o */
    private boolean f952o;

    /* renamed from: p */
    private float f953p;

    /* renamed from: q */
    private int f954q;

    /* renamed from: r */
    private int f955r;

    /* renamed from: s */
    private int f956s;

    /* renamed from: t */
    private int f957t;

    /* renamed from: u */
    private float f958u;

    /* renamed from: v */
    private float f959v;

    /* renamed from: w */
    private Paint.Style f960w;

    /* renamed from: x */
    private PorterDuffColorFilter f961x;

    /* renamed from: y */
    private PorterDuff.Mode f962y;

    /* renamed from: z */
    private ColorStateList f963z;

    /* renamed from: a */
    private static int m25504a(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: a */
    public ColorStateList m25507a() {
        return this.f963z;
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f963z = colorStateList;
        m25499b();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f962y = mode;
        m25499b();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f957t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f938a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect bounds = getBounds();
        this.f946i.set(bounds);
        m25496b(bounds.width(), bounds.height(), this.f943f);
        this.f947j.setPath(this.f943f, this.f946i);
        this.f946i.op(this.f947j, Region.Op.DIFFERENCE);
        return this.f946i;
    }

    /* renamed from: a */
    public void m25506a(float f) {
        this.f953p = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f938a.setColorFilter(this.f961x);
        int alpha = this.f938a.getAlpha();
        this.f938a.setAlpha(m25504a(alpha, this.f957t));
        this.f938a.setStrokeWidth(this.f959v);
        this.f938a.setStyle(this.f960w);
        int i = this.f955r;
        if (i > 0 && this.f951n) {
            this.f938a.setShadowLayer(this.f956s, 0.0f, i, this.f954q);
        }
        if (this.f950m != null) {
            m25496b(canvas.getWidth(), canvas.getHeight(), this.f943f);
            canvas.drawPath(this.f943f, this.f938a);
        } else {
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.f938a);
        }
        this.f938a.setAlpha(alpha);
    }

    /* renamed from: a */
    public void m25501a(int i, int i2, Path path) {
        path.rewind();
        if (this.f950m != null) {
            for (int i3 = 0; i3 < 4; i3++) {
                m25503a(i3, i, i2);
                m25497b(i3, i, i2);
            }
            for (int i4 = 0; i4 < 4; i4++) {
                m25500a(i4, path);
                m25495b(i4, path);
            }
            path.close();
        }
    }

    /* renamed from: a */
    private void m25503a(int i, int i2, int i3) {
        m25502a(i, i2, i3, this.f944g);
        m25505a(i).m25509a(m25494c(i, i2, i3), this.f953p, this.f941d[i]);
        this.f939b[i].reset();
        this.f939b[i].setTranslate(this.f944g.x, this.f944g.y);
        this.f939b[i].preRotate((float) Math.toDegrees(m25493d(((i - 1) + 4) % 4, i2, i3) + 1.5707964f));
    }

    /* renamed from: b */
    private void m25497b(int i, int i2, int i3) {
        this.f948k[0] = this.f941d[i].f966c;
        this.f948k[1] = this.f941d[i].f967d;
        this.f939b[i].mapPoints(this.f948k);
        float d = m25493d(i, i2, i3);
        this.f940c[i].reset();
        Matrix matrix = this.f940c[i];
        float[] fArr = this.f948k;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f940c[i].preRotate((float) Math.toDegrees(d));
    }

    /* renamed from: a */
    private void m25500a(int i, Path path) {
        this.f948k[0] = this.f941d[i].f964a;
        this.f948k[1] = this.f941d[i].f965b;
        this.f939b[i].mapPoints(this.f948k);
        if (i == 0) {
            float[] fArr = this.f948k;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            float[] fArr2 = this.f948k;
            path.lineTo(fArr2[0], fArr2[1]);
        }
        this.f941d[i].m25490a(this.f939b[i], path);
    }

    /* renamed from: b */
    private void m25495b(int i, Path path) {
        int i2 = (i + 1) % 4;
        this.f948k[0] = this.f941d[i].f966c;
        this.f948k[1] = this.f941d[i].f967d;
        this.f939b[i].mapPoints(this.f948k);
        this.f949l[0] = this.f941d[i2].f964a;
        this.f949l[1] = this.f941d[i2].f965b;
        this.f939b[i2].mapPoints(this.f949l);
        float[] fArr = this.f948k;
        float f = fArr[0];
        float[] fArr2 = this.f949l;
        this.f945h.m25492a(0.0f, 0.0f);
        m25498b(i).mo25508a((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1]), this.f953p, this.f945h);
        this.f945h.m25490a(this.f940c[i], path);
    }

    /* renamed from: a */
    private CornerTreatment m25505a(int i) {
        switch (i) {
            case 1:
                return this.f950m.m25484b();
            case 2:
                return this.f950m.m25483c();
            case 3:
                return this.f950m.m25482d();
            default:
                return this.f950m.m25485a();
        }
    }

    /* renamed from: b */
    private EdgeTreatment m25498b(int i) {
        switch (i) {
            case 1:
                return this.f950m.m25480f();
            case 2:
                return this.f950m.m25479g();
            case 3:
                return this.f950m.m25478h();
            default:
                return this.f950m.m25481e();
        }
    }

    /* renamed from: a */
    private void m25502a(int i, int i2, int i3, PointF pointF) {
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
    private float m25494c(int i, int i2, int i3) {
        m25502a(((i - 1) + 4) % 4, i2, i3, this.f944g);
        float f = this.f944g.x;
        float f2 = this.f944g.y;
        m25502a((i + 1) % 4, i2, i3, this.f944g);
        float f3 = this.f944g.x;
        float f4 = this.f944g.y;
        m25502a(i, i2, i3, this.f944g);
        float f5 = this.f944g.x;
        float f6 = this.f944g.y;
        float atan2 = ((float) Math.atan2(f2 - f6, f - f5)) - ((float) Math.atan2(f4 - f6, f3 - f5));
        return atan2 < 0.0f ? (float) (atan2 + 6.283185307179586d) : atan2;
    }

    /* renamed from: d */
    private float m25493d(int i, int i2, int i3) {
        m25502a(i, i2, i3, this.f944g);
        float f = this.f944g.x;
        float f2 = this.f944g.y;
        m25502a((i + 1) % 4, i2, i3, this.f944g);
        return (float) Math.atan2(this.f944g.y - f2, this.f944g.x - f);
    }

    /* renamed from: b */
    private void m25496b(int i, int i2, Path path) {
        m25501a(i, i2, path);
        if (this.f958u != 1.0f) {
            this.f942e.reset();
            Matrix matrix = this.f942e;
            float f = this.f958u;
            matrix.setScale(f, f, i / 2, i2 / 2);
            path.transform(this.f942e);
        }
    }

    /* renamed from: b */
    private void m25499b() {
        ColorStateList colorStateList = this.f963z;
        if (colorStateList == null || this.f962y == null) {
            this.f961x = null;
            return;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        this.f961x = new PorterDuffColorFilter(colorForState, this.f962y);
        if (this.f952o) {
            this.f954q = colorForState;
        }
    }
}
