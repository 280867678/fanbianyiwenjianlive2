package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class ActionBarContextView extends AbsActionBarView {

    /* renamed from: i */
    public CharSequence f808i;

    /* renamed from: j */
    public CharSequence f809j;

    /* renamed from: k */
    public View f810k;

    /* renamed from: l */
    public View f811l;

    /* renamed from: m */
    public View f812m;

    /* renamed from: n */
    public LinearLayout f813n;

    /* renamed from: o */
    public TextView f814o;

    /* renamed from: p */
    public TextView f815p;

    /* renamed from: q */
    public int f816q;

    /* renamed from: r */
    public int f817r;

    /* renamed from: s */
    public boolean f818s;

    /* renamed from: t */
    public int f819t;

    public ActionBarContextView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m42184a(final ActionMode actionMode) {
        View view = this.f810k;
        if (view == null) {
            this.f810k = LayoutInflater.from(getContext()).inflate(this.f819t, (ViewGroup) this, false);
            addView(this.f810k);
        } else if (view.getParent() == null) {
            addView(this.f810k);
        }
        this.f811l = this.f810k.findViewById(C0072R.C0076id.action_mode_close_button);
        this.f811l.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ActionBarContextView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                actionMode.mo42386a();
            }
        });
        MenuBuilder menuBuilder = (MenuBuilder) actionMode.mo42378c();
        ActionMenuPresenter actionMenuPresenter = this.f790d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m42149d();
        }
        this.f790d = new ActionMenuPresenter(getContext());
        this.f790d.m42147d(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuBuilder.m42295a(this.f790d, this.f788b);
        this.f789c = (ActionMenuView) this.f790d.mo42153b(this);
        ViewCompat.m39644a(this.f789c, (Drawable) null);
        addView(this.f789c, layoutParams);
    }

    /* renamed from: b */
    public void m42183b() {
        if (this.f810k == null) {
            m42180e();
        }
    }

    /* renamed from: c */
    public final void m42182c() {
        if (this.f813n == null) {
            LayoutInflater.from(getContext()).inflate(C0072R.C0078layout.abc_action_bar_title_item, this);
            this.f813n = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f814o = (TextView) this.f813n.findViewById(C0072R.C0076id.action_bar_title);
            this.f815p = (TextView) this.f813n.findViewById(C0072R.C0076id.action_bar_subtitle);
            if (this.f816q != 0) {
                this.f814o.setTextAppearance(getContext(), this.f816q);
            }
            if (this.f817r != 0) {
                this.f815p.setTextAppearance(getContext(), this.f817r);
            }
        }
        this.f814o.setText(this.f808i);
        this.f815p.setText(this.f809j);
        boolean z = !TextUtils.isEmpty(this.f808i);
        boolean z2 = !TextUtils.isEmpty(this.f809j);
        int i = 0;
        this.f815p.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout = this.f813n;
        if (!z && !z2) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (this.f813n.getParent() == null) {
            addView(this.f813n);
        }
    }

    /* renamed from: d */
    public boolean m42181d() {
        return this.f818s;
    }

    /* renamed from: e */
    public void m42180e() {
        removeAllViews();
        this.f812m = null;
        this.f789c = null;
        this.f790d = null;
        View view = this.f811l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f809j;
    }

    public CharSequence getTitle() {
        return this.f808i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f790d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m42144f();
            this.f790d.m42142g();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(ActionBarContextView.class.getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.f808i);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        boolean a = ViewUtils.m41570a(this);
        int paddingRight = a ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f810k;
        if (view == null || view.getVisibility() == 8) {
            i5 = paddingRight;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f810k.getLayoutParams();
            int i6 = a ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = a ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int a2 = AbsActionBarView.m42194a(paddingRight, i6, a);
            i5 = AbsActionBarView.m42194a(a2 + m42191a(this.f810k, a2, paddingTop, paddingTop2, a), i7, a);
        }
        LinearLayout linearLayout = this.f813n;
        if (!(linearLayout == null || this.f812m != null || linearLayout.getVisibility() == 8)) {
            i5 += m42191a(this.f813n, i5, paddingTop, paddingTop2, a);
        }
        int i8 = i5;
        View view2 = this.f812m;
        if (view2 != null) {
            m42191a(view2, i8, paddingTop, paddingTop2, a);
        }
        int paddingLeft = a ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f789c;
        if (actionMenuView != null) {
            m42191a(actionMenuView, paddingLeft, paddingTop, paddingTop2, !a);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
        if (mode != 1073741824) {
            throw new IllegalStateException(ActionBarContextView.class.getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i2) != 0) {
            int size = View.MeasureSpec.getSize(i);
            int i4 = this.f791e;
            if (i4 <= 0) {
                i4 = View.MeasureSpec.getSize(i2);
            }
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i5 = i4 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
            View view = this.f810k;
            if (view != null) {
                int a = m42192a(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f810k.getLayoutParams();
                paddingLeft = a - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f789c;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = m42192a(this.f789c, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f813n;
            if (linearLayout != null && this.f812m == null) {
                if (this.f818s) {
                    this.f813n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f813n.getMeasuredWidth();
                    boolean z = measuredWidth <= paddingLeft;
                    if (z) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f813n.setVisibility(z ? 0 : 8);
                } else {
                    paddingLeft = m42192a(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f812m;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i6 = layoutParams.width != -2 ? InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE : Integer.MIN_VALUE;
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
                this.f812m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i6), View.MeasureSpec.makeMeasureSpec(i5, i3));
            }
            if (this.f791e <= 0) {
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

    @Override // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int i) {
        this.f791e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f812m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f812m = view;
        if (!(view == null || (linearLayout = this.f813n) == null)) {
            removeView(linearLayout);
            this.f813n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f809j = charSequence;
        m42182c();
    }

    public void setTitle(CharSequence charSequence) {
        this.f808i = charSequence;
        m42182c();
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f818s) {
            requestLayout();
        }
        this.f818s = z;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0072R.attr.actionModeStyle);
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintTypedArray a = TintTypedArray.m41679a(context, attributeSet, C0072R.styleable.ActionMode, i, 0);
        ViewCompat.m39644a(this, a.m41677b(C0072R.styleable.ActionMode_background));
        this.f816q = a.m41665g(C0072R.styleable.ActionMode_titleTextStyle, 0);
        this.f817r = a.m41665g(C0072R.styleable.ActionMode_subtitleTextStyle, 0);
        this.f791e = a.m41667f(C0072R.styleable.ActionMode_height, 0);
        this.f819t = a.m41665g(C0072R.styleable.ActionMode_closeItemLayout, C0072R.C0078layout.abc_action_mode_close_item_material);
        a.m41678b();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: a */
    public boolean mo42185a() {
        ActionMenuPresenter actionMenuPresenter = this.f790d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m42138j();
        }
        return false;
    }
}
