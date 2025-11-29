package com.transitionseverywhere.utils;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.transitionseverywhere.R$id;
import e.v.g.g;
import e.v.g.i;
import e.v.g.k;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ViewOverlayPreJellybean extends FrameLayout {

    /* renamed from: c  reason: collision with root package name */
    public static final Field f7461c = g.a(View.class, "mParent");

    /* renamed from: b  reason: collision with root package name */
    public List<Drawable> f7462b;

    public ViewOverlayPreJellybean(Context context) {
        super(context);
        a();
    }

    public final void a() {
        this.f7462b = new ArrayList();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, int i3) {
        LayoutTransition layoutTransition;
        Field field;
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup.getLayoutTransition() != null) {
                layoutTransition = viewGroup.getLayoutTransition();
                viewGroup.setLayoutTransition(null);
            } else {
                layoutTransition = null;
            }
            viewGroup.removeView(view);
            if (layoutTransition != null) {
                viewGroup.setLayoutTransition(layoutTransition);
            }
            if (view.getParent() != null) {
                i.a(viewGroup);
                if (!(view.getParent() == null || (field = f7461c) == null)) {
                    g.a(view, field, (Object) null);
                }
            }
            if (view.getParent() != null) {
                return;
            }
        }
        view.setTag(R$id.overlay_layout_params_backup, view.getLayoutParams());
        addView(view, a(view, i2, i3));
        invalidate();
    }

    public synchronized void b(Drawable drawable) {
        this.f7462b.remove(drawable);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (Drawable drawable : this.f7462b) {
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        k.a(view, (ViewGroup.LayoutParams) view.getTag(R$id.overlay_layout_params_backup));
        view.setTag(R$id.overlay_layout_params_backup, null);
    }

    public final FrameLayout.LayoutParams a(View view, int i2, int i3) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i4 = i2 - iArr[0];
        int i5 = i3 - iArr[1];
        layoutParams.leftMargin = i4;
        layoutParams.topMargin = i5;
        view.setLeft(i4);
        view.setTop(i5);
        if (view.getMeasuredWidth() != 0) {
            layoutParams.width = view.getMeasuredWidth();
            view.setRight(i4 + layoutParams.width);
        }
        if (view.getMeasuredHeight() != 0) {
            layoutParams.height = view.getMeasuredHeight();
            view.setBottom(i5 + layoutParams.height);
        }
        return layoutParams;
    }

    public ViewOverlayPreJellybean(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public ViewOverlayPreJellybean(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public synchronized void a(Drawable drawable) {
        if (drawable != null) {
            this.f7462b.add(drawable);
            invalidate();
        }
    }

    public static ViewOverlayPreJellybean a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        ViewGroup viewGroup2 = viewGroup;
        while (viewGroup2.getId() != 16908290 && viewGroup2.getParent() != null && (viewGroup2.getParent() instanceof ViewGroup)) {
            viewGroup2 = (ViewGroup) viewGroup2.getParent();
        }
        for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
            View childAt = viewGroup2.getChildAt(i2);
            if (childAt instanceof ViewOverlayPreJellybean) {
                return (ViewOverlayPreJellybean) childAt;
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 119;
        ViewOverlayPreJellybean viewOverlayPreJellybean = new ViewOverlayPreJellybean(viewGroup.getContext());
        viewGroup2.addView(viewOverlayPreJellybean, layoutParams);
        return viewOverlayPreJellybean;
    }
}
