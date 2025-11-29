package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.n0;
import androidx.core.view.y;
import com.google.android.material.R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {
    Drawable o0;
    Rect p0;
    private Rect q0;

    /* loaded from: classes.dex */
    class a implements y {
        a() {
        }

        @Override // androidx.core.view.y
        public n0 onApplyWindowInsets(View view, n0 n0Var) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.p0 == null) {
                scrimInsetsFrameLayout.p0 = new Rect();
            }
            ScrimInsetsFrameLayout.this.p0.set(n0Var.m(), n0Var.o(), n0Var.n(), n0Var.l());
            ScrimInsetsFrameLayout.this.a(n0Var);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!n0Var.t() || ScrimInsetsFrameLayout.this.o0 == null);
            ViewCompat.x0(ScrimInsetsFrameLayout.this);
            return n0Var.c();
        }
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    protected void a(n0 n0Var) {
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.p0 != null && this.o0 != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.q0.set(0, 0, width, this.p0.top);
            this.o0.setBounds(this.q0);
            this.o0.draw(canvas);
            this.q0.set(0, height - this.p0.bottom, width, height);
            this.o0.setBounds(this.q0);
            this.o0.draw(canvas);
            Rect rect = this.q0;
            Rect rect2 = this.p0;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.o0.setBounds(this.q0);
            this.o0.draw(canvas);
            Rect rect3 = this.q0;
            Rect rect4 = this.p0;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.o0.setBounds(this.q0);
            this.o0.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q0 = new Rect();
        TypedArray c2 = k.c(context, attributeSet, R.styleable.ScrimInsetsFrameLayout, i, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.o0 = c2.getDrawable(R.styleable.ScrimInsetsFrameLayout_insetForeground);
        c2.recycle();
        setWillNotDraw(true);
        ViewCompat.a(this, new a());
    }
}
