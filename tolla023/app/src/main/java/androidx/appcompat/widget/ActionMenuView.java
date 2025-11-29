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
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements C0126g.AbstractC0128b, AbstractC0143n {

    /* renamed from: A */
    AbstractC0162e f710A;

    /* renamed from: p */
    private C0126g f711p;

    /* renamed from: q */
    private Context f712q;

    /* renamed from: r */
    private int f713r;

    /* renamed from: s */
    private boolean f714s;

    /* renamed from: t */
    private C0223c f715t;

    /* renamed from: u */
    private AbstractC0141m.AbstractC0142a f716u;

    /* renamed from: v */
    C0126g.AbstractC0127a f717v;

    /* renamed from: w */
    private boolean f718w;

    /* renamed from: x */
    private int f719x;

    /* renamed from: y */
    private int f720y;

    /* renamed from: z */
    private int f721z;

    /* renamed from: androidx.appcompat.widget.ActionMenuView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0158a {
        /* renamed from: a */
        boolean mo26801a();

        /* renamed from: b */
        boolean mo26800b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuView$b */
    /* loaded from: classes.dex */
    public static class C0159b implements AbstractC0141m.AbstractC0142a {
        C0159b() {
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: b */
        public void mo26798b(C0126g c0126g, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: c */
        public boolean mo26797c(C0126g c0126g) {
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$c */
    /* loaded from: classes.dex */
    public static class C0160c extends LinearLayoutCompat.C0183a {
        @ViewDebug.ExportedProperty

        /* renamed from: c */
        public boolean f722c;
        @ViewDebug.ExportedProperty

        /* renamed from: d */
        public int f723d;
        @ViewDebug.ExportedProperty

        /* renamed from: e */
        public int f724e;
        @ViewDebug.ExportedProperty

        /* renamed from: f */
        public boolean f725f;
        @ViewDebug.ExportedProperty

        /* renamed from: g */
        public boolean f726g;

        /* renamed from: h */
        boolean f727h;

        public C0160c(int i, int i2) {
            super(i, i2);
            this.f722c = false;
        }

        public C0160c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0160c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0160c(C0160c c0160c) {
            super(c0160c);
            this.f722c = c0160c.f722c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuView$d */
    /* loaded from: classes.dex */
    public class C0161d implements C0126g.AbstractC0127a {
        C0161d() {
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: a */
        public boolean mo10181a(C0126g c0126g, MenuItem menuItem) {
            AbstractC0162e abstractC0162e = ActionMenuView.this.f710A;
            return abstractC0162e != null && abstractC0162e.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo10180b(C0126g c0126g) {
            C0126g.AbstractC0127a abstractC0127a = ActionMenuView.this.f717v;
            if (abstractC0127a != null) {
                abstractC0127a.mo10180b(c0126g);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$e */
    /* loaded from: classes.dex */
    public interface AbstractC0162e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f720y = (int) (56.0f * f);
        this.f721z = (int) (f * 4.0f);
        this.f712q = context;
        this.f713r = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public static int m27073L(View view, int i, int i2, int i3, int i4) {
        C0160c c0160c = (C0160c) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = true;
        boolean z2 = actionMenuItemView != null && actionMenuItemView.m27268f();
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
        if (c0160c.f722c || !z2) {
            z = false;
        }
        c0160c.f725f = z;
        c0160c.f723d = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, 1073741824), makeMeasureSpec);
        return i5;
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    /* renamed from: M */
    private void m27072M(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int i7 = size - paddingLeft;
        int i8 = this.f720y;
        int i9 = i7 / i8;
        int i10 = i7 % i8;
        if (i9 == 0) {
            setMeasuredDimension(i7, 0);
            return;
        }
        int i11 = i8 + (i10 / i9);
        int childCount = getChildCount();
        int i12 = 0;
        int i13 = 0;
        boolean z4 = false;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        long j = 0;
        while (i13 < childCount) {
            View childAt = getChildAt(i13);
            int i17 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i18 = i14 + 1;
                if (z5) {
                    int i19 = this.f721z;
                    i6 = i18;
                    r14 = 0;
                    childAt.setPadding(i19, 0, i19, 0);
                } else {
                    i6 = i18;
                    r14 = 0;
                }
                C0160c c0160c = (C0160c) childAt.getLayoutParams();
                c0160c.f727h = r14;
                int i20 = r14 == true ? 1 : 0;
                int i21 = r14 == true ? 1 : 0;
                c0160c.f724e = i20;
                c0160c.f723d = r14;
                c0160c.f725f = r14;
                ((ViewGroup.MarginLayoutParams) c0160c).leftMargin = r14;
                ((ViewGroup.MarginLayoutParams) c0160c).rightMargin = r14;
                c0160c.f726g = z5 && ((ActionMenuItemView) childAt).m27268f();
                int m27073L = m27073L(childAt, i11, c0160c.f722c ? 1 : i9, childMeasureSpec, paddingTop);
                i15 = Math.max(i15, m27073L);
                if (c0160c.f725f) {
                    i16++;
                }
                if (c0160c.f722c) {
                    z4 = true;
                }
                i9 -= m27073L;
                i12 = Math.max(i12, childAt.getMeasuredHeight());
                if (m27073L == 1) {
                    j |= 1 << i13;
                    i12 = i12;
                }
                i14 = i6;
            }
            i13++;
            size2 = i17;
        }
        int i22 = size2;
        boolean z6 = z4 && i14 == 2;
        boolean z7 = false;
        while (i16 > 0 && i9 > 0) {
            int i23 = 0;
            int i24 = 0;
            int i25 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            long j2 = 0;
            while (i24 < childCount) {
                boolean z8 = z7;
                C0160c c0160c2 = (C0160c) getChildAt(i24).getLayoutParams();
                int i26 = i12;
                if (c0160c2.f725f) {
                    int i27 = c0160c2.f723d;
                    if (i27 < i25) {
                        j2 = 1 << i24;
                        i25 = i27;
                        i23 = 1;
                    } else if (i27 == i25) {
                        i23++;
                        j2 |= 1 << i24;
                    }
                }
                i24++;
                i12 = i26;
                z7 = z8;
            }
            z = z7;
            i5 = i12;
            j |= j2;
            if (i23 > i9) {
                i3 = mode;
                i4 = i7;
                break;
            }
            int i28 = i25 + 1;
            int i29 = 0;
            while (i29 < childCount) {
                View childAt2 = getChildAt(i29);
                C0160c c0160c3 = (C0160c) childAt2.getLayoutParams();
                int i30 = i7;
                int i31 = mode;
                long j3 = 1 << i29;
                if ((j2 & j3) == 0) {
                    if (c0160c3.f723d == i28) {
                        j |= j3;
                    }
                    z3 = z6;
                } else {
                    if (!z6 || !c0160c3.f726g || i9 != 1) {
                        z3 = z6;
                    } else {
                        int i32 = this.f721z;
                        z3 = z6;
                        childAt2.setPadding(i32 + i11, 0, i32, 0);
                    }
                    c0160c3.f723d++;
                    c0160c3.f727h = true;
                    i9--;
                }
                i29++;
                mode = i31;
                i7 = i30;
                z6 = z3;
            }
            i12 = i5;
            z7 = true;
        }
        i3 = mode;
        i4 = i7;
        z = z7;
        i5 = i12;
        boolean z9 = !z4 && i14 == 1;
        if (i9 <= 0 || j == 0 || (i9 >= i14 - 1 && !z9 && i15 <= 1)) {
            z2 = z;
        } else {
            float bitCount = Long.bitCount(j);
            if (!z9) {
                if ((j & 1) != 0 && !((C0160c) getChildAt(0).getLayoutParams()).f726g) {
                    bitCount -= 0.5f;
                }
                int i33 = childCount - 1;
                if ((j & (1 << i33)) != 0 && !((C0160c) getChildAt(i33).getLayoutParams()).f726g) {
                    bitCount -= 0.5f;
                }
            }
            int i34 = bitCount > 0.0f ? (int) ((i9 * i11) / bitCount) : 0;
            z2 = z;
            for (int i35 = 0; i35 < childCount; i35++) {
                if ((j & (1 << i35)) != 0) {
                    View childAt3 = getChildAt(i35);
                    C0160c c0160c4 = (C0160c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0160c4.f724e = i34;
                        c0160c4.f727h = true;
                        if (i35 == 0 && !c0160c4.f726g) {
                            ((ViewGroup.MarginLayoutParams) c0160c4).leftMargin = (-i34) / 2;
                        }
                    } else if (c0160c4.f722c) {
                        c0160c4.f724e = i34;
                        c0160c4.f727h = true;
                        ((ViewGroup.MarginLayoutParams) c0160c4).rightMargin = (-i34) / 2;
                    } else {
                        if (i35 != 0) {
                            ((ViewGroup.MarginLayoutParams) c0160c4).leftMargin = i34 / 2;
                        }
                        if (i35 != childCount - 1) {
                            ((ViewGroup.MarginLayoutParams) c0160c4).rightMargin = i34 / 2;
                        }
                    }
                    z2 = true;
                }
            }
        }
        if (z2) {
            for (int i36 = 0; i36 < childCount; i36++) {
                View childAt4 = getChildAt(i36);
                C0160c c0160c5 = (C0160c) childAt4.getLayoutParams();
                if (c0160c5.f727h) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0160c5.f723d * i11) + c0160c5.f724e, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i4, i3 != 1073741824 ? i5 : i22);
    }

    /* renamed from: B */
    public void m27083B() {
        C0223c c0223c = this.f715t;
        if (c0223c != null) {
            c0223c.m26825C();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: C */
    public C0160c mo27007m() {
        C0160c c0160c = new C0160c(-2, -2);
        c0160c.f848b = 16;
        return c0160c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: D */
    public C0160c mo27006n(AttributeSet attributeSet) {
        return new C0160c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: E */
    public C0160c mo27005o(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            C0160c c0160c = layoutParams instanceof C0160c ? new C0160c((C0160c) layoutParams) : new C0160c(layoutParams);
            if (c0160c.f848b <= 0) {
                c0160c.f848b = 16;
            }
            return c0160c;
        }
        return mo27007m();
    }

    /* renamed from: F */
    public C0160c m27079F() {
        C0160c mo27007m = mo27007m();
        mo27007m.f722c = true;
        return mo27007m;
    }

    /* renamed from: G */
    protected boolean m27078G(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        View childAt = getChildAt(i - 1);
        View childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof AbstractC0158a)) {
            z = false | ((AbstractC0158a) childAt).mo26801a();
        }
        return (i <= 0 || !(childAt2 instanceof AbstractC0158a)) ? z : z | ((AbstractC0158a) childAt2).mo26800b();
    }

    /* renamed from: H */
    public boolean m27077H() {
        C0223c c0223c = this.f715t;
        return c0223c != null && c0223c.m26822F();
    }

    /* renamed from: I */
    public boolean m27076I() {
        C0223c c0223c = this.f715t;
        return c0223c != null && c0223c.m26820H();
    }

    /* renamed from: J */
    public boolean m27075J() {
        C0223c c0223c = this.f715t;
        return c0223c != null && c0223c.m26819I();
    }

    /* renamed from: K */
    public boolean m27074K() {
        return this.f714s;
    }

    /* renamed from: N */
    public C0126g m27071N() {
        return this.f711p;
    }

    /* renamed from: O */
    public void m27070O(AbstractC0141m.AbstractC0142a abstractC0142a, C0126g.AbstractC0127a abstractC0127a) {
        this.f716u = abstractC0142a;
        this.f717v = abstractC0127a;
    }

    /* renamed from: P */
    public boolean m27069P() {
        C0223c c0223c = this.f715t;
        return c0223c != null && c0223c.m26813O();
    }

    @Override // androidx.appcompat.view.menu.C0126g.AbstractC0128b
    /* renamed from: a */
    public boolean mo27068a(C0130i c0130i) {
        return this.f711p.m27220N(c0130i, 0);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n
    /* renamed from: b */
    public void mo10379b(C0126g c0126g) {
        this.f711p = c0126g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0160c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f711p == null) {
            Context context = getContext();
            C0126g c0126g = new C0126g(context);
            this.f711p = c0126g;
            c0126g.mo27116V(new C0161d());
            C0223c c0223c = new C0223c(context);
            this.f715t = c0223c;
            c0223c.m26814N(true);
            C0223c c0223c2 = this.f715t;
            AbstractC0141m.AbstractC0142a abstractC0142a = this.f716u;
            if (abstractC0142a == null) {
                abstractC0142a = new C0159b();
            }
            c0223c2.mo27129h(abstractC0142a);
            this.f711p.m27205c(this.f715t, this.f712q);
            this.f715t.m26816L(this);
        }
        return this.f711p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f715t.m26823E();
    }

    public int getPopupTheme() {
        return this.f713r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0223c c0223c = this.f715t;
        if (c0223c != null) {
            c0223c.mo10293c(false);
            if (!this.f715t.m26819I()) {
                return;
            }
            this.f715t.m26822F();
            this.f715t.m26813O();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m27083B();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int i5;
        if (!this.f718w) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i6 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i7 = i3 - i;
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        boolean m26677b = C0258m0.m26677b(this);
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C0160c c0160c = (C0160c) childAt.getLayoutParams();
                if (c0160c.f722c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m27078G(i10)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m26677b) {
                        i5 = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0160c).leftMargin;
                        width = i5 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0160c).rightMargin;
                        i5 = width - measuredWidth;
                    }
                    int i11 = i6 - (measuredHeight / 2);
                    childAt.layout(i5, i11, width, measuredHeight + i11);
                    paddingRight -= measuredWidth;
                    i8 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0160c).leftMargin) + ((ViewGroup.MarginLayoutParams) c0160c).rightMargin;
                    m27078G(i10);
                    i9++;
                }
            }
        }
        if (childCount == 1 && i8 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i12 = (i7 / 2) - (measuredWidth2 / 2);
            int i13 = i6 - (measuredHeight2 / 2);
            childAt2.layout(i12, i13, measuredWidth2 + i12, measuredHeight2 + i13);
            return;
        }
        int i14 = i9 - (i8 ^ 1);
        int max = Math.max(0, i14 > 0 ? paddingRight / i14 : 0);
        if (m26677b) {
            int width2 = getWidth() - getPaddingRight();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt3 = getChildAt(i15);
                C0160c c0160c2 = (C0160c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0160c2.f722c) {
                    int i16 = width2 - ((ViewGroup.MarginLayoutParams) c0160c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i17 = i6 - (measuredHeight3 / 2);
                    childAt3.layout(i16 - measuredWidth3, i17, i16, measuredHeight3 + i17);
                    width2 = i16 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) c0160c2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt4 = getChildAt(i18);
            C0160c c0160c3 = (C0160c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0160c3.f722c) {
                int i19 = paddingLeft + ((ViewGroup.MarginLayoutParams) c0160c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i20 = i6 - (measuredHeight4 / 2);
                childAt4.layout(i19, i20, i19 + measuredWidth4, measuredHeight4 + i20);
                paddingLeft = i19 + measuredWidth4 + ((ViewGroup.MarginLayoutParams) c0160c3).rightMargin + max;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        C0126g c0126g;
        boolean z = this.f718w;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f718w = z2;
        if (z != z2) {
            this.f719x = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.f718w && (c0126g = this.f711p) != null && size != this.f719x) {
            this.f719x = size;
            c0126g.mo10255M(true);
        }
        int childCount = getChildCount();
        if (this.f718w && childCount > 0) {
            m27072M(i, i2);
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            C0160c c0160c = (C0160c) getChildAt(i3).getLayoutParams();
            ((ViewGroup.MarginLayoutParams) c0160c).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) c0160c).leftMargin = 0;
        }
        super.onMeasure(i, i2);
    }

    /* renamed from: setExpandedActionViewsExclusive */
    public void m27067xc7106781(boolean z) {
        this.f715t.m26817K(z);
    }

    public void setOnMenuItemClickListener(AbstractC0162e abstractC0162e) {
        this.f710A = abstractC0162e;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f715t.m26815M(drawable);
    }

    public void setOverflowReserved(boolean z) {
        this.f714s = z;
    }

    public void setPopupTheme(int i) {
        if (this.f713r != i) {
            this.f713r = i;
            if (i == 0) {
                this.f712q = getContext();
            } else {
                this.f712q = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C0223c c0223c) {
        this.f715t = c0223c;
        c0223c.m26816L(this);
    }
}
