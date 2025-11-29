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
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.GravityCompat;
import com.google.android.material.C3846R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {

    /* renamed from: a */
    protected boolean f22371a;

    /* renamed from: b */
    boolean f22372b;

    /* renamed from: c */
    private Drawable f22373c;

    /* renamed from: d */
    private final Rect f22374d;

    /* renamed from: k */
    private final Rect f22375k;

    /* renamed from: l */
    private int f22376l;

    public ForegroundLinearLayout(Context context) {
        this(context, null);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22374d = new Rect();
        this.f22375k = new Rect();
        this.f22376l = 119;
        this.f22371a = true;
        this.f22372b = false;
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.ForegroundLinearLayout, i, 0, new int[0]);
        this.f22376l = a.getInt(C3846R.styleable.ForegroundLinearLayout_android_foregroundGravity, this.f22376l);
        Drawable drawable = a.getDrawable(C3846R.styleable.ForegroundLinearLayout_android_foreground);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f22371a = a.getBoolean(C3846R.styleable.ForegroundLinearLayout_foregroundInsidePadding, true);
        a.recycle();
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f22376l;
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.f22376l != i) {
            if ((8388615 & i) == 0) {
                i |= GravityCompat.f4069b;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f22376l = i;
            if (this.f22376l == 119 && this.f22373c != null) {
                this.f22373c.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f22373c;
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi(11)
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f22373c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f22373c;
        if (drawable != null && drawable.isStateful()) {
            this.f22373c.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f22373c;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f22373c);
            }
            this.f22373c = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f22376l == 119) {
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
        return this.f22373c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f22372b = z | this.f22372b;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f22372b = true;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f22373c;
        if (drawable != null) {
            if (this.f22372b) {
                this.f22372b = false;
                Rect rect = this.f22374d;
                Rect rect2 = this.f22375k;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f22371a) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f22376l, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @RequiresApi(21)
    @TargetApi(21)
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f22373c;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }
}
