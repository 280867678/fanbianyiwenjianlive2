package com.one.tomato.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.v4.content.ContextCompat;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.EditText;
import com.one.fq.ad.R;
import com.one.tomato.R$styleable;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class SeparatedEditText extends EditText {
    private b A;
    private Timer B;
    private TimerTask C;
    private Paint a;
    private Paint b;
    private Paint c;
    private Paint d;
    private Paint e;
    private RectF f;
    private RectF g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f192q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private boolean y;
    private CharSequence z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SeparatedEditText separatedEditText = SeparatedEditText.this;
            separatedEditText.y = !separatedEditText.y;
            SeparatedEditText.this.postInvalidate();
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(CharSequence charSequence);

        void b(CharSequence charSequence);
    }

    public SeparatedEditText(Context context) {
        this(context, null);
    }

    private void b() {
        setCursorVisible(false);
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.n)});
        this.b = new Paint();
        this.b.setAntiAlias(true);
        this.b.setColor(this.w);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setStrokeWidth(1.0f);
        this.c = new Paint();
        this.c.setAntiAlias(true);
        this.c.setColor(this.x);
        this.c.setStyle(Paint.Style.FILL_AND_STROKE);
        this.c.setStrokeWidth(1.0f);
        this.a = new Paint();
        this.a.setAntiAlias(true);
        this.a.setColor(this.v);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.o);
        this.d = new Paint();
        this.d.setAntiAlias(true);
        this.d.setColor(this.v);
        this.d.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(this.o);
        this.e = new Paint();
        this.e.setAntiAlias(true);
        this.e.setColor(this.t);
        this.e.setStyle(Paint.Style.FILL_AND_STROKE);
        this.e.setStrokeWidth(this.s);
        this.f = new RectF();
        this.g = new RectF();
        if (this.u == 1) {
            this.l = 0;
        }
        c();
    }

    private void c() {
        this.C = new a();
        this.B = new Timer();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.B == null) {
            c();
        }
        this.B.scheduleAtFixedRate(this.C, 0L, this.r);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B.cancel();
        this.B = null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        b(canvas);
        a(canvas, this.z);
        a(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.h = i;
        this.i = i2;
        if (this.u == 4) {
            int i5 = this.h;
            int i6 = this.l;
            int i7 = this.n;
            this.j = ((i5 - (i6 * (i7 - 1))) - ((this.o * i7) * 2)) / i7;
        } else {
            int i8 = this.h;
            int i9 = this.l;
            int i10 = this.n;
            this.j = (i8 - (i9 * (i10 + 1))) / i10;
        }
        int i11 = this.i;
        this.k = i11;
        this.f.set(0.0f, 0.0f, this.h, i11);
        this.c.setTextSize(this.j / 2);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.z = charSequence;
        invalidate();
        if (this.A == null) {
            return;
        }
        if (charSequence.length() == this.n) {
            this.A.a(charSequence);
        } else {
            this.A.b(charSequence);
        }
    }

    public void setBlockColor(int i) {
        this.w = i;
        postInvalidate();
    }

    public void setBorderColor(int i) {
        this.v = i;
        postInvalidate();
    }

    public void setBorderWidth(int i) {
        this.o = i;
        postInvalidate();
    }

    public void setCorner(int i) {
        this.m = i;
        postInvalidate();
    }

    public void setCursorColor(int i) {
        this.t = i;
        postInvalidate();
    }

    public void setCursorDuration(int i) {
        this.r = i;
        postInvalidate();
    }

    public void setCursorWidth(int i) {
        this.s = i;
        postInvalidate();
    }

    public void setMaxLength(int i) {
        this.n = i;
        postInvalidate();
    }

    public void setPassword(boolean z) {
        this.p = z;
        postInvalidate();
    }

    public void setShowCursor(boolean z) {
        this.f192q = z;
        postInvalidate();
    }

    public void setSpacing(int i) {
        this.l = i;
        postInvalidate();
    }

    public void setTextChangedListener(b bVar) {
        this.A = bVar;
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        this.x = i;
        postInvalidate();
    }

    public void setType(int i) {
        this.u = i;
        postInvalidate();
    }

    public SeparatedEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeparatedEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SeparatedEditText);
        this.p = obtainStyledAttributes.getBoolean(9, false);
        this.f192q = obtainStyledAttributes.getBoolean(12, true);
        this.v = obtainStyledAttributes.getColor(2, ContextCompat.getColor(getContext(), R.color.lignt_grey));
        this.w = obtainStyledAttributes.getColor(0, ContextCompat.getColor(getContext(), R.color.colorPrimary));
        this.x = obtainStyledAttributes.getColor(10, ContextCompat.getColor(getContext(), R.color.lignt_grey));
        this.t = obtainStyledAttributes.getColor(5, ContextCompat.getColor(getContext(), R.color.lignt_grey));
        this.m = (int) obtainStyledAttributes.getDimension(4, 0.0f);
        this.l = (int) obtainStyledAttributes.getDimension(1, 0.0f);
        this.u = obtainStyledAttributes.getInt(11, 1);
        this.n = obtainStyledAttributes.getInt(8, 6);
        this.r = obtainStyledAttributes.getInt(6, CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION);
        this.s = (int) obtainStyledAttributes.getDimension(7, 2.0f);
        this.o = (int) obtainStyledAttributes.getDimension(3, 5.0f);
        obtainStyledAttributes.recycle();
        b();
    }

    private void a(Canvas canvas) {
        if (this.u != 4 && !this.y && this.f192q && this.z.length() < this.n && hasFocus()) {
            int length = this.z.length() + 1;
            int i = this.j;
            int i2 = (this.l * length) + ((length - 1) * i) + (i / 2);
            int i3 = this.k;
            float f = i2;
            canvas.drawLine(f, i3 / 4, f, i3 - (i3 / 4), this.e);
        }
    }

    private void a(Canvas canvas, CharSequence charSequence) {
        int i;
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int i3 = i2 + 1;
            int i4 = (this.l * i3) + (this.j * i2);
            int measureText = (int) (((i / 2) + i4) - (this.c.measureText(String.valueOf(charSequence.charAt(i2))) / 2.0f));
            int descent = (int) (((this.k / 2) + 0) - ((this.c.descent() + this.c.ascent()) / 2.0f));
            int i5 = this.j;
            int i6 = i4 + (i5 / 2);
            int i7 = this.k;
            int i8 = (i7 / 2) + 0;
            int min = Math.min(i5, i7) / 6;
            if (this.u == 4) {
                int i9 = this.l;
                int i10 = (i9 / 2) + (i9 * i2);
                int i11 = this.j;
                float f = i10 + (i2 * i11) + (i11 / 2);
                int i12 = this.k;
                canvas.drawCircle(f, i12 / 2, (Math.min(i11, i12) / 2) + this.o, this.c);
            } else if (this.p) {
                canvas.drawCircle(i6, i8, min, this.c);
            } else {
                canvas.drawText(String.valueOf(charSequence.charAt(i2)), measureText, descent, this.c);
            }
            i2 = i3;
        }
    }

    public void a() {
        setText("");
    }

    private void b(Canvas canvas) {
        int i = 0;
        while (i < this.n) {
            RectF rectF = this.g;
            int i2 = this.l;
            int i3 = i + 1;
            int i4 = this.j;
            rectF.set((i2 * i3) + (i4 * i), 0.0f, (i2 * i3) + (i4 * i) + i4, this.k);
            int i5 = this.u;
            if (i5 == 2) {
                RectF rectF2 = this.g;
                int i6 = this.m;
                canvas.drawRoundRect(rectF2, i6, i6, this.b);
            } else if (i5 == 3) {
                RectF rectF3 = this.g;
                float f = rectF3.left;
                float f2 = rectF3.bottom;
                canvas.drawLine(f, f2, rectF3.right, f2, this.a);
            } else if (i5 == 1) {
                if (!(i == 0 || i == this.n)) {
                    RectF rectF4 = this.g;
                    float f3 = rectF4.left;
                    canvas.drawLine(f3, rectF4.top, f3, rectF4.bottom, this.a);
                }
            } else if (i5 == 4) {
                int i7 = this.l;
                int i8 = (i7 / 2) + (i7 * i);
                int i9 = this.j;
                float f4 = i8 + (i * i9) + (i9 / 2);
                int i10 = this.k;
                canvas.drawCircle(f4, i10 / 2, Math.min(i9, i10) / 2, this.d);
            }
            i = i3;
        }
        if (this.u == 1) {
            RectF rectF5 = this.f;
            int i11 = this.m;
            canvas.drawRoundRect(rectF5, i11, i11, this.a);
        }
    }
}
