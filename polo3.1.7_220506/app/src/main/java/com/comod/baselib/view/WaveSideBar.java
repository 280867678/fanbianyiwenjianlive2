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
import android.view.MotionEvent;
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
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        float x = motionEvent.getX();
        this.f1579e = this.f1578d;
        this.f1580f = (int) ((y / this.f1590p) * this.f1577c.size());
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.f1595u = (int) y;
                    int i = this.f1579e;
                    int i2 = this.f1580f;
                    if (i != i2 && i2 >= 0 && i2 < this.f1577c.size()) {
                        int i3 = this.f1580f;
                        this.f1578d = i3;
                        AbstractC0895b bVar = this.f1576b;
                        if (bVar != null) {
                            bVar.m20110a(this.f1577c.get(i3));
                        }
                    }
                    invalidate();
                }
            }
            m20123a(0.0f);
            this.f1578d = -1;
        } else {
            double d = this.f1589o;
            double d2 = this.f1596v;
            Double.isNaN(d2);
            Double.isNaN(d);
            if (x < d - (d2 * 1.5d)) {
                return false;
            }
            this.f1595u = (int) y;
            m20123a(1.0f);
        }
        return true;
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
