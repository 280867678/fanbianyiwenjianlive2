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
import androidx.annotation.Nullable;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {
    @Nullable

    /* renamed from: a */
    public Drawable f23067a;

    /* renamed from: b */
    public Rect f23068b;

    /* renamed from: c */
    public Rect f23069c;

    /* renamed from: d */
    public boolean f23070d;

    /* renamed from: e */
    public boolean f23071e;

    public ScrimInsetsFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void mo20416a(WindowInsetsCompat windowInsetsCompat) {
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f23068b != null && this.f23067a != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            if (this.f23070d) {
                this.f23069c.set(0, 0, width, this.f23068b.top);
                this.f23067a.setBounds(this.f23069c);
                this.f23067a.draw(canvas);
            }
            if (this.f23071e) {
                this.f23069c.set(0, height - this.f23068b.bottom, width, height);
                this.f23067a.setBounds(this.f23069c);
                this.f23067a.draw(canvas);
            }
            Rect rect = this.f23069c;
            Rect rect2 = this.f23068b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f23067a.setBounds(this.f23069c);
            this.f23067a.draw(canvas);
            Rect rect3 = this.f23069c;
            Rect rect4 = this.f23068b;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.f23067a.setBounds(this.f23069c);
            this.f23067a.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f23067a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f23067a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f23071e = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.f23070d = z;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.f23067a = drawable;
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23069c = new Rect();
        this.f23070d = true;
        this.f23071e = true;
        TypedArray c = ThemeEnforcement.m20497c(context, attributeSet, C3162R.styleable.ScrimInsetsFrameLayout, i, C3162R.C3169style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f23067a = c.getDrawable(C3162R.styleable.ScrimInsetsFrameLayout_insetForeground);
        c.recycle();
        setWillNotDraw(true);
        ViewCompat.m39640a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.internal.ScrimInsetsFrameLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* renamed from: a */
            public WindowInsetsCompat mo19878a(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
                ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
                if (scrimInsetsFrameLayout.f23068b == null) {
                    scrimInsetsFrameLayout.f23068b = new Rect();
                }
                ScrimInsetsFrameLayout.this.f23068b.set(windowInsetsCompat.m39483h(), windowInsetsCompat.m39481j(), windowInsetsCompat.m39482i(), windowInsetsCompat.m39484g());
                ScrimInsetsFrameLayout.this.mo20416a(windowInsetsCompat);
                ScrimInsetsFrameLayout.this.setWillNotDraw(!windowInsetsCompat.m39480k() || ScrimInsetsFrameLayout.this.f23067a == null);
                ViewCompat.m39662O(ScrimInsetsFrameLayout.this);
                return windowInsetsCompat.m39488c();
            }
        });
    }
}
