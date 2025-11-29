package com.zhihu.matisse.internal.p456ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.res.ResourcesCompat;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.zhihu.matisse.C17369R;

/* renamed from: com.zhihu.matisse.internal.ui.widget.CheckView */
/* loaded from: classes5.dex */
public class CheckView extends View {

    /* renamed from: a */
    public static final int f55363a = Integer.MIN_VALUE;

    /* renamed from: b */
    private static final float f55364b = 3.0f;

    /* renamed from: c */
    private static final float f55365c = 6.0f;

    /* renamed from: d */
    private static final int f55366d = 48;

    /* renamed from: e */
    private static final float f55367e = 11.5f;

    /* renamed from: f */
    private static final float f55368f = 11.0f;

    /* renamed from: g */
    private static final int f55369g = 16;

    /* renamed from: h */
    private boolean f55370h;

    /* renamed from: i */
    private boolean f55371i;

    /* renamed from: j */
    private int f55372j;

    /* renamed from: k */
    private Paint f55373k;

    /* renamed from: l */
    private Paint f55374l;

    /* renamed from: m */
    private TextPaint f55375m;

    /* renamed from: n */
    private Paint f55376n;

    /* renamed from: o */
    private Drawable f55377o;

    /* renamed from: p */
    private float f55378p;

    /* renamed from: q */
    private Rect f55379q;

    /* renamed from: r */
    private boolean f55380r = true;

    public CheckView(Context context) {
        super(context);
        m18340a(context);
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18340a(context);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m18340a(context);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (this.f55378p * 48.0f), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    /* renamed from: a */
    private void m18340a(Context context) {
        this.f55378p = context.getResources().getDisplayMetrics().density;
        this.f55373k = new Paint();
        this.f55373k.setAntiAlias(true);
        this.f55373k.setStyle(Paint.Style.STROKE);
        this.f55373k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.f55373k.setStrokeWidth(this.f55378p * 3.0f);
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{C17369R.attr.c_item_checkCircle_borderColor});
        int color = obtainStyledAttributes.getColor(0, ResourcesCompat.getColor(getResources(), C17369R.color.zhihu_item_checkCircle_borderColor, getContext().getTheme()));
        obtainStyledAttributes.recycle();
        this.f55373k.setColor(color);
        this.f55377o = ResourcesCompat.getDrawable(context.getResources(), C17369R.C17371drawable.ic_check_white_18dp, context.getTheme());
    }

    public void setChecked(boolean z) {
        if (!this.f55370h) {
            this.f55371i = z;
            invalidate();
            return;
        }
        throw new IllegalStateException("CheckView is countable, call setCheckedNum() instead.");
    }

    public void setCountable(boolean z) {
        this.f55370h = z;
    }

    public void setCheckedNum(int i) {
        if (!this.f55370h) {
            throw new IllegalStateException("CheckView is not countable, call setChecked() instead.");
        } else if (i == Integer.MIN_VALUE || i > 0) {
            this.f55372j = i;
            invalidate();
        } else {
            throw new IllegalArgumentException("checked num can't be negative.");
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.f55380r != z) {
            this.f55380r = z;
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m18341a();
        float f = this.f55378p;
        canvas.drawCircle((f * 48.0f) / 2.0f, (f * 48.0f) / 2.0f, f * 19.0f, this.f55376n);
        float f2 = this.f55378p;
        canvas.drawCircle((f2 * 48.0f) / 2.0f, (f2 * 48.0f) / 2.0f, f2 * f55367e, this.f55373k);
        if (this.f55370h) {
            if (this.f55372j != Integer.MIN_VALUE) {
                m18339b();
                float f3 = this.f55378p;
                canvas.drawCircle((f3 * 48.0f) / 2.0f, (48.0f * f3) / 2.0f, f3 * f55368f, this.f55374l);
                m18338c();
                String valueOf = String.valueOf(this.f55372j);
                canvas.drawText(valueOf, ((int) (canvas.getWidth() - this.f55375m.measureText(valueOf))) / 2, ((int) ((canvas.getHeight() - this.f55375m.descent()) - this.f55375m.ascent())) / 2, this.f55375m);
            }
        } else if (this.f55371i) {
            m18339b();
            float f4 = this.f55378p;
            canvas.drawCircle((f4 * 48.0f) / 2.0f, (48.0f * f4) / 2.0f, f4 * f55368f, this.f55374l);
            this.f55377o.setBounds(getCheckRect());
            this.f55377o.draw(canvas);
        }
        setAlpha(this.f55380r ? 1.0f : 0.5f);
    }

    /* renamed from: a */
    private void m18341a() {
        if (this.f55376n == null) {
            this.f55376n = new Paint();
            this.f55376n.setAntiAlias(true);
            Paint paint = this.f55376n;
            float f = this.f55378p;
            paint.setShader(new RadialGradient((f * 48.0f) / 2.0f, (48.0f * f) / 2.0f, 19.0f * f, new int[]{Color.parseColor("#00000000"), Color.parseColor("#0D000000"), Color.parseColor("#0D000000"), Color.parseColor("#00000000")}, new float[]{0.21052632f, 0.5263158f, 0.68421054f, 1.0f}, Shader.TileMode.CLAMP));
        }
    }

    /* renamed from: b */
    private void m18339b() {
        if (this.f55374l == null) {
            this.f55374l = new Paint();
            this.f55374l.setAntiAlias(true);
            this.f55374l.setStyle(Paint.Style.FILL);
            TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{C17369R.attr.c_item_checkCircle_backgroundColor});
            int color = obtainStyledAttributes.getColor(0, ResourcesCompat.getColor(getResources(), C17369R.color.zhihu_item_checkCircle_backgroundColor, getContext().getTheme()));
            obtainStyledAttributes.recycle();
            this.f55374l.setColor(color);
        }
    }

    /* renamed from: c */
    private void m18338c() {
        if (this.f55375m == null) {
            this.f55375m = new TextPaint();
            this.f55375m.setAntiAlias(true);
            this.f55375m.setColor(-1);
            this.f55375m.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            this.f55375m.setTextSize(this.f55378p * 12.0f);
        }
    }

    private Rect getCheckRect() {
        if (this.f55379q == null) {
            float f = this.f55378p;
            int i = (int) (((f * 48.0f) / 2.0f) - ((16.0f * f) / 2.0f));
            float f2 = i;
            this.f55379q = new Rect(i, i, (int) ((f * 48.0f) - f2), (int) ((f * 48.0f) - f2));
        }
        return this.f55379q;
    }
}
