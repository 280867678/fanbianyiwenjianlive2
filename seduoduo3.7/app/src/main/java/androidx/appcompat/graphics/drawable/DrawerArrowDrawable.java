package androidx.appcompat.graphics.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.FloatRange;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class DrawerArrowDrawable extends Drawable {

    /* renamed from: a */
    public static final float f479a = (float) Math.toRadians(45.0d);

    /* renamed from: b */
    public final Paint f480b;

    /* renamed from: c */
    public float f481c;

    /* renamed from: d */
    public float f482d;

    /* renamed from: e */
    public float f483e;

    /* renamed from: f */
    public float f484f;

    /* renamed from: g */
    public boolean f485g;

    /* renamed from: h */
    public final Path f486h;

    /* renamed from: i */
    public final int f487i;

    /* renamed from: j */
    public boolean f488j;

    /* renamed from: k */
    public float f489k;

    /* renamed from: l */
    public float f490l;

    /* renamed from: m */
    public int f491m;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ArrowDirection {
    }

    /* renamed from: a */
    public static float m42411a(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    /* renamed from: a */
    public void m42410a(boolean z) {
        if (this.f488j != z) {
            this.f488j = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        Rect bounds = getBounds();
        int i = this.f491m;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? DrawableCompat.m39957e(this) == 0 : DrawableCompat.m39957e(this) == 1))) {
            z = true;
        }
        float f2 = this.f481c;
        float a = m42411a(this.f482d, (float) Math.sqrt(f2 * f2 * 2.0f), this.f489k);
        float a2 = m42411a(this.f482d, this.f483e, this.f489k);
        float round = Math.round(m42411a(0.0f, this.f490l, this.f489k));
        float a3 = m42411a(0.0f, f479a, this.f489k);
        float a4 = m42411a(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.f489k);
        double d = a;
        double d2 = a3;
        boolean z2 = z;
        float round2 = (float) Math.round(Math.cos(d2) * d);
        float round3 = (float) Math.round(d * Math.sin(d2));
        this.f486h.rewind();
        float a5 = m42411a(this.f484f + this.f480b.getStrokeWidth(), -this.f490l, this.f489k);
        float f3 = (-a2) / 2.0f;
        this.f486h.moveTo(f3 + round, 0.0f);
        this.f486h.rLineTo(a2 - (round * 2.0f), 0.0f);
        this.f486h.moveTo(f3, a5);
        this.f486h.rLineTo(round2, round3);
        this.f486h.moveTo(f3, -a5);
        this.f486h.rLineTo(round2, -round3);
        this.f486h.close();
        canvas.save();
        float strokeWidth = this.f480b.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f484f);
        if (this.f485g) {
            canvas.rotate(a4 * (this.f488j ^ z2 ? -1 : 1));
        } else if (z2) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f486h, this.f480b);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f487i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f487i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f480b.getAlpha()) {
            this.f480b.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f480b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m42412a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.f489k != f) {
            this.f489k = f;
            invalidateSelf();
        }
    }
}
