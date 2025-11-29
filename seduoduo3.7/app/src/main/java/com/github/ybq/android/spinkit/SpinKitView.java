package com.github.ybq.android.spinkit;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.github.ybq.android.spinkit.sprite.Sprite;

/* loaded from: classes.dex */
public class SpinKitView extends ProgressBar {

    /* renamed from: a */
    public Style f13227a;

    /* renamed from: b */
    public int f13228b;

    /* renamed from: c */
    public Sprite f13229c;

    public SpinKitView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m31284a() {
        Sprite a = SpriteFactory.m31283a(this.f13227a);
        a.mo31191b(this.f13228b);
        setIndeterminateDrawable(a);
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        Sprite sprite;
        super.onScreenStateChanged(i);
        if (i == 0 && (sprite = this.f13229c) != null) {
            sprite.stop();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.f13229c != null && getVisibility() == 0) {
            this.f13229c.start();
        }
    }

    public void setColor(int i) {
        this.f13228b = i;
        Sprite sprite = this.f13229c;
        if (sprite != null) {
            sprite.mo31191b(i);
        }
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable instanceof Sprite) {
            setIndeterminateDrawable((Sprite) drawable);
            return;
        }
        throw new IllegalArgumentException("this d must be instanceof Sprite");
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        if (drawable instanceof Sprite) {
            ((Sprite) drawable).stop();
        }
    }

    public SpinKitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2953R.attr.SpinKitViewStyle);
    }

    @Override // android.widget.ProgressBar
    public Sprite getIndeterminateDrawable() {
        return this.f13229c;
    }

    public SpinKitView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, C2953R.C2955style.SpinKitView);
    }

    @TargetApi(21)
    public SpinKitView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2953R.styleable.SpinKitView, i, i2);
        this.f13227a = Style.values()[obtainStyledAttributes.getInt(C2953R.styleable.SpinKitView_SpinKit_Style, 0)];
        this.f13228b = obtainStyledAttributes.getColor(C2953R.styleable.SpinKitView_SpinKit_Color, -1);
        obtainStyledAttributes.recycle();
        m31284a();
        setIndeterminate(true);
    }

    public void setIndeterminateDrawable(Sprite sprite) {
        super.setIndeterminateDrawable((Drawable) sprite);
        this.f13229c = sprite;
        if (this.f13229c.mo31193a() == 0) {
            this.f13229c.mo31191b(this.f13228b);
        }
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        if (getVisibility() == 0) {
            this.f13229c.start();
        }
    }
}
