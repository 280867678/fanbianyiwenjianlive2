package com.slzhibo.library.p018ui.view.widget.progress;

import android.animation.ValueAnimator;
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
import android.view.animation.LinearInterpolator;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.p018ui.view.custom.YYLikeSeatView;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.progress.YYLikeSeatProgressView */
/* loaded from: classes2.dex */
public class YYLikeSeatProgressView extends View {

    /* renamed from: b */
    public float f9305b;

    /* renamed from: c */
    public int f9306c;

    /* renamed from: d */
    public float f9307d;

    /* renamed from: e */
    public float f9308e;

    /* renamed from: f */
    public Paint f9309f;

    /* renamed from: g */
    public Paint f9310g;

    /* renamed from: h */
    public float f9311h;

    /* renamed from: i */
    public int f9312i;

    /* renamed from: j */
    public int f9313j;

    /* renamed from: k */
    public int f9314k;

    /* renamed from: l */
    public RectF f9315l;

    /* renamed from: m */
    public LinearGradient f9316m;

    /* renamed from: n */
    public CharSequence f9317n;

    /* renamed from: o */
    public int f9318o;

    /* renamed from: p */
    public int f9319p;

    /* renamed from: q */
    public int f9320q;

    /* renamed from: r */
    public ValueAnimator f9321r;

    /* renamed from: s */
    public YYLikeSeatView.AbstractC2388a f9322s;

    /* renamed from: t */
    public boolean f9323t;

    /* renamed from: u */
    public String f9324u;

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.YYLikeSeatProgressView$a */
    /* loaded from: classes2.dex */
    public class C2976a implements ValueAnimator.AnimatorUpdateListener {
        public C2976a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            YYLikeSeatProgressView yYLikeSeatProgressView = YYLikeSeatProgressView.this;
            yYLikeSeatProgressView.f9308e = (int) (yYLikeSeatProgressView.f9306c * (1.0f - floatValue));
            YYLikeSeatProgressView.this.invalidate();
            if (YYLikeSeatProgressView.this.f9308e == 0.0f && YYLikeSeatProgressView.this.f9323t) {
                YYLikeSeatProgressView.this.f9323t = false;
                if (YYLikeSeatProgressView.this.f9322s != null) {
                    YYLikeSeatProgressView.this.f9322s.onFinish();
                }
            }
        }
    }

    public YYLikeSeatProgressView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m13409a(canvas);
        m13403b(canvas);
    }

    public void setCurrentText(String str) {
        this.f9317n = str;
        invalidate();
    }

    public void setListener(YYLikeSeatView.AbstractC2388a aVar) {
        this.f9322s = aVar;
    }

    public void setUserId(String str) {
        this.f9324u = str;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            this.f9308e = this.f9306c;
        }
    }

    public YYLikeSeatProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m13403b(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.f9310g.descent() / 2.0f) + (this.f9310g.ascent() / 2.0f));
        if (this.f9317n == null) {
            this.f9317n = "";
        }
        float measureText = this.f9310g.measureText(this.f9317n.toString());
        this.f9310g.setColor(this.f9312i);
        this.f9310g.setTextSize(this.f9311h);
        canvas.drawText(this.f9317n.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f9310g);
    }

    /* renamed from: c */
    public final void m13401c() {
        this.f9321r = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(5000L);
        this.f9321r.setInterpolator(new LinearInterpolator());
        this.f9321r.addUpdateListener(new C2976a());
    }

    public YYLikeSeatProgressView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9308e = -1.0f;
        this.f9311h = ConvertUtils.m10354c(10.0f);
        this.f9318o = 0;
        this.f9323t = true;
        m13410a(context, attributeSet);
        m13411a();
    }

    /* renamed from: a */
    public final void m13410a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.YYLikeSeatProgressView);
        this.f9313j = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_background_origin_color, -1);
        this.f9319p = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_background_gradient1_color, Color.parseColor("#6699ff"));
        this.f9320q = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_background_gradient2_color, -3355444);
        this.f9305b = obtainStyledAttributes.getFloat(R$styleable.YYLikeSeatProgressView_yy_radius, getMeasuredHeight() / 2);
        this.f9311h = obtainStyledAttributes.getDimension(R$styleable.YYLikeSeatProgressView_yy_text_size, ConvertUtils.m10354c(10.0f));
        this.f9312i = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_yy_text_color, -1);
        this.f9318o = obtainStyledAttributes.getInt(R$styleable.YYLikeSeatProgressView_yy_stork_width, 0);
        this.f9314k = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_background_unfinished_color, -7829368);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public void m13404b() {
        ValueAnimator valueAnimator = this.f9321r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* renamed from: a */
    public final void m13411a() {
        this.f9306c = 100;
        this.f9308e = this.f9306c;
        this.f9309f = new Paint();
        this.f9309f.setAntiAlias(true);
        this.f9309f.setStyle(Paint.Style.FILL);
        this.f9310g = new Paint();
        this.f9310g.setAntiAlias(true);
        this.f9310g.setTextSize(this.f9311h);
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, this.f9310g);
        }
        m13401c();
        invalidate();
    }

    /* renamed from: a */
    public final void m13409a(Canvas canvas) {
        this.f9315l = new RectF();
        if (this.f9305b == 0.0f) {
            this.f9305b = getMeasuredHeight() / 2;
        }
        RectF rectF = this.f9315l;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getMeasuredWidth();
        this.f9315l.bottom = getMeasuredHeight();
        this.f9309f.setShader(null);
        this.f9309f.setColor(this.f9313j);
        RectF rectF2 = this.f9315l;
        float f = this.f9305b;
        canvas.drawRoundRect(rectF2, f, f, this.f9309f);
        RectF rectF3 = this.f9315l;
        int i = this.f9318o;
        rectF3.set(i, i, getMeasuredWidth() - this.f9318o, getMeasuredHeight() - this.f9318o);
        this.f9307d = this.f9308e / (this.f9306c * 1.0f);
        int[] iArr = {this.f9319p, this.f9320q, this.f9314k};
        float f2 = this.f9307d;
        this.f9316m = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, iArr, new float[]{0.0f, f2, f2}, Shader.TileMode.CLAMP);
        this.f9309f.setShader(this.f9316m);
        RectF rectF4 = this.f9315l;
        float f3 = this.f9305b;
        canvas.drawRoundRect(rectF4, f3, f3, this.f9309f);
    }

    /* renamed from: a */
    public void m13405a(boolean z) {
        YYLikeSeatView.AbstractC2388a aVar = this.f9322s;
        if (aVar != null) {
            aVar.mo16046a(z, this.f9324u);
        }
        this.f9323t = true;
        this.f9321r.start();
    }
}
