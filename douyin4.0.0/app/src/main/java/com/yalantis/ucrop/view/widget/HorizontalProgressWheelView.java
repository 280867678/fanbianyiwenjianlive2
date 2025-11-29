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
import com.yalantis.ucrop.C6927R;

/* loaded from: classes2.dex */
public class HorizontalProgressWheelView extends View {

    /* renamed from: a */
    private final Rect f35179a;

    /* renamed from: b */
    private AbstractC6970a f35180b;

    /* renamed from: c */
    private float f35181c;

    /* renamed from: d */
    private Paint f35182d;

    /* renamed from: e */
    private int f35183e;

    /* renamed from: f */
    private int f35184f;

    /* renamed from: g */
    private int f35185g;

    /* renamed from: h */
    private boolean f35186h;

    /* renamed from: i */
    private float f35187i;

    /* renamed from: j */
    private int f35188j;

    /* renamed from: com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6970a {
        /* renamed from: a */
        void mo4027a();

        /* renamed from: a */
        void mo4026a(float f, float f2);

        /* renamed from: b */
        void mo4025b();
    }

    public HorizontalProgressWheelView(Context context) {
        this(context, null);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f35179a = new Rect();
        m4029a();
    }

    @TargetApi(21)
    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f35179a = new Rect();
    }

    public void setScrollingListener(AbstractC6970a aVar) {
        this.f35180b = aVar;
    }

    public void setMiddleLineColor(@ColorInt int i) {
        this.f35188j = i;
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                this.f35181c = motionEvent.getX();
                break;
            case 1:
                AbstractC6970a aVar = this.f35180b;
                if (aVar != null) {
                    this.f35186h = false;
                    aVar.mo4027a();
                    break;
                }
                break;
            case 2:
                float x = motionEvent.getX() - this.f35181c;
                if (x != 0.0f) {
                    if (!this.f35186h) {
                        this.f35186h = true;
                        AbstractC6970a aVar2 = this.f35180b;
                        if (aVar2 != null) {
                            aVar2.mo4025b();
                        }
                    }
                    m4028a(motionEvent, x);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.getClipBounds(this.f35179a);
        int width = this.f35179a.width();
        int i = this.f35183e;
        int i2 = this.f35185g;
        int i3 = width / (i + i2);
        float f = this.f35187i % (i2 + i);
        this.f35182d.setColor(getResources().getColor(C6927R.color.ucrop_color_progress_wheel_line));
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i3 / 4;
            if (i4 < i5) {
                this.f35182d.setAlpha((int) ((i4 / i5) * 255.0f));
            } else if (i4 > (i3 * 3) / 4) {
                this.f35182d.setAlpha((int) (((i3 - i4) / i5) * 255.0f));
            } else {
                this.f35182d.setAlpha(255);
            }
            float f2 = -f;
            canvas.drawLine(this.f35179a.left + f2 + ((this.f35183e + this.f35185g) * i4), this.f35179a.centerY() - (this.f35184f / 4.0f), f2 + this.f35179a.left + ((this.f35183e + this.f35185g) * i4), this.f35179a.centerY() + (this.f35184f / 4.0f), this.f35182d);
        }
        this.f35182d.setColor(this.f35188j);
        canvas.drawLine(this.f35179a.centerX(), this.f35179a.centerY() - (this.f35184f / 2.0f), this.f35179a.centerX(), (this.f35184f / 2.0f) + this.f35179a.centerY(), this.f35182d);
    }

    /* renamed from: a */
    private void m4028a(MotionEvent motionEvent, float f) {
        this.f35187i -= f;
        postInvalidate();
        this.f35181c = motionEvent.getX();
        AbstractC6970a aVar = this.f35180b;
        if (aVar != null) {
            aVar.mo4026a(-f, this.f35187i);
        }
    }

    /* renamed from: a */
    private void m4029a() {
        this.f35188j = ContextCompat.m39724c(getContext(), C6927R.color.ucrop_color_progress_wheel_line);
        this.f35183e = getContext().getResources().getDimensionPixelSize(C6927R.dimen.ucrop_width_horizontal_wheel_progress_line);
        this.f35184f = getContext().getResources().getDimensionPixelSize(C6927R.dimen.ucrop_height_horizontal_wheel_progress_line);
        this.f35185g = getContext().getResources().getDimensionPixelSize(C6927R.dimen.ucrop_margin_horizontal_wheel_progress_line);
        this.f35182d = new Paint(1);
        this.f35182d.setStyle(Paint.Style.STROKE);
        this.f35182d.setStrokeWidth(this.f35183e);
    }
}
