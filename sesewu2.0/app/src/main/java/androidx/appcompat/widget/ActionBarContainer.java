package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p458o0.ViewCompat;
import tencent.p488p.ActionBarBackgroundDrawable;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a */
    public boolean f151a;

    /* renamed from: b */
    public View f152b;

    /* renamed from: c */
    public View f153c;

    /* renamed from: d */
    public View f154d;

    /* renamed from: e */
    public Drawable f155e;

    /* renamed from: f */
    public Drawable f156f;

    /* renamed from: g */
    public Drawable f157g;

    /* renamed from: h */
    public boolean f158h;

    /* renamed from: i */
    public boolean f159i;

    /* renamed from: j */
    public int f160j;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final int m12536a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* renamed from: b */
    public final boolean m12535b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f155e;
        if (drawable != null && drawable.isStateful()) {
            this.f155e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f156f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f156f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f157g;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f157g.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.f152b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f155e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f156f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f157g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f153c = findViewById(R.id.action_bar);
        this.f154d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f151a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f152b;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (view == null || view.getVisibility() == 8) ? false : true;
        if (!(view == null || view.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            int i5 = ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin;
            view.layout(i, (measuredHeight - view.getMeasuredHeight()) - i5, i3, measuredHeight - i5);
        }
        if (this.f158h) {
            Drawable drawable2 = this.f157g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            z2 = z3;
        } else {
            if (this.f155e != null) {
                if (this.f153c.getVisibility() == 0) {
                    this.f155e.setBounds(this.f153c.getLeft(), this.f153c.getTop(), this.f153c.getRight(), this.f153c.getBottom());
                } else {
                    View view2 = this.f154d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f155e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f155e.setBounds(this.f154d.getLeft(), this.f154d.getTop(), this.f154d.getRight(), this.f154d.getBottom());
                    }
                }
                z3 = true;
            }
            this.f159i = z4;
            if (z4 && (drawable = this.f156f) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            z2 = z3;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.f153c == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i4 = this.f160j) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f153c != null) {
            int mode = View.MeasureSpec.getMode(i2);
            View view = this.f152b;
            if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
                if (!m12535b(this.f153c)) {
                    i3 = m12536a(this.f153c);
                } else {
                    i3 = !m12535b(this.f154d) ? m12536a(this.f154d) : 0;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(m12536a(this.f152b) + i3, mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f155e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f155e);
        }
        this.f155e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f153c;
            if (view != null) {
                this.f155e.setBounds(view.getLeft(), this.f153c.getTop(), this.f153c.getRight(), this.f153c.getBottom());
            }
        }
        boolean z = true;
        z = false;
        if (!this.f158h ? !(this.f155e == null && this.f156f == null) : this.f157g != null) {
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f157g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f157g);
        }
        this.f157g = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f158h && (drawable2 = this.f157g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        z = true;
        if (!this.f158h ? this.f155e == null && this.f156f == null : this.f157g == null) {
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f156f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f156f);
        }
        this.f156f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f159i && (drawable2 = this.f156f) != null) {
                drawable2.setBounds(this.f152b.getLeft(), this.f152b.getTop(), this.f152b.getRight(), this.f152b.getBottom());
            }
        }
        boolean z = true;
        z = false;
        if (!this.f158h ? !(this.f155e == null && this.f156f == null) : this.f157g != null) {
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f152b;
        if (view != null) {
            removeView(view);
        }
        this.f152b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.f151a = z;
        setDescendantFocusability(z ? 393216 : NeuQuant.alpharadbias);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f155e;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f156f;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f157g;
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
        return (drawable == this.f155e && !this.f158h) || (drawable == this.f156f && this.f159i) || ((drawable == this.f157g && this.f158h) || super.verifyDrawable(drawable));
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ActionBarBackgroundDrawable bVar = new ActionBarBackgroundDrawable(this);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setBackground(bVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2348b.f10440a);
        boolean z = false;
        this.f155e = obtainStyledAttributes.getDrawable(0);
        this.f156f = obtainStyledAttributes.getDrawable(2);
        this.f160j = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f158h = true;
            this.f157g = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f158h ? this.f155e == null && this.f156f == null : this.f157g == null) {
            z = true;
        }
        setWillNotDraw(z);
    }
}
