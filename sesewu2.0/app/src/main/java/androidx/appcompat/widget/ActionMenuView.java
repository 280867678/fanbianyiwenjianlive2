package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.Toolbar;
import tencent.p302j.ToolbarActionBar;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuPresenter;
import tencent.p457o.MenuView;
import tencent.p488p.ActionMenuPresenter;
import tencent.p488p.C4242o0;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.AbstractC3573b, MenuView {

    /* renamed from: A */
    public AbstractC0036e f206A;

    /* renamed from: p */
    public MenuBuilder f207p;

    /* renamed from: q */
    public Context f208q;

    /* renamed from: r */
    public int f209r;

    /* renamed from: s */
    public boolean f210s;

    /* renamed from: t */
    public ActionMenuPresenter f211t;

    /* renamed from: u */
    public MenuPresenter.AbstractC3581a f212u;

    /* renamed from: v */
    public MenuBuilder.AbstractC3572a f213v;

    /* renamed from: w */
    public boolean f214w;

    /* renamed from: x */
    public int f215x;

    /* renamed from: y */
    public int f216y;

    /* renamed from: z */
    public int f217z;

    /* renamed from: androidx.appcompat.widget.ActionMenuView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0032a {
        /* renamed from: a */
        boolean mo5219a();

        /* renamed from: b */
        boolean mo5218b();
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$b */
    /* loaded from: classes.dex */
    public static class C0033b implements MenuPresenter.AbstractC3581a {
        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: a */
        public void mo5216a(MenuBuilder gVar, boolean z) {
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: b */
        public boolean mo5215b(MenuBuilder gVar) {
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$c */
    /* loaded from: classes.dex */
    public static class C0034c extends LinearLayoutCompat.C0055a {
        @ViewDebug.ExportedProperty

        /* renamed from: a */
        public boolean f218a;
        @ViewDebug.ExportedProperty

        /* renamed from: b */
        public int f219b;
        @ViewDebug.ExportedProperty

        /* renamed from: c */
        public int f220c;
        @ViewDebug.ExportedProperty

        /* renamed from: d */
        public boolean f221d;
        @ViewDebug.ExportedProperty

        /* renamed from: e */
        public boolean f222e;

        /* renamed from: f */
        public boolean f223f;

        public C0034c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0034c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0034c(C0034c cVar) {
            super(cVar);
            this.f218a = cVar.f218a;
        }

        public C0034c(int i, int i2) {
            super(i, i2);
            this.f218a = false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$d */
    /* loaded from: classes.dex */
    public class C0035d implements MenuBuilder.AbstractC3572a {
        public C0035d() {
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: a */
        public boolean mo6654a(MenuBuilder gVar, MenuItem menuItem) {
            AbstractC0036e eVar = ActionMenuView.this.f206A;
            if (eVar == null) {
                return false;
            }
            Toolbar.AbstractC0083f fVar = Toolbar.this.f457Q;
            return fVar != null ? ToolbarActionBar.this.f11096c.onMenuItemSelected(0, menuItem) : false;
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: b */
        public void mo6653b(MenuBuilder gVar) {
            MenuBuilder.AbstractC3572a aVar = ActionMenuView.this.f213v;
            if (aVar != null) {
                aVar.mo6653b(gVar);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$e */
    /* loaded from: classes.dex */
    public interface AbstractC0036e {
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* renamed from: t */
    public static int m12524t(View view, int i, int i2, int i3, int i4) {
        C0034c cVar = (C0034c) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = false;
        boolean z2 = actionMenuItemView != null && actionMenuItemView.m12542e();
        int i5 = 2;
        if (i2 <= 0 || (z2 && i2 < 2)) {
            i5 = 0;
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 * i, Integer.MIN_VALUE), makeMeasureSpec);
            int measuredWidth = view.getMeasuredWidth();
            int i6 = measuredWidth / i;
            if (measuredWidth % i != 0) {
                i6++;
            }
            if (!z2 || i6 >= 2) {
                i5 = i6;
            }
        }
        if (!cVar.f218a && z2) {
            z = true;
        }
        cVar.f221d = z;
        cVar.f219b = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, 1073741824), makeMeasureSpec);
        return i5;
    }

    @Override // tencent.p457o.MenuBuilder.AbstractC3573b
    /* renamed from: a */
    public boolean mo6652a(MenuItemImpl iVar) {
        return this.f207p.m6662s(iVar, null, 0);
    }

    @Override // tencent.p457o.MenuView
    /* renamed from: b */
    public void mo6625b(MenuBuilder gVar) {
        this.f207p = gVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0034c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f207p == null) {
            Context context = getContext();
            MenuBuilder gVar = new MenuBuilder(context);
            this.f207p = gVar;
            gVar.f15130e = new C0035d();
            ActionMenuPresenter cVar = new ActionMenuPresenter(context);
            this.f211t = cVar;
            cVar.f16646m = true;
            cVar.f16647n = true;
            MenuPresenter.AbstractC3581a aVar = this.f212u;
            if (aVar == null) {
                aVar = new C0033b();
            }
            cVar.f15072e = aVar;
            this.f207p.m6671b(cVar, this.f208q);
            ActionMenuPresenter cVar2 = this.f211t;
            cVar2.f15075h = this;
            this.f207p = cVar2.f15070c;
        }
        return this.f207p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        ActionMenuPresenter cVar = this.f211t;
        ActionMenuPresenter.C4231d dVar = cVar.f16643j;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (cVar.f16645l) {
            return cVar.f16644k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f209r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: i */
    public LinearLayoutCompat.C0055a mo12499i(AttributeSet attributeSet) {
        return new C0034c(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter cVar = this.f211t;
        if (cVar != null) {
            cVar.mo5227f(false);
            if (this.f211t.m5221o()) {
                this.f211t.m5223m();
                this.f211t.m5220p();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter cVar = this.f211t;
        if (cVar != null) {
            cVar.m5228e();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        if (!this.f214w) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i7 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i8 = i3 - i;
        int paddingRight = (i8 - getPaddingRight()) - getPaddingLeft();
        boolean b = C4242o0.m5130b(this);
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C0034c cVar = (C0034c) childAt.getLayoutParams();
                if (cVar.f218a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m12525s(i11)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b) {
                        i5 = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        i6 = i5 + measuredWidth;
                    } else {
                        i6 = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        i5 = i6 - measuredWidth;
                    }
                    int i12 = i7 - (measuredHeight / 2);
                    childAt.layout(i5, i12, i6, measuredHeight + i12);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    m12525s(i11);
                    i10++;
                }
            }
        }
        if (childCount == 1 && i9 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i13 = (i8 / 2) - (measuredWidth2 / 2);
            int i14 = i7 - (measuredHeight2 / 2);
            childAt2.layout(i13, i14, measuredWidth2 + i13, measuredHeight2 + i14);
            return;
        }
        int i15 = i10 - (i9 ^ 1);
        int max = Math.max(0, i15 > 0 ? paddingRight / i15 : 0);
        if (b) {
            int width = getWidth() - getPaddingRight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt3 = getChildAt(i16);
                C0034c cVar2 = (C0034c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f218a) {
                    int i17 = width - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i18 = i7 - (measuredHeight3 / 2);
                    childAt3.layout(i17 - measuredWidth3, i18, i17, measuredHeight3 + i18);
                    width = i17 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt4 = getChildAt(i19);
            C0034c cVar3 = (C0034c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f218a) {
                int i20 = paddingLeft + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i7 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + max + i20;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        ?? r3;
        MenuBuilder gVar;
        boolean z3 = this.f214w;
        boolean z4 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f214w = z4;
        if (z3 != z4) {
            this.f215x = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (!(!this.f214w || (gVar = this.f207p) == null || size == this.f215x)) {
            this.f215x = size;
            gVar.mo6664q(true);
        }
        int childCount = getChildCount();
        if (!this.f214w || childCount <= 0) {
            for (int i6 = 0; i6 < childCount; i6++) {
                C0034c cVar = (C0034c) getChildAt(i6).getLayoutParams();
                ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i7 = size2 - paddingRight;
        int i8 = this.f216y;
        int i9 = i7 / i8;
        int i10 = i7 % i8;
        if (i9 == 0) {
            setMeasuredDimension(i7, 0);
            return;
        }
        int i11 = (i10 / i9) + i8;
        int childCount2 = getChildCount();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        boolean z5 = false;
        long j = 0;
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt = getChildAt(i16);
            size3 = size3;
            i7 = i7;
            if (childAt.getVisibility() != 8) {
                boolean z6 = childAt instanceof ActionMenuItemView;
                int i17 = i12 + 1;
                if (z6) {
                    int i18 = this.f217z;
                    i5 = i17;
                    r3 = 0;
                    childAt.setPadding(i18, 0, i18, 0);
                } else {
                    i5 = i17;
                    r3 = 0;
                }
                C0034c cVar2 = (C0034c) childAt.getLayoutParams();
                cVar2.f223f = r3;
                int i19 = r3 == true ? 1 : 0;
                int i20 = r3 == true ? 1 : 0;
                cVar2.f220c = i19;
                cVar2.f219b = r3;
                cVar2.f221d = r3;
                ((LinearLayout.LayoutParams) cVar2).leftMargin = r3;
                ((LinearLayout.LayoutParams) cVar2).rightMargin = r3;
                cVar2.f222e = z6 && ((ActionMenuItemView) childAt).m12542e();
                int t = m12524t(childAt, i11, cVar2.f218a ? 1 : i9, childMeasureSpec, paddingBottom);
                i14 = Math.max(i14, t);
                if (cVar2.f221d) {
                    i15++;
                }
                if (cVar2.f218a) {
                    z5 = true;
                }
                i9 -= t;
                i13 = Math.max(i13, childAt.getMeasuredHeight());
                if (t == 1) {
                    j |= 1 << i16;
                }
                i12 = i5;
            }
        }
        int i21 = i7;
        int i22 = size3;
        boolean z7 = z5 && i12 == 2;
        boolean z8 = false;
        while (i15 > 0 && i9 > 0) {
            int i23 = Integer.MAX_VALUE;
            int i24 = 0;
            long j2 = 0;
            for (int i25 = 0; i25 < childCount2; i25++) {
                i13 = i13;
                C0034c cVar3 = (C0034c) getChildAt(i25).getLayoutParams();
                z8 = z8;
                if (cVar3.f221d) {
                    int i26 = cVar3.f219b;
                    if (i26 < i23) {
                        j2 = 1 << i25;
                        i23 = i26;
                        i24 = 1;
                    } else if (i26 == i23) {
                        j2 |= 1 << i25;
                        i24++;
                    }
                }
            }
            i3 = i13;
            z = z8;
            j |= j2;
            if (i24 > i9) {
                break;
            }
            int i27 = i23 + 1;
            int i28 = 0;
            while (i28 < childCount2) {
                View childAt2 = getChildAt(i28);
                C0034c cVar4 = (C0034c) childAt2.getLayoutParams();
                i15 = i15;
                long j3 = 1 << i28;
                if ((j2 & j3) == 0) {
                    if (cVar4.f219b == i27) {
                        j |= j3;
                    }
                    z2 = z7;
                } else {
                    if (!z7 || !cVar4.f222e || i9 != 1) {
                        z2 = z7;
                    } else {
                        int i29 = this.f217z;
                        z2 = z7;
                        childAt2.setPadding(i29 + i11, 0, i29, 0);
                    }
                    cVar4.f219b++;
                    cVar4.f223f = true;
                    i9--;
                }
                i28++;
                z7 = z2;
            }
            i13 = i3;
            z8 = true;
        }
        i3 = i13;
        z = z8;
        boolean z9 = !z5 && i12 == 1;
        if (i9 > 0 && j != 0 && (i9 < i12 - 1 || z9 || i14 > 1)) {
            float bitCount = Long.bitCount(j);
            if (!z9) {
                if ((j & 1) != 0 && !((C0034c) getChildAt(0).getLayoutParams()).f222e) {
                    bitCount -= 0.5f;
                }
                int i30 = childCount2 - 1;
                if ((j & (1 << i30)) != 0 && !((C0034c) getChildAt(i30).getLayoutParams()).f222e) {
                    bitCount -= 0.5f;
                }
            }
            int i31 = bitCount > 0.0f ? (int) ((i9 * i11) / bitCount) : 0;
            for (int i32 = 0; i32 < childCount2; i32++) {
                if ((j & (1 << i32)) != 0) {
                    View childAt3 = getChildAt(i32);
                    C0034c cVar5 = (C0034c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar5.f220c = i31;
                        cVar5.f223f = true;
                        if (i32 == 0 && !cVar5.f222e) {
                            ((LinearLayout.LayoutParams) cVar5).leftMargin = (-i31) / 2;
                        }
                        z = true;
                    } else if (cVar5.f218a) {
                        cVar5.f220c = i31;
                        cVar5.f223f = true;
                        ((LinearLayout.LayoutParams) cVar5).rightMargin = (-i31) / 2;
                        z = true;
                    } else {
                        if (i32 != 0) {
                            ((LinearLayout.LayoutParams) cVar5).leftMargin = i31 / 2;
                        }
                        if (i32 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) cVar5).rightMargin = i31 / 2;
                        }
                    }
                }
            }
        }
        if (z) {
            for (int i33 = 0; i33 < childCount2; i33++) {
                View childAt4 = getChildAt(i33);
                C0034c cVar6 = (C0034c) childAt4.getLayoutParams();
                if (cVar6.f223f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar6.f219b * i11) + cVar6.f220c, 1073741824), childMeasureSpec);
                }
            }
        }
        if (mode != 1073741824) {
            i4 = i21;
            i22 = i3;
        } else {
            i4 = i21;
        }
        setMeasuredDimension(i4, i22);
    }

    /* renamed from: q */
    public C0034c mo12500h() {
        C0034c cVar = new C0034c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    /* renamed from: r */
    public C0034c mo12498j(ViewGroup.LayoutParams layoutParams) {
        C0034c cVar;
        if (layoutParams == null) {
            return mo12500h();
        }
        if (layoutParams instanceof C0034c) {
            cVar = new C0034c((C0034c) layoutParams);
        } else {
            cVar = new C0034c(layoutParams);
        }
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    /* renamed from: s */
    public boolean m12525s(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        View childAt = getChildAt(i - 1);
        View childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof AbstractC0032a)) {
            z = false | ((AbstractC0032a) childAt).mo5219a();
        }
        return (i <= 0 || !(childAt2 instanceof AbstractC0032a)) ? z : z | ((AbstractC0032a) childAt2).mo5218b();
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f211t.f16651r = z;
    }

    public void setOnMenuItemClickListener(AbstractC0036e eVar) {
        this.f206A = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        ActionMenuPresenter cVar = this.f211t;
        ActionMenuPresenter.C4231d dVar = cVar.f16643j;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        cVar.f16645l = true;
        cVar.f16644k = drawable;
    }

    public void setOverflowReserved(boolean z) {
        this.f210s = z;
    }

    public void setPopupTheme(int i) {
        if (this.f209r != i) {
            this.f209r = i;
            if (i == 0) {
                this.f208q = getContext();
            } else {
                this.f208q = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter cVar) {
        this.f211t = cVar;
        cVar.f15075h = this;
        this.f207p = cVar.f15070c;
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f216y = (int) (56.0f * f);
        this.f217z = (int) (f * 4.0f);
        this.f208q = context;
        this.f209r = 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0034c(getContext(), attributeSet);
    }
}
