package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.p022v7.widget.AppCompatEditText;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class PasswordEditText extends AppCompatEditText {

    /* renamed from: a */
    private Paint f37472a;

    /* renamed from: b */
    private int f37473b;

    /* renamed from: c */
    private int f37474c;

    /* renamed from: d */
    private int f37475d;

    /* renamed from: e */
    private int f37476e;

    /* renamed from: f */
    private int f37477f;

    /* renamed from: g */
    private int f37478g;

    /* renamed from: h */
    private int f37479h;

    /* renamed from: i */
    private int f37480i;

    /* renamed from: j */
    private int f37481j;

    /* renamed from: k */
    private AbstractC10960a f37482k;

    /* renamed from: com.one.cucumber.widget.PasswordEditText$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10960a {
        /* renamed from: a */
        void mo35222a(String str);
    }

    public PasswordEditText(Context context) {
        this(context, null);
    }

    public PasswordEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37474c = 6;
        this.f37475d = Color.parseColor("#d1d2d6");
        this.f37476e = 1;
        this.f37477f = 5;
        this.f37478g = this.f37475d;
        this.f37479h = 1;
        this.f37480i = this.f37478g;
        this.f37481j = 4;
        m35225b();
        m35229a(context, attributeSet);
        setInputType(128);
        setCursorVisible(false);
        setFocusable(false);
        setFocusableInTouchMode(false);
    }

    /* renamed from: a */
    private void m35229a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.PasswordEditText);
        this.f37479h = (int) obtainStyledAttributes.getDimension(C8607R.styleable.PasswordEditText_divisionLineSize, m35230a(this.f37479h));
        this.f37481j = (int) obtainStyledAttributes.getDimension(C8607R.styleable.PasswordEditText_passwordRadius, m35230a(this.f37481j));
        this.f37476e = (int) obtainStyledAttributes.getDimension(C8607R.styleable.PasswordEditText_bgSize, m35230a(this.f37476e));
        this.f37477f = (int) obtainStyledAttributes.getDimension(C8607R.styleable.PasswordEditText_bgCorner, m35230a(this.f37477f));
        this.f37475d = obtainStyledAttributes.getColor(C8607R.styleable.PasswordEditText_bgColor, this.f37475d);
        this.f37478g = obtainStyledAttributes.getColor(C8607R.styleable.PasswordEditText_divisionLineColor, this.f37478g);
        this.f37480i = obtainStyledAttributes.getColor(C8607R.styleable.PasswordEditText_passwordColor, this.f37478g);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    private void m35225b() {
        this.f37472a = new Paint();
        this.f37472a.setAntiAlias(true);
        this.f37472a.setDither(true);
    }

    /* renamed from: a */
    private int m35230a(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.f37474c;
        this.f37473b = (width - ((i - 1) * this.f37479h)) / i;
        m35228a(canvas);
        m35223c(canvas);
        m35224b(canvas);
    }

    /* renamed from: a */
    private void m35228a(Canvas canvas) {
        this.f37472a.setColor(this.f37475d);
        this.f37472a.setStyle(Paint.Style.STROKE);
        this.f37472a.setStrokeWidth(this.f37476e);
        int i = this.f37476e;
        RectF rectF = new RectF(i, i, getWidth() - this.f37476e, getHeight() - this.f37476e);
        int i2 = this.f37477f;
        if (i2 == 0) {
            canvas.drawRect(rectF, this.f37472a);
        } else {
            canvas.drawRoundRect(rectF, i2, i2, this.f37472a);
        }
    }

    /* renamed from: b */
    private void m35224b(Canvas canvas) {
        int length = getText().length();
        this.f37472a.setColor(this.f37480i);
        this.f37472a.setStyle(Paint.Style.FILL);
        for (int i = 0; i < length; i++) {
            int i2 = this.f37473b;
            canvas.drawCircle((this.f37479h * i) + (i * i2) + (i2 / 2) + this.f37476e, getHeight() / 2, this.f37481j, this.f37472a);
        }
    }

    /* renamed from: c */
    private void m35223c(Canvas canvas) {
        this.f37472a.setStrokeWidth(this.f37479h);
        this.f37472a.setColor(this.f37478g);
        int i = 0;
        while (i < this.f37474c - 1) {
            i++;
            int i2 = (this.f37479h * i) + (this.f37473b * i);
            int i3 = this.f37476e;
            float f = i2 + i3;
            canvas.drawLine(f, i3, f, getHeight() - this.f37476e, this.f37472a);
        }
    }

    /* renamed from: a */
    public void m35226a(String str) {
        String str2 = getText().toString().trim() + str;
        if (str2.length() <= this.f37474c) {
            setText(str2);
            if (str2.length() == this.f37474c) {
                postDelayed(new Runnable() { // from class: com.one.cucumber.widget.PasswordEditText.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PasswordEditText.this.f37482k.mo35222a(PasswordEditText.this.getText().toString());
                    }
                }, 200L);
            }
        }
    }

    /* renamed from: a */
    public void m35231a() {
        String trim = getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            setText(trim.substring(0, trim.length() - 1));
        }
    }

    public void setOnPasswordFullListener(AbstractC10960a aVar) {
        this.f37482k = aVar;
    }
}
