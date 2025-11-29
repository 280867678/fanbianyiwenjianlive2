package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.r;
import androidx.core.view.ViewCompat;
import androidx.core.view.n0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import java.util.ArrayList;

/* compiled from: NavigationMenuPresenter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class g implements m {
    private static final String F0 = "android:menu:list";
    private static final String G0 = "android:menu:adapter";
    private static final String H0 = "android:menu:header";
    int A0;
    int B0;
    private int C0;
    int D0;
    final View.OnClickListener E0 = new a();
    private NavigationMenuView o0;
    LinearLayout p0;
    private m.a q0;
    androidx.appcompat.view.menu.f r0;
    private int s0;
    c t0;
    LayoutInflater u0;
    int v0;
    boolean w0;
    ColorStateList x0;
    ColorStateList y0;
    Drawable z0;

    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.b(true);
            androidx.appcompat.view.menu.i itemData = ((NavigationMenuItemView) view).getItemData();
            g gVar = g.this;
            boolean a2 = gVar.r0.a(itemData, gVar, 0);
            if (itemData != null && itemData.isCheckable() && a2) {
                g.this.t0.a(itemData);
            }
            g.this.b(false);
            g.this.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    public static class b extends k {
        public b(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    public class c extends RecyclerView.Adapter<k> {
        private static final String e = "android:menu:checked";
        private static final String f = "android:menu:action_views";
        private static final int g = 0;
        private static final int h = 1;
        private static final int i = 2;
        private static final int j = 3;

        /* renamed from: a  reason: collision with root package name */
        private final ArrayList<e> f6915a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private androidx.appcompat.view.menu.i f6916b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f6917c;

        c() {
            g();
        }

        private void g() {
            if (!this.f6917c) {
                this.f6917c = true;
                this.f6915a.clear();
                this.f6915a.add(new d());
                int size = g.this.r0.o().size();
                int i2 = -1;
                boolean z = false;
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    androidx.appcompat.view.menu.i iVar = g.this.r0.o().get(i4);
                    if (iVar.isChecked()) {
                        a(iVar);
                    }
                    if (iVar.isCheckable()) {
                        iVar.c(false);
                    }
                    if (iVar.hasSubMenu()) {
                        SubMenu subMenu = iVar.getSubMenu();
                        if (subMenu.hasVisibleItems()) {
                            if (i4 != 0) {
                                this.f6915a.add(new f(g.this.D0, 0));
                            }
                            this.f6915a.add(new C0239g(iVar));
                            int size2 = this.f6915a.size();
                            int size3 = subMenu.size();
                            boolean z2 = false;
                            for (int i5 = 0; i5 < size3; i5++) {
                                androidx.appcompat.view.menu.i iVar2 = (androidx.appcompat.view.menu.i) subMenu.getItem(i5);
                                if (iVar2.isVisible()) {
                                    if (!z2 && iVar2.getIcon() != null) {
                                        z2 = true;
                                    }
                                    if (iVar2.isCheckable()) {
                                        iVar2.c(false);
                                    }
                                    if (iVar.isChecked()) {
                                        a(iVar);
                                    }
                                    this.f6915a.add(new C0239g(iVar2));
                                }
                            }
                            if (z2) {
                                a(size2, this.f6915a.size());
                            }
                        }
                    } else {
                        int groupId = iVar.getGroupId();
                        if (groupId != i2) {
                            i3 = this.f6915a.size();
                            z = iVar.getIcon() != null;
                            if (i4 != 0) {
                                i3++;
                                ArrayList<e> arrayList = this.f6915a;
                                int i6 = g.this.D0;
                                arrayList.add(new f(i6, i6));
                            }
                        } else if (!z && iVar.getIcon() != null) {
                            a(i3, this.f6915a.size());
                            z = true;
                        }
                        C0239g gVar = new C0239g(iVar);
                        gVar.f6922b = z;
                        this.f6915a.add(gVar);
                        i2 = groupId;
                    }
                }
                this.f6917c = false;
            }
        }

        /* renamed from: a */
        public void onBindViewHolder(k kVar, int i2) {
            int itemViewType = getItemViewType(i2);
            if (itemViewType == 0) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) kVar.itemView;
                navigationMenuItemView.setIconTintList(g.this.y0);
                g gVar = g.this;
                if (gVar.w0) {
                    navigationMenuItemView.setTextAppearance(gVar.v0);
                }
                ColorStateList colorStateList = g.this.x0;
                if (colorStateList != null) {
                    navigationMenuItemView.setTextColor(colorStateList);
                }
                Drawable drawable = g.this.z0;
                ViewCompat.a(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
                C0239g gVar2 = (C0239g) this.f6915a.get(i2);
                navigationMenuItemView.setNeedsEmptyIcon(gVar2.f6922b);
                navigationMenuItemView.setHorizontalPadding(g.this.A0);
                navigationMenuItemView.setIconPadding(g.this.B0);
                navigationMenuItemView.a(gVar2.a(), 0);
            } else if (itemViewType == 1) {
                ((TextView) kVar.itemView).setText(((C0239g) this.f6915a.get(i2)).a().getTitle());
            } else if (itemViewType == 2) {
                f fVar = (f) this.f6915a.get(i2);
                kVar.itemView.setPadding(0, fVar.b(), 0, fVar.a());
            }
        }

        public Bundle d() {
            Bundle bundle = new Bundle();
            androidx.appcompat.view.menu.i iVar = this.f6916b;
            if (iVar != null) {
                bundle.putInt(e, iVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f6915a.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = this.f6915a.get(i2);
                if (eVar instanceof C0239g) {
                    androidx.appcompat.view.menu.i a2 = ((C0239g) eVar).a();
                    View actionView = a2 != null ? a2.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(a2.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray(f, sparseArray);
            return bundle;
        }

        public androidx.appcompat.view.menu.i e() {
            return this.f6916b;
        }

        public void f() {
            g();
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f6915a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i2) {
            e eVar = this.f6915a.get(i2);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof C0239g) {
                return ((C0239g) eVar).a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public k onCreateViewHolder(ViewGroup viewGroup, int i2) {
            if (i2 == 0) {
                g gVar = g.this;
                return new h(gVar.u0, viewGroup, gVar.E0);
            } else if (i2 == 1) {
                return new j(g.this.u0, viewGroup);
            } else {
                if (i2 == 2) {
                    return new i(g.this.u0, viewGroup);
                }
                if (i2 != 3) {
                    return null;
                }
                return new b(g.this.p0);
            }
        }

        /* renamed from: a */
        public void onViewRecycled(k kVar) {
            if (kVar instanceof h) {
                ((NavigationMenuItemView) kVar.itemView).g();
            }
        }

        private void a(int i2, int i3) {
            while (i2 < i3) {
                ((C0239g) this.f6915a.get(i2)).f6922b = true;
                i2++;
            }
        }

        public void a(androidx.appcompat.view.menu.i iVar) {
            if (this.f6916b != iVar && iVar.isCheckable()) {
                androidx.appcompat.view.menu.i iVar2 = this.f6916b;
                if (iVar2 != null) {
                    iVar2.setChecked(false);
                }
                this.f6916b = iVar;
                iVar.setChecked(true);
            }
        }

        public void a(Bundle bundle) {
            androidx.appcompat.view.menu.i a2;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            androidx.appcompat.view.menu.i a3;
            int i2 = bundle.getInt(e, 0);
            if (i2 != 0) {
                this.f6917c = true;
                int size = this.f6915a.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    e eVar = this.f6915a.get(i3);
                    if ((eVar instanceof C0239g) && (a3 = ((C0239g) eVar).a()) != null && a3.getItemId() == i2) {
                        a(a3);
                        break;
                    }
                    i3++;
                }
                this.f6917c = false;
                g();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f);
            if (sparseParcelableArray != null) {
                int size2 = this.f6915a.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    e eVar2 = this.f6915a.get(i4);
                    if (!(!(eVar2 instanceof C0239g) || (a2 = ((C0239g) eVar2).a()) == null || (actionView = a2.getActionView()) == null || (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(a2.getItemId())) == null)) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void a(boolean z) {
            this.f6917c = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    public static class d implements e {
        d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    public interface e {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    public static class f implements e {

        /* renamed from: a  reason: collision with root package name */
        private final int f6919a;

        /* renamed from: b  reason: collision with root package name */
        private final int f6920b;

        public f(int i, int i2) {
            this.f6919a = i;
            this.f6920b = i2;
        }

        public int a() {
            return this.f6920b;
        }

        public int b() {
            return this.f6919a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$g  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0239g implements e {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.appcompat.view.menu.i f6921a;

        /* renamed from: b  reason: collision with root package name */
        boolean f6922b;

        C0239g(androidx.appcompat.view.menu.i iVar) {
            this.f6921a = iVar;
        }

        public androidx.appcompat.view.menu.i a() {
            return this.f6921a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    public static class h extends k {
        public h(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    public static class i extends k {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    public static class j extends k {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* loaded from: classes.dex */
    private static abstract class k extends RecyclerView.a0 {
        public k(View view) {
            super(view);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Context context, androidx.appcompat.view.menu.f fVar) {
        this.u0 = LayoutInflater.from(context);
        this.r0 = fVar;
        this.D0 = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(androidx.appcompat.view.menu.f fVar, androidx.appcompat.view.menu.i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        return false;
    }

    @Nullable
    public androidx.appcompat.view.menu.i b() {
        return this.t0.e();
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b(androidx.appcompat.view.menu.f fVar, androidx.appcompat.view.menu.i iVar) {
        return false;
    }

    public void c(int i2) {
        this.s0 = i2;
    }

    public void d(int i2) {
        this.A0 = i2;
        a(false);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d() {
        return false;
    }

    public int e() {
        return this.p0.getChildCount();
    }

    public void f(@StyleRes int i2) {
        this.v0 = i2;
        this.w0 = true;
        a(false);
    }

    public int g() {
        return this.A0;
    }

    public int h() {
        return this.B0;
    }

    @Nullable
    public ColorStateList i() {
        return this.x0;
    }

    @Nullable
    public ColorStateList j() {
        return this.y0;
    }

    public View b(@LayoutRes int i2) {
        View inflate = this.u0.inflate(i2, (ViewGroup) this.p0, false);
        a(inflate);
        return inflate;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable c() {
        Bundle bundle = new Bundle();
        if (this.o0 != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.o0.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.t0;
        if (cVar != null) {
            bundle.putBundle(G0, cVar.d());
        }
        if (this.p0 != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.p0.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray(H0, sparseArray2);
        }
        return bundle;
    }

    public void e(int i2) {
        this.B0 = i2;
        a(false);
    }

    public void b(@NonNull View view) {
        this.p0.removeView(view);
        if (this.p0.getChildCount() == 0) {
            NavigationMenuView navigationMenuView = this.o0;
            navigationMenuView.setPadding(0, this.C0, 0, navigationMenuView.getPaddingBottom());
        }
    }

    @Nullable
    public Drawable f() {
        return this.z0;
    }

    @Override // androidx.appcompat.view.menu.m
    public n a(ViewGroup viewGroup) {
        if (this.o0 == null) {
            this.o0 = (NavigationMenuView) this.u0.inflate(R.layout.design_navigation_menu, viewGroup, false);
            if (this.t0 == null) {
                this.t0 = new c();
            }
            this.p0 = (LinearLayout) this.u0.inflate(R.layout.design_navigation_item_header, (ViewGroup) this.o0, false);
            this.o0.setAdapter(this.t0);
        }
        return this.o0;
    }

    public void b(@Nullable ColorStateList colorStateList) {
        this.x0 = colorStateList;
        a(false);
    }

    public void b(boolean z) {
        c cVar = this.t0;
        if (cVar != null) {
            cVar.a(z);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(boolean z) {
        c cVar = this.t0;
        if (cVar != null) {
            cVar.f();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(m.a aVar) {
        this.q0 = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(androidx.appcompat.view.menu.f fVar, boolean z) {
        m.a aVar = this.q0;
        if (aVar != null) {
            aVar.a(fVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public int a() {
        return this.s0;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.o0.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle(G0);
            if (bundle2 != null) {
                this.t0.a(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray(H0);
            if (sparseParcelableArray2 != null) {
                this.p0.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    public void a(@NonNull androidx.appcompat.view.menu.i iVar) {
        this.t0.a(iVar);
    }

    public void a(@NonNull View view) {
        this.p0.addView(view);
        NavigationMenuView navigationMenuView = this.o0;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    public View a(int i2) {
        return this.p0.getChildAt(i2);
    }

    public void a(@Nullable ColorStateList colorStateList) {
        this.y0 = colorStateList;
        a(false);
    }

    public void a(@Nullable Drawable drawable) {
        this.z0 = drawable;
        a(false);
    }

    public void a(n0 n0Var) {
        int o = n0Var.o();
        if (this.C0 != o) {
            this.C0 = o;
            if (this.p0.getChildCount() == 0) {
                NavigationMenuView navigationMenuView = this.o0;
                navigationMenuView.setPadding(0, this.C0, 0, navigationMenuView.getPaddingBottom());
            }
        }
        ViewCompat.a(this.p0, n0Var);
    }
}
