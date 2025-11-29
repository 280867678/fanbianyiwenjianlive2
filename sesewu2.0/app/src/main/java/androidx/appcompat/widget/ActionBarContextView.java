package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p333k.AppCompatResources;
import tencent.p426n.ActionMode;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuView;
import tencent.p458o0.ViewCompat;
import tencent.p488p.AbsActionBarView;
import tencent.p488p.ActionMenuPresenter;
import tencent.p488p.C4242o0;

/* loaded from: classes.dex */
public class ActionBarContextView extends AbsActionBarView {

    /* renamed from: i */
    public CharSequence f161i;

    /* renamed from: j */
    public CharSequence f162j;

    /* renamed from: k */
    public View f163k;

    /* renamed from: l */
    public View f164l;

    /* renamed from: m */
    public View f165m;

    /* renamed from: n */
    public LinearLayout f166n;

    /* renamed from: o */
    public TextView f167o;

    /* renamed from: p */
    public TextView f168p;

    /* renamed from: q */
    public int f169q;

    /* renamed from: r */
    public int f170r;

    /* renamed from: s */
    public boolean f171s;

    /* renamed from: t */
    public int f172t;

    /* renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0026a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ActionMode f173a;

        public View$OnClickListenerC0026a(ActionBarContextView actionBarContextView, ActionMode aVar) {
            this.f173a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f173a.mo6938c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public void m12534f(ActionMode aVar) {
        View view = this.f163k;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f172t, (ViewGroup) this, false);
            this.f163k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f163k);
        }
        View findViewById = this.f163k.findViewById(R.id.action_mode_close_button);
        this.f164l = findViewById;
        findViewById.setOnClickListener(new View$OnClickListenerC0026a(this, aVar));
        MenuBuilder gVar = (MenuBuilder) aVar.mo6936e();
        ActionMenuPresenter cVar = this.f16625d;
        if (cVar != null) {
            cVar.m5228e();
        }
        ActionMenuPresenter cVar2 = new ActionMenuPresenter(getContext());
        this.f16625d = cVar2;
        cVar2.f16646m = true;
        cVar2.f16647n = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        gVar.m6671b(this.f16625d, this.f16623b);
        ActionMenuPresenter cVar3 = this.f16625d;
        MenuView nVar = cVar3.f15075h;
        if (nVar == null) {
            MenuView nVar2 = (MenuView) cVar3.f15071d.inflate(cVar3.f15073f, (ViewGroup) this, false);
            cVar3.f15075h = nVar2;
            nVar2.mo6625b(cVar3.f15070c);
            cVar3.mo5227f(true);
        }
        MenuView nVar3 = cVar3.f15075h;
        if (nVar != nVar3) {
            ((ActionMenuView) nVar3).setPresenter(cVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) nVar3;
        this.f16624c = actionMenuView;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        actionMenuView.setBackground(null);
        addView(this.f16624c, layoutParams);
    }

    /* renamed from: g */
    public final void m12533g() {
        if (this.f166n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f166n = linearLayout;
            this.f167o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f168p = (TextView) this.f166n.findViewById(R.id.action_bar_subtitle);
            if (this.f169q != 0) {
                this.f167o.setTextAppearance(getContext(), this.f169q);
            }
            if (this.f170r != 0) {
                this.f168p.setTextAppearance(getContext(), this.f170r);
            }
        }
        this.f167o.setText(this.f161i);
        this.f168p.setText(this.f162j);
        boolean z = !TextUtils.isEmpty(this.f161i);
        boolean z2 = !TextUtils.isEmpty(this.f162j);
        int i = 0;
        this.f168p.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout2 = this.f166n;
        if (!z && !z2) {
            i = 8;
        }
        linearLayout2.setVisibility(i);
        if (this.f166n.getParent() == null) {
            addView(this.f166n);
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

    @Override // tencent.p488p.AbsActionBarView
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // tencent.p488p.AbsActionBarView
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f162j;
    }

    public CharSequence getTitle() {
        return this.f161i;
    }

    /* renamed from: h */
    public void m12532h() {
        removeAllViews();
        this.f165m = null;
        this.f16624c = null;
        this.f16625d = null;
        View view = this.f164l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter cVar = this.f16625d;
        if (cVar != null) {
            cVar.m5223m();
            this.f16625d.m5222n();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(getClass().getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.f161i);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean b = C4242o0.m5130b(this);
        int paddingRight = b ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f163k;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f163k.getLayoutParams();
            int i5 = b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = b ? paddingRight - i5 : paddingRight + i5;
            int d = i7 + m5246d(this.f163k, i7, paddingTop, paddingTop2, b);
            paddingRight = b ? d - i6 : d + i6;
        }
        int i8 = paddingRight;
        LinearLayout linearLayout = this.f166n;
        if (!(linearLayout == null || this.f165m != null || linearLayout.getVisibility() == 8)) {
            i8 += m5246d(this.f166n, i8, paddingTop, paddingTop2, b);
        }
        int i9 = i8;
        View view2 = this.f165m;
        if (view2 != null) {
            m5246d(view2, i9, paddingTop, paddingTop2, b);
        }
        int paddingLeft = b ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f16624c;
        if (actionMenuView != null) {
            m5246d(actionMenuView, paddingLeft, paddingTop, paddingTop2, !b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = 1073741824;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i2) != 0) {
            int size = View.MeasureSpec.getSize(i);
            int i4 = this.f16626e;
            if (i4 <= 0) {
                i4 = View.MeasureSpec.getSize(i2);
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i5 = i4 - paddingBottom;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
            View view = this.f163k;
            if (view != null) {
                int c = m5247c(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f163k.getLayoutParams();
                paddingLeft = c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f16624c;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = m5247c(this.f16624c, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f166n;
            if (linearLayout != null && this.f165m == null) {
                if (this.f171s) {
                    this.f166n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f166n.getMeasuredWidth();
                    boolean z = measuredWidth <= paddingLeft;
                    if (z) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f166n.setVisibility(z ? 0 : 8);
                } else {
                    paddingLeft = m5247c(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f165m;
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
                this.f165m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i7), View.MeasureSpec.makeMeasureSpec(i5, i3));
            }
            if (this.f16626e <= 0) {
                int childCount = getChildCount();
                int i9 = 0;
                for (int i10 = 0; i10 < childCount; i10++) {
                    int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingBottom;
                    if (measuredHeight > i9) {
                        i9 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i9);
                return;
            }
            setMeasuredDimension(size, i4);
        } else {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
    }

    @Override // tencent.p488p.AbsActionBarView
    public void setContentHeight(int i) {
        this.f16626e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f165m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f165m = view;
        if (!(view == null || (linearLayout = this.f166n) == null)) {
            removeView(linearLayout);
            this.f166n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f162j = charSequence;
        m12533g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f161i = charSequence;
        m12533g();
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f171s) {
            requestLayout();
        }
        this.f171s = z;
    }

    @Override // tencent.p488p.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Drawable drawable;
        int resourceId;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2348b.f10443d, i, 0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = obtainStyledAttributes.getDrawable(0);
        } else {
            drawable = AppCompatResources.m7561a(context, resourceId);
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setBackground(drawable);
        this.f169q = obtainStyledAttributes.getResourceId(5, 0);
        this.f170r = obtainStyledAttributes.getResourceId(4, 0);
        this.f16626e = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f172t = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }
}
