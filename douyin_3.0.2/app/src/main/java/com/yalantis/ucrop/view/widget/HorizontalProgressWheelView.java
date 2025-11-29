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
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.C5857R;

/* loaded from: classes2.dex */
public class HorizontalProgressWheelView extends View {

    /* renamed from: a */
    private final Rect f31553a;

    /* renamed from: b */
    private AbstractC5900a f31554b;

    /* renamed from: c */
    private float f31555c;

    /* renamed from: d */
    private Paint f31556d;

    /* renamed from: e */
    private int f31557e;

    /* renamed from: f */
    private int f31558f;

    /* renamed from: g */
    private int f31559g;

    /* renamed from: h */
    private boolean f31560h;

    /* renamed from: i */
    private float f31561i;

    /* renamed from: j */
    private int f31562j;

    /* renamed from: com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5900a {
        /* renamed from: a */
        void mo4100a();

        /* renamed from: a */
        void mo4099a(float f, float f2);

        /* renamed from: b */
        void mo4098b();
    }

    public HorizontalProgressWheelView(Context context) {
        this(context, null);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31553a = new Rect();
        m4102a();
    }

    @TargetApi(21)
    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f31553a = new Rect();
    }

    public void setScrollingListener(AbstractC5900a aVar) {
        this.f31554b = aVar;
    }

    public void setMiddleLineColor(@ColorInt int i) {
        this.f31562j = i;
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                this.f31555c = motionEvent.getX();
                break;
            case 1:
                AbstractC5900a aVar = this.f31554b;
                if (aVar != null) {
                    this.f31560h = false;
                    aVar.mo4100a();
                    break;
                }
                break;
            case 2:
                float x = motionEvent.getX() - this.f31555c;
                if (x != 0.0f) {
                    if (!this.f31560h) {
                        this.f31560h = true;
                        AbstractC5900a aVar2 = this.f31554b;
                        if (aVar2 != null) {
                            aVar2.mo4098b();
                        }
                    }
                    m4101a(motionEvent, x);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.getClipBounds(this.f31553a);
        int width = this.f31553a.width();
        int i = this.f31557e;
        int i2 = this.f31559g;
        int i3 = width / (i + i2);
        float f = this.f31561i % (i2 + i);
        this.f31556d.setColor(getResources().getColor(C5857R.color.ucrop_color_progress_wheel_line));
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i3 / 4;
            if (i4 < i5) {
                this.f31556d.setAlpha((int) ((i4 / i5) * 255.0f));
            } else if (i4 > (i3 * 3) / 4) {
                this.f31556d.setAlpha((int) (((i3 - i4) / i5) * 255.0f));
            } else {
                this.f31556d.setAlpha(255);
            }
            float f2 = -f;
            canvas.drawLine(this.f31553a.left + f2 + ((this.f31557e + this.f31559g) * i4), this.f31553a.centerY() - (this.f31558f / 4.0f), f2 + this.f31553a.left + ((this.f31557e + this.f31559g) * i4), this.f31553a.centerY() + (this.f31558f / 4.0f), this.f31556d);
        }
        this.f31556d.setColor(this.f31562j);
        canvas.drawLine(this.f31553a.centerX(), this.f31553a.centerY() - (this.f31558f / 2.0f), this.f31553a.centerX(), (this.f31558f / 2.0f) + this.f31553a.centerY(), this.f31556d);
    }

    /* renamed from: a */
    private void m4101a(MotionEvent motionEvent, float f) {
        this.f31561i -= f;
        postInvalidate();
        this.f31555c = motionEvent.getX();
        AbstractC5900a aVar = this.f31554b;
        if (aVar != null) {
            aVar.mo4099a(-f, this.f31561i);
        }
    }

    /* renamed from: a */
    private void m4102a() {
        this.f31562j = ContextCompat.m35928c(getContext(), C5857R.color.ucrop_color_progress_wheel_line);
        this.f31557e = getContext().getResources().getDimensionPixelSize(C5857R.dimen.ucrop_width_horizontal_wheel_progress_line);
        this.f31558f = getContext().getResources().getDimensionPixelSize(C5857R.dimen.ucrop_height_horizontal_wheel_progress_line);
        this.f31559g = getContext().getResources().getDimensionPixelSize(C5857R.dimen.ucrop_margin_horizontal_wheel_progress_line);
        this.f31556d = new Paint(1);
        this.f31556d.setStyle(Paint.Style.STROKE);
        this.f31556d.setStrokeWidth(this.f31557e);
    }
}
