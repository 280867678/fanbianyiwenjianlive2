package com.one.cucumber.widget;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class RankView extends View {

    /* renamed from: a */
    public static final int f37523a = 5;

    /* renamed from: b */
    public static final int f37524b = 0;

    /* renamed from: c */
    private int f37527c;

    /* renamed from: d */
    private int f37528d;

    /* renamed from: e */
    private int f37529e;

    /* renamed from: f */
    private int f37530f;

    /* renamed from: g */
    private int f37531g;

    /* renamed from: k */
    private String[] f37535k;

    /* renamed from: r */
    private AbstractC10972a f37542r;

    /* renamed from: s */
    private int f37543s;

    /* renamed from: t */
    private int f37544t;

    /* renamed from: w */
    private float f37547w;

    /* renamed from: x */
    private Context f37548x;

    /* renamed from: l */
    private int f37536l = 0;

    /* renamed from: m */
    private int f37537m = 0;

    /* renamed from: n */
    private int[] f37538n = new int[2];

    /* renamed from: q */
    private String[] f37541q = new String[2];

    /* renamed from: u */
    private int f37545u = 5;

    /* renamed from: y */
    private RectF f37549y = new RectF();

    /* renamed from: z */
    private RectF f37550z = new RectF();

    /* renamed from: A */
    private RectF f37525A = new RectF();

    /* renamed from: B */
    private RectF f37526B = new RectF();

    /* renamed from: o */
    private int f37539o = getResources().getColor(C8607R.color.label_show);

    /* renamed from: p */
    private int f37540p = getResources().getColor(C8607R.color.theme);

    /* renamed from: h */
    private Paint f37532h = new Paint(1);

    /* renamed from: i */
    private Paint f37533i = new Paint(1);

    /* renamed from: j */
    private Paint f37534j = new Paint(1);

    /* renamed from: v */
    private ValueAnimator f37546v = new ValueAnimator();

    /* renamed from: com.one.cucumber.widget.RankView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10972a {
        /* renamed from: a */
        void mo35197a(RankView rankView, int i);
    }

    /* renamed from: a */
    private float m35210a(float f, float f2, float f3) {
        return (f2 * f3) / f;
    }

    /* renamed from: b */
    private float m35202b(float f, float f2, float f3) {
        return (f * f3) / f2;
    }

    public RankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37548x = context;
        this.f37538n[0] = getResources().getColor(C8607R.color.title);
        this.f37538n[1] = getResources().getColor(C8607R.color.desc);
        this.f37527c = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
        this.f37529e = (int) m35210a(335.0f, 34.0f, this.f37527c);
        this.f37528d = (int) m35210a(34.0f, 335.0f, this.f37529e);
        this.f37531g = (int) m35210a(335.0f, 105.0f, this.f37528d);
        this.f37530f = (int) m35210a(24.0f, 105.0f, this.f37531g);
        this.f37528d -= ((int) m35210a(335.0f, 10.0f, this.f37528d)) * 2;
        this.f37532h.setStyle(Paint.Style.FILL);
        this.f37532h.setColor(this.f37539o);
        this.f37533i.setStyle(Paint.Style.FILL);
        this.f37533i.setColor(this.f37540p);
        this.f37534j.setColor(this.f37538n[0]);
        this.f37534j.setTextSize(m35207a(context, 14.0f));
        this.f37534j.setTextAlign(Paint.Align.CENTER);
        this.f37546v.setDuration(300L);
        this.f37546v.setFloatValues(0.0f, 1.0f);
        this.f37546v.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.RankView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RankView.this.f37547w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RankView.this.invalidate();
            }
        });
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            this.f37528d = View.MeasureSpec.getSize(i);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            this.f37529e = View.MeasureSpec.getSize(i);
        }
        setMeasuredDimension(this.f37528d, this.f37529e);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        String[] strArr = this.f37535k;
        if (strArr != null && strArr.length != 0) {
            this.f37549y.set(0.0f, 0.0f, this.f37528d, this.f37529e);
            this.f37532h.setColor(this.f37539o);
            RectF rectF = this.f37549y;
            int i = this.f37529e;
            canvas.drawRoundRect(rectF, i >> 1, i >> 1, this.f37532h);
            int i2 = 0;
            if (this.f37545u <= 0) {
                this.f37545u = 0;
            }
            this.f37543s = (int) m35210a(335.0f, this.f37545u, this.f37528d);
            int i3 = this.f37528d;
            int i4 = this.f37543s;
            this.f37544t = (i3 - (i4 * 2)) / this.f37535k.length;
            RectF rectF2 = this.f37550z;
            int i5 = this.f37537m;
            int i6 = this.f37544t;
            rectF2.set((i5 * i6) + i4, i4, ((i5 + 1) * i6) + i4, this.f37529e - i4);
            this.f37550z.offset(this.f37544t * this.f37547w * (this.f37536l - this.f37537m), 0.0f);
            if (this.f37541q[0] == null) {
                this.f37533i.setShader(null);
                this.f37533i.setColor(this.f37540p);
            } else {
                this.f37533i.setShader(new LinearGradient(this.f37550z.left, this.f37550z.top, this.f37550z.right, this.f37550z.bottom, Color.parseColor(this.f37541q[0]), Color.parseColor(this.f37541q[1]), Shader.TileMode.CLAMP));
            }
            RectF rectF3 = this.f37550z;
            int i7 = this.f37529e;
            int i8 = this.f37543s;
            canvas.drawRoundRect(rectF3, (i7 - (i8 * 2)) >> 1, (i7 - (i8 * 2)) >> 1, this.f37533i);
            this.f37534j.setColor(this.f37538n[0]);
            if (this.f37536l == this.f37537m) {
                int i9 = 0;
                while (i9 < this.f37535k.length) {
                    if (this.f37536l == i9) {
                        this.f37534j.setColor(this.f37538n[0]);
                    } else {
                        this.f37534j.setColor(this.f37538n[1]);
                    }
                    RectF rectF4 = this.f37525A;
                    int i10 = this.f37543s;
                    int i11 = this.f37544t;
                    int i12 = i9 + 1;
                    rectF4.set((i11 * i9) + i10, i10, (i11 * i12) + i10, this.f37529e - i10);
                    canvas.drawText(this.f37535k[i9], this.f37525A.centerX(), this.f37525A.centerY() + (m35207a(this.f37548x, 9.0f) * 0.618f), this.f37534j);
                    i9 = i12;
                }
                return;
            }
            while (i2 < this.f37535k.length) {
                RectF rectF5 = this.f37526B;
                int i13 = this.f37543s;
                int i14 = this.f37544t;
                int i15 = i2 + 1;
                rectF5.set((i14 * i2) + i13, i13, (i14 * i15) + i13, this.f37529e - i13);
                if (this.f37536l == i2) {
                    this.f37534j.setColor(m35211a(1.0f - this.f37547w));
                    canvas.drawText(this.f37535k[i2], this.f37526B.centerX(), this.f37526B.centerY() + (m35207a(this.f37548x, 9.0f) * 0.618f), this.f37534j);
                } else if (this.f37537m == i2) {
                    this.f37534j.setColor(m35211a(this.f37547w));
                    canvas.drawText(this.f37535k[i2], this.f37526B.centerX(), this.f37526B.centerY() + (m35207a(this.f37548x, 9.0f) * 0.618f), this.f37534j);
                } else {
                    this.f37534j.setColor(this.f37538n[1]);
                    canvas.drawText(this.f37535k[i2], this.f37526B.centerX(), this.f37526B.centerY() + (m35207a(this.f37548x, 9.0f) * 0.618f), this.f37534j);
                }
                i2 = i15;
            }
        }
    }

    /* renamed from: a */
    private int m35211a(float f) {
        int[] iArr = this.f37538n;
        return ((Integer) new ArgbEvaluator().evaluate(f, Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]))).intValue();
    }

    /* renamed from: a */
    public void m35209a(int i) {
        String[] strArr = this.f37535k;
        if (i > strArr.length - 1) {
            i = strArr.length - 1;
        }
        this.f37536l = i;
        invalidate();
    }

    public int getSize() {
        String[] strArr = this.f37535k;
        if (strArr != null) {
            return strArr.length;
        }
        return -1;
    }

    /* renamed from: b */
    public RankView m35201b(int i) {
        this.f37540p = i;
        return this;
    }

    /* renamed from: c */
    public RankView m35199c(int i) {
        this.f37539o = i;
        return this;
    }

    /* renamed from: a */
    public RankView m35208a(int i, int i2) {
        int[] iArr = this.f37538n;
        iArr[0] = i;
        iArr[1] = i2;
        return this;
    }

    /* renamed from: d */
    public RankView m35198d(int i) {
        this.f37545u = i;
        return this;
    }

    /* renamed from: a */
    public RankView m35204a(String str, String str2) {
        String[] strArr = this.f37541q;
        strArr[0] = str;
        strArr[1] = str2;
        return this;
    }

    /* renamed from: a */
    public RankView m35203a(String[] strArr) {
        this.f37535k = strArr;
        invalidate();
        return this;
    }

    /* renamed from: a */
    public void m35212a() {
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f37537m = this.f37536l;
        } else if (action == 1) {
            int i = ((int) (x - this.f37543s)) / this.f37544t;
            AbstractC10972a aVar = this.f37542r;
            if (!(aVar == null || i == this.f37536l)) {
                aVar.mo35197a(this, i);
            }
            m35209a(i);
            this.f37546v.start();
        }
        return true;
    }

    /* renamed from: a */
    public RankView m35206a(AbstractC10972a aVar) {
        this.f37542r = aVar;
        return this;
    }

    /* renamed from: a */
    private int m35207a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    private int m35200b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
