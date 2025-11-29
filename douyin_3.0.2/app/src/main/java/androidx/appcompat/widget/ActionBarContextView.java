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
    private static final String f916g = "ActionBarContextView";

    /* renamed from: h */
    private CharSequence f917h;

    /* renamed from: i */
    private CharSequence f918i;

    /* renamed from: j */
    private View f919j;

    /* renamed from: k */
    private View f920k;

    /* renamed from: l */
    private LinearLayout f921l;

    /* renamed from: m */
    private TextView f922m;

    /* renamed from: n */
    private TextView f923n;

    /* renamed from: o */
    private int f924o;

    /* renamed from: p */
    private int f925p;

    /* renamed from: q */
    private boolean f926q;

    /* renamed from: r */
    private int f927r;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: a */
    public /* bridge */ /* synthetic */ ViewPropertyAnimatorCompat mo37825a(int i, long j) {
        return super.mo37825a(i, j);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo37827a(int i) {
        super.mo37827a(i);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo37821b() {
        super.mo37821b();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: e */
    public /* bridge */ /* synthetic */ boolean mo37817e() {
        return super.mo37817e();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: f */
    public /* bridge */ /* synthetic */ boolean mo37816f() {
        return super.mo37816f();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: g */
    public /* bridge */ /* synthetic */ boolean mo37815g() {
        return super.mo37815g();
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
    public /* bridge */ /* synthetic */ void mo37814h() {
        super.mo37814h();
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

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintTypedArray a = TintTypedArray.m37787a(context, attributeSet, C0060R.styleable.ActionMode, i, 0);
        ViewCompat.m35300a(this, a.m37797a(C0060R.styleable.ActionMode_background));
        this.f924o = a.m37769g(C0060R.styleable.ActionMode_titleTextStyle, 0);
        this.f925p = a.m37769g(C0060R.styleable.ActionMode_subtitleTextStyle, 0);
        this.f1444e = a.m37771f(C0060R.styleable.ActionMode_height, 0);
        this.f927r = a.m37769g(C0060R.styleable.ActionMode_closeItemLayout, C0060R.C0063layout.abc_action_mode_close_item_material);
        a.m37776e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f1443d != null) {
            this.f1443d.m38137g();
            this.f1443d.m38135i();
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int i) {
        this.f1444e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f920k;
        if (view2 != null) {
            removeView(view2);
        }
        this.f920k = view;
        if (!(view == null || (linearLayout = this.f921l) == null)) {
            removeView(linearLayout);
            this.f921l = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setTitle(CharSequence charSequence) {
        this.f917h = charSequence;
        m38178l();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f918i = charSequence;
        m38178l();
    }

    public CharSequence getTitle() {
        return this.f917h;
    }

    public CharSequence getSubtitle() {
        return this.f918i;
    }

    /* renamed from: l */
    private void m38178l() {
        if (this.f921l == null) {
            LayoutInflater.from(getContext()).inflate(C0060R.C0063layout.abc_action_bar_title_item, this);
            this.f921l = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f922m = (TextView) this.f921l.findViewById(C0060R.C0062id.action_bar_title);
            this.f923n = (TextView) this.f921l.findViewById(C0060R.C0062id.action_bar_subtitle);
            if (this.f924o != 0) {
                this.f922m.setTextAppearance(getContext(), this.f924o);
            }
            if (this.f925p != 0) {
                this.f923n.setTextAppearance(getContext(), this.f925p);
            }
        }
        this.f922m.setText(this.f917h);
        this.f923n.setText(this.f918i);
        boolean z = !TextUtils.isEmpty(this.f917h);
        boolean z2 = !TextUtils.isEmpty(this.f918i);
        int i = 0;
        this.f923n.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout = this.f921l;
        if (!z && !z2) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (this.f921l.getParent() == null) {
            addView(this.f921l);
        }
    }

    /* renamed from: a */
    public void m38182a(final ActionMode bVar) {
        View view = this.f919j;
        if (view == null) {
            this.f919j = LayoutInflater.from(getContext()).inflate(this.f927r, (ViewGroup) this, false);
            addView(this.f919j);
        } else if (view.getParent() == null) {
            addView(this.f919j);
        }
        this.f919j.findViewById(C0060R.C0062id.action_mode_close_button).setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ActionBarContextView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                bVar.mo38390c();
            }
        });
        MenuBuilder fVar = (MenuBuilder) bVar.mo38394b();
        if (this.f1443d != null) {
            this.f1443d.m38136h();
        }
        this.f1443d = new ActionMenuPresenter(getContext());
        this.f1443d.m38145b(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        fVar.m38296a(this.f1443d, this.f1441b);
        this.f1442c = (ActionMenuView) this.f1443d.mo14687a(this);
        ViewCompat.m35300a(this.f1442c, (Drawable) null);
        addView(this.f1442c, layoutParams);
    }

    /* renamed from: i */
    public void m38181i() {
        if (this.f919j == null) {
            m38180j();
        }
    }

    /* renamed from: j */
    public void m38180j() {
        removeAllViews();
        this.f920k = null;
        this.f1442c = null;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: a */
    public boolean mo37828a() {
        if (this.f1443d != null) {
            return this.f1443d.m38140e();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: c */
    public boolean mo37819c() {
        if (this.f1443d != null) {
            return this.f1443d.m38137g();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: d */
    public boolean mo37818d() {
        if (this.f1443d != null) {
            return this.f1443d.m38134j();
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
            int size2 = this.f1444e > 0 ? this.f1444e : View.MeasureSpec.getSize(i2);
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i4 = size2 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
            View view = this.f919j;
            if (view != null) {
                int a = m37824a(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f919j.getLayoutParams();
                paddingLeft = a - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            if (this.f1442c != null && this.f1442c.getParent() == this) {
                paddingLeft = m37824a(this.f1442c, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f921l;
            if (linearLayout != null && this.f920k == null) {
                if (this.f926q) {
                    this.f921l.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f921l.getMeasuredWidth();
                    boolean z = measuredWidth <= paddingLeft;
                    if (z) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f921l.setVisibility(z ? 0 : 8);
                } else {
                    paddingLeft = m37824a(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f920k;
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
                this.f920k.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(i4, i3));
            }
            if (this.f1444e <= 0) {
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
        boolean a = ViewUtils.m37740a(this);
        int paddingRight = a ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f919j;
        if (view == null || view.getVisibility() == 8) {
            i5 = paddingRight;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f919j.getLayoutParams();
            int i6 = a ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = a ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int a2 = m37826a(paddingRight, i6, a);
            i5 = m37826a(a2 + m37823a(this.f919j, a2, paddingTop, paddingTop2, a), i7, a);
        }
        LinearLayout linearLayout = this.f921l;
        int a3 = (linearLayout == null || this.f920k != null || linearLayout.getVisibility() == 8) ? i5 : i5 + m37823a(this.f921l, i5, paddingTop, paddingTop2, a);
        View view2 = this.f920k;
        if (view2 != null) {
            m37823a(view2, a3, paddingTop, paddingTop2, a);
        }
        int paddingLeft = a ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        if (this.f1442c != null) {
            m37823a(this.f1442c, paddingLeft, paddingTop, paddingTop2, !a);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(getClass().getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.f917h);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f926q) {
            requestLayout();
        }
        this.f926q = z;
    }

    /* renamed from: k */
    public boolean m38179k() {
        return this.f926q;
    }
}
