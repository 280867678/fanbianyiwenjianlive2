package com.limit.cache.p348ui.widget.chat;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.limit.cache.R$styleable;

/* renamed from: com.limit.cache.ui.widget.chat.IndicatorView */
/* loaded from: classes.dex */
public class IndicatorView extends LinearLayout {

    /* renamed from: a */
    private int f25362a;

    /* renamed from: b */
    private int f25363b;

    /* renamed from: c */
    private int f25364c;

    /* renamed from: d */
    private int f25365d;

    /* renamed from: e */
    private int f25366e;

    /* renamed from: f */
    private int f25367f;

    /* renamed from: g */
    private Handler f25368g;

    /* renamed from: com.limit.cache.ui.widget.chat.IndicatorView$a */
    /* loaded from: classes.dex */
    class HandlerC6481a extends Handler {
        HandlerC6481a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 18) {
                IndicatorView.this.invalidate();
            }
        }
    }

    public IndicatorView(Context context) {
        super(context);
        this.f25362a = Color.rgb(0, 0, 0);
        this.f25363b = Color.rgb(0, 0, 0);
        this.f25364c = 0;
        this.f25365d = 0;
        this.f25366e = 0;
        this.f25367f = 0;
        this.f25368g = new HandlerC6481a();
    }

    public IndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25362a = Color.rgb(0, 0, 0);
        this.f25363b = Color.rgb(0, 0, 0);
        this.f25364c = 0;
        this.f25365d = 0;
        this.f25366e = 0;
        this.f25367f = 0;
        this.f25368g = new HandlerC6481a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.f22841s0);
            this.f25362a = obtainStyledAttributes.getColor(1, Color.rgb(0, 0, 0));
            this.f25363b = obtainStyledAttributes.getColor(2, Color.rgb(0, 0, 0));
            this.f25364c = m5312a(context, obtainStyledAttributes.getInt(3, 0));
            this.f25365d = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public int m5312a(Context context, int i) {
        return (int) ((i * context.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        int i = this.f25364c * ((this.f25366e * 2) - 1);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        if (this.f25366e > 0) {
            int i2 = 0;
            while (i2 < this.f25366e) {
                paint.setColor(i2 == this.f25367f ? this.f25363b : this.f25362a);
                int i3 = width - i;
                int i4 = i3 / 2;
                int i5 = i2 * 2;
                int i6 = this.f25364c;
                int i7 = (i5 * i6) + i4;
                int i8 = this.f25365d;
                if (i8 == 0) {
                    i7 = i4 + (i5 * i6);
                } else if (i8 == 1) {
                    i7 = i5 * i6;
                } else if (i8 == 2) {
                    i7 = i3 + (i5 * i6);
                }
                int i9 = (height - i6) / 2;
                canvas.drawOval(new RectF(i7, i9, i7 + i6, i6 + i9), paint);
                i2++;
            }
        }
    }

    public void setCurrentIndicator(int i) {
        this.f25367f = i;
        this.f25368g.sendEmptyMessage(18);
    }

    public void setIndicatorCount(int i) {
        this.f25366e = i;
    }
}
