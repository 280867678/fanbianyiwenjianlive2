package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$styleable;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.FQPaintView */
/* loaded from: classes2.dex */
public class FQPaintView extends RelativeLayout implements View.OnTouchListener {

    /* renamed from: A */
    public float f5944A;

    /* renamed from: B */
    public boolean f5945B;

    /* renamed from: b */
    public Paint f5946b;

    /* renamed from: c */
    public Paint f5947c;

    /* renamed from: d */
    public String f5948d;

    /* renamed from: e */
    public String f5949e;

    /* renamed from: f */
    public int f5950f;

    /* renamed from: g */
    public int f5951g;

    /* renamed from: h */
    public AbstractC2293b f5952h;

    /* renamed from: i */
    public Rect f5953i;

    /* renamed from: j */
    public int f5954j;

    /* renamed from: k */
    public int f5955k;

    /* renamed from: l */
    public ImageView f5956l;

    /* renamed from: m */
    public float f5957m;

    /* renamed from: n */
    public float f5958n;

    /* renamed from: o */
    public float f5959o;

    /* renamed from: p */
    public float f5960p;

    /* renamed from: q */
    public float f5961q;

    /* renamed from: r */
    public float f5962r;

    /* renamed from: s */
    public float f5963s;

    /* renamed from: t */
    public float f5964t;

    /* renamed from: u */
    public float f5965u;

    /* renamed from: v */
    public float f5966v;

    /* renamed from: w */
    public float f5967w;

    /* renamed from: x */
    public int f5968x;

    /* renamed from: y */
    public int f5969y;

    /* renamed from: z */
    public float f5970z;

    /* renamed from: com.slzhibo.library.ui.view.custom.FQPaintView$a */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC2292a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserver$OnGlobalLayoutListenerC2292a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FQPaintView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            FQPaintView fQPaintView = FQPaintView.this;
            fQPaintView.f5954j = fQPaintView.getHeight();
            FQPaintView fQPaintView2 = FQPaintView.this;
            fQPaintView2.f5955k = fQPaintView2.getWidth();
            FQPaintView.this.f5953i = new Rect();
            FQPaintView fQPaintView3 = FQPaintView.this;
            fQPaintView3.f5961q = fQPaintView3.f5956l.getHeight();
            Paint paint = FQPaintView.this.f5947c;
            String str = FQPaintView.this.f5948d;
            paint.getTextBounds(str, 0, str.length(), FQPaintView.this.f5953i);
            FQPaintView fQPaintView4 = FQPaintView.this;
            fQPaintView4.f5957m = fQPaintView4.getPaddingStart() + (FQPaintView.this.f5953i.right - FQPaintView.this.f5953i.left) + FQPaintView.this.f5960p;
            FQPaintView fQPaintView5 = FQPaintView.this;
            fQPaintView5.f5958n = fQPaintView5.getPaddingTop() + FQPaintView.this.f5961q;
            FQPaintView fQPaintView6 = FQPaintView.this;
            fQPaintView6.f5966v = fQPaintView6.f5958n;
            FQPaintView fQPaintView7 = FQPaintView.this;
            fQPaintView7.f5959o = (((fQPaintView7.f5954j - FQPaintView.this.getPaddingBottom()) - FQPaintView.this.getPaddingTop()) - (FQPaintView.this.f5961q * 2.0f)) / (FQPaintView.this.f5969y - 1);
            FQPaintView fQPaintView8 = FQPaintView.this;
            fQPaintView8.f5967w = fQPaintView8.f5958n + (FQPaintView.this.f5959o * (FQPaintView.this.f5969y - 1));
            FQPaintView fQPaintView9 = FQPaintView.this;
            fQPaintView9.f5962r = (fQPaintView9.f5958n + (FQPaintView.this.f5959o * (FQPaintView.this.f5969y - 1))) - (FQPaintView.this.f5956l.getHeight() / 2);
            FQPaintView fQPaintView10 = FQPaintView.this;
            fQPaintView10.f5963s = fQPaintView10.f5958n - (FQPaintView.this.f5956l.getHeight() / 2);
            FQPaintView fQPaintView11 = FQPaintView.this;
            fQPaintView11.f5964t = fQPaintView11.f5957m - (FQPaintView.this.f5956l.getWidth() / 2);
            FQPaintView fQPaintView12 = FQPaintView.this;
            fQPaintView12.f5965u = (fQPaintView12.f5955k - FQPaintView.this.getPaddingEnd()) - FQPaintView.this.f5956l.getWidth();
            FQPaintView.this.f5956l.setY(FQPaintView.this.f5962r);
            FQPaintView fQPaintView13 = FQPaintView.this;
            fQPaintView13.f5970z = fQPaintView13.f5956l.getX();
            FQPaintView fQPaintView14 = FQPaintView.this;
            fQPaintView14.f5944A = fQPaintView14.f5956l.getY();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.FQPaintView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2293b {
        /* renamed from: a */
        void mo15532a();

        /* renamed from: a */
        void mo15531a(float f);
    }

    public FQPaintView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        m16586a(canvas);
        super.draw(canvas);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r7 != 3) goto L_0x00af;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f5945B
            if (r0 == 0) goto L_0x0006
            r6 = 0
            return r6
        L_0x0006:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            int r7 = r7.getAction()
            r2 = 1
            if (r7 == 0) goto L_0x00ab
            if (r7 == r2) goto L_0x00a5
            r3 = 2
            if (r7 == r3) goto L_0x0021
            r6 = 3
            if (r7 == r6) goto L_0x00a5
            goto L_0x00af
        L_0x0021:
            int r7 = r5.f5950f
            int r0 = r0 - r7
            int r7 = r5.f5951g
            int r1 = r1 - r7
            float r7 = r6.getY()
            float r4 = r5.f5962r
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 < 0) goto L_0x0037
            if (r1 <= 0) goto L_0x0037
            r6.setY(r4)
            goto L_0x0050
        L_0x0037:
            float r7 = r6.getY()
            float r4 = r5.f5963s
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 > 0) goto L_0x0047
            if (r1 >= 0) goto L_0x0047
            r6.setY(r4)
            goto L_0x0050
        L_0x0047:
            float r7 = r6.getY()
            float r1 = (float) r1
            float r7 = r7 + r1
            r6.setY(r7)
        L_0x0050:
            float r7 = r6.getX()
            float r1 = r5.f5965u
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 < 0) goto L_0x0060
            if (r0 <= 0) goto L_0x0060
            r6.setX(r1)
            goto L_0x0079
        L_0x0060:
            float r7 = r6.getX()
            float r1 = r5.f5964t
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 > 0) goto L_0x0070
            if (r0 >= 0) goto L_0x0070
            r6.setX(r1)
            goto L_0x0079
        L_0x0070:
            float r7 = r6.getX()
            float r0 = (float) r0
            float r7 = r7 + r0
            r6.setX(r7)
        L_0x0079:
            com.slzhibo.library.ui.view.custom.FQPaintView$b r7 = r5.f5952h
            if (r7 == 0) goto L_0x00af
            float r7 = r6.getY()
            int r6 = r6.getHeight()
            int r6 = r6 / r3
            float r6 = (float) r6
            float r7 = r7 + r6
            float r6 = r5.f5966v
            float r7 = r7 - r6
            float r0 = r5.f5967w
            float r0 = r0 - r6
            float r7 = r7 / r0
            r6 = 1065353216(0x3f800000, float:1.0)
            float r7 = r6 - r7
            r0 = 0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x0099
            r7 = 0
        L_0x0099:
            int r0 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x009e
            goto L_0x009f
        L_0x009e:
            r6 = r7
        L_0x009f:
            com.slzhibo.library.ui.view.custom.FQPaintView$b r7 = r5.f5952h
            r7.mo15531a(r6)
            goto L_0x00af
        L_0x00a5:
            com.slzhibo.library.ui.view.custom.FQPaintView$b r6 = r5.f5952h
            r6.mo15532a()
            goto L_0x00af
        L_0x00ab:
            r5.f5950f = r0
            r5.f5951g = r1
        L_0x00af:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.custom.FQPaintView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setFrozen(boolean z) {
        this.f5945B = z;
    }

    public void setMoveListener(AbstractC2293b bVar) {
        this.f5952h = bVar;
    }

    public FQPaintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FQPaintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m16585a(attributeSet);
    }

    /* renamed from: a */
    public final void m16585a(AttributeSet attributeSet) {
        setBackgroundColor(0);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.FQPaintView);
        this.f5960p = obtainStyledAttributes.getDimension(R$styleable.FQPaintView_fq_paint_text_line_offset, ConvertUtils.m10356a(15.0f));
        this.f5968x = obtainStyledAttributes.getResourceId(R$styleable.FQPaintView_fq_paint_button_drawable, -1);
        this.f5948d = obtainStyledAttributes.getString(R$styleable.FQPaintView_fq_paint_top_text);
        this.f5949e = obtainStyledAttributes.getString(R$styleable.FQPaintView_fq_paint_bottom_text);
        this.f5969y = obtainStyledAttributes.getInt(R$styleable.FQPaintView_fq_paint_line_count, 5);
        if (TextUtils.isEmpty(this.f5948d)) {
            this.f5948d = "";
        }
        if (TextUtils.isEmpty(this.f5949e)) {
            this.f5949e = "";
        }
        int color = obtainStyledAttributes.getColor(R$styleable.FQPaintView_fq_paint_line_color, -7829368);
        this.f5946b = new Paint();
        this.f5946b.setColor(color);
        this.f5946b.setStyle(Paint.Style.STROKE);
        int color2 = obtainStyledAttributes.getColor(R$styleable.FQPaintView_fq_paint_text_color, -7829368);
        this.f5947c = new Paint(1);
        this.f5947c.setColor(color2);
        this.f5947c.setTextSize(obtainStyledAttributes.getDimension(R$styleable.FQPaintView_fq_paint_text_size, ConvertUtils.m10354c(12.0f)));
        this.f5947c.setStyle(Paint.Style.FILL);
        this.f5956l = new ImageView(getContext());
        this.f5956l.setImageResource(this.f5968x);
        this.f5956l.setOnTouchListener(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        addView(this.f5956l, layoutParams);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC2292a());
    }

    /* renamed from: a */
    public void m16587a() {
        this.f5956l.setX(this.f5970z);
        this.f5956l.setY(this.f5944A);
    }

    /* renamed from: a */
    public final void m16586a(Canvas canvas) {
        for (int i = 0; i < this.f5969y; i++) {
            float f = i;
            canvas.drawLine(this.f5957m, this.f5958n + (this.f5959o * f), this.f5955k - getPaddingEnd(), this.f5958n + (this.f5959o * f), this.f5946b);
            if (i == 0) {
                float f2 = this.f5958n;
                Rect rect = this.f5953i;
                canvas.drawText(this.f5948d, getPaddingStart(), f2 + ((rect.bottom - rect.top) / 2) + (this.f5959o * f), this.f5947c);
            }
            if (i == this.f5969y - 1) {
                float f3 = this.f5958n;
                Rect rect2 = this.f5953i;
                canvas.drawText(this.f5949e, getPaddingStart(), f3 + ((rect2.bottom - rect2.top) / 2) + (this.f5959o * f), this.f5947c);
            }
        }
    }
}
