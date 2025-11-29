package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.widget.MicVoiceView */
/* loaded from: classes2.dex */
public class MicVoiceView extends View {

    /* renamed from: b */
    public int f8112b;

    /* renamed from: c */
    public float f8113c;

    /* renamed from: d */
    public float f8114d;

    /* renamed from: e */
    public float f8115e;

    /* renamed from: f */
    public boolean f8116f;

    /* renamed from: g */
    public List<Integer> f8117g;

    /* renamed from: h */
    public List<Float> f8118h;

    /* renamed from: i */
    public Paint f8119i;

    /* renamed from: j */
    public boolean f8120j;

    /* renamed from: k */
    public boolean f8121k;

    /* renamed from: l */
    public boolean f8122l;

    public MicVoiceView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14357a() {
        this.f8119i = new Paint();
        this.f8119i.setAntiAlias(true);
        this.f8118h.clear();
        this.f8117g.clear();
        this.f8120j = true;
        this.f8121k = true;
        this.f8122l = true;
        this.f8118h.add(Float.valueOf(0.0f));
        this.f8117g.add(255);
        this.f8116f = false;
    }

    /* renamed from: b */
    public void m14356b() {
        if (!this.f8116f) {
            this.f8116f = true;
            invalidate();
        }
    }

    /* renamed from: c */
    public void m14355c() {
        this.f8116f = false;
        this.f8118h.clear();
        this.f8117g.clear();
        this.f8117g.add(255);
        this.f8118h.add(Float.valueOf(0.0f));
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f8119i.setColor(this.f8112b);
        for (int i = 0; i < this.f8117g.size(); i++) {
            if (i == 0) {
                this.f8119i.setStyle(Paint.Style.STROKE);
                this.f8119i.setStrokeWidth(2.0f);
            } else {
                this.f8119i.setStyle(Paint.Style.FILL);
            }
            this.f8119i.setAlpha(this.f8117g.get(i).intValue());
            Float f = this.f8118h.get(i);
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f8113c + f.floatValue(), this.f8119i);
            this.f8118h.set(i, Float.valueOf(f.floatValue() + this.f8115e));
            this.f8117g.set(i, Integer.valueOf(255.0f - ((this.f8118h.get(i).floatValue() / this.f8114d) * 255.0f) > 0.0f ? (int) (255.0f - ((this.f8118h.get(i).floatValue() / this.f8114d) * 255.0f)) : 1));
            if (i == 0 && f.floatValue() >= this.f8114d * 0.75f && this.f8117g.size() > 1 && this.f8120j) {
                this.f8117g.set(1, 255);
                this.f8118h.set(1, Float.valueOf(0.0f));
                this.f8120j = false;
                this.f8121k = true;
            }
            if (i == 1 && f.floatValue() >= this.f8114d * 0.5f && this.f8117g.size() > 2 && this.f8121k) {
                this.f8121k = false;
                this.f8122l = true;
                this.f8117g.set(2, 255);
                this.f8118h.set(2, Float.valueOf(0.0f));
            }
            if (i == 2 && f.floatValue() >= this.f8114d && this.f8122l) {
                this.f8122l = false;
                this.f8120j = true;
                this.f8117g.set(0, 255);
                this.f8118h.set(0, Float.valueOf(0.0f));
            }
        }
        if (this.f8118h.size() < 3) {
            List<Float> list = this.f8118h;
            if (list.get(list.size() - 1).floatValue() > this.f8114d * 0.75f) {
                this.f8117g.add(255);
                this.f8118h.add(Float.valueOf(0.0f));
            }
        }
        if (this.f8116f) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8114d = (i / 2) - this.f8113c;
    }

    public void setColor(int i) {
        this.f8112b = i;
    }

    public void setCoreRadius(int i) {
        this.f8113c = i;
    }

    public void setMaxWidth(int i) {
        this.f8114d = i;
    }

    public MicVoiceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public MicVoiceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8112b = -1;
        this.f8113c = 50.0f;
        this.f8114d = 255.0f;
        this.f8115e = 1.0f;
        this.f8117g = new ArrayList();
        this.f8118h = new ArrayList();
        m14357a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MicVoiceView, i, 0);
        this.f8112b = obtainStyledAttributes.getColor(R$styleable.MicVoiceView_diffuse_color, this.f8112b);
        this.f8113c = obtainStyledAttributes.getDimension(R$styleable.MicVoiceView_diffuse_coreRadius, this.f8113c);
        this.f8115e = obtainStyledAttributes.getFloat(R$styleable.MicVoiceView_diffuse_speed, this.f8115e);
        obtainStyledAttributes.recycle();
    }
}
