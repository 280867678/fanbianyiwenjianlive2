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
import com.google.android.material.C4209R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a */
    Drawable f24415a;

    /* renamed from: b */
    Rect f24416b;

    /* renamed from: c */
    private Rect f24417c;

    /* renamed from: a */
    protected void mo17207a(WindowInsetsCompat anVar) {
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24417c = new Rect();
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.ScrimInsetsFrameLayout, i, C4209R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f24415a = a.getDrawable(C4209R.styleable.ScrimInsetsFrameLayout_insetForeground);
        a.recycle();
        setWillNotDraw(true);
        ViewCompat.m39054a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.internal.ScrimInsetsFrameLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat anVar) {
                if (ScrimInsetsFrameLayout.this.f24416b == null) {
                    ScrimInsetsFrameLayout.this.f24416b = new Rect();
                }
                ScrimInsetsFrameLayout.this.f24416b.set(anVar.m38542a(), anVar.m38536b(), anVar.m38534c(), anVar.m38533d());
                ScrimInsetsFrameLayout.this.mo17207a(anVar);
                ScrimInsetsFrameLayout.this.setWillNotDraw(!anVar.m38532e() || ScrimInsetsFrameLayout.this.f24415a == null);
                ViewCompat.m38979h(ScrimInsetsFrameLayout.this);
                return anVar.m38528i();
            }
        });
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f24416b != null && this.f24415a != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.f24417c.set(0, 0, width, this.f24416b.top);
            this.f24415a.setBounds(this.f24417c);
            this.f24415a.draw(canvas);
            this.f24417c.set(0, height - this.f24416b.bottom, width, height);
            this.f24415a.setBounds(this.f24417c);
            this.f24415a.draw(canvas);
            this.f24417c.set(0, this.f24416b.top, this.f24416b.left, height - this.f24416b.bottom);
            this.f24415a.setBounds(this.f24417c);
            this.f24415a.draw(canvas);
            this.f24417c.set(width - this.f24416b.right, this.f24416b.top, width, height - this.f24416b.bottom);
            this.f24415a.setBounds(this.f24417c);
            this.f24415a.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f24415a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f24415a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }
}
