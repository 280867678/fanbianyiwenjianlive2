package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {
    private boolean o0;
    private View p0;
    private View q0;
    private View r0;
    Drawable s0;
    Drawable t0;
    Drawable u0;
    boolean v0;
    boolean w0;
    private int x0;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.s0;
        if (drawable != null && drawable.isStateful()) {
            this.s0.setState(getDrawableState());
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null && drawable2.isStateful()) {
            this.t0.setState(getDrawableState());
        }
        Drawable drawable3 = this.u0;
        if (drawable3 != null && drawable3.isStateful()) {
            this.u0.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.p0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.s0;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.u0;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.q0 = findViewById(R.id.action_bar);
        this.r0 = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.o0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.p0;
        boolean z2 = true;
        z2 = false;
        boolean z3 = (view == null || view.getVisibility() == 8) ? false : true;
        if (!(view == null || view.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            view.layout(i, (measuredHeight - view.getMeasuredHeight()) - layoutParams.bottomMargin, i3, measuredHeight - layoutParams.bottomMargin);
        }
        if (this.v0) {
            Drawable drawable2 = this.u0;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.s0 != null) {
                if (this.q0.getVisibility() == 0) {
                    this.s0.setBounds(this.q0.getLeft(), this.q0.getTop(), this.q0.getRight(), this.q0.getBottom());
                } else {
                    View view2 = this.r0;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.s0.setBounds(0, 0, 0, 0);
                    } else {
                        this.s0.setBounds(this.r0.getLeft(), this.r0.getTop(), this.r0.getRight(), this.r0.getBottom());
                    }
                }
                z2 = true;
            }
            this.w0 = z3;
            if (z3 && (drawable = this.t0) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.q0 == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i4 = this.x0) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.q0 != null) {
            int mode = View.MeasureSpec.getMode(i2);
            View view = this.p0;
            if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
                if (!b(this.q0)) {
                    i3 = a(this.q0);
                } else {
                    i3 = !b(this.r0) ? a(this.r0) : 0;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(i3 + a(this.p0), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.s0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.s0);
        }
        this.s0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.q0;
            if (view != null) {
                this.s0.setBounds(view.getLeft(), this.q0.getTop(), this.q0.getRight(), this.q0.getBottom());
            }
        }
        boolean z = true;
        if (!this.v0 ? !(this.s0 == null && this.t0 == null) : this.u0 != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.u0;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.u0);
        }
        this.u0 = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.v0 && (drawable2 = this.u0) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.v0 ? this.s0 == null && this.t0 == null : this.u0 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.t0;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.t0);
        }
        this.t0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.w0 && (drawable2 = this.t0) != null) {
                drawable2.setBounds(this.p0.getLeft(), this.p0.getTop(), this.p0.getRight(), this.p0.getBottom());
            }
        }
        boolean z = true;
        if (!this.v0 ? !(this.s0 == null && this.t0 == null) : this.u0 != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.p0;
        if (view != null) {
            removeView(view);
        }
        this.p0 = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.o0 = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.s0;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.u0;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.s0 && !this.v0) || (drawable == this.t0 && this.w0) || ((drawable == this.u0 && this.v0) || super.verifyDrawable(drawable));
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewCompat.a(this, new b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActionBar);
        this.s0 = obtainStyledAttributes.getDrawable(R.styleable.ActionBar_background);
        this.t0 = obtainStyledAttributes.getDrawable(R.styleable.ActionBar_backgroundStacked);
        this.x0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ActionBar_height, -1);
        if (getId() == R.id.split_action_bar) {
            this.v0 = true;
            this.u0 = obtainStyledAttributes.getDrawable(R.styleable.ActionBar_backgroundSplit);
        }
        obtainStyledAttributes.recycle();
        boolean z = false;
        if (!this.v0 ? this.s0 == null && this.t0 == null : this.u0 == null) {
            z = true;
        }
        setWillNotDraw(z);
    }
}
