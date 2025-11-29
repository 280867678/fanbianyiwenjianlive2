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
import androidx.appcompat.view.menu.C0126g;
import p006b.p007a.C0871a;
import p006b.p007a.C0876f;
import p006b.p007a.C0877g;
import p006b.p007a.C0880j;
import p006b.p007a.p014o.AbstractC0902b;
import p006b.p028g.p038l.C1093a0;
import p006b.p028g.p038l.C1158w;

/* loaded from: classes.dex */
public class ActionBarContextView extends AbstractC0217a {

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
    public class View$OnClickListenerC0152a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ AbstractC0902b f673a;

        View$OnClickListenerC0152a(AbstractC0902b abstractC0902b) {
            ActionBarContextView.this = r1;
            this.f673a = abstractC0902b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f673a.mo23698c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0871a.f4226k);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, C0880j.f4649y, i, 0);
        C1158w.m22566r0(this, m26735v.m26750g(C0880j.f4654z));
        this.f669p = m26735v.m26743n(C0880j.f4413D, 0);
        this.f670q = m26735v.m26743n(C0880j.f4408C, 0);
        this.f1056e = m26735v.m26744m(C0880j.f4403B, 0);
        this.f672s = m26735v.m26743n(C0880j.f4398A, C0877g.f4360d);
        m26735v.m26734w();
    }

    /* renamed from: i */
    private void m27106i() {
        if (this.f666m == null) {
            LayoutInflater.from(getContext()).inflate(C0877g.f4357a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f666m = linearLayout;
            this.f667n = (TextView) linearLayout.findViewById(C0876f.f4335e);
            this.f668o = (TextView) this.f666m.findViewById(C0876f.f4334d);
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

    @Override // androidx.appcompat.widget.AbstractC0217a
    /* renamed from: f */
    public /* bridge */ /* synthetic */ C1093a0 mo26853f(int i, long j) {
        return super.mo26853f(i, j);
    }

    /* renamed from: g */
    public void m27108g() {
        if (this.f664k == null) {
            m27104k();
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

    @Override // androidx.appcompat.widget.AbstractC0217a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0217a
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
    public void m27107h(AbstractC0902b abstractC0902b) {
        View view;
        C0223c c0223c;
        View view2 = this.f664k;
        if (view2 != null) {
            if (view2.getParent() == null) {
                view = this.f664k;
            }
            this.f664k.findViewById(C0876f.f4339i).setOnClickListener(new View$OnClickListenerC0152a(abstractC0902b));
            C0126g c0126g = (C0126g) abstractC0902b.mo23696e();
            c0223c = this.f1055d;
            if (c0223c != null) {
                c0223c.m26825C();
            }
            C0223c c0223c2 = new C0223c(getContext());
            this.f1055d = c0223c2;
            c0223c2.m26814N(true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            c0126g.m27205c(this.f1055d, this.f1053b);
            ActionMenuView actionMenuView = (ActionMenuView) this.f1055d.mo26809s(this);
            this.f1054c = actionMenuView;
            C1158w.m22566r0(actionMenuView, null);
            addView(this.f1054c, layoutParams);
        }
        view = LayoutInflater.from(getContext()).inflate(this.f672s, (ViewGroup) this, false);
        this.f664k = view;
        addView(view);
        this.f664k.findViewById(C0876f.f4339i).setOnClickListener(new View$OnClickListenerC0152a(abstractC0902b));
        C0126g c0126g2 = (C0126g) abstractC0902b.mo23696e();
        c0223c = this.f1055d;
        if (c0223c != null) {
        }
        C0223c c0223c22 = new C0223c(getContext());
        this.f1055d = c0223c22;
        c0223c22.m26814N(true);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        c0126g2.m27205c(this.f1055d, this.f1053b);
        ActionMenuView actionMenuView2 = (ActionMenuView) this.f1055d.mo26809s(this);
        this.f1054c = actionMenuView2;
        C1158w.m22566r0(actionMenuView2, null);
        addView(this.f1054c, layoutParams2);
    }

    /* renamed from: j */
    public boolean m27105j() {
        return this.f671r;
    }

    /* renamed from: k */
    public void m27104k() {
        removeAllViews();
        this.f665l = null;
        this.f1054c = null;
    }

    /* renamed from: l */
    public boolean m27103l() {
        C0223c c0223c = this.f1055d;
        if (c0223c != null) {
            return c0223c.m26813O();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0223c c0223c = this.f1055d;
        if (c0223c != null) {
            c0223c.m26822F();
            this.f1055d.m26821G();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0217a, android.view.View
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
        boolean m26677b = C0258m0.m26677b(this);
        int paddingRight = m26677b ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f664k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f664k.getLayoutParams();
            int i5 = m26677b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = m26677b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int m26855d = AbstractC0217a.m26855d(paddingRight, i5, m26677b);
            paddingRight = AbstractC0217a.m26855d(m26855d + m26854e(this.f664k, m26855d, paddingTop, paddingTop2, m26677b), i6, m26677b);
        }
        int i7 = paddingRight;
        LinearLayout linearLayout = this.f666m;
        if (linearLayout != null && this.f665l == null && linearLayout.getVisibility() != 8) {
            i7 += m26854e(this.f666m, i7, paddingTop, paddingTop2, m26677b);
        }
        int i8 = i7;
        View view2 = this.f665l;
        if (view2 != null) {
            m26854e(view2, i8, paddingTop, paddingTop2, m26677b);
        }
        int paddingLeft = m26677b ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1054c;
        if (actionMenuView != null) {
            m26854e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !m26677b);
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
                int m26856c = m26856c(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f664k.getLayoutParams();
                paddingLeft = m26856c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f1054c;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = m26856c(this.f1054c, paddingLeft, makeMeasureSpec, 0);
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
                    paddingLeft = m26856c(linearLayout, paddingLeft, makeMeasureSpec, 0);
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

    @Override // androidx.appcompat.widget.AbstractC0217a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0217a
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
        m27106i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f662i = charSequence;
        m27106i();
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f671r) {
            requestLayout();
        }
        this.f671r = z;
    }

    @Override // androidx.appcompat.widget.AbstractC0217a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
