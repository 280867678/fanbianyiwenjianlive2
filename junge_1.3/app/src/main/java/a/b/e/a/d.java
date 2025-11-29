package a.b.e.a;

import a.b.b;
import a.h.b.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class d extends Drawable {
    public static final float m = (float) Math.toRadians(45.0d);

    /* renamed from: a  reason: collision with root package name */
    public final Paint f145a;

    /* renamed from: b  reason: collision with root package name */
    public float f146b;

    /* renamed from: c  reason: collision with root package name */
    public float f147c;

    /* renamed from: d  reason: collision with root package name */
    public float f148d;

    /* renamed from: e  reason: collision with root package name */
    public float f149e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f150f;
    public final int h;
    public float j;
    public float k;

    /* renamed from: g  reason: collision with root package name */
    public final Path f151g = new Path();
    public boolean i = false;
    public int l = 2;

    public d(Context context) {
        Paint paint = new Paint();
        this.f145a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, b.m, R.attr.drawerArrowStyle, 2131820727);
        int color = obtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = obtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            double d2 = dimension / 2.0f;
            double cos = Math.cos(m);
            Double.isNaN(d2);
            Double.isNaN(d2);
            this.k = (float) (cos * d2);
            invalidateSelf();
        }
        boolean z = obtainStyledAttributes.getBoolean(6, true);
        if (this.f150f != z) {
            this.f150f = z;
            invalidateSelf();
        }
        float round = Math.round(obtainStyledAttributes.getDimension(5, 0.0f));
        if (round != this.f149e) {
            this.f149e = round;
            invalidateSelf();
        }
        this.h = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f147c = Math.round(obtainStyledAttributes.getDimension(2, 0.0f));
        this.f146b = Math.round(obtainStyledAttributes.getDimension(0, 0.0f));
        this.f148d = obtainStyledAttributes.getDimension(1, 0.0f);
        obtainStyledAttributes.recycle();
    }

    public static float a(float f2, float f3, float f4) {
        return ((f3 - f2) * f4) + f2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f2;
        Rect bounds = getBounds();
        int i = this.l;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? g.w(this) == 0 : g.w(this) == 1))) {
            z = true;
        }
        float f3 = this.f146b;
        float a2 = a(this.f147c, (float) Math.sqrt(f3 * f3 * 2.0f), this.j);
        float a3 = a(this.f147c, this.f148d, this.j);
        float round = Math.round(a(0.0f, this.k, this.j));
        float a4 = a(0.0f, m, this.j);
        float a5 = a(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.j);
        double d2 = a2;
        double d3 = a4;
        double cos = Math.cos(d3);
        Double.isNaN(d2);
        float round2 = (float) Math.round(cos * d2);
        double sin = Math.sin(d3);
        Double.isNaN(d2);
        float round3 = (float) Math.round(sin * d2);
        this.f151g.rewind();
        float a6 = a(this.f145a.getStrokeWidth() + this.f149e, -this.k, this.j);
        float f4 = (-a3) / 2.0f;
        this.f151g.moveTo(f4 + round, 0.0f);
        this.f151g.rLineTo(a3 - (round * 2.0f), 0.0f);
        this.f151g.moveTo(f4, a6);
        this.f151g.rLineTo(round2, round3);
        this.f151g.moveTo(f4, -a6);
        this.f151g.rLineTo(round2, -round3);
        this.f151g.close();
        canvas.save();
        float strokeWidth = this.f145a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), (strokeWidth * 1.5f) + this.f149e + ((((int) (height - (2.0f * f2))) / 4) * 2));
        if (this.f150f) {
            canvas.rotate(a5 * (this.i ^ z ? -1 : 1));
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f151g, this.f145a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f145a.getAlpha()) {
            this.f145a.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f145a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
