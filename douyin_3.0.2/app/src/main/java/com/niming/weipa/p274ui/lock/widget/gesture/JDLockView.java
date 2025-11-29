package com.niming.weipa.p274ui.lock.widget.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.p023d.p024a.SupportMenu;

/* renamed from: com.niming.weipa.ui.lock.widget.gesture.JDLockView */
/* loaded from: classes2.dex */
public class JDLockView extends View implements ILockView {

    /* renamed from: e */
    private Paint f28090e;

    /* renamed from: f */
    private int f28091f;

    /* renamed from: g */
    private float f28092g;

    /* renamed from: h */
    private float f28093h;

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    public View getView() {
        return this;
    }

    public JDLockView(Context context) {
        this(context, null);
    }

    public JDLockView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28091f = 0;
        m7691b(context);
    }

    /* renamed from: b */
    public void m7691b(Context context) {
        this.f28090e = new Paint();
        this.f28090e.setAntiAlias(true);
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
        this.f28092g = f;
        this.f28093h = f / 3.0f;
        switch (this.f28091f) {
            case 0:
                m7692a(canvas);
                return;
            case 1:
                m7689b(canvas);
                return;
            case 2:
                m7688c(canvas);
                return;
            case 3:
                m7687d(canvas);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private void m7692a(Canvas canvas) {
        this.f28090e.setStyle(Paint.Style.FILL);
        this.f28090e.setColor(-7829368);
        canvas.drawCircle(0.0f, 0.0f, this.f28093h, this.f28090e);
    }

    /* renamed from: b */
    private void m7689b(Canvas canvas) {
        this.f28090e.setStyle(Paint.Style.FILL);
        this.f28090e.setColor(-16776961);
        canvas.drawCircle(0.0f, 0.0f, this.f28093h, this.f28090e);
        this.f28090e.setStyle(Paint.Style.STROKE);
        this.f28090e.setStrokeWidth(m7693a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f28092g, this.f28090e);
    }

    /* renamed from: c */
    private void m7688c(Canvas canvas) {
        m7689b(canvas);
    }

    /* renamed from: d */
    private void m7687d(Canvas canvas) {
        this.f28090e.setStyle(Paint.Style.FILL);
        this.f28090e.setColor(SupportMenu.f3362f);
        canvas.drawCircle(0.0f, 0.0f, this.f28093h, this.f28090e);
        this.f28090e.setStyle(Paint.Style.STROKE);
        this.f28090e.setStrokeWidth(m7693a(getContext(), 1.0f));
        canvas.drawCircle(0.0f, 0.0f, this.f28092g, this.f28090e);
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: a */
    public View mo7678a(Context context) {
        return new JDLockView(context);
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: a */
    public void mo7679a() {
        this.f28091f = 0;
        postInvalidate();
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: b */
    public void mo7677b() {
        this.f28091f = 1;
        postInvalidate();
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: c */
    public void mo7676c() {
        this.f28091f = 2;
        postInvalidate();
    }

    @Override // com.niming.weipa.p274ui.lock.widget.gesture.ILockView
    /* renamed from: d */
    public void mo7675d() {
        this.f28091f = 3;
        postInvalidate();
    }

    /* renamed from: a */
    private int m7693a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    private int m7690b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
