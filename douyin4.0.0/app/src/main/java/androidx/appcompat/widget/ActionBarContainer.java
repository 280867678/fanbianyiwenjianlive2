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
    Drawable f899a;

    /* renamed from: b */
    Drawable f900b;

    /* renamed from: c */
    Drawable f901c;

    /* renamed from: d */
    boolean f902d;

    /* renamed from: e */
    boolean f903e;

    /* renamed from: f */
    private boolean f904f;

    /* renamed from: g */
    private View f905g;

    /* renamed from: h */
    private View f906h;

    /* renamed from: i */
    private View f907i;

    /* renamed from: j */
    private int f908j;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewCompat.m39067a(this, new ActionBarBackgroundDrawable(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ActionBar);
        this.f899a = obtainStyledAttributes.getDrawable(C0060R.styleable.ActionBar_background);
        this.f900b = obtainStyledAttributes.getDrawable(C0060R.styleable.ActionBar_backgroundStacked);
        this.f908j = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.ActionBar_height, -1);
        if (getId() == C0060R.C0062id.split_action_bar) {
            this.f902d = true;
            this.f901c = obtainStyledAttributes.getDrawable(C0060R.styleable.ActionBar_backgroundSplit);
        }
        obtainStyledAttributes.recycle();
        boolean z = false;
        if (this.f902d) {
            if (this.f901c == null) {
                z = true;
            }
        } else if (this.f899a == null && this.f900b == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f906h = findViewById(C0060R.C0062id.action_bar);
        this.f907i = findViewById(C0060R.C0062id.action_context_bar);
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f899a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f899a);
        }
        this.f899a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f906h;
            if (view != null) {
                this.f899a.setBounds(view.getLeft(), this.f906h.getTop(), this.f906h.getRight(), this.f906h.getBottom());
            }
        }
        boolean z = true;
        if (this.f902d) {
            if (this.f901c != null) {
                z = false;
            }
        } else if (!(this.f899a == null && this.f900b == null)) {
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
        Drawable drawable3 = this.f900b;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f900b);
        }
        this.f900b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f903e && (drawable2 = this.f900b) != null) {
                drawable2.setBounds(this.f905g.getLeft(), this.f905g.getTop(), this.f905g.getRight(), this.f905g.getBottom());
            }
        }
        boolean z = true;
        if (this.f902d) {
            if (this.f901c != null) {
                z = false;
            }
        } else if (!(this.f899a == null && this.f900b == null)) {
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
        Drawable drawable3 = this.f901c;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f901c);
        }
        this.f901c = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f902d && (drawable2 = this.f901c) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (this.f902d) {
            if (this.f901c == null) {
                z = true;
            }
        } else if (this.f899a == null && this.f900b == null) {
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
        Drawable drawable = this.f899a;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f900b;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f901c;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f899a && !this.f902d) || (drawable == this.f900b && this.f903e) || ((drawable == this.f901c && this.f902d) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f899a;
        if (drawable != null && drawable.isStateful()) {
            this.f899a.setState(getDrawableState());
        }
        Drawable drawable2 = this.f900b;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f900b.setState(getDrawableState());
        }
        Drawable drawable3 = this.f901c;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f901c.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f899a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f900b;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f901c;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public void setTransitioning(boolean z) {
        this.f904f = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f904f || super.onInterceptTouchEvent(motionEvent);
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
        View view = this.f905g;
        if (view != null) {
            removeView(view);
        }
        this.f905g = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public View getTabContainer() {
        return this.f905g;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    /* renamed from: a */
    private boolean m43108a(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    /* renamed from: b */
    private int m43107b(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.f906h == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i4 = this.f908j) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f906h != null) {
            int mode = View.MeasureSpec.getMode(i2);
            View view = this.f905g;
            if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
                if (!m43108a(this.f906h)) {
                    i3 = m43107b(this.f906h);
                } else {
                    i3 = !m43108a(this.f907i) ? m43107b(this.f907i) : 0;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(i3 + m43107b(this.f905g), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f905g;
        boolean z2 = true;
        z2 = false;
        boolean z3 = (view == null || view.getVisibility() == 8) ? false : true;
        if (!(view == null || view.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            view.layout(i, (measuredHeight - view.getMeasuredHeight()) - layoutParams.bottomMargin, i3, measuredHeight - layoutParams.bottomMargin);
        }
        if (this.f902d) {
            Drawable drawable2 = this.f901c;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f899a != null) {
                if (this.f906h.getVisibility() == 0) {
                    this.f899a.setBounds(this.f906h.getLeft(), this.f906h.getTop(), this.f906h.getRight(), this.f906h.getBottom());
                } else {
                    View view2 = this.f907i;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f899a.setBounds(0, 0, 0, 0);
                    } else {
                        this.f899a.setBounds(this.f907i.getLeft(), this.f907i.getTop(), this.f907i.getRight(), this.f907i.getBottom());
                    }
                }
                z2 = true;
            }
            this.f903e = z3;
            if (z3 && (drawable = this.f900b) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }
}
