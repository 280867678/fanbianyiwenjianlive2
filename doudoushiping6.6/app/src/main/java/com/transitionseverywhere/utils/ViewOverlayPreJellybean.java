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
import com.transitionseverywhere.C15837R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@TargetApi(14)
/* loaded from: classes5.dex */
class ViewOverlayPreJellybean extends FrameLayout {

    /* renamed from: a */
    private static final Field f49417a = C15915j.m24849a(View.class, "mParent");

    /* renamed from: b */
    private List<Drawable> f49418b;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public ViewOverlayPreJellybean(Context context) {
        super(context);
        m24891a();
    }

    public ViewOverlayPreJellybean(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m24891a();
    }

    public ViewOverlayPreJellybean(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m24891a();
    }

    /* renamed from: a */
    private void m24891a() {
        this.f49418b = new ArrayList();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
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
                C15919l.m24822a(viewGroup);
                if (!(view.getParent() == null || (field = f49417a) == null)) {
                    C15915j.m24840a(view, field, (Object) null);
                }
            }
            if (view.getParent() != null) {
                return;
            }
        }
        view.setTag(C15837R.C15838id.overlay_layout_params_backup, view.getLayoutParams());
        addView(view, m24886b(view, i, i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        C15927n.m24808a(view, (ViewGroup.LayoutParams) view.getTag(C15837R.C15838id.overlay_layout_params_backup));
        view.setTag(C15837R.C15838id.overlay_layout_params_backup, null);
    }

    /* renamed from: a */
    public void m24889a(View view, int i, int i2) {
        if (view.getParent() == this) {
            view.setLayoutParams(m24886b(view, i, i2));
        }
    }

    /* renamed from: b */
    private FrameLayout.LayoutParams m24886b(View view, int i, int i2) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i3 = i - iArr[0];
        int i4 = i2 - iArr[1];
        layoutParams.leftMargin = i3;
        layoutParams.topMargin = i4;
        view.setLeft(i3);
        view.setTop(i4);
        if (view.getMeasuredWidth() != 0) {
            layoutParams.width = view.getMeasuredWidth();
            view.setRight(i3 + layoutParams.width);
        }
        if (view.getMeasuredHeight() != 0) {
            layoutParams.height = view.getMeasuredHeight();
            view.setBottom(i4 + layoutParams.height);
        }
        return layoutParams;
    }

    /* renamed from: a */
    public synchronized void m24890a(Drawable drawable) {
        if (drawable != null) {
            this.f49418b.add(drawable);
            invalidate();
        }
    }

    /* renamed from: b */
    public synchronized void m24887b(Drawable drawable) {
        this.f49418b.remove(drawable);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (Drawable drawable : this.f49418b) {
            drawable.draw(canvas);
        }
    }

    /* renamed from: a */
    public static ViewOverlayPreJellybean m24888a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        ViewGroup viewGroup2 = viewGroup;
        while (viewGroup2.getId() != 16908290 && viewGroup2.getParent() != null && (viewGroup2.getParent() instanceof ViewGroup)) {
            viewGroup2 = (ViewGroup) viewGroup2.getParent();
        }
        for (int i = 0; i < viewGroup2.getChildCount(); i++) {
            View childAt = viewGroup2.getChildAt(i);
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
