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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.ItemInvoker, MenuView {

    /* renamed from: A */
    public OnMenuItemClickListener f875A;

    /* renamed from: p */
    public MenuBuilder f876p;

    /* renamed from: q */
    public Context f877q;

    /* renamed from: r */
    public int f878r;

    /* renamed from: s */
    public boolean f879s;

    /* renamed from: t */
    public ActionMenuPresenter f880t;

    /* renamed from: u */
    public MenuPresenter.Callback f881u;

    /* renamed from: v */
    public MenuBuilder.Callback f882v;

    /* renamed from: w */
    public boolean f883w;

    /* renamed from: x */
    public int f884x;

    /* renamed from: y */
    public int f885y;

    /* renamed from: z */
    public int f886z;

    /* loaded from: classes.dex */
    public interface ActionMenuChildView {
        /* renamed from: b */
        boolean mo42122b();

        /* renamed from: c */
        boolean mo42121c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public void mo42119a(@NonNull MenuBuilder menuBuilder, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public boolean mo42120a(@NonNull MenuBuilder menuBuilder) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {
        @ViewDebug.ExportedProperty

        /* renamed from: a */
        public boolean f887a;
        @ViewDebug.ExportedProperty

        /* renamed from: b */
        public int f888b;
        @ViewDebug.ExportedProperty

        /* renamed from: c */
        public int f889c;
        @ViewDebug.ExportedProperty

        /* renamed from: d */
        public boolean f890d;
        @ViewDebug.ExportedProperty

        /* renamed from: e */
        public boolean f891e;

        /* renamed from: f */
        public boolean f892f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.f887a = layoutParams.f887a;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f887a = false;
        }
    }

    /* loaded from: classes.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static int m42132b(View view, int i, int i2, int i3, int i4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = true;
        boolean z2 = actionMenuItemView != null && actionMenuItemView.m42343e();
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
        if (layoutParams.f887a || !z2) {
            z = false;
        }
        layoutParams.f890d = z;
        layoutParams.f888b = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), makeMeasureSpec);
        return i5;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.ItemInvoker
    /* renamed from: a */
    public boolean mo42135a(MenuItemImpl menuItemImpl) {
        return this.f876p.m42299a(menuItemImpl, 0);
    }

    /* renamed from: c */
    public LayoutParams m42131c() {
        LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.f887a = true;
        return generateDefaultLayoutParams;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: d */
    public boolean m42130d() {
        ActionMenuPresenter actionMenuPresenter = this.f880t;
        return actionMenuPresenter != null && actionMenuPresenter.m42144f();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x023b A[LOOP:5: B:136:0x023b->B:140:0x025a, LOOP_START, PHI: r13 
      PHI: (r13v3 int) = (r13v2 int), (r13v4 int) binds: [B:135:0x0239, B:140:0x025a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0262  */
    /* JADX WARN: Type inference failed for: r13v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m42127e(int r30, int r31) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.m42127e(int, int):void");
    }

    /* renamed from: f */
    public boolean m42126f() {
        ActionMenuPresenter actionMenuPresenter = this.f880t;
        return actionMenuPresenter != null && actionMenuPresenter.m42139i();
    }

    /* renamed from: g */
    public boolean m42125g() {
        return this.f879s;
    }

    public Menu getMenu() {
        if (this.f876p == null) {
            Context context = getContext();
            this.f876p = new MenuBuilder(context);
            this.f876p.mo42204a(new MenuBuilderCallback());
            this.f880t = new ActionMenuPresenter(context);
            this.f880t.m42147d(true);
            ActionMenuPresenter actionMenuPresenter = this.f880t;
            MenuPresenter.Callback callback = this.f881u;
            if (callback == null) {
                callback = new ActionMenuPresenterCallback();
            }
            actionMenuPresenter.mo42210a(callback);
            this.f876p.m42295a(this.f880t, this.f877q);
            this.f880t.m42154a(this);
        }
        return this.f876p;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        getMenu();
        return this.f880t.m42146e();
    }

    public int getPopupTheme() {
        return this.f878r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* renamed from: h */
    public MenuBuilder m42124h() {
        return this.f876p;
    }

    /* renamed from: i */
    public boolean m42123i() {
        ActionMenuPresenter actionMenuPresenter = this.f880t;
        return actionMenuPresenter != null && actionMenuPresenter.m42138j();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f880t;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.mo20431a(false);
            if (this.f880t.m42139i()) {
                this.f880t.m42144f();
                this.f880t.m42138j();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m42133b();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (!this.f883w) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i3 - i;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean a = ViewUtils.m41570a(this);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f887a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m42129d(i13)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a) {
                        i7 = getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        i8 = i7 + measuredWidth;
                    } else {
                        i8 = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        i7 = i8 - measuredWidth;
                    }
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(i7, i14, i8, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin) + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    m42129d(i13);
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
                if (childAt3.getVisibility() != 8 && !layoutParams2.f887a) {
                    int i18 = width - ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i19 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i18 - measuredWidth3, i19, i18, measuredHeight3 + i19);
                    width = i18 - ((measuredWidth3 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin) + max);
                }
                i6++;
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        while (i6 < childCount) {
            View childAt4 = getChildAt(i6);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.f887a) {
                int i20 = paddingLeft + ((LinearLayout.LayoutParams) layoutParams3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft = i20 + measuredWidth4 + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + max;
            }
            i6++;
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        MenuBuilder menuBuilder;
        boolean z = this.f883w;
        this.f883w = View.MeasureSpec.getMode(i) == 1073741824;
        if (z != this.f883w) {
            this.f884x = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (!(!this.f883w || (menuBuilder = this.f876p) == null || size == this.f884x)) {
            this.f884x = size;
            menuBuilder.mo20531c(true);
        }
        int childCount = getChildCount();
        if (!this.f883w || childCount <= 0) {
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        m42127e(i, i2);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f880t.m42150c(z);
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.f875A = onMenuItemClickListener;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        getMenu();
        this.f880t.m42160a(drawable);
    }

    public void setOverflowReserved(boolean z) {
        this.f879s = z;
    }

    public void setPopupTheme(@StyleRes int i) {
        if (this.f878r != i) {
            this.f878r = i;
            if (i == 0) {
                this.f877q = getContext();
            } else {
                this.f877q = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f880t = actionMenuPresenter;
        this.f880t.m42154a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class MenuBuilderCallback implements MenuBuilder.Callback {
        public MenuBuilderCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* renamed from: a */
        public boolean mo20409a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
            OnMenuItemClickListener onMenuItemClickListener = ActionMenuView.this.f875A;
            return onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* renamed from: a */
        public void mo20410a(@NonNull MenuBuilder menuBuilder) {
            MenuBuilder.Callback callback = ActionMenuView.this.f882v;
            if (callback != null) {
                callback.mo20410a(menuBuilder);
            }
        }
    }

    public ActionMenuView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f885y = (int) (56.0f * f);
        this.f886z = (int) (f * 4.0f);
        this.f877q = context;
        this.f878r = 0;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* renamed from: a */
    public void mo20446a(MenuBuilder menuBuilder) {
        this.f876p = menuBuilder;
    }

    /* renamed from: d */
    public boolean m42129d(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        View childAt = getChildAt(i - 1);
        View childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof ActionMenuChildView)) {
            z = false | ((ActionMenuChildView) childAt).mo42122b();
        }
        return (i <= 0 || !(childAt2 instanceof ActionMenuChildView)) ? z : z | ((ActionMenuChildView) childAt2).mo42121c();
    }

    /* renamed from: a */
    public void m42134a(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f881u = callback;
        this.f882v = callback2;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
        return layoutParams;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutParams layoutParams2;
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        if (layoutParams instanceof LayoutParams) {
            layoutParams2 = new LayoutParams((LayoutParams) layoutParams);
        } else {
            layoutParams2 = new LayoutParams(layoutParams);
        }
        if (((LinearLayout.LayoutParams) layoutParams2).gravity <= 0) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        return layoutParams2;
    }

    /* renamed from: b */
    public void m42133b() {
        ActionMenuPresenter actionMenuPresenter = this.f880t;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m42149d();
        }
    }

    /* renamed from: e */
    public boolean m42128e() {
        ActionMenuPresenter actionMenuPresenter = this.f880t;
        return actionMenuPresenter != null && actionMenuPresenter.m42140h();
    }
}
