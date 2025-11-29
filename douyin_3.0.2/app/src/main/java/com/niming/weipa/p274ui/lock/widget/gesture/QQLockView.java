package com.niming.weipa.p274ui.lock.widget.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.lock.widget.gesture.QQLockView */
/* loaded from: classes2.dex */
public class QQLockView extends View implements ILockView {

    /* renamed from: e */
    private Paint f28094e;

    /* renamed from: f */
    private int f28095f;

    /* renamed from: g */
    private float f28096g;

    /* renamed from: h */
    private float f28097h;

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    public View getView() {
        return this;
    }

    public QQLockView(Context context) {
        this(context, null);
    }

    public QQLockView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28095f = 0;
        m7684b(context);
    }

    /* renamed from: b */
    private void m7684b(Context context) {
        this.f28094e = new Paint();
        this.f28094e.setAntiAlias(true);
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

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2;
        canvas.translate(width, getHeight() / 2);
        float f = width - 10.0f;
        this.f28096g = f;
        this.f28097h = f / 3.0f;
        switch (this.f28095f) {
            case 0:
                m7685a(canvas);
                return;
            case 1:
                m7682b(canvas);
                return;
            case 2:
                m7681c(canvas);
                return;
            case 3:
                m7680d(canvas);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private void m7685a(Canvas canvas) {
        this.f28094e.setStyle(Paint.Style.STROKE);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_no_finger));
        this.f28094e.setStrokeWidth(m7686a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f28096g, this.f28094e);
    }

    /* renamed from: b */
    private void m7682b(Canvas canvas) {
        this.f28094e.setStyle(Paint.Style.FILL);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_touch_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f28096g, this.f28094e);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_touch_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f28097h, this.f28094e);
        this.f28094e.setStyle(Paint.Style.STROKE);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_touch_outer_radius_stroke));
        this.f28094e.setStrokeWidth(m7686a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f28096g, this.f28094e);
    }

    /* renamed from: c */
    private void m7681c(Canvas canvas) {
        this.f28094e.setStyle(Paint.Style.FILL);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_up_matched_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f28096g, this.f28094e);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_up_matched_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f28097h, this.f28094e);
        this.f28094e.setStyle(Paint.Style.STROKE);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_up_matched_outer_radius_stroke));
        this.f28094e.setStrokeWidth(m7686a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f28096g, this.f28094e);
    }

    /* renamed from: d */
    private void m7680d(Canvas canvas) {
        this.f28094e.setStyle(Paint.Style.FILL);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_up_unmatched_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f28096g, this.f28094e);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_up_unmatched_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f28097h, this.f28094e);
        this.f28094e.setStyle(Paint.Style.STROKE);
        this.f28094e.setColor(ContextCompat.m35928c(getContext(), R.color.hp_draw_finger_up_unmatched_outer_radius_stroke));
        this.f28094e.setStrokeWidth(m7686a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f28096g, this.f28094e);
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: a */
    public View mo7678a(Context context) {
        return new QQLockView(context);
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: a */
    public void mo7679a() {
        this.f28095f = 0;
        postInvalidate();
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: b */
    public void mo7677b() {
        this.f28095f = 1;
        postInvalidate();
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: c */
    public void mo7676c() {
        this.f28095f = 2;
        postInvalidate();
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: d */
    public void mo7675d() {
        this.f28095f = 3;
        postInvalidate();
    }

    public void setCurrentState(int i) {
        this.f28095f = i;
        postInvalidate();
    }

    /* renamed from: a */
    private int m7686a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    private int m7683b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
