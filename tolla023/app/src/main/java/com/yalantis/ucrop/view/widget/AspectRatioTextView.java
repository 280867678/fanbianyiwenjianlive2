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
import com.yalantis.ucrop.C7178a;
import com.yalantis.ucrop.C7179b;
import com.yalantis.ucrop.C7185h;
import com.yalantis.ucrop.p393l.C7192a;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends TextView {

    /* renamed from: a */
    private final Rect f29381a;

    /* renamed from: b */
    private Paint f29382b;

    /* renamed from: c */
    private int f29383c;

    /* renamed from: d */
    private float f29384d;

    /* renamed from: e */
    private String f29385e;

    /* renamed from: f */
    private float f29386f;

    /* renamed from: g */
    private float f29387g;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29381a = new Rect();
        m2710c(context.obtainStyledAttributes(attributeSet, C7185h.f29184K));
    }

    /* renamed from: a */
    private void m2712a(int i) {
        Paint paint = this.f29382b;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i, C0464b.m25682b(getContext(), C7178a.f29126j)}));
    }

    /* renamed from: c */
    private void m2710c(TypedArray typedArray) {
        setGravity(1);
        this.f29385e = typedArray.getString(C7185h.f29185L);
        this.f29386f = typedArray.getFloat(C7185h.f29186M, 0.0f);
        float f = typedArray.getFloat(C7185h.f29187N, 0.0f);
        this.f29387g = f;
        float f2 = this.f29386f;
        if (f2 == 0.0f || f == 0.0f) {
            this.f29384d = 0.0f;
        } else {
            this.f29384d = f2 / f;
        }
        this.f29383c = getContext().getResources().getDimensionPixelSize(C7179b.f29135h);
        Paint paint = new Paint(1);
        this.f29382b = paint;
        paint.setStyle(Paint.Style.FILL);
        m2709d();
        m2712a(getResources().getColor(C7178a.f29127k));
        typedArray.recycle();
    }

    /* renamed from: d */
    private void m2709d() {
        setText(!TextUtils.isEmpty(this.f29385e) ? this.f29385e : String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f29386f), Integer.valueOf((int) this.f29387g)));
    }

    /* renamed from: e */
    private void m2708e() {
        if (this.f29384d != 0.0f) {
            float f = this.f29386f;
            float f2 = this.f29387g;
            this.f29386f = f2;
            this.f29387g = f;
            this.f29384d = f2 / f;
        }
    }

    /* renamed from: b */
    public float m2711b(boolean z) {
        if (z) {
            m2708e();
            m2709d();
        }
        return this.f29384d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f29381a);
            Rect rect = this.f29381a;
            int i = rect.bottom;
            int i2 = this.f29383c;
            canvas.drawCircle((rect.right - rect.left) / 2.0f, i - i2, i2 / 2, this.f29382b);
        }
    }

    public void setActiveColor(int i) {
        m2712a(i);
        invalidate();
    }

    public void setAspectRatio(C7192a c7192a) {
        this.f29385e = c7192a.m2837n();
        this.f29386f = c7192a.m2839C();
        float m2838D = c7192a.m2838D();
        this.f29387g = m2838D;
        float f = this.f29386f;
        if (f == 0.0f || m2838D == 0.0f) {
            this.f29384d = 0.0f;
        } else {
            this.f29384d = f / m2838D;
        }
        m2709d();
    }
}
