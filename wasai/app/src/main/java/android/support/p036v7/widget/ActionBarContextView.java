package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewPropertyAnimatorCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.ActionMode;
import android.support.p036v7.view.menu.MenuBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.ActionBarContextView */
/* loaded from: classes.dex */
public class ActionBarContextView extends AbsActionBarView {

    /* renamed from: g */
    private CharSequence f3350g;

    /* renamed from: h */
    private CharSequence f3351h;

    /* renamed from: i */
    private View f3352i;

    /* renamed from: j */
    private View f3353j;

    /* renamed from: k */
    private LinearLayout f3354k;

    /* renamed from: l */
    private TextView f3355l;

    /* renamed from: m */
    private TextView f3356m;

    /* renamed from: n */
    private int f3357n;

    /* renamed from: o */
    private int f3358o;

    /* renamed from: p */
    private boolean f3359p;

    /* renamed from: q */
    private int f3360q;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.support.p036v7.widget.AbsActionBarView
    /* renamed from: a */
    public /* bridge */ /* synthetic */ ViewPropertyAnimatorCompat mo22424a(int i, long j) {
        return super.mo22424a(i, j);
    }

    @Override // android.support.p036v7.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // android.support.p036v7.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    @Override // android.support.p036v7.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.support.p036v7.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.support.p036v7.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintTypedArray a = TintTypedArray.m22005a(context, attributeSet, C0512a.C0522j.ActionMode, i, 0);
        ViewCompat.m23692a(this, a.m22012a(C0512a.C0522j.ActionMode_background));
        this.f3357n = a.m21993g(C0512a.C0522j.ActionMode_titleTextStyle, 0);
        this.f3358o = a.m21993g(C0512a.C0522j.ActionMode_subtitleTextStyle, 0);
        this.f3770e = a.m21995f(C0512a.C0522j.ActionMode_height, 0);
        this.f3360q = a.m21993g(C0512a.C0522j.ActionMode_closeItemLayout, C0512a.C0519g.abc_action_mode_close_item_material);
        a.m22013a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f3769d != null) {
            this.f3769d.m21866e();
            this.f3769d.m21862g();
        }
    }

    @Override // android.support.p036v7.widget.AbsActionBarView
    public void setContentHeight(int i) {
        this.f3770e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f3353j;
        if (view2 != null) {
            removeView(view2);
        }
        this.f3353j = view;
        if (!(view == null || (linearLayout = this.f3354k) == null)) {
            removeView(linearLayout);
            this.f3354k = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setTitle(CharSequence charSequence) {
        this.f3350g = charSequence;
        m22877e();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f3351h = charSequence;
        m22877e();
    }

    public CharSequence getTitle() {
        return this.f3350g;
    }

    public CharSequence getSubtitle() {
        return this.f3351h;
    }

    /* renamed from: e */
    private void m22877e() {
        if (this.f3354k == null) {
            LayoutInflater.from(getContext()).inflate(C0512a.C0519g.abc_action_bar_title_item, this);
            this.f3354k = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f3355l = (TextView) this.f3354k.findViewById(C0512a.C0518f.action_bar_title);
            this.f3356m = (TextView) this.f3354k.findViewById(C0512a.C0518f.action_bar_subtitle);
            if (this.f3357n != 0) {
                this.f3355l.setTextAppearance(getContext(), this.f3357n);
            }
            if (this.f3358o != 0) {
                this.f3356m.setTextAppearance(getContext(), this.f3358o);
            }
        }
        this.f3355l.setText(this.f3350g);
        this.f3356m.setText(this.f3351h);
        boolean z = !TextUtils.isEmpty(this.f3350g);
        boolean z2 = !TextUtils.isEmpty(this.f3351h);
        int i = 0;
        this.f3356m.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout = this.f3354k;
        if (!z && !z2) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (this.f3354k.getParent() == null) {
            addView(this.f3354k);
        }
    }

    /* renamed from: a */
    public void m22881a(final ActionMode bVar) {
        View view = this.f3352i;
        if (view == null) {
            this.f3352i = LayoutInflater.from(getContext()).inflate(this.f3360q, (ViewGroup) this, false);
            addView(this.f3352i);
        } else if (view.getParent() == null) {
            addView(this.f3352i);
        }
        this.f3352i.findViewById(C0512a.C0518f.action_mode_close_button).setOnClickListener(new View.OnClickListener() { // from class: android.support.v7.widget.ActionBarContextView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                bVar.mo23089c();
            }
        });
        MenuBuilder hVar = (MenuBuilder) bVar.mo23092b();
        if (this.f3769d != null) {
            this.f3769d.m21864f();
        }
        this.f3769d = new ActionMenuPresenter(getContext());
        this.f3769d.m21870c(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        hVar.m23007a(this.f3769d, this.f3767b);
        this.f3768c = (ActionMenuView) this.f3769d.mo21878a(this);
        ViewCompat.m23692a(this.f3768c, (Drawable) null);
        addView(this.f3768c, layoutParams);
    }

    /* renamed from: b */
    public void m22880b() {
        if (this.f3352i == null) {
            m22879c();
        }
    }

    /* renamed from: c */
    public void m22879c() {
        removeAllViews();
        this.f3353j = null;
        this.f3768c = null;
    }

    @Override // android.support.p036v7.widget.AbsActionBarView
    /* renamed from: a */
    public boolean mo22426a() {
        if (this.f3769d != null) {
            return this.f3769d.m21869d();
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
        int mode = View.MeasureSpec.getMode(i);
        int i3 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
        if (mode != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i2) != 0) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = this.f3770e > 0 ? this.f3770e : View.MeasureSpec.getSize(i2);
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i4 = size2 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
            View view = this.f3352i;
            if (view != null) {
                int a = m22422a(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3352i.getLayoutParams();
                paddingLeft = a - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            if (this.f3768c != null && this.f3768c.getParent() == this) {
                paddingLeft = m22422a(this.f3768c, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f3354k;
            if (linearLayout != null && this.f3353j == null) {
                if (this.f3359p) {
                    this.f3354k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f3354k.getMeasuredWidth();
                    boolean z = measuredWidth <= paddingLeft;
                    if (z) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f3354k.setVisibility(z ? 0 : 8);
                } else {
                    paddingLeft = m22422a(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f3353j;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i5 = layoutParams.width != -2 ? NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE : Integer.MIN_VALUE;
                if (layoutParams.width >= 0) {
                    paddingLeft = Math.min(layoutParams.width, paddingLeft);
                }
                if (layoutParams.height == -2) {
                    i3 = Integer.MIN_VALUE;
                }
                if (layoutParams.height >= 0) {
                    i4 = Math.min(layoutParams.height, i4);
                }
                this.f3353j.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(i4, i3));
            }
            if (this.f3770e <= 0) {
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
        boolean a = C0776by.m21893a(this);
        int paddingRight = a ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f3352i;
        if (view == null || view.getVisibility() == 8) {
            i5 = paddingRight;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3352i.getLayoutParams();
            int i6 = a ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = a ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int a2 = m22425a(paddingRight, i6, a);
            i5 = m22425a(a2 + m22421a(this.f3352i, a2, paddingTop, paddingTop2, a), i7, a);
        }
        LinearLayout linearLayout = this.f3354k;
        int a3 = (linearLayout == null || this.f3353j != null || linearLayout.getVisibility() == 8) ? i5 : i5 + m22421a(this.f3354k, i5, paddingTop, paddingTop2, a);
        View view2 = this.f3353j;
        if (view2 != null) {
            m22421a(view2, a3, paddingTop, paddingTop2, a);
        }
        int paddingLeft = a ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        if (this.f3768c != null) {
            m22421a(this.f3768c, paddingLeft, paddingTop, paddingTop2, !a);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(getClass().getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.f3350g);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f3359p) {
            requestLayout();
        }
        this.f3359p = z;
    }

    /* renamed from: d */
    public boolean m22878d() {
        return this.f3359p;
    }
}
