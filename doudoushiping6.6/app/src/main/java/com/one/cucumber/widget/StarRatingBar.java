package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.p019v4.view.InputDeviceCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class StarRatingBar extends View {

    /* renamed from: a */
    private Drawable f37592a;

    /* renamed from: b */
    private Drawable f37593b;

    /* renamed from: c */
    private int f37594c;

    /* renamed from: d */
    private int f37595d;

    /* renamed from: e */
    private int f37596e;

    /* renamed from: f */
    private float f37597f;

    /* renamed from: g */
    private int f37598g;

    /* renamed from: h */
    private int f37599h;

    /* renamed from: i */
    private float f37600i;

    /* renamed from: j */
    private boolean f37601j;

    /* renamed from: k */
    private Paint f37602k;

    public StarRatingBar(Context context) {
        this(context, null);
    }

    public StarRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.StarRatingBar);
        this.f37592a = obtainStyledAttributes.getDrawable(C8607R.styleable.StarRatingBar_defaultStar);
        this.f37593b = obtainStyledAttributes.getDrawable(C8607R.styleable.StarRatingBar_star);
        this.f37594c = obtainStyledAttributes.getColor(C8607R.styleable.StarRatingBar_defaultStarColor, -16711936);
        this.f37595d = obtainStyledAttributes.getColor(C8607R.styleable.StarRatingBar_starColor, InputDeviceCompat.SOURCE_ANY);
        this.f37596e = obtainStyledAttributes.getInteger(C8607R.styleable.StarRatingBar_starNum, 5);
        this.f37597f = obtainStyledAttributes.getFloat(C8607R.styleable.StarRatingBar_starStep, 0.2f);
        this.f37598g = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.StarRatingBar_starGap, 10);
        this.f37599h = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.StarRatingBar_starSize, 80);
        this.f37600i = obtainStyledAttributes.getFloat(C8607R.styleable.StarRatingBar_rating, 1.5f);
        this.f37601j = obtainStyledAttributes.getBoolean(C8607R.styleable.StarRatingBar_isIndicator, true);
        obtainStyledAttributes.recycle();
        this.f37602k = new Paint();
        this.f37602k.setAntiAlias(true);
    }

    @Override // android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = this.f37599h / 2;
        float f2 = i;
        canvas.translate(f2, f2);
        if (this.f37592a != null) {
            m35155a(canvas, this.f37592a, this.f37596e);
        } else {
            this.f37602k.setColor(this.f37594c);
            int i2 = 0;
            for (int i3 = 0; i3 < this.f37596e; i3++) {
                m35156a(canvas, this.f37602k, (this.f37599h * i3) + i2, i);
                i2 += this.f37598g;
            }
        }
        int round = Math.round(this.f37600i);
        float f3 = 0.0f;
        if (round > this.f37600i) {
            f3 = ((int) (((this.f37600i - f) + 1.0f) / this.f37597f)) * this.f37597f;
        }
        int i4 = -i;
        canvas.clipRect(i4, i4, (int) (((((int) this.f37600i) * (this.f37599h + this.f37598g)) + (f3 * this.f37599h)) - f2), this.f37599h - i);
        if (this.f37593b != null) {
            m35155a(canvas, this.f37593b, round);
        } else {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(this.f37595d);
            int i5 = 0;
            for (int i6 = 0; i6 < round; i6++) {
                m35156a(canvas, paint, (this.f37599h * i6) + i5, i);
                i5 += this.f37598g;
            }
        }
    }

    /* renamed from: a */
    private void m35155a(Canvas canvas, Drawable drawable, int i) {
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        int i2 = this.f37599h / 2;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = this.f37599h;
            i3++;
            canvas.drawBitmap(bitmap, (Rect) null, new Rect(((i3 * i5) - i2) + i4, -i2, ((i3 * i5) - i2) + i4, i5 - i2), this.f37602k);
            i4 += this.f37598g;
        }
    }

    /* renamed from: a */
    private void m35156a(Canvas canvas, Paint paint, int i, int i2) {
        Point[] pointArr = new Point[5];
        for (int i3 = 0; i3 < 5; i3++) {
            pointArr[i3] = new Point();
            Point point = pointArr[i3];
            double d = i2;
            double d2 = (i3 * 72) - 18;
            double cos = Math.cos(Math.toRadians(d2));
            Double.isNaN(d);
            point.x = ((int) (cos * d)) + i;
            Point point2 = pointArr[i3];
            double sin = Math.sin(Math.toRadians(d2));
            Double.isNaN(d);
            point2.y = (int) (d * sin);
        }
        Path path = new Path();
        path.moveTo(pointArr[0].x, pointArr[0].y);
        int i4 = 2;
        while (i4 != 5) {
            if (i4 >= 5) {
                i4 %= 5;
            }
            path.lineTo(pointArr[i4].x, pointArr[i4].y);
            i4 += 2;
        }
        path.close();
        canvas.drawPath(path, paint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f37601j) {
            return super.onTouchEvent(motionEvent);
        }
        this.f37600i = motionEvent.getX() / (this.f37599h + this.f37598g);
        invalidate();
        return true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            size = getPaddingLeft() + getPaddingRight();
            int i3 = this.f37596e;
            if (i3 > 0) {
                size += (this.f37599h * i3) + ((i3 - 1) * this.f37598g);
            }
        } else if (mode == 0) {
            size = getSuggestedMinimumWidth();
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = getPaddingTop() + getPaddingBottom() + this.f37599h;
        } else if (mode2 == 0) {
            size2 = getSuggestedMinimumHeight();
        }
        setMeasuredDimension(size, size2);
    }

    public void setRating(float f) {
        this.f37600i = f;
        invalidate();
    }
}
