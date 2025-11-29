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
import androidx.appcompat.C0060R;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActionBarContextView extends AbsActionBarView {

    /* renamed from: g */
    private CharSequence f909g;

    /* renamed from: h */
    private CharSequence f910h;

    /* renamed from: i */
    private View f911i;

    /* renamed from: j */
    private View f912j;

    /* renamed from: k */
    private LinearLayout f913k;

    /* renamed from: l */
    private TextView f914l;

    /* renamed from: m */
    private TextView f915m;

    /* renamed from: n */
    private int f916n;

    /* renamed from: o */
    private int f917o;

    /* renamed from: p */
    private boolean f918p;

    /* renamed from: q */
    private int f919q;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: a */
    public /* bridge */ /* synthetic */ ViewPropertyAnimatorCompat mo42747a(int i, long j) {
        return super.mo42747a(i, j);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo42749a(int i) {
        super.mo42749a(i);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo42743b() {
        super.mo42743b();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: e */
    public /* bridge */ /* synthetic */ boolean mo42739e() {
        return super.mo42739e();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: f */
    public /* bridge */ /* synthetic */ boolean mo42738f() {
        return super.mo42738f();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: g */
    public /* bridge */ /* synthetic */ boolean mo42737g() {
        return super.mo42737g();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: h */
    public /* bridge */ /* synthetic */ void mo42736h() {
        super.mo42736h();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    public ActionBarContextView(@NonNull Context context) {
        this(context, null);
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.actionModeStyle);
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintTypedArray a = TintTypedArray.m42708a(context, attributeSet, C0060R.styleable.ActionMode, i, 0);
        ViewCompat.m39067a(this, a.m42718a(C0060R.styleable.ActionMode_background));
        this.f916n = a.m42689g(C0060R.styleable.ActionMode_titleTextStyle, 0);
        this.f917o = a.m42689g(C0060R.styleable.ActionMode_subtitleTextStyle, 0);
        this.f1437e = a.m42692f(C0060R.styleable.ActionMode_height, 0);
        this.f919q = a.m42689g(C0060R.styleable.ActionMode_closeItemLayout, C0060R.C0063layout.abc_action_mode_close_item_material);
        a.m42694f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f1436d != null) {
            this.f1436d.m43061g();
            this.f1436d.m43058i();
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int i) {
        this.f1437e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f912j;
        if (view2 != null) {
            removeView(view2);
        }
        this.f912j = view;
        if (!(view == null || (linearLayout = this.f913k) == null)) {
            removeView(linearLayout);
            this.f913k = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setTitle(CharSequence charSequence) {
        this.f909g = charSequence;
        m43102l();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f910h = charSequence;
        m43102l();
    }

    public CharSequence getTitle() {
        return this.f909g;
    }

    public CharSequence getSubtitle() {
        return this.f910h;
    }

    /* renamed from: l */
    private void m43102l() {
        if (this.f913k == null) {
            LayoutInflater.from(getContext()).inflate(C0060R.C0063layout.abc_action_bar_title_item, this);
            this.f913k = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f914l = (TextView) this.f913k.findViewById(C0060R.C0062id.action_bar_title);
            this.f915m = (TextView) this.f913k.findViewById(C0060R.C0062id.action_bar_subtitle);
            if (this.f916n != 0) {
                this.f914l.setTextAppearance(getContext(), this.f916n);
            }
            if (this.f917o != 0) {
                this.f915m.setTextAppearance(getContext(), this.f917o);
            }
        }
        this.f914l.setText(this.f909g);
        this.f915m.setText(this.f910h);
        boolean z = !TextUtils.isEmpty(this.f909g);
        boolean z2 = !TextUtils.isEmpty(this.f910h);
        int i = 0;
        this.f915m.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout = this.f913k;
        if (!z && !z2) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (this.f913k.getParent() == null) {
            addView(this.f913k);
        }
    }

    /* renamed from: a */
    public void m43106a(final ActionMode bVar) {
        View view = this.f911i;
        if (view == null) {
            this.f911i = LayoutInflater.from(getContext()).inflate(this.f919q, (ViewGroup) this, false);
            addView(this.f911i);
        } else if (view.getParent() == null) {
            addView(this.f911i);
        }
        this.f911i.findViewById(C0060R.C0062id.action_mode_close_button).setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ActionBarContextView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                bVar.mo43314c();
            }
        });
        MenuBuilder fVar = (MenuBuilder) bVar.mo43318b();
        if (this.f1436d != null) {
            this.f1436d.m43059h();
        }
        this.f1436d = new ActionMenuPresenter(getContext());
        this.f1436d.m43069b(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        fVar.m43220a(this.f1436d, this.f1434b);
        this.f1435c = (ActionMenuView) this.f1436d.mo17272a(this);
        ViewCompat.m39067a(this.f1435c, (Drawable) null);
        addView(this.f1435c, layoutParams);
    }

    /* renamed from: i */
    public void m43105i() {
        if (this.f911i == null) {
            m43104j();
        }
    }

    /* renamed from: j */
    public void m43104j() {
        removeAllViews();
        this.f912j = null;
        this.f1435c = null;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: a */
    public boolean mo42750a() {
        if (this.f1436d != null) {
            return this.f1436d.m43064e();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: c */
    public boolean mo42741c() {
        if (this.f1436d != null) {
            return this.f1436d.m43061g();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: d */
    public boolean mo42740d() {
        if (this.f1436d != null) {
            return this.f1436d.m43057j();
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = 1073741824;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i2) != 0) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = this.f1437e > 0 ? this.f1437e : View.MeasureSpec.getSize(i2);
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i4 = size2 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
            View view = this.f911i;
            if (view != null) {
                int a = m42746a(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f911i.getLayoutParams();
                paddingLeft = a - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            if (this.f1435c != null && this.f1435c.getParent() == this) {
                paddingLeft = m42746a(this.f1435c, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f913k;
            if (linearLayout != null && this.f912j == null) {
                if (this.f918p) {
                    this.f913k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f913k.getMeasuredWidth();
                    boolean z = measuredWidth <= paddingLeft;
                    if (z) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f913k.setVisibility(z ? 0 : 8);
                } else {
                    paddingLeft = m42746a(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f912j;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i5 = layoutParams.width != -2 ? 1073741824 : Integer.MIN_VALUE;
                if (layoutParams.width >= 0) {
                    paddingLeft = Math.min(layoutParams.width, paddingLeft);
                }
                if (layoutParams.height == -2) {
                    i3 = Integer.MIN_VALUE;
                }
                if (layoutParams.height >= 0) {
                    i4 = Math.min(layoutParams.height, i4);
                }
                this.f912j.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(i4, i3));
            }
            if (this.f1437e <= 0) {
                int childCount = getChildCount();
                int i6 = 0;
                for (int i7 = 0; i7 < childCount; i7++) {
                    int measuredHeight = getChildAt(i7).getMeasuredHeight() + paddingTop;
                    if (measuredHeight > i6) {
                        i6 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i6);
                return;
            }
            setMeasuredDimension(size, size2);
        } else {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        boolean a = ViewUtils.m42660a(this);
        int paddingRight = a ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f911i;
        if (view == null || view.getVisibility() == 8) {
            i5 = paddingRight;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f911i.getLayoutParams();
            int i6 = a ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = a ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int a2 = m42748a(paddingRight, i6, a);
            i5 = m42748a(a2 + m42745a(this.f911i, a2, paddingTop, paddingTop2, a), i7, a);
        }
        LinearLayout linearLayout = this.f913k;
        int a3 = (linearLayout == null || this.f912j != null || linearLayout.getVisibility() == 8) ? i5 : i5 + m42745a(this.f913k, i5, paddingTop, paddingTop2, a);
        View view2 = this.f912j;
        if (view2 != null) {
            m42745a(view2, a3, paddingTop, paddingTop2, a);
        }
        int paddingLeft = a ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        if (this.f1435c != null) {
            m42745a(this.f1435c, paddingLeft, paddingTop, paddingTop2, !a);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(getClass().getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.f909g);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f918p) {
            requestLayout();
        }
        this.f918p = z;
    }

    /* renamed from: k */
    public boolean m43103k() {
        return this.f918p;
    }
}
