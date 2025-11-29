package android.support.design.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.p019v4.view.GravityCompat;
import android.support.p022v7.widget.LinearLayoutCompat;
import android.util.AttributeSet;
import android.view.Gravity;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {

    /* renamed from: a */
    protected boolean f1002a;

    /* renamed from: b */
    boolean f1003b;

    /* renamed from: c */
    private Drawable f1004c;

    /* renamed from: d */
    private final Rect f1005d;

    /* renamed from: e */
    private final Rect f1006e;

    /* renamed from: f */
    private int f1007f;

    public ForegroundLinearLayout(Context context) {
        this(context, null);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1005d = new Rect();
        this.f1006e = new Rect();
        this.f1007f = 119;
        this.f1002a = true;
        this.f1003b = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.ForegroundLinearLayout, i, 0);
        this.f1007f = obtainStyledAttributes.getInt(C0318R.styleable.ForegroundLinearLayout_android_foregroundGravity, this.f1007f);
        Drawable drawable = obtainStyledAttributes.getDrawable(C0318R.styleable.ForegroundLinearLayout_android_foreground);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f1002a = obtainStyledAttributes.getBoolean(C0318R.styleable.ForegroundLinearLayout_foregroundInsidePadding, true);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f1007f;
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.f1007f != i) {
            if ((8388615 & i) == 0) {
                i |= GravityCompat.START;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f1007f = i;
            if (this.f1007f == 119 && this.f1004c != null) {
                this.f1004c.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1004c;
    }

    @Override // android.view.ViewGroup, android.view.View
    @AbstractC0213ak(m72229a = 11)
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1004c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1004c;
        if (drawable != null && drawable.isStateful()) {
            this.f1004c.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f1004c;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f1004c);
            }
            this.f1004c = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f1007f == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f1004c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f1003b = z | this.f1003b;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f1003b = true;
    }

    @Override // android.view.View
    public void draw(@AbstractC0208af Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f1004c;
        if (drawable != null) {
            if (this.f1003b) {
                this.f1003b = false;
                Rect rect = this.f1005d;
                Rect rect2 = this.f1006e;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f1002a) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f1007f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @AbstractC0213ak(m72229a = 21)
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f1004c;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }
}
