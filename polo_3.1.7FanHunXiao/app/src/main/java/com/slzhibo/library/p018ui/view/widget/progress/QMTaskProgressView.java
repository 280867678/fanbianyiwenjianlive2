package com.slzhibo.library.p018ui.view.widget.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$string;
import com.slzhibo.library.R$styleable;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.progress.QMTaskProgressView */
/* loaded from: classes2.dex */
public class QMTaskProgressView extends View {

    /* renamed from: b */
    public float f9288b;

    /* renamed from: c */
    public int f9289c;

    /* renamed from: d */
    public int f9290d;

    /* renamed from: e */
    public float f9291e;

    /* renamed from: f */
    public float f9292f;

    /* renamed from: g */
    public Paint f9293g;

    /* renamed from: h */
    public Paint f9294h;

    /* renamed from: i */
    public float f9295i;

    /* renamed from: j */
    public int f9296j;

    /* renamed from: k */
    public int f9297k;

    /* renamed from: l */
    public int[] f9298l;

    /* renamed from: m */
    public int f9299m;

    /* renamed from: n */
    public RectF f9300n;

    /* renamed from: o */
    public boolean f9301o;

    /* renamed from: p */
    public LinearGradient f9302p;

    /* renamed from: q */
    public CharSequence f9303q;

    /* renamed from: r */
    public int f9304r;

    public QMTaskProgressView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m13414a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.QMTaskProgressView);
        this.f9299m = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_background_origin_color, -1);
        int color = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_background_color, Color.parseColor("#6699ff"));
        int color2 = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_background_gradient_color, Color.parseColor("#6699ff"));
        m13415a(color, color);
        this.f9296j = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_background_second_color, -3355444);
        this.f9288b = obtainStyledAttributes.getFloat(R$styleable.QMTaskProgressView_qm_radius, ConvertUtils.m10356a(6.0f));
        this.f9295i = obtainStyledAttributes.getFloat(R$styleable.QMTaskProgressView_qm_text_size, ConvertUtils.m10354c(8.0f));
        this.f9297k = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_text_color, -1);
        this.f9301o = obtainStyledAttributes.getBoolean(R$styleable.QMTaskProgressView_qm_enable_gradient, false);
        if (this.f9301o) {
            m13415a(color, color2);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final void m13412b(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.f9294h.descent() / 2.0f) + (this.f9294h.ascent() / 2.0f));
        if (this.f9303q == null) {
            this.f9303q = "";
        }
        float measureText = this.f9294h.measureText(this.f9303q.toString());
        this.f9294h.setColor(this.f9297k);
        this.f9294h.setTextSize(this.f9295i);
        canvas.drawText(this.f9303q.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f9294h);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m13413a(canvas);
        m13412b(canvas);
    }

    public void setMaxProgress(int i) {
        this.f9289c = i;
    }

    public void setProgressValue(int i) {
        int i2 = this.f9290d;
        if (i < i2) {
            i = i2;
        }
        this.f9292f = i;
        this.f9303q = getResources().getString(R$string.fq_qm_task_progress_text, Integer.valueOf(i), Integer.valueOf(this.f9289c));
        invalidate();
    }

    public QMTaskProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QMTaskProgressView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9292f = -1.0f;
        this.f9295i = ConvertUtils.m10354c(8.0f);
        this.f9304r = ConvertUtils.m10356a(1.0f);
        m13414a(context, attributeSet);
        m13416a();
    }

    /* renamed from: a */
    public final int[] m13415a(int i, int i2) {
        this.f9298l = new int[2];
        int[] iArr = this.f9298l;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    /* renamed from: a */
    public final void m13416a() {
        this.f9289c = 100;
        this.f9290d = 0;
        this.f9292f = 0.0f;
        this.f9293g = new Paint();
        this.f9293g.setAntiAlias(true);
        this.f9293g.setStyle(Paint.Style.FILL);
        this.f9294h = new Paint();
        this.f9294h.setAntiAlias(true);
        this.f9294h.setTextSize(this.f9295i);
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, this.f9294h);
        }
        invalidate();
    }

    /* renamed from: a */
    public final void m13413a(Canvas canvas) {
        this.f9300n = new RectF();
        if (this.f9288b == 0.0f) {
            this.f9288b = getMeasuredHeight() / 2;
        }
        RectF rectF = this.f9300n;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getMeasuredWidth();
        this.f9300n.bottom = getMeasuredHeight();
        this.f9293g.setShader(null);
        this.f9293g.setColor(this.f9299m);
        RectF rectF2 = this.f9300n;
        float f = this.f9288b;
        canvas.drawRoundRect(rectF2, f, f, this.f9293g);
        RectF rectF3 = this.f9300n;
        int i = this.f9304r;
        rectF3.set(i, i, getMeasuredWidth() - this.f9304r, getMeasuredHeight() - this.f9304r);
        if (this.f9301o) {
            this.f9291e = this.f9292f / (this.f9289c + 0.0f);
            int[] iArr = this.f9298l;
            int[] iArr2 = {iArr[0], iArr[1], this.f9296j};
            float f2 = this.f9291e;
            this.f9302p = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, iArr2, new float[]{0.0f, f2, f2 + 0.001f}, Shader.TileMode.CLAMP);
            this.f9293g.setShader(this.f9302p);
        } else {
            this.f9291e = this.f9292f / (this.f9289c + 0.0f);
            float measuredWidth = getMeasuredWidth();
            int[] iArr3 = {this.f9298l[0], this.f9296j};
            float f3 = this.f9291e;
            this.f9302p = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr3, new float[]{f3, f3 + 0.001f}, Shader.TileMode.CLAMP);
            this.f9293g.setColor(this.f9298l[0]);
            this.f9293g.setShader(this.f9302p);
        }
        RectF rectF4 = this.f9300n;
        float f4 = this.f9288b;
        canvas.drawRoundRect(rectF4, f4, f4, this.f9293g);
    }
}
