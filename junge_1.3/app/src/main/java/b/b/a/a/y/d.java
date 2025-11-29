package b.b.a.a.y;

import a.h.b.g;
import a.h.j.m;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import b.b.a.a.b;
import com.junge.algorithmAide.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class d extends FrameLayout {
    public static final View.OnTouchListener i = new a();

    /* renamed from: b  reason: collision with root package name */
    public c f2401b;

    /* renamed from: c  reason: collision with root package name */
    public b f2402c;

    /* renamed from: d  reason: collision with root package name */
    public int f2403d;

    /* renamed from: e  reason: collision with root package name */
    public final float f2404e;

    /* renamed from: f  reason: collision with root package name */
    public final float f2405f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f2406g;
    public PorterDuff.Mode h;

    /* loaded from: classes.dex */
    public static class a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public d(Context context, AttributeSet attributeSet) {
        super(b.b.a.a.c0.a.a.a(context, attributeSet, 0, 0), attributeSet);
        Drawable drawable;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, b.x);
        if (obtainStyledAttributes.hasValue(6)) {
            m.y(this, obtainStyledAttributes.getDimensionPixelSize(6, 0));
        }
        this.f2403d = obtainStyledAttributes.getInt(2, 0);
        this.f2404e = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(b.b.a.a.a.w(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(b.b.a.a.a.I(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f2405f = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        setOnTouchListener(i);
        setFocusable(true);
        if (getBackground() == null) {
            float dimension = getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(b.b.a.a.a.E(b.b.a.a.a.v(this, R.attr.colorSurface), b.b.a.a.a.v(this, R.attr.colorOnSurface), getBackgroundOverlayColorAlpha()));
            if (this.f2406g != null) {
                drawable = g.f0(gradientDrawable);
                g.Z(drawable, this.f2406g);
            } else {
                drawable = g.f0(gradientDrawable);
            }
            WeakHashMap<View, String> weakHashMap = m.f910a;
            setBackground(drawable);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f2405f;
    }

    public int getAnimationMode() {
        return this.f2403d;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f2404e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.f2402c;
        if (bVar != null) {
            bVar.onViewAttachedToWindow(this);
        }
        WeakHashMap<View, String> weakHashMap = m.f910a;
        if (Build.VERSION.SDK_INT >= 20) {
            requestApplyInsets();
        } else {
            requestFitSystemWindows();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.f2402c;
        if (bVar != null) {
            bVar.onViewDetachedFromWindow(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        c cVar = this.f2401b;
        if (cVar != null) {
            cVar.a(this, i2, i3, i4, i5);
        }
    }

    public void setAnimationMode(int i2) {
        this.f2403d = i2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!(drawable == null || this.f2406g == null)) {
            drawable = g.f0(drawable.mutate());
            g.Z(drawable, this.f2406g);
            g.a0(drawable, this.h);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f2406g = colorStateList;
        if (getBackground() != null) {
            Drawable f0 = g.f0(getBackground().mutate());
            g.Z(f0, colorStateList);
            g.a0(f0, this.h);
            if (f0 != getBackground()) {
                super.setBackgroundDrawable(f0);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.h = mode;
        if (getBackground() != null) {
            Drawable f0 = g.f0(getBackground().mutate());
            g.a0(f0, mode);
            if (f0 != getBackground()) {
                super.setBackgroundDrawable(f0);
            }
        }
    }

    public void setOnAttachStateChangeListener(b bVar) {
        this.f2402c = bVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : i);
        super.setOnClickListener(onClickListener);
    }

    public void setOnLayoutChangeListener(c cVar) {
        this.f2401b = cVar;
    }
}
