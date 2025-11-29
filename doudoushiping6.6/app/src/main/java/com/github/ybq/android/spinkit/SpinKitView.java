package com.github.ybq.android.spinkit;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;

/* loaded from: classes4.dex */
public class SpinKitView extends ProgressBar {

    /* renamed from: a */
    private Style f16884a;

    /* renamed from: b */
    private int f16885b;

    /* renamed from: c */
    private AbstractC5864f f16886c;

    public SpinKitView(Context context) {
        this(context, null);
    }

    public SpinKitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5841R.attr.SpinKitViewStyle);
    }

    public SpinKitView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, C5841R.style.SpinKitView);
    }

    @TargetApi(21)
    public SpinKitView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5841R.styleable.SpinKitView, i, i2);
        this.f16884a = Style.values()[obtainStyledAttributes.getInt(C5841R.styleable.SpinKitView_SpinKit_Style, 0)];
        this.f16885b = obtainStyledAttributes.getColor(C5841R.styleable.SpinKitView_SpinKit_Color, -1);
        obtainStyledAttributes.recycle();
        m51425a();
        setIndeterminate(true);
    }

    /* renamed from: a */
    private void m51425a() {
        AbstractC5864f a = C5857b.m51380a(this.f16884a);
        a.mo51320a(this.f16885b);
        setIndeterminateDrawable(a);
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable instanceof AbstractC5864f) {
            setIndeterminateDrawable((AbstractC5864f) drawable);
            return;
        }
        throw new IllegalArgumentException("this d must be instanceof Sprite");
    }

    public void setIndeterminateDrawable(AbstractC5864f fVar) {
        super.setIndeterminateDrawable((Drawable) fVar);
        this.f16886c = fVar;
        if (this.f16886c.mo51318b() == 0) {
            this.f16886c.mo51320a(this.f16885b);
        }
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        if (getVisibility() == 0) {
            this.f16886c.start();
        }
    }

    @Override // android.widget.ProgressBar
    public AbstractC5864f getIndeterminateDrawable() {
        return this.f16886c;
    }

    public void setColor(int i) {
        this.f16885b = i;
        AbstractC5864f fVar = this.f16886c;
        if (fVar != null) {
            fVar.mo51320a(i);
        }
        invalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        if (drawable instanceof AbstractC5864f) {
            ((AbstractC5864f) drawable).stop();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.f16886c != null && getVisibility() == 0) {
            this.f16886c.start();
        }
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        AbstractC5864f fVar;
        super.onScreenStateChanged(i);
        if (i == 0 && (fVar = this.f16886c) != null) {
            fVar.stop();
        }
    }
}
