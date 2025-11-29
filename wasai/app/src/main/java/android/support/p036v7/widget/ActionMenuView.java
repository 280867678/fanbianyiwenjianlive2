package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.support.p036v7.view.menu.ActionMenuItemView;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuItemImpl;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.view.menu.MenuView;
import android.support.p036v7.widget.LinearLayoutCompat;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.ActionMenuView */
/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.AbstractC0606b, MenuView {

    /* renamed from: a */
    MenuBuilder.AbstractC0605a f3394a;

    /* renamed from: b */
    AbstractC0628e f3395b;

    /* renamed from: c */
    private MenuBuilder f3396c;

    /* renamed from: d */
    private Context f3397d;

    /* renamed from: e */
    private int f3398e;

    /* renamed from: f */
    private boolean f3399f;

    /* renamed from: g */
    private ActionMenuPresenter f3400g;

    /* renamed from: h */
    private MenuPresenter.AbstractC0614a f3401h;

    /* renamed from: i */
    private boolean f3402i;

    /* renamed from: j */
    private int f3403j;

    /* renamed from: k */
    private int f3404k;

    /* renamed from: l */
    private int f3405l;

    /* renamed from: android.support.v7.widget.ActionMenuView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0624a {
        /* renamed from: c */
        boolean mo21858c();

        /* renamed from: d */
        boolean mo21857d();
    }

    /* renamed from: android.support.v7.widget.ActionMenuView$e */
    /* loaded from: classes.dex */
    public interface AbstractC0628e {
        /* renamed from: a */
        boolean mo22437a(MenuItem menuItem);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f3404k = (int) (56.0f * f);
        this.f3405l = (int) (f * 4.0f);
        this.f3397d = context;
        this.f3398e = 0;
    }

    public void setPopupTheme(int i) {
        if (this.f3398e != i) {
            this.f3398e = i;
            if (i == 0) {
                this.f3397d = getContext();
            } else {
                this.f3397d = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public int getPopupTheme() {
        return this.f3398e;
    }

    public void setPresenter(ActionMenuPresenter cVar) {
        this.f3400g = cVar;
        this.f3400g.m21881a(this);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter cVar = this.f3400g;
        if (cVar != null) {
            cVar.mo21873b(false);
            if (this.f3400g.m21861h()) {
                this.f3400g.m21866e();
                this.f3400g.m21869d();
            }
        }
    }

    public void setOnMenuItemClickListener(AbstractC0628e eVar) {
        this.f3395b = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        MenuBuilder hVar;
        boolean z = this.f3402i;
        this.f3402i = View.MeasureSpec.getMode(i) == 1073741824;
        if (z != this.f3402i) {
            this.f3403j = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (!(!this.f3402i || (hVar = this.f3396c) == null || size == this.f3403j)) {
            this.f3403j = size;
            hVar.m22993b(true);
        }
        int childCount = getChildCount();
        if (!this.f3402i || childCount <= 0) {
            for (int i3 = 0; i3 < childCount; i3++) {
                C0626c cVar = (C0626c) getChildAt(i3).getLayoutParams();
                cVar.rightMargin = 0;
                cVar.leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        m22847c(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0240 A[LOOP:5: B:136:0x0240->B:140:0x025f, LOOP_START, PHI: r13 
      PHI: (r13v3 int) = (r13v2 int), (r13v4 int) binds: [B:135:0x023e, B:140:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0269  */
    /* JADX WARN: Type inference failed for: r13v14, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m22847c(int r30, int r31) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.ActionMenuView.m22847c(int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m22851a(View view, int i, int i2, int i3, int i4) {
        C0626c cVar = (C0626c) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = true;
        boolean z2 = actionMenuItemView != null && actionMenuItemView.m23056b();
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
        if (cVar.f3406a || !z2) {
            z = false;
        }
        cVar.f3409d = z;
        cVar.f3407b = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), makeMeasureSpec);
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (!this.f3402i) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i3 - i;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean a = C0776by.m21893a(this);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C0626c cVar = (C0626c) childAt.getLayoutParams();
                if (cVar.f3406a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m22856a(i13)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a) {
                        i7 = getPaddingLeft() + cVar.leftMargin;
                        i8 = i7 + measuredWidth;
                    } else {
                        i8 = (getWidth() - getPaddingRight()) - cVar.rightMargin;
                        i7 = i8 - measuredWidth;
                    }
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(i7, i14, i8, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + cVar.leftMargin) + cVar.rightMargin;
                    m22856a(i13);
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
                C0626c cVar2 = (C0626c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f3406a) {
                    int i18 = width - cVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i19 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i18 - measuredWidth3, i19, i18, measuredHeight3 + i19);
                    width = i18 - ((measuredWidth3 + cVar2.leftMargin) + max);
                }
                i6++;
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        while (i6 < childCount) {
            View childAt4 = getChildAt(i6);
            C0626c cVar3 = (C0626c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f3406a) {
                int i20 = paddingLeft + cVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft = i20 + measuredWidth4 + cVar3.rightMargin + max;
            }
            i6++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m22841i();
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f3400g.m21886a(drawable);
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f3400g.m21872c();
    }

    /* renamed from: a */
    public boolean m22857a() {
        return this.f3399f;
    }

    public void setOverflowReserved(boolean z) {
        this.f3399f = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C0626c mo22221j() {
        C0626c cVar = new C0626c(-2, -2);
        cVar.f3957h = 16;
        return cVar;
    }

    /* renamed from: a */
    public C0626c generateLayoutParams(AttributeSet attributeSet) {
        return new C0626c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0626c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return mo22221j();
        }
        C0626c cVar = layoutParams instanceof C0626c ? new C0626c((C0626c) layoutParams) : new C0626c(layoutParams);
        if (cVar.f3957h <= 0) {
            cVar.f3957h = 16;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams != null && (layoutParams instanceof C0626c);
    }

    /* renamed from: c */
    public C0626c m22848c() {
        C0626c b = mo22221j();
        b.f3406a = true;
        return b;
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0606b
    /* renamed from: a */
    public boolean mo22854a(MenuItemImpl jVar) {
        return this.f3396c.m23004a(jVar, 0);
    }

    @Override // android.support.p036v7.view.menu.MenuView
    /* renamed from: a */
    public void mo22855a(MenuBuilder hVar) {
        this.f3396c = hVar;
    }

    public Menu getMenu() {
        if (this.f3396c == null) {
            Context context = getContext();
            this.f3396c = new MenuBuilder(context);
            this.f3396c.mo22893a(new C0627d());
            this.f3400g = new ActionMenuPresenter(context);
            this.f3400g.m21870c(true);
            ActionMenuPresenter cVar = this.f3400g;
            MenuPresenter.AbstractC0614a aVar = this.f3401h;
            if (aVar == null) {
                aVar = new C0625b();
            }
            cVar.mo22435a(aVar);
            this.f3396c.m23007a(this.f3400g, this.f3397d);
            this.f3400g.m21881a(this);
        }
        return this.f3396c;
    }

    /* renamed from: a */
    public void m22853a(MenuPresenter.AbstractC0614a aVar, MenuBuilder.AbstractC0605a aVar2) {
        this.f3401h = aVar;
        this.f3394a = aVar2;
    }

    /* renamed from: d */
    public MenuBuilder m22846d() {
        return this.f3396c;
    }

    /* renamed from: e */
    public boolean m22845e() {
        ActionMenuPresenter cVar = this.f3400g;
        return cVar != null && cVar.m21869d();
    }

    /* renamed from: f */
    public boolean m22844f() {
        ActionMenuPresenter cVar = this.f3400g;
        return cVar != null && cVar.m21866e();
    }

    /* renamed from: g */
    public boolean m22843g() {
        ActionMenuPresenter cVar = this.f3400g;
        return cVar != null && cVar.m21861h();
    }

    /* renamed from: h */
    public boolean m22842h() {
        ActionMenuPresenter cVar = this.f3400g;
        return cVar != null && cVar.m21860i();
    }

    /* renamed from: i */
    public void m22841i() {
        ActionMenuPresenter cVar = this.f3400g;
        if (cVar != null) {
            cVar.m21864f();
        }
    }

    /* renamed from: a */
    protected boolean m22856a(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        View childAt = getChildAt(i - 1);
        View childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof AbstractC0624a)) {
            z = false | ((AbstractC0624a) childAt).mo21857d();
        }
        return (i <= 0 || !(childAt2 instanceof AbstractC0624a)) ? z : z | ((AbstractC0624a) childAt2).mo21858c();
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f3400g.m21867d(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v7.widget.ActionMenuView$d */
    /* loaded from: classes.dex */
    public class C0627d implements MenuBuilder.AbstractC0605a {
        C0627d() {
        }

        @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
        /* renamed from: a */
        public boolean mo22839a(MenuBuilder hVar, MenuItem menuItem) {
            return ActionMenuView.this.f3395b != null && ActionMenuView.this.f3395b.mo22437a(menuItem);
        }

        @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
        /* renamed from: a */
        public void mo22840a(MenuBuilder hVar) {
            if (ActionMenuView.this.f3394a != null) {
                ActionMenuView.this.f3394a.mo22840a(hVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v7.widget.ActionMenuView$b */
    /* loaded from: classes.dex */
    public static class C0625b implements MenuPresenter.AbstractC0614a {
        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public void mo21853a(MenuBuilder hVar, boolean z) {
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public boolean mo21854a(MenuBuilder hVar) {
            return false;
        }

        C0625b() {
        }
    }

    /* renamed from: android.support.v7.widget.ActionMenuView$c */
    /* loaded from: classes.dex */
    public static class C0626c extends LinearLayoutCompat.C0745a {
        @ViewDebug.ExportedProperty

        /* renamed from: a */
        public boolean f3406a;
        @ViewDebug.ExportedProperty

        /* renamed from: b */
        public int f3407b;
        @ViewDebug.ExportedProperty

        /* renamed from: c */
        public int f3408c;
        @ViewDebug.ExportedProperty

        /* renamed from: d */
        public boolean f3409d;
        @ViewDebug.ExportedProperty

        /* renamed from: e */
        public boolean f3410e;

        /* renamed from: f */
        boolean f3411f;

        public C0626c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0626c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0626c(C0626c cVar) {
            super(cVar);
            this.f3406a = cVar.f3406a;
        }

        public C0626c(int i, int i2) {
            super(i, i2);
            this.f3406a = false;
        }
    }
}
