package android.support.p036v7.p041d.p042a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.p025v4.graphics.drawable.DrawableCompat;

/* renamed from: android.support.v7.d.a.d */
/* loaded from: classes.dex */
public class DrawerArrowDrawable extends Drawable {

    /* renamed from: b */
    private static final float f3019b = (float) Math.toRadians(45.0d);

    /* renamed from: a */
    private final Paint f3020a;

    /* renamed from: c */
    private float f3021c;

    /* renamed from: d */
    private float f3022d;

    /* renamed from: e */
    private float f3023e;

    /* renamed from: f */
    private float f3024f;

    /* renamed from: g */
    private boolean f3025g;

    /* renamed from: h */
    private final Path f3026h;

    /* renamed from: i */
    private final int f3027i;

    /* renamed from: j */
    private boolean f3028j;

    /* renamed from: k */
    private float f3029k;

    /* renamed from: l */
    private float f3030l;

    /* renamed from: m */
    private int f3031m;

    /* renamed from: a */
    private static float m23125a(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: a */
    public void m23124a(boolean z) {
        if (this.f3028j != z) {
            this.f3028j = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        Rect bounds = getBounds();
        int i = this.f3031m;
        boolean z = false;
        if (i != 3) {
            switch (i) {
                case 0:
                    break;
                case 1:
                    z = true;
                    break;
                default:
                    if (DrawableCompat.m24187h(this) == 1) {
                        z = true;
                        break;
                    }
                    break;
            }
        } else if (DrawableCompat.m24187h(this) == 0) {
            z = true;
        }
        float f2 = this.f3021c;
        float a = m23125a(this.f3022d, (float) Math.sqrt(f2 * f2 * 2.0f), this.f3029k);
        float a2 = m23125a(this.f3022d, this.f3023e, this.f3029k);
        float round = Math.round(m23125a(0.0f, this.f3030l, this.f3029k));
        float a3 = m23125a(0.0f, f3019b, this.f3029k);
        float a4 = m23125a(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.f3029k);
        double d = a;
        double d2 = a3;
        float round2 = (float) Math.round(Math.cos(d2) * d);
        float round3 = (float) Math.round(d * Math.sin(d2));
        this.f3026h.rewind();
        float a5 = m23125a(this.f3024f + this.f3020a.getStrokeWidth(), -this.f3030l, this.f3029k);
        float f3 = (-a2) / 2.0f;
        this.f3026h.moveTo(f3 + round, 0.0f);
        this.f3026h.rLineTo(a2 - (round * 2.0f), 0.0f);
        this.f3026h.moveTo(f3, a5);
        this.f3026h.rLineTo(round2, round3);
        this.f3026h.moveTo(f3, -a5);
        this.f3026h.rLineTo(round2, -round3);
        this.f3026h.close();
        canvas.save();
        float strokeWidth = this.f3020a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f3024f);
        if (this.f3025g) {
            canvas.rotate(a4 * (this.f3028j ^ z ? -1 : 1));
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f3026h, this.f3020a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f3020a.getAlpha()) {
            this.f3020a.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3020a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3027i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3027i;
    }

    /* renamed from: a */
    public void m23126a(float f) {
        if (this.f3029k != f) {
            this.f3029k = f;
            invalidateSelf();
        }
    }
}
