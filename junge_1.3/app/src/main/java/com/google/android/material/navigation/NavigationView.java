package com.google.android.material.navigation;

import a.b.h.f;
import a.b.h.i.i;
import a.b.i.x0;
import a.h.j.m;
import a.h.j.v;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import b.b.a.a.r.g;
import b.b.a.a.r.h;
import b.b.a.a.r.k;
import b.b.a.a.r.o;
import b.b.a.a.x.j;
import com.google.android.material.internal.NavigationMenuView;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes.dex */
public class NavigationView extends k {
    public static final int[] n = {16842912};
    public static final int[] o = {-16842910};

    /* renamed from: g  reason: collision with root package name */
    public final g f2780g;
    public final h h;
    public a i;
    public final int j;
    public final int[] k = new int[2];
    public MenuInflater l;
    public ViewTreeObserver.OnGlobalLayoutListener m;

    /* loaded from: classes.dex */
    public interface a {
        boolean a(MenuItem menuItem);
    }

    /* loaded from: classes.dex */
    public static class b extends a.j.a.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        public Bundle f2781d;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<b> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new b[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2781d = parcel.readBundle(classLoader);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // a.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f980b, i);
            parcel.writeBundle(this.f2781d);
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        super(b.b.a.a.c0.a.a.a(context, attributeSet, R.attr.navigationViewStyle, 2131821170), attributeSet, R.attr.navigationViewStyle);
        boolean z;
        int i;
        h hVar = new h();
        this.h = hVar;
        Context context2 = getContext();
        g gVar = new g(context2);
        this.f2780g = gVar;
        int[] iArr = b.b.a.a.b.t;
        o.a(context2, attributeSet, R.attr.navigationViewStyle, 2131821170);
        o.b(context2, attributeSet, iArr, R.attr.navigationViewStyle, 2131821170, new int[0]);
        x0 x0Var = new x0(context2, context2.obtainStyledAttributes(attributeSet, iArr, R.attr.navigationViewStyle, 2131821170));
        if (x0Var.o(0)) {
            setBackground(x0Var.g(0));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            Drawable background = getBackground();
            b.b.a.a.x.g gVar2 = new b.b.a.a.x.g();
            if (background instanceof ColorDrawable) {
                gVar2.p(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            gVar2.f2342b.f2350b = new b.b.a.a.o.a(context2);
            gVar2.w();
            setBackground(gVar2);
        }
        if (x0Var.o(3)) {
            setElevation(x0Var.f(3, 0));
        }
        setFitsSystemWindows(x0Var.a(1, false));
        this.j = x0Var.f(2, 0);
        ColorStateList c2 = x0Var.o(9) ? x0Var.c(9) : b(16842808);
        if (x0Var.o(18)) {
            i = x0Var.l(18, 0);
            z = true;
        } else {
            i = 0;
            z = false;
        }
        if (x0Var.o(8)) {
            setItemIconSize(x0Var.f(8, 0));
        }
        ColorStateList c3 = x0Var.o(19) ? x0Var.c(19) : null;
        if (!z && c3 == null) {
            c3 = b(16842806);
        }
        Drawable g2 = x0Var.g(5);
        if (g2 == null) {
            if (x0Var.o(11) || x0Var.o(12)) {
                b.b.a.a.x.g gVar3 = new b.b.a.a.x.g(j.a(getContext(), x0Var.l(11, 0), x0Var.l(12, 0), new b.b.a.a.x.a(0)).a());
                gVar3.p(b.b.a.a.a.x(getContext(), x0Var, 13));
                g2 = new InsetDrawable((Drawable) gVar3, x0Var.f(16, 0), x0Var.f(17, 0), x0Var.f(15, 0), x0Var.f(14, 0));
            }
        }
        if (x0Var.o(6)) {
            hVar.b(x0Var.f(6, 0));
        }
        int f2 = x0Var.f(7, 0);
        setItemMaxLines(x0Var.j(10, 1));
        gVar.f247e = new b.b.a.a.s.a(this);
        hVar.f2253e = 1;
        hVar.g(context2, gVar);
        hVar.k = c2;
        hVar.n(false);
        int overScrollMode = getOverScrollMode();
        hVar.u = overScrollMode;
        NavigationMenuView navigationMenuView = hVar.f2250b;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (z) {
            hVar.h = i;
            hVar.i = true;
            hVar.n(false);
        }
        hVar.j = c3;
        hVar.n(false);
        hVar.l = g2;
        hVar.n(false);
        hVar.f(f2);
        gVar.b(hVar, gVar.f243a);
        if (hVar.f2250b == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) hVar.f2255g.inflate(R.layout.design_navigation_menu, (ViewGroup) this, false);
            hVar.f2250b = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(new h.C0045h(hVar.f2250b));
            if (hVar.f2254f == null) {
                hVar.f2254f = new h.c();
            }
            int i2 = hVar.u;
            if (i2 != -1) {
                hVar.f2250b.setOverScrollMode(i2);
            }
            hVar.f2251c = (LinearLayout) hVar.f2255g.inflate(R.layout.design_navigation_item_header, (ViewGroup) hVar.f2250b, false);
            hVar.f2250b.setAdapter(hVar.f2254f);
        }
        addView(hVar.f2250b);
        if (x0Var.o(20)) {
            int l = x0Var.l(20, 0);
            hVar.k(true);
            getMenuInflater().inflate(l, gVar);
            hVar.k(false);
            hVar.n(false);
        }
        if (x0Var.o(4)) {
            hVar.f2251c.addView(hVar.f2255g.inflate(x0Var.l(4, 0), (ViewGroup) hVar.f2251c, false));
            NavigationMenuView navigationMenuView3 = hVar.f2250b;
            navigationMenuView3.setPadding(0, 0, 0, navigationMenuView3.getPaddingBottom());
        }
        x0Var.f490b.recycle();
        this.m = new b.b.a.a.s.b(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.m);
    }

    private MenuInflater getMenuInflater() {
        if (this.l == null) {
            this.l = new f(getContext());
        }
        return this.l;
    }

    @Override // b.b.a.a.r.k
    public void a(v vVar) {
        h hVar = this.h;
        hVar.getClass();
        int d2 = vVar.d();
        if (hVar.s != d2) {
            hVar.s = d2;
            hVar.o();
        }
        NavigationMenuView navigationMenuView = hVar.f2250b;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, vVar.a());
        m.d(hVar.f2251c, vVar);
    }

    public final ColorStateList b(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList a2 = a.b.d.a.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = a2.getDefaultColor();
        int[] iArr = o;
        return new ColorStateList(new int[][]{iArr, n, FrameLayout.EMPTY_STATE_SET}, new int[]{a2.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    public MenuItem getCheckedItem() {
        return this.h.f2254f.f2258d;
    }

    public int getHeaderCount() {
        return this.h.f2251c.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.h.l;
    }

    public int getItemHorizontalPadding() {
        return this.h.m;
    }

    public int getItemIconPadding() {
        return this.h.n;
    }

    public ColorStateList getItemIconTintList() {
        return this.h.k;
    }

    public int getItemMaxLines() {
        return this.h.r;
    }

    public ColorStateList getItemTextColor() {
        return this.h.j;
    }

    public Menu getMenu() {
        return this.f2780g;
    }

    @Override // b.b.a.a.r.k, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof b.b.a.a.x.g) {
            b.b.a.a.a.P(this, (b.b.a.a.x.g) background);
        }
    }

    @Override // b.b.a.a.r.k, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.m);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i3 = this.j;
            }
            super.onMeasure(i, i2);
        }
        i3 = Math.min(View.MeasureSpec.getSize(i), this.j);
        i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f980b);
        g gVar = this.f2780g;
        Bundle bundle = bVar.f2781d;
        gVar.getClass();
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null && !gVar.u.isEmpty()) {
            Iterator<WeakReference<a.b.h.i.m>> it = gVar.u.iterator();
            while (it.hasNext()) {
                WeakReference<a.b.h.i.m> next = it.next();
                a.b.h.i.m mVar = next.get();
                if (mVar == null) {
                    gVar.u.remove(next);
                } else {
                    int c2 = mVar.c();
                    if (c2 > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(c2)) != null) {
                        mVar.h(parcelable2);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable e2;
        b bVar = new b(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        bVar.f2781d = bundle;
        g gVar = this.f2780g;
        if (!gVar.u.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<a.b.h.i.m>> it = gVar.u.iterator();
            while (it.hasNext()) {
                WeakReference<a.b.h.i.m> next = it.next();
                a.b.h.i.m mVar = next.get();
                if (mVar == null) {
                    gVar.u.remove(next);
                } else {
                    int c2 = mVar.c();
                    if (c2 > 0 && (e2 = mVar.e()) != null) {
                        sparseArray.put(c2, e2);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
        return bVar;
    }

    public void setCheckedItem(int i) {
        MenuItem findItem = this.f2780g.findItem(i);
        if (findItem != null) {
            this.h.f2254f.h((i) findItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f2);
        }
        b.b.a.a.a.O(this, f2);
    }

    public void setItemBackground(Drawable drawable) {
        h hVar = this.h;
        hVar.l = drawable;
        hVar.n(false);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(a.h.c.a.b(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        h hVar = this.h;
        hVar.m = i;
        hVar.n(false);
    }

    public void setItemHorizontalPaddingResource(int i) {
        this.h.b(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(int i) {
        h hVar = this.h;
        hVar.n = i;
        hVar.n(false);
    }

    public void setItemIconPaddingResource(int i) {
        this.h.f(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(int i) {
        h hVar = this.h;
        if (hVar.o != i) {
            hVar.o = i;
            hVar.p = true;
            hVar.n(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        h hVar = this.h;
        hVar.k = colorStateList;
        hVar.n(false);
    }

    public void setItemMaxLines(int i) {
        h hVar = this.h;
        hVar.r = i;
        hVar.n(false);
    }

    public void setItemTextAppearance(int i) {
        h hVar = this.h;
        hVar.h = i;
        hVar.i = true;
        hVar.n(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        h hVar = this.h;
        hVar.j = colorStateList;
        hVar.n(false);
    }

    public void setNavigationItemSelectedListener(a aVar) {
        this.i = aVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        h hVar = this.h;
        if (hVar != null) {
            hVar.u = i;
            NavigationMenuView navigationMenuView = hVar.f2250b;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i);
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.f2780g.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.h.f2254f.h((i) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
