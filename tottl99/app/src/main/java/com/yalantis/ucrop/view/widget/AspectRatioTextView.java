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
import androidx.core.content.C0453b;
import com.yalantis.ucrop.C6809a;
import com.yalantis.ucrop.C6810b;
import com.yalantis.ucrop.C6816h;
import com.yalantis.ucrop.p389l.C6823a;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends TextView {

    /* renamed from: a */
    private final Rect f25774a;

    /* renamed from: b */
    private Paint f25775b;

    /* renamed from: c */
    private int f25776c;

    /* renamed from: d */
    private float f25777d;

    /* renamed from: e */
    private String f25778e;

    /* renamed from: f */
    private float f25779f;

    /* renamed from: g */
    private float f25780g;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25774a = new Rect();
        m29766c(context.obtainStyledAttributes(attributeSet, C6816h.f25577K));
    }

    /* renamed from: a */
    private void m29765a(int i) {
        Paint paint = this.f25775b;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i, C0453b.m2466b(getContext(), C6809a.f25519j)}));
    }

    /* renamed from: c */
    private void m29766c(TypedArray typedArray) {
        setGravity(1);
        this.f25778e = typedArray.getString(C6816h.f25578L);
        this.f25779f = typedArray.getFloat(C6816h.f25579M, 0.0f);
        float f = typedArray.getFloat(C6816h.f25580N, 0.0f);
        this.f25780g = f;
        float f2 = this.f25779f;
        if (f2 == 0.0f || f == 0.0f) {
            this.f25777d = 0.0f;
        } else {
            this.f25777d = f2 / f;
        }
        this.f25776c = getContext().getResources().getDimensionPixelSize(C6810b.f25528h);
        Paint paint = new Paint(1);
        this.f25775b = paint;
        paint.setStyle(Paint.Style.FILL);
        m29767d();
        m29765a(getResources().getColor(C6809a.f25520k));
        typedArray.recycle();
    }

    /* renamed from: d */
    private void m29767d() {
        setText(!TextUtils.isEmpty(this.f25778e) ? this.f25778e : String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f25779f), Integer.valueOf((int) this.f25780g)));
    }

    /* renamed from: e */
    private void m29768e() {
        if (this.f25777d != 0.0f) {
            float f = this.f25779f;
            float f2 = this.f25780g;
            this.f25779f = f2;
            this.f25780g = f;
            this.f25777d = f2 / f;
        }
    }

    /* renamed from: b */
    public float mo24498b(boolean z) {
        if (z) {
            m29768e();
            m29767d();
        }
        return this.f25777d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f25774a);
            Rect rect = this.f25774a;
            int i = rect.bottom;
            int i2 = this.f25776c;
            canvas.drawCircle((rect.right - rect.left) / 2.0f, i - i2, i2 / 2, this.f25775b);
        }
    }

    public void setActiveColor(int i) {
        m29765a(i);
        invalidate();
    }

    public void setAspectRatio(C6823a c6823a) {
        this.f25778e = c6823a.mo24360l();
        this.f25779f = c6823a.mo24357C();
        float mo24358D = c6823a.mo24358D();
        this.f25780g = mo24358D;
        float f = this.f25779f;
        if (f == 0.0f || mo24358D == 0.0f) {
            this.f25777d = 0.0f;
        } else {
            this.f25777d = f / mo24358D;
        }
        m29767d();
    }
}
