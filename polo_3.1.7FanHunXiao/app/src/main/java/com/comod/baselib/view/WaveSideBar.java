package com.comod.baselib.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import com.comod.baselib.R$array;
import com.comod.baselib.R$dimen;
import com.comod.baselib.R$styleable;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class WaveSideBar extends View {

    /* renamed from: A */
    public float f1574A;

    /* renamed from: B */
    public float f1575B;

    /* renamed from: b */
    public AbstractC0895b f1576b;

    /* renamed from: c */
    public List<String> f1577c;

    /* renamed from: d */
    public int f1578d;

    /* renamed from: e */
    public int f1579e;

    /* renamed from: f */
    public int f1580f;

    /* renamed from: g */
    public Paint f1581g;

    /* renamed from: h */
    public Paint f1582h;

    /* renamed from: i */
    public Paint f1583i;

    /* renamed from: j */
    public int f1584j;

    /* renamed from: k */
    public int f1585k;

    /* renamed from: l */
    public int f1586l;

    /* renamed from: m */
    public int f1587m;

    /* renamed from: n */
    public int f1588n;

    /* renamed from: o */
    public int f1589o;

    /* renamed from: p */
    public int f1590p;

    /* renamed from: q */
    public int f1591q;

    /* renamed from: r */
    public int f1592r;

    /* renamed from: s */
    public Path f1593s;

    /* renamed from: t */
    public Path f1594t;

    /* renamed from: u */
    public int f1595u;

    /* renamed from: v */
    public int f1596v;

    /* renamed from: w */
    public int f1597w;

    /* renamed from: x */
    public ValueAnimator f1598x;

    /* renamed from: y */
    public float f1599y;

    /* renamed from: z */
    public float f1600z;

    /* renamed from: com.comod.baselib.view.WaveSideBar$a */
    /* loaded from: classes.dex */
    public class C0894a implements ValueAnimator.AnimatorUpdateListener {
        public C0894a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaveSideBar.this.f1599y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (WaveSideBar.this.f1599y == 1.0f && WaveSideBar.this.f1579e != WaveSideBar.this.f1580f && WaveSideBar.this.f1580f >= 0 && WaveSideBar.this.f1580f < WaveSideBar.this.f1577c.size()) {
                WaveSideBar waveSideBar = WaveSideBar.this;
                waveSideBar.f1578d = waveSideBar.f1580f;
                if (WaveSideBar.this.f1576b != null) {
                    WaveSideBar.this.f1576b.m20110a((String) WaveSideBar.this.f1577c.get(WaveSideBar.this.f1580f));
                }
            }
            WaveSideBar.this.invalidate();
        }
    }

    /* renamed from: com.comod.baselib.view.WaveSideBar$b */
    /* loaded from: classes.dex */
    public interface AbstractC0895b {
        /* renamed from: a */
        void m20110a(String str);
    }

    public WaveSideBar(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
        if (r12 != 3) goto L_0x007f;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            float r0 = r12.getY()
            float r1 = r12.getX()
            int r2 = r11.f1578d
            r11.f1579e = r2
            int r2 = r11.f1590p
            float r2 = (float) r2
            float r2 = r0 / r2
            java.util.List<java.lang.String> r3 = r11.f1577c
            int r3 = r3.size()
            float r3 = (float) r3
            float r2 = r2 * r3
            int r2 = (int) r2
            r11.f1580f = r2
            int r12 = r12.getAction()
            r2 = 1
            if (r12 == 0) goto L_0x005f
            if (r12 == r2) goto L_0x0057
            r1 = 2
            if (r12 == r1) goto L_0x002d
            r0 = 3
            if (r12 == r0) goto L_0x0057
            goto L_0x007f
        L_0x002d:
            int r12 = (int) r0
            r11.f1595u = r12
            int r12 = r11.f1579e
            int r0 = r11.f1580f
            if (r12 == r0) goto L_0x0053
            if (r0 < 0) goto L_0x0053
            java.util.List<java.lang.String> r12 = r11.f1577c
            int r12 = r12.size()
            if (r0 >= r12) goto L_0x0053
            int r12 = r11.f1580f
            r11.f1578d = r12
            com.comod.baselib.view.WaveSideBar$b r0 = r11.f1576b
            if (r0 == 0) goto L_0x0053
            java.util.List<java.lang.String> r1 = r11.f1577c
            java.lang.Object r12 = r1.get(r12)
            java.lang.String r12 = (java.lang.String) r12
            r0.m20110a(r12)
        L_0x0053:
            r11.invalidate()
            goto L_0x007f
        L_0x0057:
            r12 = 0
            r11.m20123a(r12)
            r12 = -1
            r11.f1578d = r12
            goto L_0x007f
        L_0x005f:
            double r3 = (double) r1
            int r12 = r11.f1589o
            double r5 = (double) r12
            r7 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            int r12 = r11.f1596v
            double r9 = (double) r12
            java.lang.Double.isNaN(r9)
            double r9 = r9 * r7
            java.lang.Double.isNaN(r5)
            double r5 = r5 - r9
            int r12 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r12 >= 0) goto L_0x0077
            r12 = 0
            return r12
        L_0x0077:
            int r12 = (int) r0
            r11.f1595u = r12
            r12 = 1065353216(0x3f800000, float:1.0)
            r11.m20123a(r12)
        L_0x007f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.view.WaveSideBar.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public List<String> getLetters() {
        return this.f1577c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m20115c(canvas);
        m20113d(canvas);
        m20117b(canvas);
        m20121a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f1590p = View.MeasureSpec.getSize(i2);
        this.f1589o = getMeasuredWidth();
        this.f1591q = (this.f1590p - this.f1592r) / this.f1577c.size();
        this.f1600z = this.f1589o - (this.f1584j * 1.6f);
    }

    public void setLetters(List<String> list) {
        this.f1577c = list;
        invalidate();
    }

    public void setOnTouchLetterChangeListener(AbstractC0895b bVar) {
        this.f1576b = bVar;
    }

    public WaveSideBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m20117b(Canvas canvas) {
        int i = this.f1589o;
        int i2 = this.f1597w;
        this.f1575B = (i + i2) - (((this.f1596v * 2.0f) + (i2 * 2.0f)) * this.f1599y);
        this.f1594t.reset();
        this.f1594t.addCircle(this.f1575B, this.f1595u, this.f1597w, Path.Direction.CW);
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1594t.op(this.f1593s, Path.Op.DIFFERENCE);
        }
        this.f1594t.close();
        canvas.drawPath(this.f1594t, this.f1583i);
    }

    /* renamed from: c */
    public final void m20115c(Canvas canvas) {
        RectF rectF = new RectF();
        float f = this.f1600z;
        int i = this.f1584j;
        rectF.left = f - i;
        rectF.right = f + i;
        rectF.top = i / 2;
        rectF.bottom = this.f1590p - (i / 2);
        this.f1581g.reset();
        this.f1581g.setStyle(Paint.Style.FILL);
        this.f1581g.setColor(Color.parseColor("#F9F9F9"));
        this.f1581g.setAntiAlias(true);
        int i2 = this.f1584j;
        canvas.drawRoundRect(rectF, i2, i2, this.f1581g);
        this.f1581g.reset();
        this.f1581g.setStyle(Paint.Style.STROKE);
        this.f1581g.setColor(this.f1586l);
        this.f1581g.setAntiAlias(true);
        int i3 = this.f1584j;
        canvas.drawRoundRect(rectF, i3, i3, this.f1581g);
        for (int i4 = 0; i4 < this.f1577c.size(); i4++) {
            this.f1581g.reset();
            this.f1581g.setColor(this.f1586l);
            this.f1581g.setAntiAlias(true);
            this.f1581g.setTextSize(this.f1584j);
            this.f1581g.setTextAlign(Paint.Align.CENTER);
            Paint.FontMetrics fontMetrics = this.f1581g.getFontMetrics();
            float abs = (this.f1591q * i4) + (Math.abs((-fontMetrics.bottom) - fontMetrics.top) / 2.0f) + this.f1592r;
            if (i4 == this.f1578d) {
                this.f1574A = abs;
            } else {
                canvas.drawText(this.f1577c.get(i4), this.f1600z, abs, this.f1581g);
            }
        }
    }

    /* renamed from: d */
    public final void m20113d(Canvas canvas) {
        double d;
        double d2;
        double d3;
        this.f1593s.reset();
        this.f1593s.moveTo(this.f1589o, this.f1595u - (this.f1596v * 3));
        int i = this.f1595u;
        int i2 = this.f1596v;
        int i3 = i - (i2 * 2);
        double d4 = this.f1589o;
        double d5 = i2;
        double cos = Math.cos(0.7853981633974483d);
        Double.isNaN(d5);
        double d6 = d5 * cos;
        double d7 = this.f1599y;
        Double.isNaN(d7);
        Double.isNaN(d4);
        int i4 = (int) (d4 - (d6 * d7));
        double d8 = this.f1596v;
        double sin = Math.sin(0.7853981633974483d);
        Double.isNaN(d8);
        Double.isNaN(i3);
        float f = i4;
        this.f1593s.quadTo(this.f1589o, i3, f, (int) (d + (d8 * sin)));
        double d9 = this.f1589o;
        double d10 = this.f1596v * 1.8f;
        double sin2 = Math.sin(1.5707963267948966d);
        Double.isNaN(d10);
        double d11 = d10 * sin2;
        double d12 = this.f1599y;
        Double.isNaN(d12);
        Double.isNaN(d9);
        int i5 = (int) (d9 - (d11 * d12));
        int i6 = this.f1595u;
        int i7 = this.f1596v;
        int i8 = (i7 * 2) + i6;
        double cos2 = Math.cos(0.7853981633974483d);
        Double.isNaN(i7);
        Double.isNaN(i8);
        this.f1593s.quadTo(i5, i6, f, (int) (d2 - (d3 * cos2)));
        Path path = this.f1593s;
        int i9 = this.f1589o;
        path.quadTo(i9, i8, i9, i8 + this.f1596v);
        this.f1593s.close();
        canvas.drawPath(this.f1593s, this.f1583i);
    }

    public WaveSideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1578d = -1;
        this.f1581g = new Paint();
        this.f1582h = new Paint();
        this.f1583i = new Paint();
        this.f1593s = new Path();
        this.f1594t = new Path();
        m20122a(context, attributeSet);
    }

    /* renamed from: a */
    public final void m20122a(Context context, AttributeSet attributeSet) {
        this.f1577c = Arrays.asList(context.getResources().getStringArray(R$array.WaveSideBarLetters));
        this.f1586l = Color.parseColor("#969696");
        this.f1587m = Color.parseColor("#bef9b81b");
        this.f1588n = ContextCompat.getColor(context, 17170443);
        this.f1584j = context.getResources().getDimensionPixelSize(R$dimen.sideBarTextSize);
        this.f1585k = context.getResources().getDimensionPixelSize(R$dimen.sideBarHintTextSize);
        this.f1592r = context.getResources().getDimensionPixelSize(R$dimen.sideBarPadding);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.WaveSideBar);
            this.f1586l = obtainStyledAttributes.getColor(R$styleable.WaveSideBar_barTextColor, this.f1586l);
            this.f1588n = obtainStyledAttributes.getColor(R$styleable.WaveSideBar_barChooseTextColor, this.f1588n);
            this.f1584j = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WaveSideBar_barTextSize, this.f1584j);
            this.f1585k = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WaveSideBar_barHintTextSize, this.f1585k);
            this.f1587m = obtainStyledAttributes.getColor(R$styleable.WaveSideBar_barBackgroundColor, this.f1587m);
            this.f1596v = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WaveSideBar_barRadius, context.getResources().getDimensionPixelSize(R$dimen.sideBarRadius));
            this.f1597w = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WaveSideBar_barCircleRadius, context.getResources().getDimensionPixelSize(R$dimen.sideBarCircleRadius));
            obtainStyledAttributes.recycle();
        }
        this.f1583i = new Paint();
        this.f1583i.setAntiAlias(true);
        this.f1583i.setStyle(Paint.Style.FILL);
        this.f1583i.setColor(this.f1587m);
        this.f1582h.setAntiAlias(true);
        this.f1582h.setColor(this.f1588n);
        this.f1582h.setStyle(Paint.Style.FILL);
        this.f1582h.setTextSize(this.f1585k);
        this.f1582h.setTextAlign(Paint.Align.CENTER);
    }

    /* renamed from: a */
    public final void m20121a(Canvas canvas) {
        if (this.f1578d != -1) {
            this.f1581g.reset();
            this.f1581g.setColor(this.f1588n);
            this.f1581g.setTextSize(this.f1584j);
            this.f1581g.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(this.f1577c.get(this.f1578d), this.f1600z, this.f1574A, this.f1581g);
            if (this.f1599y >= 0.9f) {
                Paint.FontMetrics fontMetrics = this.f1582h.getFontMetrics();
                canvas.drawText(this.f1577c.get(this.f1578d), this.f1575B, this.f1595u + (Math.abs((-fontMetrics.bottom) - fontMetrics.top) / 2.0f), this.f1582h);
            }
        }
    }

    /* renamed from: a */
    public final void m20123a(float f) {
        if (this.f1598x == null) {
            this.f1598x = new ValueAnimator();
        }
        this.f1598x.cancel();
        this.f1598x.setFloatValues(f);
        this.f1598x.addUpdateListener(new C0894a());
        this.f1598x.start();
    }
}
