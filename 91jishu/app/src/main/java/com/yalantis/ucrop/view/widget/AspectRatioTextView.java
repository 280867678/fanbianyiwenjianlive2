package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.yalantis.ucrop.C6836a;
import com.yalantis.ucrop.C6837b;
import com.yalantis.ucrop.C6843h;
import com.yalantis.ucrop.p388l.C6850a;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends TextView {

    /* renamed from: a */
    private final Rect f28623a;

    /* renamed from: b */
    private Paint f28624b;

    /* renamed from: c */
    private int f28625c;

    /* renamed from: d */
    private float f28626d;

    /* renamed from: e */
    private String f28627e;

    /* renamed from: f */
    private float f28628f;

    /* renamed from: g */
    private float f28629g;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28623a = new Rect();
        m2581c(context.obtainStyledAttributes(attributeSet, C6843h.f28426K));
    }

    /* renamed from: a */
    private void m2583a(int i) {
        Paint paint = this.f28624b;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i, C0464b.m24647b(getContext(), C6836a.f28368j)}));
    }

    /* renamed from: c */
    private void m2581c(TypedArray typedArray) {
        setGravity(1);
        this.f28627e = typedArray.getString(C6843h.f28427L);
        this.f28628f = typedArray.getFloat(C6843h.f28428M, 0.0f);
        float f = typedArray.getFloat(C6843h.f28429N, 0.0f);
        this.f28629g = f;
        float f2 = this.f28628f;
        if (f2 == 0.0f || f == 0.0f) {
            this.f28626d = 0.0f;
        } else {
            this.f28626d = f2 / f;
        }
        this.f28625c = getContext().getResources().getDimensionPixelSize(C6837b.f28377h);
        Paint paint = new Paint(1);
        this.f28624b = paint;
        paint.setStyle(Paint.Style.FILL);
        m2580d();
        m2583a(getResources().getColor(C6836a.f28369k));
        typedArray.recycle();
    }

    /* renamed from: d */
    private void m2580d() {
        setText(!TextUtils.isEmpty(this.f28627e) ? this.f28627e : String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f28628f), Integer.valueOf((int) this.f28629g)));
    }

    /* renamed from: e */
    private void m2579e() {
        if (this.f28626d != 0.0f) {
            float f = this.f28628f;
            float f2 = this.f28629g;
            this.f28628f = f2;
            this.f28629g = f;
            this.f28626d = f2 / f;
        }
    }

    /* renamed from: b */
    public float m2582b(boolean z) {
        if (z) {
            m2579e();
            m2580d();
        }
        return this.f28626d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f28623a);
            Rect rect = this.f28623a;
            int i = rect.bottom;
            int i2 = this.f28625c;
            canvas.drawCircle((rect.right - rect.left) / 2.0f, i - i2, i2 / 2, this.f28624b);
        }
    }

    public void setActiveColor(int i) {
        m2583a(i);
        invalidate();
    }

    public void setAspectRatio(C6850a c6850a) {
        this.f28627e = c6850a.m2708l();
        this.f28628f = c6850a.m2710C();
        float m2709D = c6850a.m2709D();
        this.f28629g = m2709D;
        float f = this.f28628f;
        if (f == 0.0f || m2709D == 0.0f) {
            this.f28626d = 0.0f;
        } else {
            this.f28626d = f / m2709D;
        }
        m2580d();
    }
}
