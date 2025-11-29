package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {
    @Nullable

    /* renamed from: p */
    public Drawable f23021p;

    /* renamed from: q */
    public final Rect f23022q;

    /* renamed from: r */
    public final Rect f23023r;

    /* renamed from: s */
    public int f23024s;

    /* renamed from: t */
    public boolean f23025t;

    /* renamed from: u */
    public boolean f23026u;

    public ForegroundLinearLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f23021p;
        if (drawable != null) {
            if (this.f23026u) {
                this.f23026u = false;
                Rect rect = this.f23022q;
                Rect rect2 = this.f23023r;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f23025t) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f23024s, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f23021p;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f23021p;
        if (drawable != null && drawable.isStateful()) {
            this.f23021p.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    @Nullable
    public Drawable getForeground() {
        return this.f23021p;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f23024s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f23021p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f23026u = z | this.f23026u;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f23026u = true;
    }

    @Override // android.view.View
    public void setForeground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f23021p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f23021p);
            }
            this.f23021p = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f23024s == 119) {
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
    public void setForegroundGravity(int i) {
        if (this.f23024s != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f23024s = i;
            if (this.f23024s == 119 && this.f23021p != null) {
                this.f23021p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f23021p;
    }

    public ForegroundLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForegroundLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23022q = new Rect();
        this.f23023r = new Rect();
        this.f23024s = 119;
        this.f23025t = true;
        this.f23026u = false;
        TypedArray c = ThemeEnforcement.m20497c(context, attributeSet, C3162R.styleable.ForegroundLinearLayout, i, 0, new int[0]);
        this.f23024s = c.getInt(C3162R.styleable.ForegroundLinearLayout_android_foregroundGravity, this.f23024s);
        Drawable drawable = c.getDrawable(C3162R.styleable.ForegroundLinearLayout_android_foreground);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f23025t = c.getBoolean(C3162R.styleable.ForegroundLinearLayout_foregroundInsidePadding, true);
        c.recycle();
    }
}
