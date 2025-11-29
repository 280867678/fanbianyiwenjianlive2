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
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p006b.p007a.C0876f;
import p006b.p007a.C0880j;
import p006b.p028g.p038l.C1158w;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a */
    private boolean f652a;

    /* renamed from: b */
    private View f653b;

    /* renamed from: c */
    private View f654c;

    /* renamed from: d */
    private View f655d;

    /* renamed from: e */
    Drawable f656e;

    /* renamed from: f */
    Drawable f657f;

    /* renamed from: g */
    Drawable f658g;

    /* renamed from: h */
    boolean f659h;

    /* renamed from: i */
    boolean f660i;

    /* renamed from: j */
    private int f661j;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1158w.m22566r0(this, new C0221b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0880j.f4528a);
        this.f656e = obtainStyledAttributes.getDrawable(C0880j.f4534b);
        this.f657f = obtainStyledAttributes.getDrawable(C0880j.f4544d);
        this.f661j = obtainStyledAttributes.getDimensionPixelSize(C0880j.f4574j, -1);
        boolean z = true;
        if (getId() == C0876f.f4322N) {
            this.f659h = true;
            this.f658g = obtainStyledAttributes.getDrawable(C0880j.f4539c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f659h ? this.f656e != null || this.f657f != null : this.f658g != null) {
            z = false;
        }
        setWillNotDraw(z);
    }

    /* renamed from: a */
    private int m27110a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* renamed from: b */
    private boolean m27109b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f656e;
        if (drawable != null && drawable.isStateful()) {
            this.f656e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f657f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f657f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f658g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f658g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f653b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f656e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f657f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f658g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f654c = findViewById(C0876f.f4331a);
        this.f655d = findViewById(C0876f.f4336f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f652a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z, i, i2, i3, i4);
        View view2 = this.f653b;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            int i5 = ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin;
            view2.layout(i, (measuredHeight - view2.getMeasuredHeight()) - i5, i3, measuredHeight - i5);
        }
        if (this.f659h) {
            Drawable drawable3 = this.f658g;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f656e != null) {
                if (this.f654c.getVisibility() == 0) {
                    drawable2 = this.f656e;
                    left = this.f654c.getLeft();
                    top = this.f654c.getTop();
                    right = this.f654c.getRight();
                    view = this.f654c;
                } else {
                    View view3 = this.f655d;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.f656e.setBounds(0, 0, 0, 0);
                        z3 = true;
                    } else {
                        drawable2 = this.f656e;
                        left = this.f655d.getLeft();
                        top = this.f655d.getTop();
                        right = this.f655d.getRight();
                        view = this.f655d;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z3 = true;
            }
            this.f660i = z4;
            if (!z4 || (drawable = this.f657f) == null) {
                z2 = z3;
            } else {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        View view;
        int i4;
        if (this.f654c == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i4 = this.f661j) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f654c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View view2 = this.f653b;
        if (view2 == null || view2.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (!m27109b(this.f654c)) {
            view = this.f654c;
        } else if (m27109b(this.f655d)) {
            i3 = 0;
            setMeasuredDimension(getMeasuredWidth(), Math.min(i3 + m27110a(this.f653b), mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : SubsamplingScaleImageView.TILE_SIZE_AUTO));
        } else {
            view = this.f655d;
        }
        i3 = m27110a(view);
        setMeasuredDimension(getMeasuredWidth(), Math.min(i3 + m27110a(this.f653b), mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : SubsamplingScaleImageView.TILE_SIZE_AUTO));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f656e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f656e);
        }
        this.f656e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f654c;
            if (view != null) {
                this.f656e.setBounds(view.getLeft(), this.f654c.getTop(), this.f654c.getRight(), this.f654c.getBottom());
            }
        }
        boolean z = true;
        if (!this.f659h ? this.f656e != null || this.f657f != null : this.f658g != null) {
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
        Drawable drawable3 = this.f658g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f658g);
        }
        this.f658g = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f659h && (drawable2 = this.f658g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f659h ? !(this.f656e != null || this.f657f != null) : this.f658g == null) {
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
        Drawable drawable3 = this.f657f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f657f);
        }
        this.f657f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f660i && (drawable2 = this.f657f) != null) {
                drawable2.setBounds(this.f653b.getLeft(), this.f653b.getTop(), this.f653b.getRight(), this.f653b.getBottom());
            }
        }
        boolean z = true;
        if (!this.f659h ? this.f656e != null || this.f657f != null : this.f658g != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f653b;
        if (view != null) {
            removeView(view);
        }
        this.f653b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.f652a = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f656e;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f657f;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f658g;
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
        return (drawable == this.f656e && !this.f659h) || (drawable == this.f657f && this.f660i) || ((drawable == this.f658g && this.f659h) || super.verifyDrawable(drawable));
    }
}
