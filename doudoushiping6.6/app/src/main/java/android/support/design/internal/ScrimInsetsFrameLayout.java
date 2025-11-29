package android.support.design.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.p019v4.view.OnApplyWindowInsetsListener;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a */
    Drawable f1053a;

    /* renamed from: b */
    Rect f1054b;

    /* renamed from: c */
    private Rect f1055c;

    /* renamed from: a */
    protected void mo71371a(WindowInsetsCompat windowInsetsCompat) {
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1055c = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.ScrimInsetsFrameLayout, i, C0318R.style.Widget_Design_ScrimInsetsFrameLayout);
        this.f1053a = obtainStyledAttributes.getDrawable(C0318R.styleable.ScrimInsetsFrameLayout_insetForeground);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: android.support.design.internal.ScrimInsetsFrameLayout.1
            @Override // android.support.p019v4.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                if (ScrimInsetsFrameLayout.this.f1054b == null) {
                    ScrimInsetsFrameLayout.this.f1054b = new Rect();
                }
                ScrimInsetsFrameLayout.this.f1054b.set(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                ScrimInsetsFrameLayout.this.mo71371a(windowInsetsCompat);
                ScrimInsetsFrameLayout.this.setWillNotDraw(!windowInsetsCompat.hasSystemWindowInsets() || ScrimInsetsFrameLayout.this.f1053a == null);
                ViewCompat.postInvalidateOnAnimation(ScrimInsetsFrameLayout.this);
                return windowInsetsCompat.consumeSystemWindowInsets();
            }
        });
    }

    @Override // android.view.View
    public void draw(@AbstractC0208af Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f1054b != null && this.f1053a != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.f1055c.set(0, 0, width, this.f1054b.top);
            this.f1053a.setBounds(this.f1055c);
            this.f1053a.draw(canvas);
            this.f1055c.set(0, height - this.f1054b.bottom, width, height);
            this.f1053a.setBounds(this.f1055c);
            this.f1053a.draw(canvas);
            this.f1055c.set(0, this.f1054b.top, this.f1054b.left, height - this.f1054b.bottom);
            this.f1053a.setBounds(this.f1055c);
            this.f1053a.draw(canvas);
            this.f1055c.set(width - this.f1054b.right, this.f1054b.top, width, height - this.f1054b.bottom);
            this.f1053a.setBounds(this.f1055c);
            this.f1053a.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f1053a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f1053a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }
}
