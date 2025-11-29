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
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C4209R;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.g */
/* loaded from: classes.dex */
public class NavigationMenuPresenter implements MenuPresenter {

    /* renamed from: n */
    private static final String f24488n = "android:menu:list";

    /* renamed from: o */
    private static final String f24489o = "android:menu:adapter";

    /* renamed from: p */
    private static final String f24490p = "android:menu:header";

    /* renamed from: a */
    LinearLayout f24491a;

    /* renamed from: b */
    MenuBuilder f24492b;

    /* renamed from: c */
    C4298b f24493c;

    /* renamed from: d */
    LayoutInflater f24494d;

    /* renamed from: e */
    int f24495e;

    /* renamed from: f */
    boolean f24496f;

    /* renamed from: g */
    ColorStateList f24497g;

    /* renamed from: h */
    ColorStateList f24498h;

    /* renamed from: i */
    Drawable f24499i;

    /* renamed from: j */
    int f24500j;

    /* renamed from: k */
    int f24501k;

    /* renamed from: l */
    int f24502l;

    /* renamed from: m */
    final View.OnClickListener f24503m = new View.OnClickListener() { // from class: com.google.android.material.internal.g.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NavigationMenuPresenter.this.m17259b(true);
            MenuItemImpl itemData = ((NavigationMenuItemView) view).getItemData();
            boolean a = NavigationMenuPresenter.this.f24492b.m43224a(itemData, NavigationMenuPresenter.this, 0);
            if (itemData != null && itemData.isCheckable() && a) {
                NavigationMenuPresenter.this.f24493c.m17242a(itemData);
            }
            NavigationMenuPresenter.this.m17259b(false);
            NavigationMenuPresenter.this.mo17265a(false);
        }
    };

    /* renamed from: q */
    private NavigationMenuView f24504q;

    /* renamed from: r */
    private MenuPresenter.AbstractC0163a f24505r;

    /* renamed from: s */
    private int f24506s;

    /* renamed from: t */
    private int f24507t;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC4300d {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17271a(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17267a(SubMenuBuilder rVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17264b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17260b(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17277a(Context context, MenuBuilder fVar) {
        this.f24494d = LayoutInflater.from(context);
        this.f24492b = fVar;
        this.f24502l = context.getResources().getDimensionPixelOffset(C4209R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo17272a(ViewGroup viewGroup) {
        if (this.f24504q == null) {
            this.f24504q = (NavigationMenuView) this.f24494d.inflate(C4209R.C4212layout.design_navigation_menu, viewGroup, false);
            if (this.f24493c == null) {
                this.f24493c = new C4298b();
            }
            this.f24491a = (LinearLayout) this.f24494d.inflate(C4209R.C4212layout.design_navigation_item_header, (ViewGroup) this.f24504q, false);
            this.f24504q.setAdapter(this.f24493c);
        }
        return this.f24504q;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17265a(boolean z) {
        C4298b bVar = this.f24493c;
        if (bVar != null) {
            bVar.m17246a();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17268a(MenuPresenter.AbstractC0163a aVar) {
        this.f24505r = aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17270a(MenuBuilder fVar, boolean z) {
        MenuPresenter.AbstractC0163a aVar = this.f24505r;
        if (aVar != null) {
            aVar.mo43031a(fVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: c */
    public int mo17258c() {
        return this.f24506s;
    }

    /* renamed from: a */
    public void m17278a(int i) {
        this.f24506s = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo17252f() {
        Bundle bundle = new Bundle();
        if (this.f24504q != null) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            this.f24504q.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C4298b bVar = this.f24493c;
        if (bVar != null) {
            bundle.putBundle(f24489o, bVar.m17237c());
        }
        if (this.f24491a != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.f24491a.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray(f24490p, sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17274a(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f24504q.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle(f24489o);
            if (bundle2 != null) {
                this.f24493c.m17244a(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray(f24490p);
            if (sparseParcelableArray2 != null) {
                this.f24491a.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    /* renamed from: a */
    public void m17269a(@NonNull MenuItemImpl iVar) {
        this.f24493c.m17242a(iVar);
    }

    @Nullable
    /* renamed from: a */
    public MenuItemImpl m17279a() {
        return this.f24493c.m17238b();
    }

    /* renamed from: b */
    public View m17263b(@LayoutRes int i) {
        View inflate = this.f24494d.inflate(i, (ViewGroup) this.f24491a, false);
        m17273a(inflate);
        return inflate;
    }

    /* renamed from: a */
    public void m17273a(@NonNull View view) {
        this.f24491a.addView(view);
        NavigationMenuView navigationMenuView = this.f24504q;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    /* renamed from: b */
    public void m17261b(@NonNull View view) {
        this.f24491a.removeView(view);
        if (this.f24491a.getChildCount() == 0) {
            NavigationMenuView navigationMenuView = this.f24504q;
            navigationMenuView.setPadding(0, this.f24507t, 0, navigationMenuView.getPaddingBottom());
        }
    }

    /* renamed from: d */
    public int m17256d() {
        return this.f24491a.getChildCount();
    }

    /* renamed from: c */
    public View m17257c(int i) {
        return this.f24491a.getChildAt(i);
    }

    @Nullable
    /* renamed from: e */
    public ColorStateList m17254e() {
        return this.f24498h;
    }

    /* renamed from: a */
    public void m17276a(@Nullable ColorStateList colorStateList) {
        this.f24498h = colorStateList;
        mo17265a(false);
    }

    @Nullable
    /* renamed from: g */
    public ColorStateList m17250g() {
        return this.f24497g;
    }

    /* renamed from: b */
    public void m17262b(@Nullable ColorStateList colorStateList) {
        this.f24497g = colorStateList;
        mo17265a(false);
    }

    /* renamed from: d */
    public void m17255d(@StyleRes int i) {
        this.f24495e = i;
        this.f24496f = true;
        mo17265a(false);
    }

    @Nullable
    /* renamed from: h */
    public Drawable m17249h() {
        return this.f24499i;
    }

    /* renamed from: a */
    public void m17275a(@Nullable Drawable drawable) {
        this.f24499i = drawable;
        mo17265a(false);
    }

    /* renamed from: i */
    public int m17248i() {
        return this.f24500j;
    }

    /* renamed from: e */
    public void m17253e(int i) {
        this.f24500j = i;
        mo17265a(false);
    }

    /* renamed from: j */
    public int m17247j() {
        return this.f24501k;
    }

    /* renamed from: f */
    public void m17251f(int i) {
        this.f24501k = i;
        mo17265a(false);
    }

    /* renamed from: b */
    public void m17259b(boolean z) {
        C4298b bVar = this.f24493c;
        if (bVar != null) {
            bVar.m17239a(z);
        }
    }

    /* renamed from: a */
    public void m17266a(WindowInsetsCompat anVar) {
        int b = anVar.m38536b();
        if (this.f24507t != b) {
            this.f24507t = b;
            if (this.f24491a.getChildCount() == 0) {
                NavigationMenuView navigationMenuView = this.f24504q;
                navigationMenuView.setPadding(0, this.f24507t, 0, navigationMenuView.getPaddingBottom());
            }
        }
        ViewCompat.m39006b(this.f24491a, anVar);
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$j */
    /* loaded from: classes.dex */
    private static abstract class AbstractC4306j extends RecyclerView.AbstractC0959t {
        public AbstractC4306j(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$g */
    /* loaded from: classes.dex */
    public static class C4303g extends AbstractC4306j {
        public C4303g(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C4209R.C4212layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$i */
    /* loaded from: classes.dex */
    public static class C4305i extends AbstractC4306j {
        public C4305i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C4209R.C4212layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$h */
    /* loaded from: classes.dex */
    public static class C4304h extends AbstractC4306j {
        public C4304h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C4209R.C4212layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$a */
    /* loaded from: classes.dex */
    public static class C4297a extends AbstractC4306j {
        public C4297a(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$b */
    /* loaded from: classes.dex */
    public class C4298b extends RecyclerView.Adapter<AbstractC4306j> {

        /* renamed from: b */
        private static final String f24509b = "android:menu:checked";

        /* renamed from: c */
        private static final String f24510c = "android:menu:action_views";

        /* renamed from: d */
        private static final int f24511d = 0;

        /* renamed from: e */
        private static final int f24512e = 1;

        /* renamed from: f */
        private static final int f24513f = 2;

        /* renamed from: g */
        private static final int f24514g = 3;

        /* renamed from: h */
        private final ArrayList<AbstractC4300d> f24516h = new ArrayList<>();

        /* renamed from: i */
        private MenuItemImpl f24517i;

        /* renamed from: j */
        private boolean f24518j;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i) {
            return i;
        }

        C4298b() {
            m17236d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f24516h.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            AbstractC4300d dVar = this.f24516h.get(i);
            if (dVar instanceof C4301e) {
                return 2;
            }
            if (dVar instanceof C4299c) {
                return 3;
            }
            if (dVar instanceof C4302f) {
                return ((C4302f) dVar).m17233a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        /* renamed from: a */
        public AbstractC4306j onCreateViewHolder(ViewGroup viewGroup, int i) {
            switch (i) {
                case 0:
                    return new C4303g(NavigationMenuPresenter.this.f24494d, viewGroup, NavigationMenuPresenter.this.f24503m);
                case 1:
                    return new C4305i(NavigationMenuPresenter.this.f24494d, viewGroup);
                case 2:
                    return new C4304h(NavigationMenuPresenter.this.f24494d, viewGroup);
                case 3:
                    return new C4297a(NavigationMenuPresenter.this.f24491a);
                default:
                    return null;
            }
        }

        /* renamed from: a */
        public void onBindViewHolder(AbstractC4306j jVar, int i) {
            switch (getItemViewType(i)) {
                case 0:
                    NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) jVar.itemView;
                    navigationMenuItemView.setIconTintList(NavigationMenuPresenter.this.f24498h);
                    if (NavigationMenuPresenter.this.f24496f) {
                        navigationMenuItemView.setTextAppearance(NavigationMenuPresenter.this.f24495e);
                    }
                    if (NavigationMenuPresenter.this.f24497g != null) {
                        navigationMenuItemView.setTextColor(NavigationMenuPresenter.this.f24497g);
                    }
                    ViewCompat.m39067a(navigationMenuItemView, NavigationMenuPresenter.this.f24499i != null ? NavigationMenuPresenter.this.f24499i.getConstantState().newDrawable() : null);
                    C4302f fVar = (C4302f) this.f24516h.get(i);
                    navigationMenuItemView.setNeedsEmptyIcon(fVar.f24521a);
                    navigationMenuItemView.setHorizontalPadding(NavigationMenuPresenter.this.f24500j);
                    navigationMenuItemView.setIconPadding(NavigationMenuPresenter.this.f24501k);
                    navigationMenuItemView.mo17353a(fVar.m17233a(), 0);
                    return;
                case 1:
                    ((TextView) jVar.itemView).setText(((C4302f) this.f24516h.get(i)).m17233a().getTitle());
                    return;
                case 2:
                    C4301e eVar = (C4301e) this.f24516h.get(i);
                    jVar.itemView.setPadding(0, eVar.m17235a(), 0, eVar.m17234b());
                    return;
                default:
                    return;
            }
        }

        /* renamed from: a */
        public void onViewRecycled(AbstractC4306j jVar) {
            if (jVar instanceof C4303g) {
                ((NavigationMenuItemView) jVar.itemView).m17351b();
            }
        }

        /* renamed from: a */
        public void m17246a() {
            m17236d();
            notifyDataSetChanged();
        }

        /* renamed from: d */
        private void m17236d() {
            if (!this.f24518j) {
                this.f24518j = true;
                this.f24516h.clear();
                this.f24516h.add(new C4299c());
                int size = NavigationMenuPresenter.this.f24492b.m43191k().size();
                int i = -1;
                boolean z = false;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl iVar = NavigationMenuPresenter.this.f24492b.m43191k().get(i3);
                    if (iVar.isChecked()) {
                        m17242a(iVar);
                    }
                    if (iVar.isCheckable()) {
                        iVar.m43170a(false);
                    }
                    if (iVar.hasSubMenu()) {
                        SubMenu subMenu = iVar.getSubMenu();
                        if (subMenu.hasVisibleItems()) {
                            if (i3 != 0) {
                                this.f24516h.add(new C4301e(NavigationMenuPresenter.this.f24502l, 0));
                            }
                            this.f24516h.add(new C4302f(iVar));
                            int size2 = this.f24516h.size();
                            int size3 = subMenu.size();
                            boolean z2 = false;
                            for (int i4 = 0; i4 < size3; i4++) {
                                MenuItemImpl iVar2 = (MenuItemImpl) subMenu.getItem(i4);
                                if (iVar2.isVisible()) {
                                    if (!z2 && iVar2.getIcon() != null) {
                                        z2 = true;
                                    }
                                    if (iVar2.isCheckable()) {
                                        iVar2.m43170a(false);
                                    }
                                    if (iVar.isChecked()) {
                                        m17242a(iVar);
                                    }
                                    this.f24516h.add(new C4302f(iVar2));
                                }
                            }
                            if (z2) {
                                m17245a(size2, this.f24516h.size());
                            }
                        }
                    } else {
                        int groupId = iVar.getGroupId();
                        if (groupId != i) {
                            i2 = this.f24516h.size();
                            boolean z3 = iVar.getIcon() != null;
                            if (i3 != 0) {
                                i2++;
                                this.f24516h.add(new C4301e(NavigationMenuPresenter.this.f24502l, NavigationMenuPresenter.this.f24502l));
                                z = z3;
                            } else {
                                z = z3;
                            }
                        } else if (!z && iVar.getIcon() != null) {
                            m17245a(i2, this.f24516h.size());
                            z = true;
                        }
                        C4302f fVar = new C4302f(iVar);
                        fVar.f24521a = z;
                        this.f24516h.add(fVar);
                        i = groupId;
                    }
                }
                this.f24518j = false;
            }
        }

        /* renamed from: a */
        private void m17245a(int i, int i2) {
            while (i < i2) {
                ((C4302f) this.f24516h.get(i)).f24521a = true;
                i++;
            }
        }

        /* renamed from: a */
        public void m17242a(MenuItemImpl iVar) {
            if (this.f24517i != iVar && iVar.isCheckable()) {
                MenuItemImpl iVar2 = this.f24517i;
                if (iVar2 != null) {
                    iVar2.setChecked(false);
                }
                this.f24517i = iVar;
                iVar.setChecked(true);
            }
        }

        /* renamed from: b */
        public MenuItemImpl m17238b() {
            return this.f24517i;
        }

        /* renamed from: c */
        public Bundle m17237c() {
            Bundle bundle = new Bundle();
            MenuItemImpl iVar = this.f24517i;
            if (iVar != null) {
                bundle.putInt(f24509b, iVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f24516h.size();
            for (int i = 0; i < size; i++) {
                AbstractC4300d dVar = this.f24516h.get(i);
                if (dVar instanceof C4302f) {
                    MenuItemImpl a = ((C4302f) dVar).m17233a();
                    View actionView = a != null ? a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray(f24510c, sparseArray);
            return bundle;
        }

        /* renamed from: a */
        public void m17244a(Bundle bundle) {
            MenuItemImpl a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            MenuItemImpl a2;
            int i = bundle.getInt(f24509b, 0);
            if (i != 0) {
                this.f24518j = true;
                int size = this.f24516h.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    AbstractC4300d dVar = this.f24516h.get(i2);
                    if ((dVar instanceof C4302f) && (a2 = ((C4302f) dVar).m17233a()) != null && a2.getItemId() == i) {
                        m17242a(a2);
                        break;
                    }
                    i2++;
                }
                this.f24518j = false;
                m17236d();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f24510c);
            if (sparseParcelableArray != null) {
                int size2 = this.f24516h.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC4300d dVar2 = this.f24516h.get(i3);
                    if (!(!(dVar2 instanceof C4302f) || (a = ((C4302f) dVar2).m17233a()) == null || (actionView = a.getActionView()) == null || (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(a.getItemId())) == null)) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m17239a(boolean z) {
            this.f24518j = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$f */
    /* loaded from: classes.dex */
    public static class C4302f implements AbstractC4300d {

        /* renamed from: a */
        boolean f24521a;

        /* renamed from: b */
        private final MenuItemImpl f24522b;

        C4302f(MenuItemImpl iVar) {
            this.f24522b = iVar;
        }

        /* renamed from: a */
        public MenuItemImpl m17233a() {
            return this.f24522b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$e */
    /* loaded from: classes.dex */
    public static class C4301e implements AbstractC4300d {

        /* renamed from: a */
        private final int f24519a;

        /* renamed from: b */
        private final int f24520b;

        public C4301e(int i, int i2) {
            this.f24519a = i;
            this.f24520b = i2;
        }

        /* renamed from: a */
        public int m17235a() {
            return this.f24519a;
        }

        /* renamed from: b */
        public int m17234b() {
            return this.f24520b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$c */
    /* loaded from: classes.dex */
    public static class C4299c implements AbstractC4300d {
        C4299c() {
        }
    }
}
