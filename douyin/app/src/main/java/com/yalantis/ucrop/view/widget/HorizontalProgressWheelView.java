package com.yalantis.ucrop.view.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.c;
import com.yalantis.ucrop.R;

/* loaded from: classes2.dex */
public class HorizontalProgressWheelView extends View {
    private final Rect o0;
    private a p0;
    private float q0;
    private Paint r0;
    private int s0;
    private int t0;
    private int u0;
    private boolean v0;
    private float w0;
    private int x0;

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void a(float f, float f2);

        void b();
    }

    public HorizontalProgressWheelView(Context context) {
        this(context, null);
    }

    private void a(MotionEvent motionEvent, float f) {
        this.w0 -= f;
        postInvalidate();
        this.q0 = motionEvent.getX();
        a aVar = this.p0;
        if (aVar != null) {
            aVar.a(-f, this.w0);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.getClipBounds(this.o0);
        int width = this.o0.width();
        int i = this.s0;
        int i2 = this.u0;
        int i3 = width / (i + i2);
        float f = this.w0 % (i2 + i);
        this.r0.setColor(getResources().getColor(R.color.ucrop_color_progress_wheel_line));
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i3 / 4;
            if (i4 < i5) {
                this.r0.setAlpha((int) ((i4 / i5) * 255.0f));
            } else if (i4 > (i3 * 3) / 4) {
                this.r0.setAlpha((int) (((i3 - i4) / i5) * 255.0f));
            } else {
                this.r0.setAlpha(255);
            }
            float f2 = -f;
            Rect rect = this.o0;
            float f3 = rect.left + f2 + ((this.s0 + this.u0) * i4);
            float centerY = rect.centerY() - (this.t0 / 4.0f);
            Rect rect2 = this.o0;
            canvas.drawLine(f3, centerY, f2 + rect2.left + ((this.s0 + this.u0) * i4), rect2.centerY() + (this.t0 / 4.0f), this.r0);
        }
        this.r0.setColor(this.x0);
        canvas.drawLine(this.o0.centerX(), this.o0.centerY() - (this.t0 / 2.0f), this.o0.centerX(), (this.t0 / 2.0f) + this.o0.centerY(), this.r0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.q0 = motionEvent.getX();
        } else if (action == 1) {
            a aVar = this.p0;
            if (aVar != null) {
                this.v0 = false;
                aVar.a();
            }
        } else if (action == 2) {
            float x = motionEvent.getX() - this.q0;
            if (x != 0.0f) {
                if (!this.v0) {
                    this.v0 = true;
                    a aVar2 = this.p0;
                    if (aVar2 != null) {
                        aVar2.b();
                    }
                }
                a(motionEvent, x);
            }
        }
        return true;
    }

    public void setMiddleLineColor(@ColorInt int i) {
        this.x0 = i;
        invalidate();
    }

    public void setScrollingListener(a aVar) {
        this.p0 = aVar;
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = new Rect();
        a();
    }

    @TargetApi(21)
    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.o0 = new Rect();
    }

    private void a() {
        this.x0 = c.a(getContext(), R.color.ucrop_color_progress_wheel_line);
        this.s0 = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_horizontal_wheel_progress_line);
        this.t0 = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_height_horizontal_wheel_progress_line);
        this.u0 = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_margin_horizontal_wheel_progress_line);
        this.r0 = new Paint(1);
        this.r0.setStyle(Paint.Style.STROKE);
        this.r0.setStrokeWidth(this.s0);
    }
}
