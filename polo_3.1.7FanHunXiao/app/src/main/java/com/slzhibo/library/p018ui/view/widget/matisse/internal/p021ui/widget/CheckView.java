package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.p001v4.content.res.ResourcesCompat;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckView */
/* loaded from: classes2.dex */
public class CheckView extends View {

    /* renamed from: b */
    public boolean f8946b;

    /* renamed from: c */
    public boolean f8947c;

    /* renamed from: d */
    public int f8948d;

    /* renamed from: e */
    public Paint f8949e;

    /* renamed from: f */
    public Paint f8950f;

    /* renamed from: g */
    public TextPaint f8951g;

    /* renamed from: h */
    public Paint f8952h;

    /* renamed from: i */
    public Drawable f8953i;

    /* renamed from: j */
    public float f8954j;

    /* renamed from: k */
    public Rect f8955k;

    /* renamed from: l */
    public boolean f8956l = true;

    public CheckView(Context context) {
        super(context);
        m13735a(context);
    }

    private Rect getCheckRect() {
        if (this.f8955k == null) {
            float f = this.f8954j;
            int i = (int) (((f * 48.0f) / 2.0f) - ((16.0f * f) / 2.0f));
            float f2 = i;
            this.f8955k = new Rect(i, i, (int) ((f * 48.0f) - f2), (int) ((f * 48.0f) - f2));
        }
        return this.f8955k;
    }

    /* renamed from: a */
    public final void m13735a(Context context) {
        this.f8954j = context.getResources().getDisplayMetrics().density;
        this.f8949e = new Paint();
        this.f8949e.setAntiAlias(true);
        this.f8949e.setStyle(Paint.Style.STROKE);
        this.f8949e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.f8949e.setStrokeWidth(this.f8954j * 3.0f);
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.fq_item_checkCircle_borderColor});
        int color = obtainStyledAttributes.getColor(0, ResourcesCompat.getColor(getResources(), R$color.zhihu_item_checkCircle_borderColor, getContext().getTheme()));
        obtainStyledAttributes.recycle();
        this.f8949e.setColor(color);
        this.f8953i = ResourcesCompat.getDrawable(context.getResources(), R$drawable.fq_ic_matisse_check_white_18dp, context.getTheme());
    }

    /* renamed from: b */
    public final void m13734b() {
        if (this.f8952h == null) {
            this.f8952h = new Paint();
            this.f8952h.setAntiAlias(true);
            Paint paint = this.f8952h;
            float f = this.f8954j;
            paint.setShader(new RadialGradient((f * 48.0f) / 2.0f, (48.0f * f) / 2.0f, 19.0f * f, new int[]{Color.parseColor("#00000000"), Color.parseColor("#0D000000"), Color.parseColor("#0D000000"), Color.parseColor("#00000000")}, new float[]{0.21052632f, 0.5263158f, 0.68421054f, 1.0f}, Shader.TileMode.CLAMP));
        }
    }

    /* renamed from: c */
    public final void m13733c() {
        if (this.f8951g == null) {
            this.f8951g = new TextPaint();
            this.f8951g.setAntiAlias(true);
            this.f8951g.setColor(-1);
            this.f8951g.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            this.f8951g.setTextSize(this.f8954j * 12.0f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m13734b();
        float f = this.f8954j;
        canvas.drawCircle((f * 48.0f) / 2.0f, (f * 48.0f) / 2.0f, f * 19.0f, this.f8952h);
        float f2 = this.f8954j;
        canvas.drawCircle((f2 * 48.0f) / 2.0f, (f2 * 48.0f) / 2.0f, f2 * 11.5f, this.f8949e);
        if (this.f8946b) {
            if (this.f8948d != Integer.MIN_VALUE) {
                m13736a();
                float f3 = this.f8954j;
                canvas.drawCircle((f3 * 48.0f) / 2.0f, (48.0f * f3) / 2.0f, f3 * 11.0f, this.f8950f);
                m13733c();
                String valueOf = String.valueOf(this.f8948d);
                canvas.drawText(valueOf, ((int) (canvas.getWidth() - this.f8951g.measureText(valueOf))) / 2, ((int) ((canvas.getHeight() - this.f8951g.descent()) - this.f8951g.ascent())) / 2, this.f8951g);
            }
        } else if (this.f8947c) {
            m13736a();
            float f4 = this.f8954j;
            canvas.drawCircle((f4 * 48.0f) / 2.0f, (48.0f * f4) / 2.0f, f4 * 11.0f, this.f8950f);
            this.f8953i.setBounds(getCheckRect());
            this.f8953i.draw(canvas);
        }
        setAlpha(this.f8956l ? 1.0f : 0.5f);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (this.f8954j * 48.0f), AntiCollisionHashMap.MAXIMUM_CAPACITY);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setChecked(boolean z) {
        if (!this.f8946b) {
            this.f8947c = z;
            invalidate();
            return;
        }
        throw new IllegalStateException("CheckView is countable, call setCheckedNum() instead.");
    }

    public void setCheckedNum(int i) {
        if (!this.f8946b) {
            throw new IllegalStateException("CheckView is not countable, call setChecked() instead.");
        } else if (i == Integer.MIN_VALUE || i > 0) {
            this.f8948d = i;
            invalidate();
        } else {
            throw new IllegalArgumentException("checked num can't be negative.");
        }
    }

    public void setCountable(boolean z) {
        this.f8946b = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.f8956l != z) {
            this.f8956l = z;
            invalidate();
        }
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m13735a(context);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m13735a(context);
    }

    /* renamed from: a */
    public final void m13736a() {
        if (this.f8950f == null) {
            this.f8950f = new Paint();
            this.f8950f.setAntiAlias(true);
            this.f8950f.setStyle(Paint.Style.FILL);
            TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.fq_item_checkCircle_backgroundColor});
            int color = obtainStyledAttributes.getColor(0, ResourcesCompat.getColor(getResources(), R$color.zhihu_item_checkCircle_backgroundColor, getContext().getTheme()));
            obtainStyledAttributes.recycle();
            this.f8950f.setColor(color);
        }
    }
}
