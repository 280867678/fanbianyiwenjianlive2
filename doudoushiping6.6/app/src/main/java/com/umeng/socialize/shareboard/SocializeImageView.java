package com.umeng.socialize.shareboard;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;

/* loaded from: classes5.dex */
public class SocializeImageView extends ImageButton {

    /* renamed from: a */
    public static int f51526a = 0;

    /* renamed from: b */
    public static int f51527b = 1;

    /* renamed from: c */
    public static int f51528c = 2;

    /* renamed from: d */
    protected Paint f51529d;

    /* renamed from: e */
    protected Paint f51530e;

    /* renamed from: f */
    private boolean f51531f;

    /* renamed from: g */
    private int f51532g;

    /* renamed from: h */
    private int f51533h;

    /* renamed from: i */
    private int f51534i;

    /* renamed from: j */
    private boolean f51535j;

    /* renamed from: k */
    private int f51536k;

    /* renamed from: l */
    private RectF f51537l;

    /* renamed from: m */
    private int f51538m;

    public SocializeImageView(Context context) {
        super(context);
        m22786a();
    }

    public SocializeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m22786a();
    }

    public SocializeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m22786a();
    }

    @TargetApi(21)
    public SocializeImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m22786a();
    }

    /* renamed from: a */
    private void m22786a() {
        if (Build.VERSION.SDK_INT < 16) {
            setBackgroundDrawable(null);
        } else {
            setBackground(null);
        }
        setClickable(false);
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
    }

    public void setBackgroundShape(int i) {
        setBackgroundShape(i, 0);
    }

    public void setBackgroundShape(int i, int i2) {
        this.f51536k = i;
        if (i != f51528c) {
            this.f51538m = 0;
            return;
        }
        this.f51538m = (int) ((i2 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackgroundColor(i, 0);
    }

    public void setBackgroundColor(int i, int i2) {
        this.f51532g = i;
        this.f51533h = i2;
        setPressEffectEnable(i2 != 0);
        if (this.f51532g != 0) {
            this.f51529d = new Paint();
            this.f51529d.setStyle(Paint.Style.FILL);
            this.f51529d.setAntiAlias(true);
            this.f51529d.setColor(i);
        }
        if (this.f51533h != 0) {
            this.f51530e = new Paint();
            this.f51530e.setStyle(Paint.Style.FILL);
            this.f51530e.setAntiAlias(true);
            this.f51530e.setColor(i2);
        }
    }

    public void setPressedColor(int i) {
        setPressEffectEnable(i != 0);
        this.f51534i = i;
    }

    public void setPressEffectEnable(boolean z) {
        this.f51535j = z;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.f51535j) {
            if (isPressed()) {
                if (f51526a == this.f51536k) {
                    int i = this.f51534i;
                    if (i != 0) {
                        setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                        return;
                    }
                    return;
                }
                this.f51531f = true;
                invalidate();
            } else if (f51526a == this.f51536k) {
                clearColorFilter();
            } else {
                this.f51531f = false;
                invalidate();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        int i = this.f51536k;
        if (i == f51526a) {
            super.onDraw(canvas);
            return;
        }
        if (this.f51531f) {
            if (this.f51535j && (paint = this.f51530e) != null) {
                if (i == f51527b) {
                    m22784a(canvas, paint);
                } else if (i == f51528c) {
                    m22783b(canvas, paint);
                }
            }
        } else if (i == f51527b) {
            m22784a(canvas, this.f51529d);
        } else if (i == f51528c) {
            m22783b(canvas, this.f51529d);
        }
        super.onDraw(canvas);
    }

    /* renamed from: a */
    private void m22784a(Canvas canvas, Paint paint) {
        float measuredWidth = getMeasuredWidth() / 2;
        canvas.drawCircle(measuredWidth, measuredWidth, measuredWidth, paint);
    }

    /* renamed from: b */
    private void m22783b(Canvas canvas, Paint paint) {
        if (this.f51537l == null) {
            this.f51537l = new RectF();
            RectF rectF = this.f51537l;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = getMeasuredWidth();
            this.f51537l.bottom = getMeasuredWidth();
        }
        RectF rectF2 = this.f51537l;
        int i = this.f51538m;
        canvas.drawRoundRect(rectF2, i, i, paint);
    }

    /* renamed from: a */
    protected int m22785a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
