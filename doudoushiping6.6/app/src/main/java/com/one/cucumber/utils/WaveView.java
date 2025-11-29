package com.one.cucumber.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.google.android.exoplayer2.trackselection.C6676a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class WaveView extends View {

    /* renamed from: a */
    private float f36037a;

    /* renamed from: b */
    private float f36038b;

    /* renamed from: f */
    private boolean f36042f;

    /* renamed from: g */
    private boolean f36043g;

    /* renamed from: h */
    private long f36044h;

    /* renamed from: c */
    private long f36039c = C6676a.f21793f;

    /* renamed from: d */
    private int f36040d = 500;

    /* renamed from: e */
    private float f36041e = 0.9f;

    /* renamed from: i */
    private List<C10605a> f36045i = new ArrayList();

    /* renamed from: j */
    private Runnable f36046j = new Runnable() { // from class: com.one.cucumber.utils.WaveView.1
        @Override // java.lang.Runnable
        public void run() {
            if (WaveView.this.f36043g) {
                WaveView.this.m36747d();
                WaveView waveView = WaveView.this;
                waveView.postDelayed(waveView.f36046j, WaveView.this.f36040d);
            }
        }
    };

    /* renamed from: k */
    private Interpolator f36047k = new LinearInterpolator();

    /* renamed from: l */
    private Paint f36048l = new Paint(1);

    public WaveView(Context context) {
        super(context);
    }

    public WaveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setStyle(Paint.Style style) {
        this.f36048l.setStyle(style);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (!this.f36042f) {
            this.f36038b = (i * this.f36041e) / 2.0f;
        }
    }

    public void setMaxRadiusRate(float f) {
        this.f36041e = f;
    }

    public void setColor(int i) {
        this.f36048l.setColor(i);
    }

    /* renamed from: a */
    public void m36753a() {
        if (!this.f36043g) {
            this.f36043g = true;
            this.f36046j.run();
        }
    }

    /* renamed from: b */
    public void m36751b() {
        this.f36043g = false;
    }

    /* renamed from: c */
    public void m36749c() {
        this.f36043g = false;
        this.f36045i.clear();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Iterator<C10605a> it2 = this.f36045i.iterator();
        while (it2.hasNext()) {
            C10605a next = it2.next();
            float b = next.m36739b();
            if (System.currentTimeMillis() - next.f36051b < this.f36039c) {
                this.f36048l.setAlpha(next.m36741a());
                canvas.drawCircle(getWidth() / 2, getHeight() / 2, b, this.f36048l);
            } else {
                it2.remove();
            }
        }
        if (this.f36045i.size() > 0) {
            postInvalidateDelayed(10L);
        }
    }

    public void setInitialRadius(float f) {
        this.f36037a = f;
    }

    public void setDuration(long j) {
        this.f36039c = j;
    }

    public void setMaxRadius(float f) {
        this.f36038b = f;
        this.f36042f = true;
    }

    public void setSpeed(int i) {
        this.f36040d = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m36747d() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f36044h >= this.f36040d) {
            this.f36045i.add(new C10605a());
            invalidate();
            this.f36044h = currentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.utils.WaveView$a */
    /* loaded from: classes4.dex */
    public class C10605a {

        /* renamed from: b */
        private long f36051b = System.currentTimeMillis();

        C10605a() {
        }

        /* renamed from: a */
        int m36741a() {
            return (int) (255.0f - (WaveView.this.f36047k.getInterpolation((m36739b() - WaveView.this.f36037a) / (WaveView.this.f36038b - WaveView.this.f36037a)) * 255.0f));
        }

        /* renamed from: b */
        float m36739b() {
            return WaveView.this.f36037a + (WaveView.this.f36047k.getInterpolation((((float) (System.currentTimeMillis() - this.f36051b)) * 1.0f) / ((float) WaveView.this.f36039c)) * (WaveView.this.f36038b - WaveView.this.f36037a));
        }
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f36047k = interpolator;
        if (this.f36047k == null) {
            this.f36047k = new LinearInterpolator();
        }
    }
}
