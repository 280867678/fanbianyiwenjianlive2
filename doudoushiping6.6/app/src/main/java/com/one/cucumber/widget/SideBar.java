package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.p014f.C0460a;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.tencent.rtmp.sharp.jni.QLog;

/* loaded from: classes4.dex */
public class SideBar extends TextView {

    /* renamed from: a */
    float f37575a;

    /* renamed from: b */
    private String[] f37576b;

    /* renamed from: c */
    private Paint f37577c;

    /* renamed from: d */
    private Paint f37578d;

    /* renamed from: e */
    private Paint f37579e;

    /* renamed from: f */
    private Canvas f37580f;

    /* renamed from: g */
    private int f37581g;

    /* renamed from: h */
    private int f37582h;

    /* renamed from: i */
    private int f37583i;

    /* renamed from: j */
    private float f37584j;

    /* renamed from: k */
    private float f37585k;

    /* renamed from: l */
    private int f37586l;

    /* renamed from: m */
    private int f37587m;

    /* renamed from: n */
    private AbstractC10978a f37588n;

    /* renamed from: com.one.cucumber.widget.SideBar$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10978a {
        /* renamed from: a */
        void mo35157a(int i, String str);
    }

    public SideBar(Context context) {
        this(context, null);
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f37576b = new String[]{C0460a.f1905ek, "B", "C", QLog.TAG_REPORTLEVEL_DEVELOPER, "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", C0460a.f1900ef, C0460a.f1912er, "U", C0460a.f1906el, "W", "X", "Y", "Z"};
        this.f37585k = 0.0f;
        this.f37586l = 1;
        this.f37587m = 6;
        m35158a(attributeSet);
    }

    /* renamed from: a */
    private void m35158a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C8607R.styleable.SideBar);
            this.f37586l = obtainStyledAttributes.getInteger(C8607R.styleable.SideBar_scaleSize, 1);
            this.f37587m = obtainStyledAttributes.getInteger(C8607R.styleable.SideBar_scaleItemCount, 6);
            this.f37584j = obtainStyledAttributes.getDimensionPixelSize(C8607R.styleable.SideBar_scaleWidth, m35159a(100));
            obtainStyledAttributes.recycle();
        }
        this.f37577c = new Paint(1);
        this.f37577c.setColor(getCurrentTextColor());
        this.f37577c.setTextSize(getTextSize());
        this.f37577c.setTextAlign(Paint.Align.CENTER);
        this.f37578d = new Paint(1);
        this.f37578d.setColor(getCurrentTextColor());
        this.f37578d.setTextSize(getTextSize() * (this.f37586l + 3));
        this.f37578d.setTextAlign(Paint.Align.CENTER);
        this.f37579e = new Paint(1);
        this.f37579e.setColor(getCurrentTextColor());
        this.f37579e.setTextSize(getTextSize() * (this.f37586l + 1));
        this.f37579e.setTextAlign(Paint.Align.CENTER);
    }

    public void setDataResource(String[] strArr) {
        this.f37576b = strArr;
        invalidate();
    }

    public void setOnStrSelectCallBack(AbstractC10978a aVar) {
        this.f37588n = aVar;
    }

    public void setScaleSize(int i) {
        this.f37586l = i;
        invalidate();
    }

    public void setScaleItemCount(int i) {
        this.f37587m = i;
        invalidate();
    }

    /* renamed from: a */
    private int m35159a(int i) {
        return (int) ((i * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.f37585k = 0.0f;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getX() > ((this.f37582h - getPaddingRight()) - this.f37575a) - 10.0f) {
                this.f37585k = 0.0f;
                invalidate();
                return true;
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getX() > ((this.f37582h - getPaddingRight()) - this.f37575a) - 10.0f) {
            this.f37585k = motionEvent.getY();
            invalidate();
            return true;
        }
        this.f37585k = 0.0f;
        invalidate();
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.f37580f = canvas;
        m35161a(this.f37585k);
    }

    /* renamed from: a */
    private void m35161a(float f) {
        int i;
        int i2 = -1;
        if (f != 0.0f) {
            int i3 = 0;
            while (true) {
                String[] strArr = this.f37576b;
                if (i3 >= strArr.length) {
                    break;
                }
                int i4 = i3 + 1;
                float f2 = this.f37581g * i4;
                if (f >= i * i3 && f < f2) {
                    AbstractC10978a aVar = this.f37588n;
                    if (aVar != null) {
                        aVar.mo35157a(i3, strArr[i3]);
                    }
                    Paint.FontMetrics fontMetrics = this.f37578d.getFontMetrics();
                    this.f37580f.drawText(this.f37576b[i3], ((this.f37582h - getPaddingRight()) - this.f37584j) - (fontMetrics.descent - fontMetrics.ascent), this.f37575a + (this.f37581g * i3), this.f37578d);
                    i2 = i3;
                }
                i3 = i4;
            }
        }
        m35160a(f, i2);
    }

    /* renamed from: a */
    private void m35160a(float f, int i) {
        int i2;
        int i3 = 0;
        if (i == -1) {
            this.f37582h = getMeasuredWidth();
            this.f37583i = getMeasuredHeight();
            this.f37581g = this.f37583i / this.f37576b.length;
            Paint.FontMetrics fontMetrics = this.f37577c.getFontMetrics();
            this.f37575a = fontMetrics.descent - fontMetrics.ascent;
            while (true) {
                String[] strArr = this.f37576b;
                if (i3 < strArr.length) {
                    this.f37580f.drawText(strArr[i3], this.f37582h - getPaddingRight(), this.f37575a + (this.f37581g * i3), this.f37577c);
                    i3++;
                } else {
                    return;
                }
            }
        } else {
            while (i3 < this.f37576b.length) {
                float f2 = this.f37575a;
                int i4 = this.f37581g;
                float f3 = (i4 * i3) + f2;
                if (i < i3) {
                    i2 = this.f37587m + i;
                } else {
                    i2 = i - this.f37587m;
                }
                float abs = 1.0f - Math.abs((f - f3) / ((f2 + (i4 * i2)) - f3));
                float paddingRight = this.f37582h - getPaddingRight();
                this.f37579e.setTextSize(getTextSize() + (getTextSize() * abs));
                float f4 = paddingRight - (this.f37584j * abs);
                if (f4 > paddingRight) {
                    this.f37580f.drawText(this.f37576b[i3], paddingRight, this.f37575a + (this.f37581g * i3), this.f37577c);
                } else {
                    this.f37580f.drawText(this.f37576b[i3], f4, this.f37575a + (this.f37581g * i3), this.f37579e);
                }
                i3++;
            }
        }
    }
}
