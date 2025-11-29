package com.niming.weipa.p298ui.lock.widget.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.lock.widget.gesture.QQLockView */
/* loaded from: classes2.dex */
public class QQLockView extends View implements ILockView {

    /* renamed from: e */
    private Paint f31105e;

    /* renamed from: f */
    private int f31106f;

    /* renamed from: g */
    private float f31107g;

    /* renamed from: h */
    private float f31108h;

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    public View getView() {
        return this;
    }

    public QQLockView(Context context) {
        this(context, null);
    }

    public QQLockView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31106f = 0;
        m8694b(context);
    }

    /* renamed from: b */
    private void m8694b(Context context) {
        this.f31105e = new Paint();
        this.f31105e.setAntiAlias(true);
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
        this.f31107g = f;
        this.f31108h = f / 3.0f;
        switch (this.f31106f) {
            case 0:
                m8695a(canvas);
                return;
            case 1:
                m8692b(canvas);
                return;
            case 2:
                m8691c(canvas);
                return;
            case 3:
                m8690d(canvas);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private void m8695a(Canvas canvas) {
        this.f31105e.setStyle(Paint.Style.STROKE);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_no_finger));
        this.f31105e.setStrokeWidth(m8696a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f31107g, this.f31105e);
    }

    /* renamed from: b */
    private void m8692b(Canvas canvas) {
        this.f31105e.setStyle(Paint.Style.FILL);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_touch_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f31107g, this.f31105e);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_touch_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f31108h, this.f31105e);
        this.f31105e.setStyle(Paint.Style.STROKE);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_touch_outer_radius_stroke));
        this.f31105e.setStrokeWidth(m8696a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f31107g, this.f31105e);
    }

    /* renamed from: c */
    private void m8691c(Canvas canvas) {
        this.f31105e.setStyle(Paint.Style.FILL);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_up_matched_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f31107g, this.f31105e);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_up_matched_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f31108h, this.f31105e);
        this.f31105e.setStyle(Paint.Style.STROKE);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_up_matched_outer_radius_stroke));
        this.f31105e.setStrokeWidth(m8696a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f31107g, this.f31105e);
    }

    /* renamed from: d */
    private void m8690d(Canvas canvas) {
        this.f31105e.setStyle(Paint.Style.FILL);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_up_unmatched_outer_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f31107g, this.f31105e);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_up_unmatched_inner_radius));
        canvas.drawCircle(0.0f, 0.0f, this.f31108h, this.f31105e);
        this.f31105e.setStyle(Paint.Style.STROKE);
        this.f31105e.setColor(ContextCompat.m39724c(getContext(), R.color.hp_draw_finger_up_unmatched_outer_radius_stroke));
        this.f31105e.setStrokeWidth(m8696a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f31107g, this.f31105e);
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: a */
    public View mo8688a(Context context) {
        return new QQLockView(context);
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: a */
    public void mo8689a() {
        this.f31106f = 0;
        postInvalidate();
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: b */
    public void mo8687b() {
        this.f31106f = 1;
        postInvalidate();
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: c */
    public void mo8686c() {
        this.f31106f = 2;
        postInvalidate();
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: d */
    public void mo8685d() {
        this.f31106f = 3;
        postInvalidate();
    }

    public void setCurrentState(int i) {
        this.f31106f = i;
        postInvalidate();
    }

    /* renamed from: a */
    private int m8696a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    private int m8693b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
