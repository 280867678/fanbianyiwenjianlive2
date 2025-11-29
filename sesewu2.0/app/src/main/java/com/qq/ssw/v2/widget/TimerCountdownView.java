package com.qq.ssw.v2.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import java.util.Objects;
import tencent.p762xp.SPRepo;
import tencent.p824zp.C7290g;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.qq.ssw.v2.widget.TimerCountdownView */
/* loaded from: classes.dex */
public class TimerCountdownView extends View {

    /* renamed from: i */
    public AbstractC0541b f3143i;

    /* renamed from: m */
    public float f3147m;

    /* renamed from: a */
    public int f3135a = 0;

    /* renamed from: b */
    public float f3136b = 0.0f;

    /* renamed from: c */
    public float f3137c = 5.0f;

    /* renamed from: d */
    public int f3138d = -307118;

    /* renamed from: e */
    public int f3139e = 1711276032;

    /* renamed from: f */
    public float f3140f = -90.0f;

    /* renamed from: g */
    public float f3141g = 360.0f;

    /* renamed from: h */
    public int f3142h = 100;

    /* renamed from: j */
    public int f3144j = Math.max(SPRepo.f25592c.f6189a.getInt("sp_key_count_down_time", 3), 3);

    /* renamed from: k */
    public Paint f3145k = new Paint();

    /* renamed from: l */
    public RectF f3146l = new RectF();

    /* renamed from: n */
    public float f3148n = 0.0f;

    /* renamed from: o */
    public String f3149o = "0";

    /* renamed from: p */
    public Rect f3150p = new Rect();

    /* renamed from: q */
    public Handler f3151q = new HandlerC0540a();

    /* renamed from: com.qq.ssw.v2.widget.TimerCountdownView$a */
    /* loaded from: classes.dex */
    public class HandlerC0540a extends Handler {
        public HandlerC0540a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            TimerCountdownView timerCountdownView;
            if (message.what == 1) {
                TimerCountdownView timerCountdownView2 = TimerCountdownView.this;
                float f = timerCountdownView2.f3136b;
                timerCountdownView2.f3140f += f;
                timerCountdownView2.f3141g -= f;
                int i = timerCountdownView2.f3135a - 100;
                timerCountdownView2.f3135a = i;
                timerCountdownView2.f3144j = i == 0 ? 0 : (i / IjkMediaCodecInfo.RANK_MAX) + 1;
                if (i >= 0) {
                    timerCountdownView2.invalidate();
                    TimerCountdownView.this.f3151q.sendEmptyMessageDelayed(1, timerCountdownView.f3142h);
                    TimerCountdownView timerCountdownView3 = TimerCountdownView.this;
                    AbstractC0541b bVar = timerCountdownView3.f3143i;
                    if (bVar == null) {
                        return;
                    }
                    if (timerCountdownView3.f3135a == 0) {
                        ((C7290g) bVar).m34a(true);
                        Objects.requireNonNull((C7290g) TimerCountdownView.this.f3143i);
                        return;
                    }
                    ((C7290g) bVar).m34a(false);
                    TimerCountdownView timerCountdownView4 = TimerCountdownView.this;
                    AbstractC0541b bVar2 = timerCountdownView4.f3143i;
                    int i2 = timerCountdownView4.f3135a / IjkMediaCodecInfo.RANK_MAX;
                    Objects.requireNonNull((C7290g) bVar2);
                }
            }
        }
    }

    /* renamed from: com.qq.ssw.v2.widget.TimerCountdownView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0541b {
    }

    public TimerCountdownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Objects.requireNonNull(SPRepo.m1193e());
        this.f3145k.setColor(this.f3139e);
        this.f3145k.setAntiAlias(true);
        this.f3145k.setStrokeWidth(this.f3137c);
        this.f3145k.setTextSize(TypedValue.applyDimension(1, 20, Resources.getSystem().getDisplayMetrics()));
        this.f3145k.setTextAlign(Paint.Align.CENTER);
    }

    /* renamed from: a */
    public void m11357a() {
        this.f3151q.removeMessages(1);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f3145k.setColor(this.f3139e);
        this.f3145k.setStyle(Paint.Style.FILL);
        canvas.drawArc(this.f3146l, 0.0f, 360.0f, false, this.f3145k);
        this.f3145k.setColor(this.f3138d);
        this.f3145k.setStyle(Paint.Style.STROKE);
        canvas.drawArc(this.f3146l, this.f3140f, this.f3141g, false, this.f3145k);
        this.f3145k.setColor(-1);
        this.f3145k.setStyle(Paint.Style.FILL);
        int i = this.f3144j;
        if (i == 0) {
            canvas.drawText("X", this.f3147m, this.f3148n, this.f3145k);
        } else {
            canvas.drawText(String.valueOf(i), this.f3147m, this.f3148n, this.f3145k);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.f3146l;
        float f = this.f3137c;
        float f2 = i;
        float f3 = i2;
        rectF.set(f, f, f2 - f, f3 - f);
        this.f3147m = (f2 - (this.f3137c * 2.0f)) / 2.0f;
        Paint paint = this.f3145k;
        String str = this.f3149o;
        paint.getTextBounds(str, 0, str.length(), this.f3150p);
        Rect rect = this.f3150p;
        this.f3148n = ((f3 - (this.f3137c * 2.0f)) / 2.0f) - ((rect.top + rect.bottom) / 2);
    }

    public void setCicleColor(int i) {
        this.f3138d = i;
    }

    public void setCicleWidth(int i) {
        this.f3137c = i;
    }

    public void setMaxTime(int i) {
        int i2 = i * IjkMediaCodecInfo.RANK_MAX;
        this.f3135a = i2;
        this.f3136b = (this.f3141g * 100.0f) / i2;
        this.f3144j = i;
    }
}
