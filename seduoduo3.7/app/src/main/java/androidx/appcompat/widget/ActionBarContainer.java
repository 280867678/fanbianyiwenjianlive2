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
import androidx.appcompat.C0072R;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a */
    public boolean f798a;

    /* renamed from: b */
    public View f799b;

    /* renamed from: c */
    public View f800c;

    /* renamed from: d */
    public View f801d;

    /* renamed from: e */
    public Drawable f802e;

    /* renamed from: f */
    public Drawable f803f;

    /* renamed from: g */
    public Drawable f804g;

    /* renamed from: h */
    public boolean f805h;

    /* renamed from: i */
    public boolean f806i;

    /* renamed from: j */
    public int f807j;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final int m42187a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* renamed from: b */
    public final boolean m42186b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f802e;
        if (drawable != null && drawable.isStateful()) {
            this.f802e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f803f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f803f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f804g;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f804g.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.f799b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f802e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f803f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f804g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f800c = findViewById(C0072R.C0076id.action_bar);
        this.f801d = findViewById(C0072R.C0076id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f798a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f799b;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (view == null || view.getVisibility() == 8) ? false : true;
        if (!(view == null || view.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            view.layout(i, (measuredHeight - view.getMeasuredHeight()) - layoutParams.bottomMargin, i3, measuredHeight - layoutParams.bottomMargin);
        }
        if (this.f805h) {
            Drawable drawable2 = this.f804g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f802e != null) {
                if (this.f800c.getVisibility() == 0) {
                    this.f802e.setBounds(this.f800c.getLeft(), this.f800c.getTop(), this.f800c.getRight(), this.f800c.getBottom());
                } else {
                    View view2 = this.f801d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f802e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f802e.setBounds(this.f801d.getLeft(), this.f801d.getTop(), this.f801d.getRight(), this.f801d.getBottom());
                    }
                }
                z3 = true;
            }
            this.f806i = z4;
            if (!z4 || (drawable = this.f803f) == null) {
                z2 = z3;
            } else {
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
        if (this.f800c == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i4 = this.f807j) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f800c != null) {
            int mode = View.MeasureSpec.getMode(i2);
            View view = this.f799b;
            if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
                if (!m42186b(this.f800c)) {
                    i3 = m42187a(this.f800c);
                } else {
                    i3 = !m42186b(this.f801d) ? m42187a(this.f801d) : 0;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(i3 + m42187a(this.f799b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f802e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f802e);
        }
        this.f802e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f800c;
            if (view != null) {
                this.f802e.setBounds(view.getLeft(), this.f800c.getTop(), this.f800c.getRight(), this.f800c.getBottom());
            }
        }
        boolean z = true;
        if (!this.f805h ? !(this.f802e == null && this.f803f == null) : this.f804g != null) {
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
        Drawable drawable3 = this.f804g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f804g);
        }
        this.f804g = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f805h && (drawable2 = this.f804g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f805h ? this.f802e == null && this.f803f == null : this.f804g == null) {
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
        Drawable drawable3 = this.f803f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f803f);
        }
        this.f803f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f806i && (drawable2 = this.f803f) != null) {
                drawable2.setBounds(this.f799b.getLeft(), this.f799b.getTop(), this.f799b.getRight(), this.f799b.getBottom());
            }
        }
        boolean z = true;
        if (!this.f805h ? !(this.f802e == null && this.f803f == null) : this.f804g != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f799b;
        if (view != null) {
            removeView(view);
        }
        this.f799b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.f798a = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f802e;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f803f;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f804g;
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
    public boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f802e && !this.f805h) || (drawable == this.f803f && this.f806i) || ((drawable == this.f804g && this.f805h) || super.verifyDrawable(drawable));
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewCompat.m39644a(this, new ActionBarBackgroundDrawable(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0072R.styleable.ActionBar);
        this.f802e = obtainStyledAttributes.getDrawable(C0072R.styleable.ActionBar_background);
        this.f803f = obtainStyledAttributes.getDrawable(C0072R.styleable.ActionBar_backgroundStacked);
        this.f807j = obtainStyledAttributes.getDimensionPixelSize(C0072R.styleable.ActionBar_height, -1);
        if (getId() == C0072R.C0076id.split_action_bar) {
            this.f805h = true;
            this.f804g = obtainStyledAttributes.getDrawable(C0072R.styleable.ActionBar_backgroundSplit);
        }
        obtainStyledAttributes.recycle();
        boolean z = false;
        if (!this.f805h ? this.f802e == null && this.f803f == null : this.f804g == null) {
            z = true;
        }
        setWillNotDraw(z);
    }
}
