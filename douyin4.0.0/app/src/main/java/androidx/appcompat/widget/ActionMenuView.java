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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.AbstractC0155b, MenuView {

    /* renamed from: a */
    static final int f990a = 56;

    /* renamed from: b */
    static final int f991b = 4;

    /* renamed from: k */
    private static final String f992k = "ActionMenuView";

    /* renamed from: c */
    MenuBuilder.AbstractC0154a f993c;

    /* renamed from: d */
    AbstractC0183d f994d;

    /* renamed from: l */
    private MenuBuilder f995l;

    /* renamed from: m */
    private Context f996m;

    /* renamed from: n */
    private int f997n;

    /* renamed from: o */
    private boolean f998o;

    /* renamed from: p */
    private ActionMenuPresenter f999p;

    /* renamed from: q */
    private MenuPresenter.AbstractC0163a f1000q;

    /* renamed from: r */
    private boolean f1001r;

    /* renamed from: s */
    private int f1002s;

    /* renamed from: t */
    private int f1003t;

    /* renamed from: u */
    private int f1004u;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.widget.ActionMenuView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0180a {
        /* renamed from: d */
        boolean mo43034d();

        /* renamed from: e */
        boolean mo43033e();
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0183d {
        /* renamed from: a */
        boolean mo42758a(MenuItem menuItem);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getWindowAnimations() {
        return 0;
    }

    public ActionMenuView(@NonNull Context context) {
        this(context, null);
    }

    public ActionMenuView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f1003t = (int) (56.0f * f);
        this.f1004u = (int) (f * 4.0f);
        this.f996m = context;
        this.f997n = 0;
    }

    public void setPopupTheme(@StyleRes int i) {
        if (this.f997n != i) {
            this.f997n = i;
            if (i == 0) {
                this.f996m = getContext();
            } else {
                this.f996m = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public int getPopupTheme() {
        return this.f997n;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f999p = actionMenuPresenter;
        this.f999p.m43072a(this);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f999p;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.mo17265a(false);
            if (this.f999p.m43057j()) {
                this.f999p.m43061g();
                this.f999p.m43064e();
            }
        }
    }

    public void setOnMenuItemClickListener(AbstractC0183d dVar) {
        this.f994d = dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        MenuBuilder fVar;
        boolean z = this.f1001r;
        this.f1001r = View.MeasureSpec.getMode(i) == 1073741824;
        if (z != this.f1001r) {
            this.f1002s = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (!(!this.f1001r || (fVar = this.f995l) == null || size == this.f1002s)) {
            this.f1002s = size;
            fVar.mo17232c(true);
        }
        int childCount = getChildCount();
        if (!this.f1001r || childCount <= 0) {
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                layoutParams.rightMargin = 0;
                layoutParams.leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        m43041c(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0240 A[LOOP:5: B:136:0x0240->B:140:0x025f, LOOP_START, PHI: r13 
      PHI: (r13v3 int) = (r13v2 int), (r13v4 int) binds: [B:135:0x023e, B:140:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0269  */
    /* JADX WARN: Type inference failed for: r13v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m43041c(int r30, int r31) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.m43041c(int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m43047a(View view, int i, int i2, int i3, int i4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = true;
        boolean z2 = actionMenuItemView != null && actionMenuItemView.m43279b();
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
        if (layoutParams.f1005a || !z2) {
            z = false;
        }
        layoutParams.f1008d = z;
        layoutParams.f1006b = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, 1073741824), makeMeasureSpec);
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (!this.f1001r) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i3 - i;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean a = ViewUtils.m42660a(this);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f1005a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m43049a(i13)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a) {
                        i7 = getPaddingLeft() + layoutParams.leftMargin;
                        i8 = i7 + measuredWidth;
                    } else {
                        i8 = (getWidth() - getPaddingRight()) - layoutParams.rightMargin;
                        i7 = i8 - measuredWidth;
                    }
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(i7, i14, i8, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + layoutParams.leftMargin) + layoutParams.rightMargin;
                    m43049a(i13);
                    i12++;
                }
            }
        }
        if (childCount == 1 && i11 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i15 = (i10 / 2) - (measuredWidth2 / 2);
            int i16 = i9 - (measuredHeight2 / 2);
            childAt2.layout(i15, i16, measuredWidth2 + i15, measuredHeight2 + i16);
            return;
        }
        int i17 = i12 - (i11 ^ 1);
        if (i17 > 0) {
            i5 = paddingRight / i17;
            i6 = 0;
        } else {
            i6 = 0;
            i5 = 0;
        }
        int max = Math.max(i6, i5);
        if (a) {
            int width = getWidth() - getPaddingRight();
            while (i6 < childCount) {
                View childAt3 = getChildAt(i6);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.f1005a) {
                    int i18 = width - layoutParams2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i19 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i18 - measuredWidth3, i19, i18, measuredHeight3 + i19);
                    width = i18 - ((measuredWidth3 + layoutParams2.leftMargin) + max);
                }
                i6++;
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        while (i6 < childCount) {
            View childAt4 = getChildAt(i6);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.f1005a) {
                int i20 = paddingLeft + layoutParams3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft = i20 + measuredWidth4 + layoutParams3.rightMargin + max;
            }
            i6++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m43035i();
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        getMenu();
        this.f999p.m43078a(drawable);
    }

    @Nullable
    public Drawable getOverflowIcon() {
        getMenu();
        return this.f999p.m43066d();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean m43050a() {
        return this.f998o;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setOverflowReserved(boolean z) {
        this.f998o = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public LayoutParams mo42961j() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.f1156h = 16;
        return layoutParams;
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutParams layoutParams2;
        if (layoutParams == null) {
            return mo42961j();
        }
        if (layoutParams instanceof LayoutParams) {
            layoutParams2 = new LayoutParams((LayoutParams) layoutParams);
        } else {
            layoutParams2 = new LayoutParams(layoutParams);
        }
        if (layoutParams2.f1156h <= 0) {
            layoutParams2.f1156h = 16;
        }
        return layoutParams2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public LayoutParams m43042c() {
        LayoutParams b = mo42961j();
        b.f1005a = true;
        return b;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0155b
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean mo43045a(MenuItemImpl iVar) {
        return this.f995l.m43225a(iVar, 0);
    }

    @Override // androidx.appcompat.view.menu.MenuView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void mo17346a(MenuBuilder fVar) {
        this.f995l = fVar;
    }

    public Menu getMenu() {
        if (this.f995l == null) {
            Context context = getContext();
            this.f995l = new MenuBuilder(context);
            this.f995l.mo43118a(new C0182c());
            this.f999p = new ActionMenuPresenter(context);
            this.f999p.m43069b(true);
            ActionMenuPresenter actionMenuPresenter = this.f999p;
            MenuPresenter.AbstractC0163a aVar = this.f1000q;
            if (aVar == null) {
                aVar = new C0181b();
            }
            actionMenuPresenter.mo17268a(aVar);
            this.f995l.m43220a(this.f999p, this.f996m);
            this.f999p.m43072a(this);
        }
        return this.f995l;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m43044a(MenuPresenter.AbstractC0163a aVar, MenuBuilder.AbstractC0154a aVar2) {
        this.f1000q = aVar;
        this.f993c = aVar2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public MenuBuilder m43040d() {
        return this.f995l;
    }

    /* renamed from: e */
    public boolean m43039e() {
        ActionMenuPresenter actionMenuPresenter = this.f999p;
        return actionMenuPresenter != null && actionMenuPresenter.m43064e();
    }

    /* renamed from: f */
    public boolean m43038f() {
        ActionMenuPresenter actionMenuPresenter = this.f999p;
        return actionMenuPresenter != null && actionMenuPresenter.m43061g();
    }

    /* renamed from: g */
    public boolean m43037g() {
        ActionMenuPresenter actionMenuPresenter = this.f999p;
        return actionMenuPresenter != null && actionMenuPresenter.m43057j();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: h */
    public boolean m43036h() {
        ActionMenuPresenter actionMenuPresenter = this.f999p;
        return actionMenuPresenter != null && actionMenuPresenter.m43056k();
    }

    /* renamed from: i */
    public void m43035i() {
        ActionMenuPresenter actionMenuPresenter = this.f999p;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m43059h();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    protected boolean m43049a(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        View childAt = getChildAt(i - 1);
        View childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof AbstractC0180a)) {
            z = false | ((AbstractC0180a) childAt).mo43033e();
        }
        return (i <= 0 || !(childAt2 instanceof AbstractC0180a)) ? z : z | ((AbstractC0180a) childAt2).mo43034d();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setExpandedActionViewsExclusive(boolean z) {
        this.f999p.m43067c(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuView$c */
    /* loaded from: classes.dex */
    public class C0182c implements MenuBuilder.AbstractC0154a {
        C0182c() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
        /* renamed from: a */
        public boolean mo17201a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
            return ActionMenuView.this.f994d != null && ActionMenuView.this.f994d.mo42758a(menuItem);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
        /* renamed from: a */
        public void mo17202a(@NonNull MenuBuilder fVar) {
            if (ActionMenuView.this.f993c != null) {
                ActionMenuView.this.f993c.mo17202a(fVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuView$b */
    /* loaded from: classes.dex */
    public static class C0181b implements MenuPresenter.AbstractC0163a {
        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public void mo43031a(@NonNull MenuBuilder fVar, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public boolean mo43032a(@NonNull MenuBuilder fVar) {
            return false;
        }

        C0181b() {
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {
        @ViewDebug.ExportedProperty

        /* renamed from: a */
        public boolean f1005a;
        @ViewDebug.ExportedProperty

        /* renamed from: b */
        public int f1006b;
        @ViewDebug.ExportedProperty

        /* renamed from: c */
        public int f1007c;
        @ViewDebug.ExportedProperty

        /* renamed from: d */
        public boolean f1008d;
        @ViewDebug.ExportedProperty

        /* renamed from: e */
        public boolean f1009e;

        /* renamed from: f */
        boolean f1010f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.f1005a = layoutParams.f1005a;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1005a = false;
        }

        LayoutParams(int i, int i2, boolean z) {
            super(i, i2);
            this.f1005a = z;
        }
    }
}
