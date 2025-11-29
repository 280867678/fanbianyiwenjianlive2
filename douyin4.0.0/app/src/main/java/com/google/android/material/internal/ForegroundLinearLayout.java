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
import com.google.android.material.C4209R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {

    /* renamed from: a */
    protected boolean f24397a;

    /* renamed from: b */
    boolean f24398b;

    /* renamed from: c */
    private Drawable f24399c;

    /* renamed from: d */
    private final Rect f24400d;

    /* renamed from: k */
    private final Rect f24401k;

    /* renamed from: l */
    private int f24402l;

    public ForegroundLinearLayout(Context context) {
        this(context, null);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24400d = new Rect();
        this.f24401k = new Rect();
        this.f24402l = 119;
        this.f24397a = true;
        this.f24398b = false;
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.ForegroundLinearLayout, i, 0, new int[0]);
        this.f24402l = a.getInt(C4209R.styleable.ForegroundLinearLayout_android_foregroundGravity, this.f24402l);
        Drawable drawable = a.getDrawable(C4209R.styleable.ForegroundLinearLayout_android_foreground);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f24397a = a.getBoolean(C4209R.styleable.ForegroundLinearLayout_foregroundInsidePadding, true);
        a.recycle();
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f24402l;
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.f24402l != i) {
            if ((8388615 & i) == 0) {
                i |= GravityCompat.f5497b;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f24402l = i;
            if (this.f24402l == 119 && this.f24399c != null) {
                this.f24399c.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f24399c;
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi(11)
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f24399c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f24399c;
        if (drawable != null && drawable.isStateful()) {
            this.f24399c.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f24399c;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f24399c);
            }
            this.f24399c = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f24402l == 119) {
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
        return this.f24399c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f24398b = z | this.f24398b;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f24398b = true;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f24399c;
        if (drawable != null) {
            if (this.f24398b) {
                this.f24398b = false;
                Rect rect = this.f24400d;
                Rect rect2 = this.f24401k;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f24397a) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f24402l, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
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
        Drawable drawable = this.f24399c;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }
}
