package b.b.a.a.r;

import a.b.h.i.m;
import a.b.h.i.r;
import a.h.j.w.b;
import a.r.c.w;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import com.junge.algorithmAide.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class h implements m {

    /* renamed from: b  reason: collision with root package name */
    public NavigationMenuView f2250b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f2251c;

    /* renamed from: d  reason: collision with root package name */
    public a.b.h.i.g f2252d;

    /* renamed from: e  reason: collision with root package name */
    public int f2253e;

    /* renamed from: f  reason: collision with root package name */
    public c f2254f;

    /* renamed from: g  reason: collision with root package name */
    public LayoutInflater f2255g;
    public int h;
    public boolean i;
    public ColorStateList j;
    public ColorStateList k;
    public Drawable l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public int r;
    public int s;
    public int t;
    public boolean q = true;
    public int u = -1;
    public final View.OnClickListener v = new a();

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            h.this.k(true);
            a.b.h.i.i itemData = ((NavigationMenuItemView) view).getItemData();
            h hVar = h.this;
            boolean s = hVar.f2252d.s(itemData, hVar, 0);
            if (itemData == null || !itemData.isCheckable() || !s) {
                z = false;
            } else {
                h.this.f2254f.h(itemData);
            }
            h.this.k(false);
            if (z) {
                h.this.n(false);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    /* loaded from: classes.dex */
    public class c extends RecyclerView.d<l> {

        /* renamed from: c  reason: collision with root package name */
        public final ArrayList<e> f2257c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        public a.b.h.i.i f2258d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f2259e;

        public c() {
            g();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.d
        public int a() {
            return this.f2257c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.d
        public long b(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.d
        public int c(int i) {
            e eVar = this.f2257c.get(i);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).f2263a.hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.d
        public void d(l lVar, int i) {
            l lVar2 = lVar;
            int c2 = c(i);
            if (c2 == 0) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar2.f1904a;
                navigationMenuItemView.setIconTintList(h.this.k);
                h hVar = h.this;
                if (hVar.i) {
                    navigationMenuItemView.setTextAppearance(hVar.h);
                }
                ColorStateList colorStateList = h.this.j;
                if (colorStateList != null) {
                    navigationMenuItemView.setTextColor(colorStateList);
                }
                Drawable drawable = h.this.l;
                Drawable newDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
                WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
                navigationMenuItemView.setBackground(newDrawable);
                g gVar = (g) this.f2257c.get(i);
                navigationMenuItemView.setNeedsEmptyIcon(gVar.f2264b);
                navigationMenuItemView.setHorizontalPadding(h.this.m);
                navigationMenuItemView.setIconPadding(h.this.n);
                h hVar2 = h.this;
                if (hVar2.p) {
                    navigationMenuItemView.setIconSize(hVar2.o);
                }
                navigationMenuItemView.setMaxLines(h.this.r);
                navigationMenuItemView.d(gVar.f2263a, 0);
            } else if (c2 == 1) {
                ((TextView) lVar2.f1904a).setText(((g) this.f2257c.get(i)).f2263a.f257e);
            } else if (c2 == 2) {
                f fVar = (f) this.f2257c.get(i);
                lVar2.f1904a.setPadding(0, fVar.f2261a, 0, fVar.f2262b);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.d
        public l e(ViewGroup viewGroup, int i) {
            l lVar;
            if (i == 0) {
                h hVar = h.this;
                lVar = new i(hVar.f2255g, viewGroup, hVar.v);
            } else if (i == 1) {
                lVar = new k(h.this.f2255g, viewGroup);
            } else if (i == 2) {
                lVar = new j(h.this.f2255g, viewGroup);
            } else if (i != 3) {
                return null;
            } else {
                return new b(h.this.f2251c);
            }
            return lVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.d
        public void f(l lVar) {
            l lVar2 = lVar;
            if (lVar2 instanceof i) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar2.f1904a;
                FrameLayout frameLayout = navigationMenuItemView.A;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                navigationMenuItemView.z.setCompoundDrawables(null, null, null, null);
            }
        }

        public final void g() {
            if (!this.f2259e) {
                this.f2259e = true;
                this.f2257c.clear();
                this.f2257c.add(new d());
                int i = -1;
                int size = h.this.f2252d.l().size();
                boolean z = false;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 0;
                while (i2 < size) {
                    a.b.h.i.i iVar = h.this.f2252d.l().get(i2);
                    if (iVar.isChecked()) {
                        h(iVar);
                    }
                    if (iVar.isCheckable()) {
                        iVar.k(z);
                    }
                    if (iVar.hasSubMenu()) {
                        r rVar = iVar.o;
                        if (rVar.hasVisibleItems()) {
                            if (i2 != 0) {
                                ArrayList<e> arrayList = this.f2257c;
                                int i4 = h.this.t;
                                int i5 = z ? 1 : 0;
                                int i6 = z ? 1 : 0;
                                int i7 = z ? 1 : 0;
                                int i8 = z ? 1 : 0;
                                arrayList.add(new f(i4, i5));
                            }
                            this.f2257c.add(new g(iVar));
                            int size2 = rVar.size();
                            int i9 = 0;
                            boolean z3 = false;
                            while (i9 < size2) {
                                a.b.h.i.i iVar2 = (a.b.h.i.i) rVar.getItem(i9);
                                if (iVar2.isVisible()) {
                                    if (!z3 && iVar2.getIcon() != null) {
                                        z3 = true;
                                    }
                                    if (iVar2.isCheckable()) {
                                        iVar2.k(z);
                                    }
                                    if (iVar.isChecked()) {
                                        h(iVar);
                                    }
                                    this.f2257c.add(new g(iVar2));
                                }
                                i9++;
                                z = false;
                            }
                            if (z3) {
                                int size3 = this.f2257c.size();
                                for (int size4 = this.f2257c.size(); size4 < size3; size4++) {
                                    ((g) this.f2257c.get(size4)).f2264b = true;
                                }
                            }
                        }
                    } else {
                        int i10 = iVar.f254b;
                        if (i10 != i) {
                            i3 = this.f2257c.size();
                            z2 = iVar.getIcon() != null;
                            if (i2 != 0) {
                                i3++;
                                ArrayList<e> arrayList2 = this.f2257c;
                                int i11 = h.this.t;
                                arrayList2.add(new f(i11, i11));
                            }
                        } else if (!z2 && iVar.getIcon() != null) {
                            int size5 = this.f2257c.size();
                            for (int i12 = i3; i12 < size5; i12++) {
                                ((g) this.f2257c.get(i12)).f2264b = true;
                            }
                            z2 = true;
                        }
                        g gVar = new g(iVar);
                        gVar.f2264b = z2;
                        this.f2257c.add(gVar);
                        i = i10;
                    }
                    i2++;
                    z = false;
                }
                this.f2259e = false;
            }
        }

        public void h(a.b.h.i.i iVar) {
            if (this.f2258d != iVar && iVar.isCheckable()) {
                a.b.h.i.i iVar2 = this.f2258d;
                if (iVar2 != null) {
                    iVar2.setChecked(false);
                }
                this.f2258d = iVar;
                iVar.setChecked(true);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d implements e {
    }

    /* loaded from: classes.dex */
    public interface e {
    }

    /* loaded from: classes.dex */
    public static class f implements e {

        /* renamed from: a  reason: collision with root package name */
        public final int f2261a;

        /* renamed from: b  reason: collision with root package name */
        public final int f2262b;

        public f(int i, int i2) {
            this.f2261a = i;
            this.f2262b = i2;
        }
    }

    /* loaded from: classes.dex */
    public static class g implements e {

        /* renamed from: a  reason: collision with root package name */
        public final a.b.h.i.i f2263a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2264b;

        public g(a.b.h.i.i iVar) {
            this.f2263a = iVar;
        }
    }

    /* renamed from: b.b.a.a.r.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0045h extends w {
        public C0045h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // a.r.c.w, a.h.j.a
        public void d(View view, a.h.j.w.b bVar) {
            super.d(view, bVar);
            c cVar = h.this.f2254f;
            int i = h.this.f2251c.getChildCount() == 0 ? 0 : 1;
            for (int i2 = 0; i2 < h.this.f2254f.a(); i2++) {
                if (h.this.f2254f.c(i2) == 0) {
                    i++;
                }
            }
            bVar.n(Build.VERSION.SDK_INT >= 19 ? new b.C0017b(AccessibilityNodeInfo.CollectionInfo.obtain(i, 0, false)) : new b.C0017b(null));
        }
    }

    /* loaded from: classes.dex */
    public static class i extends l {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public i(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.view.View.OnClickListener r5) {
            /*
                r2 = this;
                r0 = 2131492908(0x7f0c002c, float:1.8609281E38)
                r1 = 0
                android.view.View r3 = r3.inflate(r0, r4, r1)
                r2.<init>(r3)
                r3.setOnClickListener(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.r.h.i.<init>(android.view.LayoutInflater, android.view.ViewGroup, android.view.View$OnClickListener):void");
        }
    }

    /* loaded from: classes.dex */
    public static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* loaded from: classes.dex */
    public static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* loaded from: classes.dex */
    public static abstract class l extends RecyclerView.z {
        public l(View view) {
            super(view);
        }
    }

    @Override // a.b.h.i.m
    public void a(a.b.h.i.g gVar, boolean z) {
    }

    public void b(int i2) {
        this.m = i2;
        n(false);
    }

    @Override // a.b.h.i.m
    public int c() {
        return this.f2253e;
    }

    @Override // a.b.h.i.m
    public boolean d() {
        return false;
    }

    @Override // a.b.h.i.m
    public Parcelable e() {
        Bundle bundle = new Bundle();
        if (this.f2250b != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f2250b.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f2254f;
        if (cVar != null) {
            cVar.getClass();
            Bundle bundle2 = new Bundle();
            a.b.h.i.i iVar = cVar.f2258d;
            if (iVar != null) {
                bundle2.putInt("android:menu:checked", iVar.f253a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = cVar.f2257c.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = cVar.f2257c.get(i2);
                if (eVar instanceof g) {
                    a.b.h.i.i iVar2 = ((g) eVar).f2263a;
                    View actionView = iVar2 != null ? iVar2.getActionView() : null;
                    if (actionView != null) {
                        b.b.a.a.r.j jVar = new b.b.a.a.r.j();
                        actionView.saveHierarchyState(jVar);
                        sparseArray2.put(iVar2.f253a, jVar);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f2251c != null) {
            SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>();
            this.f2251c.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    public void f(int i2) {
        this.n = i2;
        n(false);
    }

    @Override // a.b.h.i.m
    public void g(Context context, a.b.h.i.g gVar) {
        this.f2255g = LayoutInflater.from(context);
        this.f2252d = gVar;
        this.t = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // a.b.h.i.m
    public void h(Parcelable parcelable) {
        a.b.h.i.i iVar;
        View actionView;
        b.b.a.a.r.j jVar;
        a.b.h.i.i iVar2;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f2250b.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                c cVar = this.f2254f;
                cVar.getClass();
                int i2 = bundle2.getInt("android:menu:checked", 0);
                if (i2 != 0) {
                    cVar.f2259e = true;
                    int size = cVar.f2257c.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            break;
                        }
                        e eVar = cVar.f2257c.get(i3);
                        if ((eVar instanceof g) && (iVar2 = ((g) eVar).f2263a) != null && iVar2.f253a == i2) {
                            cVar.h(iVar2);
                            break;
                        }
                        i3++;
                    }
                    cVar.f2259e = false;
                    cVar.g();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = cVar.f2257c.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        e eVar2 = cVar.f2257c.get(i4);
                        if (!(!(eVar2 instanceof g) || (iVar = ((g) eVar2).f2263a) == null || (actionView = iVar.getActionView()) == null || (jVar = (b.b.a.a.r.j) sparseParcelableArray2.get(iVar.f253a)) == null)) {
                            actionView.restoreHierarchyState(jVar);
                        }
                    }
                }
            }
            SparseArray sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f2251c.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // a.b.h.i.m
    public boolean i(a.b.h.i.g gVar, a.b.h.i.i iVar) {
        return false;
    }

    @Override // a.b.h.i.m
    public boolean j(a.b.h.i.g gVar, a.b.h.i.i iVar) {
        return false;
    }

    public void k(boolean z) {
        c cVar = this.f2254f;
        if (cVar != null) {
            cVar.f2259e = z;
        }
    }

    @Override // a.b.h.i.m
    public boolean m(r rVar) {
        return false;
    }

    @Override // a.b.h.i.m
    public void n(boolean z) {
        c cVar = this.f2254f;
        if (cVar != null) {
            cVar.g();
            cVar.f1834a.b();
        }
    }

    public final void o() {
        int i2 = (this.f2251c.getChildCount() != 0 || !this.q) ? 0 : this.s;
        NavigationMenuView navigationMenuView = this.f2250b;
        navigationMenuView.setPadding(0, i2, 0, navigationMenuView.getPaddingBottom());
    }
}
