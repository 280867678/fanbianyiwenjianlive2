package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.c.b;
import androidx.appcompat.view.menu.f;
import androidx.core.view.ViewCompat;
import androidx.core.view.i0;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {
    private View A0;
    private LinearLayout B0;
    private TextView C0;
    private TextView D0;
    private int E0;
    private int F0;
    private boolean G0;
    private int H0;
    private CharSequence x0;
    private CharSequence y0;
    private View z0;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        final /* synthetic */ b o0;

        a(b bVar) {
            this.o0 = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.o0.a();
        }
    }

    public ActionBarContextView(@NonNull Context context) {
        this(context, null);
    }

    private void l() {
        if (this.B0 == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            this.B0 = (LinearLayout) getChildAt(getChildCount() - 1);
            this.C0 = (TextView) this.B0.findViewById(R.id.action_bar_title);
            this.D0 = (TextView) this.B0.findViewById(R.id.action_bar_subtitle);
            if (this.E0 != 0) {
                this.C0.setTextAppearance(getContext(), this.E0);
            }
            if (this.F0 != 0) {
                this.D0.setTextAppearance(getContext(), this.F0);
            }
        }
        this.C0.setText(this.x0);
        this.D0.setText(this.y0);
        boolean z = !TextUtils.isEmpty(this.x0);
        boolean z2 = !TextUtils.isEmpty(this.y0);
        int i = 0;
        this.D0.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout = this.B0;
        if (!z && !z2) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (this.B0.getParent() == null) {
            addView(this.B0);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ void a(int i) {
        super.a(i);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // androidx.appcompat.widget.a
    public boolean c() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.g();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ boolean d() {
        return super.d();
    }

    @Override // androidx.appcompat.widget.a
    public boolean e() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.j();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ boolean f() {
        return super.f();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.y0;
    }

    public CharSequence getTitle() {
        return this.x0;
    }

    @Override // androidx.appcompat.widget.a
    public boolean h() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.l();
        }
        return false;
    }

    public void i() {
        if (this.z0 == null) {
            k();
        }
    }

    public boolean j() {
        return this.G0;
    }

    public void k() {
        removeAllViews();
        this.A0 = null;
        this.q0 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.g();
            this.r0.h();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(ActionBarContextView.class.getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.x0);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        boolean a2 = l0.a(this);
        int paddingRight = a2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.z0;
        if (view == null || view.getVisibility() == 8) {
            i5 = paddingRight;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.z0.getLayoutParams();
            int i6 = a2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = a2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int a3 = androidx.appcompat.widget.a.a(paddingRight, i6, a2);
            i5 = androidx.appcompat.widget.a.a(a3 + a(this.z0, a3, paddingTop, paddingTop2, a2), i7, a2);
        }
        LinearLayout linearLayout = this.B0;
        if (!(linearLayout == null || this.A0 != null || linearLayout.getVisibility() == 8)) {
            i5 += a(this.B0, i5, paddingTop, paddingTop2, a2);
        }
        View view2 = this.A0;
        if (view2 != null) {
            a(view2, i5, paddingTop, paddingTop2, a2);
        }
        int paddingLeft = a2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.q0;
        if (actionMenuView != null) {
            a(actionMenuView, paddingLeft, paddingTop, paddingTop2, !a2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = 1073741824;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(ActionBarContextView.class.getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i2) != 0) {
            int size = View.MeasureSpec.getSize(i);
            int i4 = this.s0;
            if (i4 <= 0) {
                i4 = View.MeasureSpec.getSize(i2);
            }
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i5 = i4 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
            View view = this.z0;
            if (view != null) {
                int a2 = a(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.z0.getLayoutParams();
                paddingLeft = a2 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.q0;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = a(this.q0, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.B0;
            if (linearLayout != null && this.A0 == null) {
                if (this.G0) {
                    this.B0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.B0.getMeasuredWidth();
                    boolean z = measuredWidth <= paddingLeft;
                    if (z) {
                        paddingLeft -= measuredWidth;
                    }
                    this.B0.setVisibility(z ? 0 : 8);
                } else {
                    paddingLeft = a(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.A0;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i6 = layoutParams.width != -2 ? 1073741824 : Integer.MIN_VALUE;
                int i7 = layoutParams.width;
                if (i7 >= 0) {
                    paddingLeft = Math.min(i7, paddingLeft);
                }
                if (layoutParams.height == -2) {
                    i3 = Integer.MIN_VALUE;
                }
                int i8 = layoutParams.height;
                if (i8 >= 0) {
                    i5 = Math.min(i8, i5);
                }
                this.A0.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i6), View.MeasureSpec.makeMeasureSpec(i5, i3));
            }
            if (this.s0 <= 0) {
                int childCount = getChildCount();
                int i9 = 0;
                for (int i10 = 0; i10 < childCount; i10++) {
                    int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingTop;
                    if (measuredHeight > i9) {
                        i9 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i9);
                return;
            }
            setMeasuredDimension(size, i4);
        } else {
            throw new IllegalStateException(ActionBarContextView.class.getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i) {
        this.s0 = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.A0;
        if (view2 != null) {
            removeView(view2);
        }
        this.A0 = view;
        if (!(view == null || (linearLayout = this.B0) == null)) {
            removeView(linearLayout);
            this.B0 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.y0 = charSequence;
        l();
    }

    public void setTitle(CharSequence charSequence) {
        this.x0 = charSequence;
        l();
    }

    public void setTitleOptional(boolean z) {
        if (z != this.G0) {
            requestLayout();
        }
        this.G0 = z;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        f0 a2 = f0.a(context, attributeSet, R.styleable.ActionMode, i, 0);
        ViewCompat.a(this, a2.b(R.styleable.ActionMode_background));
        this.E0 = a2.g(R.styleable.ActionMode_titleTextStyle, 0);
        this.F0 = a2.g(R.styleable.ActionMode_subtitleTextStyle, 0);
        this.s0 = a2.f(R.styleable.ActionMode_height, 0);
        this.H0 = a2.g(R.styleable.ActionMode_closeItemLayout, R.layout.abc_action_mode_close_item_material);
        a2.g();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ i0 a(int i, long j) {
        return super.a(i, j);
    }

    public void a(b bVar) {
        View view = this.z0;
        if (view == null) {
            this.z0 = LayoutInflater.from(getContext()).inflate(this.H0, (ViewGroup) this, false);
            addView(this.z0);
        } else if (view.getParent() == null) {
            addView(this.z0);
        }
        this.z0.findViewById(R.id.action_mode_close_button).setOnClickListener(new a(bVar));
        f fVar = (f) bVar.c();
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.e();
        }
        this.r0 = new ActionMenuPresenter(getContext());
        this.r0.d(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        fVar.a(this.r0, this.p0);
        this.q0 = (ActionMenuView) this.r0.a(this);
        ViewCompat.a(this.q0, (Drawable) null);
        addView(this.q0, layoutParams);
    }
}
