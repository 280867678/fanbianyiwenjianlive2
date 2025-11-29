package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0116g;
import p006b.p007a.C0845a;
import p006b.p007a.C0850f;
import p006b.p007a.C0851g;
import p006b.p007a.C0854j;
import p006b.p007a.p014o.AbstractC0876b;
import p006b.p028g.p038l.C1067a0;
import p006b.p028g.p038l.C1132w;

/* loaded from: classes.dex */
public class ActionBarContextView extends AbstractC0206a {

    /* renamed from: i */
    private CharSequence f662i;

    /* renamed from: j */
    private CharSequence f663j;

    /* renamed from: k */
    private View f664k;

    /* renamed from: l */
    private View f665l;

    /* renamed from: m */
    private LinearLayout f666m;

    /* renamed from: n */
    private TextView f667n;

    /* renamed from: o */
    private TextView f668o;

    /* renamed from: p */
    private int f669p;

    /* renamed from: q */
    private int f670q;

    /* renamed from: r */
    private boolean f671r;

    /* renamed from: s */
    private int f672s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0142a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ AbstractC0876b f673a;

        View$OnClickListenerC0142a(AbstractC0876b abstractC0876b) {
            ActionBarContextView.this = r1;
            this.f673a = abstractC0876b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f673a.mo425c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4235k);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, C0854j.f4658y, i, 0);
        C1132w.m6327r0(this, m1193v.mo1706g(C0854j.f4663z));
        this.f669p = m1193v.mo1713n(C0854j.f4422D, 0);
        this.f670q = m1193v.mo1713n(C0854j.f4417C, 0);
        this.f1056e = m1193v.mo1712m(C0854j.f4412B, 0);
        this.f672s = m1193v.mo1713n(C0854j.f4407A, C0851g.f4369d);
        m1193v.mo1719w();
    }

    /* renamed from: i */
    private void m763i() {
        if (this.f666m == null) {
            LayoutInflater.from(getContext()).inflate(C0851g.f4366a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f666m = linearLayout;
            this.f667n = (TextView) linearLayout.findViewById(C0850f.f4344e);
            this.f668o = (TextView) this.f666m.findViewById(C0850f.f4343d);
            if (this.f669p != 0) {
                this.f667n.setTextAppearance(getContext(), this.f669p);
            }
            if (this.f670q != 0) {
                this.f668o.setTextAppearance(getContext(), this.f670q);
            }
        }
        this.f667n.setText(this.f662i);
        this.f668o.setText(this.f663j);
        boolean z = !TextUtils.isEmpty(this.f662i);
        boolean z2 = !TextUtils.isEmpty(this.f663j);
        int i = 0;
        this.f668o.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout2 = this.f666m;
        if (!z && !z2) {
            i = 8;
        }
        linearLayout2.setVisibility(i);
        if (this.f666m.getParent() == null) {
            addView(this.f666m);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0206a
    /* renamed from: f */
    public /* bridge */ /* synthetic */ C1067a0 mo895f(int i, long j) {
        return super.mo895f(i, j);
    }

    /* renamed from: g */
    public void mo896g() {
        if (this.f664k == null) {
            mo905k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0206a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0206a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f663j;
    }

    public CharSequence getTitle() {
        return this.f662i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003c  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo903h(AbstractC0876b abstractC0876b) {
        View view;
        C0212c c0212c;
        View view2 = this.f664k;
        if (view2 != null) {
            if (view2.getParent() == null) {
                view = this.f664k;
            }
            this.f664k.findViewById(C0850f.f4348i).setOnClickListener(new View$OnClickListenerC0142a(abstractC0876b));
            C0116g c0116g = (C0116g) abstractC0876b.mo427e();
            c0212c = this.f1055d;
            if (c0212c != null) {
                c0212c.mo1644C();
            }
            C0212c c0212c2 = new C0212c(getContext());
            this.f1055d = c0212c2;
            c0212c2.mo1654N(true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            c0116g.mo640c(this.f1055d, this.f1053b);
            ActionMenuView actionMenuView = (ActionMenuView) this.f1055d.mo550s(this);
            this.f1054c = actionMenuView;
            C1132w.m6327r0(actionMenuView, null);
            addView(this.f1054c, layoutParams);
        }
        view = LayoutInflater.from(getContext()).inflate(this.f672s, (ViewGroup) this, false);
        this.f664k = view;
        addView(view);
        this.f664k.findViewById(C0850f.f4348i).setOnClickListener(new View$OnClickListenerC0142a(abstractC0876b));
        C0116g c0116g2 = (C0116g) abstractC0876b.mo427e();
        c0212c = this.f1055d;
        if (c0212c != null) {
        }
        C0212c c0212c22 = new C0212c(getContext());
        this.f1055d = c0212c22;
        c0212c22.mo1654N(true);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        c0116g2.mo640c(this.f1055d, this.f1053b);
        ActionMenuView actionMenuView2 = (ActionMenuView) this.f1055d.mo550s(this);
        this.f1054c = actionMenuView2;
        C1132w.m6327r0(actionMenuView2, null);
        addView(this.f1054c, layoutParams2);
    }

    /* renamed from: j */
    public boolean mo904j() {
        return this.f671r;
    }

    /* renamed from: k */
    public void mo905k() {
        removeAllViews();
        this.f665l = null;
        this.f1054c = null;
    }

    /* renamed from: l */
    public boolean mo906l() {
        C0212c c0212c = this.f1055d;
        if (c0212c != null) {
            return c0212c.mo1655O();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0212c c0212c = this.f1055d;
        if (c0212c != null) {
            c0212c.mo1646F();
            this.f1055d.mo1647G();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0206a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f662i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean m1298b = C0247m0.m1298b(this);
        int paddingRight = m1298b ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f664k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f664k.getLayoutParams();
            int i5 = m1298b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = m1298b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int m1066d = AbstractC0206a.m1066d(paddingRight, i5, m1298b);
            paddingRight = AbstractC0206a.m1066d(m1066d + mo1621e(this.f664k, m1066d, paddingTop, paddingTop2, m1298b), i6, m1298b);
        }
        int i7 = paddingRight;
        LinearLayout linearLayout = this.f666m;
        if (linearLayout != null && this.f665l == null && linearLayout.getVisibility() != 8) {
            i7 += mo1621e(this.f666m, i7, paddingTop, paddingTop2, m1298b);
        }
        int i8 = i7;
        View view2 = this.f665l;
        if (view2 != null) {
            mo1621e(view2, i8, paddingTop, paddingTop2, m1298b);
        }
        int paddingLeft = m1298b ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1054c;
        if (actionMenuView != null) {
            mo1621e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !m1298b);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = 1073741824;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        } else {
            int size = View.MeasureSpec.getSize(i);
            int i4 = this.f1056e;
            if (i4 <= 0) {
                i4 = View.MeasureSpec.getSize(i2);
            }
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i5 = i4 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
            View view = this.f664k;
            if (view != null) {
                int mo1620c = mo1620c(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f664k.getLayoutParams();
                paddingLeft = mo1620c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f1054c;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = mo1620c(this.f1054c, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f666m;
            if (linearLayout != null && this.f665l == null) {
                if (this.f671r) {
                    this.f666m.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f666m.getMeasuredWidth();
                    boolean z = measuredWidth <= paddingLeft;
                    if (z) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f666m.setVisibility(z ? 0 : 8);
                } else {
                    paddingLeft = mo1620c(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f665l;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i6 = layoutParams.width;
                int i7 = i6 != -2 ? 1073741824 : Integer.MIN_VALUE;
                if (i6 >= 0) {
                    paddingLeft = Math.min(i6, paddingLeft);
                }
                int i8 = layoutParams.height;
                if (i8 == -2) {
                    i3 = Integer.MIN_VALUE;
                }
                if (i8 >= 0) {
                    i5 = Math.min(i8, i5);
                }
                this.f665l.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i7), View.MeasureSpec.makeMeasureSpec(i5, i3));
            }
            if (this.f1056e > 0) {
                setMeasuredDimension(size, i4);
                return;
            }
            int childCount = getChildCount();
            int i9 = 0;
            for (int i10 = 0; i10 < childCount; i10++) {
                int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingTop;
                if (measuredHeight > i9) {
                    i9 = measuredHeight;
                }
            }
            setMeasuredDimension(size, i9);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0206a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0206a
    public void setContentHeight(int i) {
        this.f1056e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f665l;
        if (view2 != null) {
            removeView(view2);
        }
        this.f665l = view;
        if (view != null && (linearLayout = this.f666m) != null) {
            removeView(linearLayout);
            this.f666m = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f663j = charSequence;
        m763i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f662i = charSequence;
        m763i();
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f671r) {
            requestLayout();
        }
        this.f671r = z;
    }

    @Override // androidx.appcompat.widget.AbstractC0206a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
