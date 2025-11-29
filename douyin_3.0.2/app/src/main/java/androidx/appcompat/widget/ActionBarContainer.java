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
import androidx.appcompat.C0060R;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a */
    Drawable f906a;

    /* renamed from: b */
    Drawable f907b;

    /* renamed from: c */
    Drawable f908c;

    /* renamed from: d */
    boolean f909d;

    /* renamed from: e */
    boolean f910e;

    /* renamed from: f */
    private boolean f911f;

    /* renamed from: g */
    private View f912g;

    /* renamed from: h */
    private View f913h;

    /* renamed from: i */
    private View f914i;

    /* renamed from: j */
    private int f915j;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewCompat.m35300a(this, new ActionBarBackgroundDrawable(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ActionBar);
        this.f906a = obtainStyledAttributes.getDrawable(C0060R.styleable.ActionBar_background);
        this.f907b = obtainStyledAttributes.getDrawable(C0060R.styleable.ActionBar_backgroundStacked);
        this.f915j = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.ActionBar_height, -1);
        if (getId() == C0060R.C0062id.split_action_bar) {
            this.f909d = true;
            this.f908c = obtainStyledAttributes.getDrawable(C0060R.styleable.ActionBar_backgroundSplit);
        }
        obtainStyledAttributes.recycle();
        boolean z = false;
        if (!this.f909d ? this.f906a == null && this.f907b == null : this.f908c == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f913h = findViewById(C0060R.C0062id.action_bar);
        this.f914i = findViewById(C0060R.C0062id.action_context_bar);
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f906a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f906a);
        }
        this.f906a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f913h;
            if (view != null) {
                this.f906a.setBounds(view.getLeft(), this.f913h.getTop(), this.f913h.getRight(), this.f913h.getBottom());
            }
        }
        boolean z = true;
        if (!this.f909d ? !(this.f906a == null && this.f907b == null) : this.f908c != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f907b;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f907b);
        }
        this.f907b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f910e && (drawable2 = this.f907b) != null) {
                drawable2.setBounds(this.f912g.getLeft(), this.f912g.getTop(), this.f912g.getRight(), this.f912g.getBottom());
            }
        }
        boolean z = true;
        if (!this.f909d ? !(this.f906a == null && this.f907b == null) : this.f908c != null) {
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
        Drawable drawable3 = this.f908c;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f908c);
        }
        this.f908c = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f909d && (drawable2 = this.f908c) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f909d ? this.f906a == null && this.f907b == null : this.f908c == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f906a;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f907b;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f908c;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f906a && !this.f909d) || (drawable == this.f907b && this.f910e) || ((drawable == this.f908c && this.f909d) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f906a;
        if (drawable != null && drawable.isStateful()) {
            this.f906a.setState(getDrawableState());
        }
        Drawable drawable2 = this.f907b;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f907b.setState(getDrawableState());
        }
        Drawable drawable3 = this.f908c;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f908c.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f906a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f907b;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f908c;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public void setTransitioning(boolean z) {
        this.f911f = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f911f || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f912g;
        if (view != null) {
            removeView(view);
        }
        this.f912g = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public View getTabContainer() {
        return this.f912g;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    /* renamed from: a */
    private boolean m38184a(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    /* renamed from: b */
    private int m38183b(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.f913h == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i4 = this.f915j) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f913h != null) {
            int mode = View.MeasureSpec.getMode(i2);
            View view = this.f912g;
            if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
                if (!m38184a(this.f913h)) {
                    i3 = m38183b(this.f913h);
                } else {
                    i3 = !m38184a(this.f914i) ? m38183b(this.f914i) : 0;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(i3 + m38183b(this.f912g), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f912g;
        boolean z2 = true;
        z2 = false;
        boolean z3 = (view == null || view.getVisibility() == 8) ? false : true;
        if (!(view == null || view.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            view.layout(i, (measuredHeight - view.getMeasuredHeight()) - layoutParams.bottomMargin, i3, measuredHeight - layoutParams.bottomMargin);
        }
        if (this.f909d) {
            Drawable drawable2 = this.f908c;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f906a != null) {
                if (this.f913h.getVisibility() == 0) {
                    this.f906a.setBounds(this.f913h.getLeft(), this.f913h.getTop(), this.f913h.getRight(), this.f913h.getBottom());
                } else {
                    View view2 = this.f914i;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f906a.setBounds(0, 0, 0, 0);
                    } else {
                        this.f906a.setBounds(this.f914i.getLeft(), this.f914i.getTop(), this.f914i.getRight(), this.f914i.getBottom());
                    }
                }
                z2 = true;
            }
            this.f910e = z3;
            if (z3 && (drawable = this.f907b) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }
}
