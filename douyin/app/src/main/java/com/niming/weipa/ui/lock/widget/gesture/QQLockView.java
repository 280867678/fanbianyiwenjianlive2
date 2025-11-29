package com.niming.weipa.ui.lock.widget.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.c;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class QQLockView extends View implements a {
    private Paint o0;
    private int p0;
    private float q0;
    private float r0;

    public QQLockView(Context context) {
        this(context, null);
    }

    private void a(Canvas canvas) {
        this.o0.setStyle(Paint.Style.FILL);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_touch_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.q0, this.o0);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_touch_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.r0, this.o0);
        this.o0.setStyle(Paint.Style.STROKE);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_touch_outer_radius_stroke));
        this.o0.setStrokeWidth(a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.q0, this.o0);
    }

    private void b(Context context) {
        this.o0 = new Paint();
        this.o0.setAntiAlias(true);
    }

    private void c(Canvas canvas) {
        this.o0.setStyle(Paint.Style.FILL);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_up_unmatched_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.q0, this.o0);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_up_unmatched_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.r0, this.o0);
        this.o0.setStyle(Paint.Style.STROKE);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_up_unmatched_outer_radius_stroke));
        this.o0.setStrokeWidth(a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.q0, this.o0);
    }

    private void d(Canvas canvas) {
        this.o0.setStyle(Paint.Style.STROKE);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_no_finger));
        this.o0.setStrokeWidth(a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.q0, this.o0);
    }

    @Override // com.niming.weipa.ui.lock.widget.gesture.a
    public View getView() {
        return this;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2;
        canvas.translate(width, getHeight() / 2);
        float f = width - 10.0f;
        this.q0 = f;
        this.r0 = f / 3.0f;
        int i = this.p0;
        if (i == 0) {
            d(canvas);
        } else if (i == 1) {
            a(canvas);
        } else if (i == 2) {
            b(canvas);
        } else if (i == 3) {
            c(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size > size2) {
            size = size2;
        }
        setMeasuredDimension(size, size);
    }

    public void setCurrentState(int i) {
        this.p0 = i;
        postInvalidate();
    }

    public QQLockView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p0 = 0;
        b(context);
    }

    private void b(Canvas canvas) {
        this.o0.setStyle(Paint.Style.FILL);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_up_matched_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.q0, this.o0);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_up_matched_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.r0, this.o0);
        this.o0.setStyle(Paint.Style.STROKE);
        this.o0.setColor(c.a(getContext(), (int) R.color.hp_draw_finger_up_matched_outer_radius_stroke));
        this.o0.setStrokeWidth(a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.q0, this.o0);
    }

    @Override // com.niming.weipa.ui.lock.widget.gesture.a
    public void d() {
        this.p0 = 1;
        postInvalidate();
    }

    @Override // com.niming.weipa.ui.lock.widget.gesture.a
    public View a(Context context) {
        return new QQLockView(context);
    }

    @Override // com.niming.weipa.ui.lock.widget.gesture.a
    public void c() {
        this.p0 = 3;
        postInvalidate();
    }

    @Override // com.niming.weipa.ui.lock.widget.gesture.a
    public void a() {
        this.p0 = 2;
        postInvalidate();
    }

    @Override // com.niming.weipa.ui.lock.widget.gesture.a
    public void b() {
        this.p0 = 0;
        postInvalidate();
    }

    private int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private int b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
