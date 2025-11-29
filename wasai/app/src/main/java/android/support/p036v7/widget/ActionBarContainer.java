package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.zhihu.matisse.filter.Filter;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.ActionBarContainer */
/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a */
    Drawable f3340a;

    /* renamed from: b */
    Drawable f3341b;

    /* renamed from: c */
    Drawable f3342c;

    /* renamed from: d */
    boolean f3343d;

    /* renamed from: e */
    boolean f3344e;

    /* renamed from: f */
    private boolean f3345f;

    /* renamed from: g */
    private View f3346g;

    /* renamed from: h */
    private View f3347h;

    /* renamed from: i */
    private View f3348i;

    /* renamed from: j */
    private int f3349j;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewCompat.m23692a(this, new ActionBarBackgroundDrawable(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0512a.C0522j.ActionBar);
        this.f3340a = obtainStyledAttributes.getDrawable(C0512a.C0522j.ActionBar_background);
        this.f3341b = obtainStyledAttributes.getDrawable(C0512a.C0522j.ActionBar_backgroundStacked);
        this.f3349j = obtainStyledAttributes.getDimensionPixelSize(C0512a.C0522j.ActionBar_height, -1);
        if (getId() == C0512a.C0518f.split_action_bar) {
            this.f3343d = true;
            this.f3342c = obtainStyledAttributes.getDrawable(C0512a.C0522j.ActionBar_backgroundSplit);
        }
        obtainStyledAttributes.recycle();
        boolean z = false;
        if (!this.f3343d ? this.f3340a == null && this.f3341b == null : this.f3342c == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f3347h = findViewById(C0512a.C0518f.action_bar);
        this.f3348i = findViewById(C0512a.C0518f.action_context_bar);
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f3340a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f3340a);
        }
        this.f3340a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f3347h;
            if (view != null) {
                this.f3340a.setBounds(view.getLeft(), this.f3347h.getTop(), this.f3347h.getRight(), this.f3347h.getBottom());
            }
        }
        boolean z = true;
        if (!this.f3343d ? !(this.f3340a == null && this.f3341b == null) : this.f3342c != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f3341b;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f3341b);
        }
        this.f3341b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f3344e && (drawable2 = this.f3341b) != null) {
                drawable2.setBounds(this.f3346g.getLeft(), this.f3346g.getTop(), this.f3346g.getRight(), this.f3346g.getBottom());
            }
        }
        boolean z = true;
        if (!this.f3343d ? !(this.f3340a == null && this.f3341b == null) : this.f3342c != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f3342c;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f3342c);
        }
        this.f3342c = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f3343d && (drawable2 = this.f3342c) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f3343d ? this.f3340a == null && this.f3341b == null : this.f3342c == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f3340a;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f3341b;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f3342c;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f3340a && !this.f3343d) || (drawable == this.f3341b && this.f3344e) || ((drawable == this.f3342c && this.f3343d) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3340a;
        if (drawable != null && drawable.isStateful()) {
            this.f3340a.setState(getDrawableState());
        }
        Drawable drawable2 = this.f3341b;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f3341b.setState(getDrawableState());
        }
        Drawable drawable3 = this.f3342c;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f3342c.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3340a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f3341b;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f3342c;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public void setTransitioning(boolean z) {
        this.f3345f = z;
        setDescendantFocusability(z ? 393216 : NTLMConstants.FLAG_TARGET_TYPE_SHARE);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f3345f || super.onInterceptTouchEvent(motionEvent);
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

    public void setTabContainer(ScrollingTabContainerView bhVar) {
        View view = this.f3346g;
        if (view != null) {
            removeView(view);
        }
        this.f3346g = bhVar;
        if (bhVar != null) {
            addView(bhVar);
            ViewGroup.LayoutParams layoutParams = bhVar.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            bhVar.setAllowCollapse(false);
        }
    }

    public View getTabContainer() {
        return this.f3346g;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    /* renamed from: a */
    private boolean m22883a(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    /* renamed from: b */
    private int m22882b(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.f3347h == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i4 = this.f3349j) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f3347h != null) {
            int mode = View.MeasureSpec.getMode(i2);
            View view = this.f3346g;
            if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
                if (!m22883a(this.f3347h)) {
                    i3 = m22882b(this.f3347h);
                } else {
                    i3 = !m22883a(this.f3348i) ? m22882b(this.f3348i) : 0;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(i3 + m22882b(this.f3346g), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Filter.MAX));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f3346g;
        boolean z2 = true;
        z2 = false;
        boolean z3 = (view == null || view.getVisibility() == 8) ? false : true;
        if (!(view == null || view.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            view.layout(i, (measuredHeight - view.getMeasuredHeight()) - layoutParams.bottomMargin, i3, measuredHeight - layoutParams.bottomMargin);
        }
        if (this.f3343d) {
            Drawable drawable2 = this.f3342c;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f3340a != null) {
                if (this.f3347h.getVisibility() == 0) {
                    this.f3340a.setBounds(this.f3347h.getLeft(), this.f3347h.getTop(), this.f3347h.getRight(), this.f3347h.getBottom());
                } else {
                    View view2 = this.f3348i;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f3340a.setBounds(0, 0, 0, 0);
                    } else {
                        this.f3340a.setBounds(this.f3348i.getLeft(), this.f3348i.getTop(), this.f3348i.getRight(), this.f3348i.getBottom());
                    }
                }
                z2 = true;
            }
            this.f3344e = z3;
            if (z3 && (drawable = this.f3341b) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }
}
