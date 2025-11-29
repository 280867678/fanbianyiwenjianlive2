package com.hex.wanshiwu.v2.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ViewUtils;

/* renamed from: com.hex.wanshiwu.v2.widget.TimerCountdownView */
/* loaded from: classes2.dex */
public class TimerCountdownView extends View {

    /* renamed from: j */
    public CountdownTimerListener f32353j;

    /* renamed from: n */
    public float f32357n;

    /* renamed from: a */
    public final int f32344a = 1;

    /* renamed from: b */
    public int f32345b = 0;

    /* renamed from: c */
    public float f32346c = 0.0f;

    /* renamed from: d */
    public float f32347d = 5.0f;

    /* renamed from: e */
    public int f32348e = -307118;

    /* renamed from: f */
    public int f32349f = 1711276032;

    /* renamed from: g */
    public float f32350g = -90.0f;

    /* renamed from: h */
    public float f32351h = 360.0f;

    /* renamed from: i */
    public int f32352i = 100;

    /* renamed from: k */
    public int f32354k = SPRepo.m9034S().m9009g();

    /* renamed from: l */
    public Paint f32355l = new Paint();

    /* renamed from: m */
    public RectF f32356m = new RectF();

    /* renamed from: o */
    public float f32358o = 0.0f;

    /* renamed from: p */
    public String f32359p = "0";

    /* renamed from: q */
    public Rect f32360q = new Rect();

    /* renamed from: r */
    public Handler f32361r = new Handler() { // from class: com.hex.wanshiwu.v2.widget.TimerCountdownView.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                TimerCountdownView.this.f32350g += TimerCountdownView.this.f32346c;
                TimerCountdownView.this.f32351h -= TimerCountdownView.this.f32346c;
                TimerCountdownView timerCountdownView = TimerCountdownView.this;
                timerCountdownView.f32345b -= 100;
                int i = timerCountdownView.f32345b;
                timerCountdownView.f32354k = i == 0 ? 0 : (i / 1000) + 1;
                TimerCountdownView timerCountdownView2 = TimerCountdownView.this;
                if (timerCountdownView2.f32345b >= 0) {
                    timerCountdownView2.invalidate();
                    TimerCountdownView.this.f32361r.sendEmptyMessageDelayed(1, TimerCountdownView.this.f32352i);
                    if (TimerCountdownView.this.f32353j != null) {
                        TimerCountdownView timerCountdownView3 = TimerCountdownView.this;
                        if (timerCountdownView3.f32345b == 0) {
                            timerCountdownView3.f32353j.mo8804a(true);
                            TimerCountdownView.this.f32353j.mo8805a(0);
                            return;
                        }
                        timerCountdownView3.f32353j.mo8804a(false);
                        TimerCountdownView.this.f32353j.mo8805a((TimerCountdownView.this.f32345b / 1000) + 1);
                    }
                }
            }
        }
    };

    /* renamed from: com.hex.wanshiwu.v2.widget.TimerCountdownView$CountdownTimerListener */
    /* loaded from: classes2.dex */
    public interface CountdownTimerListener {
        /* renamed from: a */
        void mo8805a(int i);

        /* renamed from: a */
        void mo8804a(boolean z);
    }

    public TimerCountdownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32355l.setColor(this.f32349f);
        this.f32355l.setAntiAlias(true);
        this.f32355l.setStrokeWidth(this.f32347d);
        this.f32355l.setTextSize(ViewUtils.m8892a(20));
        this.f32355l.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m8809c(canvas);
        m8818a(canvas);
        m8812b(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.f32356m;
        float f = this.f32347d;
        float f2 = i;
        float f3 = i2;
        rectF.set(f, f, f2 - f, f3 - f);
        this.f32357n = (f2 - (this.f32347d * 2.0f)) / 2.0f;
        Paint paint = this.f32355l;
        String str = this.f32359p;
        paint.getTextBounds(str, 0, str.length(), this.f32360q);
        Rect rect = this.f32360q;
        this.f32358o = ((f3 - (this.f32347d * 2.0f)) / 2.0f) - ((rect.top + rect.bottom) / 2);
    }

    public void setCicleColor(int i) {
        this.f32348e = i;
    }

    public void setCicleWidth(int i) {
        this.f32347d = i;
    }

    public void setMaxTime(int i) {
        this.f32345b = i * 1000;
        this.f32346c = (this.f32351h * 100.0f) / this.f32345b;
        this.f32354k = i;
    }

    /* renamed from: c */
    public void m8809c(Canvas canvas) {
        this.f32355l.setColor(this.f32349f);
        this.f32355l.setStyle(Paint.Style.FILL);
        canvas.drawArc(this.f32356m, 0.0f, 360.0f, false, this.f32355l);
    }

    /* renamed from: b */
    public void m8813b() {
        invalidate();
        this.f32361r.sendEmptyMessageDelayed(1, this.f32352i);
    }

    /* renamed from: a */
    public void m8818a(Canvas canvas) {
        this.f32355l.setColor(this.f32348e);
        this.f32355l.setStyle(Paint.Style.STROKE);
        canvas.drawArc(this.f32356m, this.f32350g, this.f32351h, false, this.f32355l);
    }

    /* renamed from: b */
    public final void m8812b(Canvas canvas) {
        this.f32355l.setColor(-1);
        this.f32355l.setStyle(Paint.Style.FILL);
        int i = this.f32354k;
        if (i == 0) {
            canvas.drawText("X", this.f32357n, this.f32358o, this.f32355l);
        } else {
            canvas.drawText(String.valueOf(i), this.f32357n, this.f32358o, this.f32355l);
        }
    }

    /* renamed from: a */
    public void m8819a() {
        this.f32361r.removeMessages(1);
    }

    /* renamed from: a */
    public void m8817a(CountdownTimerListener countdownTimerListener) {
        this.f32353j = countdownTimerListener;
    }
}
