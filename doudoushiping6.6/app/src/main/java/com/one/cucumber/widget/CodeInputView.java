package com.one.cucumber.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.one.cucumber.C8607R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes4.dex */
public class CodeInputView extends View {

    /* renamed from: a */
    public static final int f36999a = 0;

    /* renamed from: b */
    public static final int f37000b = 1;

    /* renamed from: c */
    private Context f37001c;

    /* renamed from: d */
    private int f37002d;

    /* renamed from: e */
    private int f37003e;

    /* renamed from: f */
    private int f37004f;

    /* renamed from: g */
    private int f37005g;

    /* renamed from: i */
    private int f37007i;

    /* renamed from: j */
    private Paint f37008j;

    /* renamed from: k */
    private Paint f37009k;

    /* renamed from: l */
    private Paint f37010l;

    /* renamed from: m */
    private int f37011m;

    /* renamed from: n */
    private int f37012n;

    /* renamed from: q */
    private boolean f37015q;

    /* renamed from: r */
    private AbstractC10869a f37016r;

    /* renamed from: h */
    private int f37006h = 3;

    /* renamed from: o */
    private int f37013o = 0;

    /* renamed from: p */
    private String f37014p = "";

    /* renamed from: com.one.cucumber.widget.CodeInputView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10869a {
        /* renamed from: b */
        void mo35569b(String str);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.one.cucumber.widget.CodeInputView$b */
    /* loaded from: classes3.dex */
    @interface AbstractC10870b {
    }

    /* renamed from: a */
    private float m35577a(float f, float f2, float f3) {
        return (f2 * f3) / f;
    }

    /* renamed from: b */
    private float m35572b(float f, float f2, float f3) {
        return (f * f3) / f2;
    }

    public CodeInputView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m35576a(context);
    }

    /* renamed from: a */
    private void m35576a(Context context) {
        this.f37001c = context;
        this.f37007i = m35575a(context, 15.0f);
        this.f37004f = m35575a(context, 30.0f);
        this.f37005g = m35575a(context, 40.0f);
        this.f37003e = m35575a(context, 40.0f);
        int i = this.f37006h;
        this.f37002d = (this.f37004f * i) + ((i + 1) * this.f37007i);
        this.f37011m = m35575a(context, 2.0f);
        this.f37012n = getResources().getDisplayMetrics().widthPixels;
        this.f37008j = new Paint(1);
        this.f37008j.setStrokeWidth(this.f37011m);
        this.f37008j.setColor(getResources().getColor(C8607R.color.desc));
        this.f37009k = new Paint(1);
        this.f37009k.setTextSize(this.f37004f);
        this.f37009k.setTextAlign(Paint.Align.CENTER);
        this.f37009k.setColor(getResources().getColor(C8607R.color.title));
        this.f37010l = new Paint(1);
        this.f37010l.setTextSize(m35575a(context, 14.0f));
        this.f37010l.setColor(getResources().getColor(C8607R.color.desc));
    }

    public void setShowMode(int i) {
        this.f37013o = i;
        invalidate();
    }

    /* renamed from: a */
    private String m35573a(String str) {
        return str.substring(str.length() - 1);
    }

    public void setText(String str) {
        this.f37014p = str;
        if (this.f37016r != null) {
            int i = this.f37013o;
            if (i == 0) {
                if (str.length() >= 3) {
                    this.f37016r.mo35569b(str);
                }
            } else if (i == 1 && str.length() >= 12) {
                this.f37016r.mo35569b(str);
            }
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(i, this.f37003e);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f37013o;
        if (i == 0) {
            m35570b(canvas);
        } else if (i == 1) {
            m35574a(canvas);
        }
    }

    /* renamed from: a */
    private void m35574a(Canvas canvas) {
        Canvas canvas2;
        this.f37006h = 12;
        float b = m35572b(18.0f, 375.0f, this.f37012n);
        this.f37004f = (int) m35572b(20.0f, 375.0f, this.f37012n);
        this.f37007i = (int) m35572b(6.0f, 375.0f, this.f37012n);
        float b2 = (int) m35572b(1.0f, 375.0f, this.f37012n);
        float f = (1.0f * b) + b2;
        int i = this.f37004f;
        Point point = new Point((int) (((this.f37007i + i) * 0) + f + (i * 0)), this.f37003e);
        int i2 = this.f37004f;
        Point point2 = new Point((int) (((this.f37007i + i2) * 1) + f + (i2 * 0)), this.f37003e);
        int i3 = this.f37004f;
        Point point3 = new Point((int) (f + ((this.f37007i + i3) * 2) + (i3 * 0)), this.f37003e);
        float f2 = (2.0f * b) + b2;
        int i4 = this.f37004f;
        Point point4 = new Point((int) (((this.f37007i + i4) * 2) + f2 + (i4 * 1)), this.f37003e);
        int i5 = this.f37004f;
        Point point5 = new Point((int) (((this.f37007i + i5) * 3) + f2 + (i5 * 1)), this.f37003e);
        int i6 = this.f37004f;
        Point point6 = new Point((int) (f2 + ((this.f37007i + i6) * 4) + (i6 * 1)), this.f37003e);
        float f3 = (3.0f * b) + b2;
        int i7 = this.f37004f;
        Point point7 = new Point((int) (((this.f37007i + i7) * 4) + f3 + (i7 * 2)), this.f37003e);
        int i8 = this.f37004f;
        Point point8 = new Point((int) (((this.f37007i + i8) * 5) + f3 + (i8 * 2)), this.f37003e);
        int i9 = this.f37004f;
        Point point9 = new Point((int) (f3 + ((this.f37007i + i9) * 6) + (i9 * 2)), this.f37003e);
        float f4 = b2 + (b * 4.0f);
        int i10 = this.f37004f;
        Point point10 = new Point((int) (((this.f37007i + i10) * 6) + f4 + (i10 * 3)), this.f37003e);
        int i11 = this.f37004f;
        Point point11 = new Point((int) (((this.f37007i + i11) * 7) + f4 + (i11 * 3)), this.f37003e);
        int i12 = this.f37004f;
        Point point12 = new Point((int) (f4 + ((this.f37007i + i12) * 8) + (i12 * 3)), this.f37003e);
        int i13 = 0;
        Point[] pointArr = {point, point2, point3, point4, point5, point6, point7, point8, point9, point10, point11, point12};
        for (Point point13 : pointArr) {
            canvas.drawLine(point13.x, point13.y, point13.x + this.f37004f, point13.y, this.f37008j);
        }
        if (TextUtils.isEmpty(this.f37014p)) {
            canvas2 = canvas;
            canvas2.drawText(getResources().getString(C8607R.string.input_12_code), point.x, point.y - (m35575a(this.f37001c, 14.0f) / 2), this.f37010l);
        } else {
            canvas2 = canvas;
        }
        while (i13 < this.f37014p.length()) {
            int i14 = i13 + 1;
            canvas2.drawText(this.f37014p.substring(i13, i14), pointArr[i13].x + (this.f37004f / 2), this.f37003e - 20, this.f37009k);
            i13 = i14;
        }
    }

    /* renamed from: b */
    private void m35570b(Canvas canvas) {
        int i;
        this.f37006h = 3;
        int i2 = 0;
        int i3 = 0;
        while (i3 < this.f37006h) {
            int i4 = this.f37007i;
            float f = ((i4 + this.f37004f) * i3) + i4;
            int i5 = this.f37003e;
            i3++;
            canvas.drawLine(f, i5, (i4 + i) * i3, i5, this.f37008j);
        }
        if (TextUtils.isEmpty(this.f37014p)) {
            canvas.drawText(getResources().getString(C8607R.string.verification_code), this.f37007i, this.f37003e - (m35575a(this.f37001c, 14.0f) / 2), this.f37010l);
        }
        while (i2 < this.f37014p.length()) {
            int i6 = i2 + 1;
            String substring = this.f37014p.substring(i2, i6);
            int i7 = this.f37007i;
            int i8 = this.f37004f;
            canvas.drawText(substring, ((((i7 + i8) * i2) + i7) + ((i7 + i8) * i6)) / 2, this.f37003e - 20, this.f37009k);
            i2 = i6;
        }
    }

    /* renamed from: a */
    public static int m35575a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m35571b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setOnKeyOverListener(AbstractC10869a aVar) {
        this.f37016r = aVar;
    }
}
