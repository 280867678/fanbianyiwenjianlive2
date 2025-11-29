package com.niming.weipa.p298ui.lock.widget.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.p026d.p027a.SupportMenu;

/* renamed from: com.niming.weipa.ui.lock.widget.gesture.JDLockView */
/* loaded from: classes2.dex */
public class JDLockView extends View implements ILockView {

    /* renamed from: e */
    private Paint f31101e;

    /* renamed from: f */
    private int f31102f;

    /* renamed from: g */
    private float f31103g;

    /* renamed from: h */
    private float f31104h;

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    public View getView() {
        return this;
    }

    public JDLockView(Context context) {
        this(context, null);
    }

    public JDLockView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31102f = 0;
        m8701b(context);
    }

    /* renamed from: b */
    public void m8701b(Context context) {
        this.f31101e = new Paint();
        this.f31101e.setAntiAlias(true);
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
        this.f31103g = f;
        this.f31104h = f / 3.0f;
        switch (this.f31102f) {
            case 0:
                m8702a(canvas);
                return;
            case 1:
                m8699b(canvas);
                return;
            case 2:
                m8698c(canvas);
                return;
            case 3:
                m8697d(canvas);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private void m8702a(Canvas canvas) {
        this.f31101e.setStyle(Paint.Style.FILL);
        this.f31101e.setColor(-7829368);
        canvas.drawCircle(0.0f, 0.0f, this.f31104h, this.f31101e);
    }

    /* renamed from: b */
    private void m8699b(Canvas canvas) {
        this.f31101e.setStyle(Paint.Style.FILL);
        this.f31101e.setColor(-16776961);
        canvas.drawCircle(0.0f, 0.0f, this.f31104h, this.f31101e);
        this.f31101e.setStyle(Paint.Style.STROKE);
        this.f31101e.setStrokeWidth(m8703a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f31103g, this.f31101e);
    }

    /* renamed from: c */
    private void m8698c(Canvas canvas) {
        m8699b(canvas);
    }

    /* renamed from: d */
    private void m8697d(Canvas canvas) {
        this.f31101e.setStyle(Paint.Style.FILL);
        this.f31101e.setColor(SupportMenu.f4723f);
        canvas.drawCircle(0.0f, 0.0f, this.f31104h, this.f31101e);
        this.f31101e.setStyle(Paint.Style.STROKE);
        this.f31101e.setStrokeWidth(m8703a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f31103g, this.f31101e);
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: a */
    public View mo8688a(Context context) {
        return new JDLockView(context);
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: a */
    public void mo8689a() {
        this.f31102f = 0;
        postInvalidate();
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: b */
    public void mo8687b() {
        this.f31102f = 1;
        postInvalidate();
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: c */
    public void mo8686c() {
        this.f31102f = 2;
        postInvalidate();
    }

    @Override // com.niming.weipa.p298ui.lock.widget.gesture.ILockView
    /* renamed from: d */
    public void mo8685d() {
        this.f31102f = 3;
        postInvalidate();
    }

    /* renamed from: a */
    private int m8703a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    private int m8700b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
