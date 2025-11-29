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
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.C3846R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a */
    Drawable f22389a;

    /* renamed from: b */
    Rect f22390b;

    /* renamed from: c */
    private Rect f22391c;

    /* renamed from: a */
    protected void mo14622a(WindowInsetsCompat amVar) {
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22391c = new Rect();
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.ScrimInsetsFrameLayout, i, C3846R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f22389a = a.getDrawable(C3846R.styleable.ScrimInsetsFrameLayout_insetForeground);
        a.recycle();
        setWillNotDraw(true);
        ViewCompat.m35289a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.internal.ScrimInsetsFrameLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat amVar) {
                if (ScrimInsetsFrameLayout.this.f22390b == null) {
                    ScrimInsetsFrameLayout.this.f22390b = new Rect();
                }
                ScrimInsetsFrameLayout.this.f22390b.set(amVar.m34790a(), amVar.m34785b(), amVar.m34784c(), amVar.m34783d());
                ScrimInsetsFrameLayout.this.mo14622a(amVar);
                ScrimInsetsFrameLayout.this.setWillNotDraw(!amVar.m34782e() || ScrimInsetsFrameLayout.this.f22389a == null);
                ViewCompat.m35217h(ScrimInsetsFrameLayout.this);
                return amVar.m34778i();
            }
        });
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f22390b != null && this.f22389a != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.f22391c.set(0, 0, width, this.f22390b.top);
            this.f22389a.setBounds(this.f22391c);
            this.f22389a.draw(canvas);
            this.f22391c.set(0, height - this.f22390b.bottom, width, height);
            this.f22389a.setBounds(this.f22391c);
            this.f22389a.draw(canvas);
            this.f22391c.set(0, this.f22390b.top, this.f22390b.left, height - this.f22390b.bottom);
            this.f22389a.setBounds(this.f22391c);
            this.f22389a.draw(canvas);
            this.f22391c.set(width - this.f22390b.right, this.f22390b.top, width, height - this.f22390b.bottom);
            this.f22389a.setBounds(this.f22391c);
            this.f22389a.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f22389a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f22389a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }
}
