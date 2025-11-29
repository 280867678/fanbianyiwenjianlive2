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
import androidx.annotation.Dimension;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.google.android.material.C3162R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class NavigationMenuPresenter implements MenuPresenter {

    /* renamed from: a */
    public NavigationMenuView f23038a;

    /* renamed from: b */
    public LinearLayout f23039b;

    /* renamed from: c */
    public MenuPresenter.Callback f23040c;

    /* renamed from: d */
    public MenuBuilder f23041d;

    /* renamed from: e */
    public int f23042e;

    /* renamed from: f */
    public NavigationMenuAdapter f23043f;

    /* renamed from: g */
    public LayoutInflater f23044g;

    /* renamed from: h */
    public int f23045h;

    /* renamed from: i */
    public boolean f23046i;

    /* renamed from: j */
    public ColorStateList f23047j;

    /* renamed from: k */
    public ColorStateList f23048k;

    /* renamed from: l */
    public Drawable f23049l;

    /* renamed from: m */
    public int f23050m;

    /* renamed from: n */
    public int f23051n;

    /* renamed from: o */
    public int f23052o;

    /* renamed from: p */
    public boolean f23053p;

    /* renamed from: r */
    public int f23055r;

    /* renamed from: s */
    public int f23056s;

    /* renamed from: t */
    public int f23057t;

    /* renamed from: q */
    public boolean f23054q = true;

    /* renamed from: u */
    public int f23058u = -1;

    /* renamed from: v */
    public final View.OnClickListener f23059v = new View.OnClickListener() { // from class: com.google.android.material.internal.NavigationMenuPresenter.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            NavigationMenuPresenter.this.m20562c(true);
            MenuItemImpl itemData = ((NavigationMenuItemView) view).getItemData();
            NavigationMenuPresenter navigationMenuPresenter = NavigationMenuPresenter.this;
            boolean a = navigationMenuPresenter.f23041d.m42298a(itemData, navigationMenuPresenter, 0);
            if (itemData == null || !itemData.isCheckable() || !a) {
                z = false;
            } else {
                NavigationMenuPresenter.this.f23043f.m20546a(itemData);
            }
            NavigationMenuPresenter.this.m20562c(false);
            if (z) {
                NavigationMenuPresenter.this.mo20431a(false);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class HeaderViewHolder extends ViewHolder {
        public HeaderViewHolder(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class NavigationMenuHeaderItem implements NavigationMenuItem {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface NavigationMenuItem {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class NavigationMenuSeparatorItem implements NavigationMenuItem {

        /* renamed from: a */
        public final int f23063a;

        /* renamed from: b */
        public final int f23064b;

        public NavigationMenuSeparatorItem(int i, int i2) {
            this.f23063a = i;
            this.f23064b = i2;
        }

        /* renamed from: a */
        public int m20534a() {
            return this.f23064b;
        }

        /* renamed from: b */
        public int m20533b() {
            return this.f23063a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class NavigationMenuTextItem implements NavigationMenuItem {

        /* renamed from: a */
        public final MenuItemImpl f23065a;

        /* renamed from: b */
        public boolean f23066b;

        public NavigationMenuTextItem(MenuItemImpl menuItemImpl) {
            this.f23065a = menuItemImpl;
        }

        /* renamed from: a */
        public MenuItemImpl m20532a() {
            return this.f23065a;
        }
    }

    /* loaded from: classes.dex */
    private class NavigationMenuViewAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
        public NavigationMenuViewAccessibilityDelegate(@NonNull RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo19505a(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39344a(NavigationMenuPresenter.this.f23043f.m20537h(), 0, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class NormalViewHolder extends ViewHolder {
        public NormalViewHolder(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C3162R.C3168layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SeparatorViewHolder extends ViewHolder {
        public SeparatorViewHolder(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C3162R.C3168layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SubheaderViewHolder extends ViewHolder {
        public SubheaderViewHolder(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C3162R.C3168layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* loaded from: classes.dex */
    private static abstract class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(View view) {
            super(view);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20435a(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20433a(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    /* renamed from: b */
    public void m20567b(int i) {
        this.f23042e = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20430b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20429b(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Nullable
    /* renamed from: c */
    public MenuItemImpl m20564c() {
        return this.f23043f.m20538g();
    }

    /* renamed from: d */
    public int m20561d() {
        return this.f23039b.getChildCount();
    }

    @Nullable
    /* renamed from: e */
    public Drawable m20559e() {
        return this.f23049l;
    }

    /* renamed from: f */
    public int m20557f() {
        return this.f23050m;
    }

    /* renamed from: g */
    public void m20554g(@StyleRes int i) {
        this.f23045h = i;
        this.f23046i = true;
        mo20431a(false);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f23042e;
    }

    /* renamed from: h */
    public int m20553h() {
        return this.f23055r;
    }

    @Nullable
    /* renamed from: i */
    public ColorStateList m20551i() {
        return this.f23047j;
    }

    @Nullable
    /* renamed from: j */
    public ColorStateList m20550j() {
        return this.f23048k;
    }

    /* renamed from: k */
    public final void m20549k() {
        int i = (this.f23039b.getChildCount() != 0 || !this.f23054q) ? 0 : this.f23056s;
        NavigationMenuView navigationMenuView = this.f23038a;
        navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class NavigationMenuAdapter extends RecyclerView.Adapter<ViewHolder> {

        /* renamed from: c */
        public final ArrayList<NavigationMenuItem> f23060c = new ArrayList<>();

        /* renamed from: d */
        public MenuItemImpl f23061d;

        /* renamed from: e */
        public boolean f23062e;

        public NavigationMenuAdapter() {
            m20536i();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: a */
        public long mo20548a(int i) {
            return i;
        }

        /* renamed from: a */
        public void mo8886b(@NonNull ViewHolder viewHolder, int i) {
            int b = mo20543b(i);
            if (b == 0) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) viewHolder.itemView;
                navigationMenuItemView.setIconTintList(NavigationMenuPresenter.this.f23048k);
                NavigationMenuPresenter navigationMenuPresenter = NavigationMenuPresenter.this;
                if (navigationMenuPresenter.f23046i) {
                    navigationMenuItemView.setTextAppearance(navigationMenuPresenter.f23045h);
                }
                ColorStateList colorStateList = NavigationMenuPresenter.this.f23047j;
                if (colorStateList != null) {
                    navigationMenuItemView.setTextColor(colorStateList);
                }
                Drawable drawable = NavigationMenuPresenter.this.f23049l;
                ViewCompat.m39644a(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
                NavigationMenuTextItem navigationMenuTextItem = (NavigationMenuTextItem) this.f23060c.get(i);
                navigationMenuItemView.setNeedsEmptyIcon(navigationMenuTextItem.f23066b);
                navigationMenuItemView.setHorizontalPadding(NavigationMenuPresenter.this.f23050m);
                navigationMenuItemView.setIconPadding(NavigationMenuPresenter.this.f23051n);
                NavigationMenuPresenter navigationMenuPresenter2 = NavigationMenuPresenter.this;
                if (navigationMenuPresenter2.f23053p) {
                    navigationMenuItemView.setIconSize(navigationMenuPresenter2.f23052o);
                }
                navigationMenuItemView.setMaxLines(NavigationMenuPresenter.this.f23055r);
                navigationMenuItemView.mo20458a(navigationMenuTextItem.m20532a(), 0);
            } else if (b == 1) {
                ((TextView) viewHolder.itemView).setText(((NavigationMenuTextItem) this.f23060c.get(i)).m20532a().getTitle());
            } else if (b == 2) {
                NavigationMenuSeparatorItem navigationMenuSeparatorItem = (NavigationMenuSeparatorItem) this.f23060c.get(i);
                viewHolder.itemView.setPadding(0, navigationMenuSeparatorItem.m20533b(), 0, navigationMenuSeparatorItem.m20534a());
            }
        }

        /* renamed from: e */
        public final void m20540e(int i, int i2) {
            while (i < i2) {
                ((NavigationMenuTextItem) this.f23060c.get(i)).f23066b = true;
                i++;
            }
        }

        @NonNull
        /* renamed from: f */
        public Bundle m20539f() {
            Bundle bundle = new Bundle();
            MenuItemImpl menuItemImpl = this.f23061d;
            if (menuItemImpl != null) {
                bundle.putInt("android:menu:checked", menuItemImpl.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f23060c.size();
            for (int i = 0; i < size; i++) {
                NavigationMenuItem navigationMenuItem = this.f23060c.get(i);
                if (navigationMenuItem instanceof NavigationMenuTextItem) {
                    MenuItemImpl a = ((NavigationMenuTextItem) navigationMenuItem).m20532a();
                    View actionView = a != null ? a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* renamed from: g */
        public MenuItemImpl m20538g() {
            return this.f23061d;
        }

        /* renamed from: h */
        public int m20537h() {
            int i = NavigationMenuPresenter.this.f23039b.getChildCount() == 0 ? 0 : 1;
            for (int i2 = 0; i2 < NavigationMenuPresenter.this.f23043f.mo8888b(); i2++) {
                if (NavigationMenuPresenter.this.f23043f.mo20543b(i2) == 0) {
                    i++;
                }
            }
            return i;
        }

        /* renamed from: i */
        public final void m20536i() {
            if (!this.f23062e) {
                this.f23062e = true;
                this.f23060c.clear();
                this.f23060c.add(new NavigationMenuHeaderItem());
                int size = NavigationMenuPresenter.this.f23041d.m42263n().size();
                int i = -1;
                boolean z = false;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl menuItemImpl = NavigationMenuPresenter.this.f23041d.m42263n().get(i3);
                    if (menuItemImpl.isChecked()) {
                        m20546a(menuItemImpl);
                    }
                    if (menuItemImpl.isCheckable()) {
                        menuItemImpl.m42249c(false);
                    }
                    if (menuItemImpl.hasSubMenu()) {
                        SubMenu subMenu = menuItemImpl.getSubMenu();
                        if (subMenu.hasVisibleItems()) {
                            if (i3 != 0) {
                                this.f23060c.add(new NavigationMenuSeparatorItem(NavigationMenuPresenter.this.f23057t, 0));
                            }
                            this.f23060c.add(new NavigationMenuTextItem(menuItemImpl));
                            int size2 = this.f23060c.size();
                            int size3 = subMenu.size();
                            boolean z2 = false;
                            for (int i4 = 0; i4 < size3; i4++) {
                                MenuItemImpl menuItemImpl2 = (MenuItemImpl) subMenu.getItem(i4);
                                if (menuItemImpl2.isVisible()) {
                                    if (!z2 && menuItemImpl2.getIcon() != null) {
                                        z2 = true;
                                    }
                                    if (menuItemImpl2.isCheckable()) {
                                        menuItemImpl2.m42249c(false);
                                    }
                                    if (menuItemImpl.isChecked()) {
                                        m20546a(menuItemImpl);
                                    }
                                    this.f23060c.add(new NavigationMenuTextItem(menuItemImpl2));
                                }
                            }
                            if (z2) {
                                m20540e(size2, this.f23060c.size());
                            }
                        }
                    } else {
                        int groupId = menuItemImpl.getGroupId();
                        if (groupId != i) {
                            i2 = this.f23060c.size();
                            boolean z3 = menuItemImpl.getIcon() != null;
                            if (i3 != 0) {
                                i2++;
                                ArrayList<NavigationMenuItem> arrayList = this.f23060c;
                                int i5 = NavigationMenuPresenter.this.f23057t;
                                arrayList.add(new NavigationMenuSeparatorItem(i5, i5));
                            }
                            z = z3;
                        } else if (!z && menuItemImpl.getIcon() != null) {
                            m20540e(i2, this.f23060c.size());
                            z = true;
                        }
                        NavigationMenuTextItem navigationMenuTextItem = new NavigationMenuTextItem(menuItemImpl);
                        navigationMenuTextItem.f23066b = z;
                        this.f23060c.add(navigationMenuTextItem);
                        i = groupId;
                    }
                }
                this.f23062e = false;
            }
        }

        /* renamed from: j */
        public void m20535j() {
            m20536i();
            m37425e();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: b */
        public int mo8888b() {
            return this.f23060c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: b */
        public int mo20543b(int i) {
            NavigationMenuItem navigationMenuItem = this.f23060c.get(i);
            if (navigationMenuItem instanceof NavigationMenuSeparatorItem) {
                return 2;
            }
            if (navigationMenuItem instanceof NavigationMenuHeaderItem) {
                return 3;
            }
            if (navigationMenuItem instanceof NavigationMenuTextItem) {
                return ((NavigationMenuTextItem) navigationMenuItem).m20532a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public ViewHolder mo8887b(ViewGroup viewGroup, int i) {
            if (i == 0) {
                NavigationMenuPresenter navigationMenuPresenter = NavigationMenuPresenter.this;
                return new NormalViewHolder(navigationMenuPresenter.f23044g, viewGroup, navigationMenuPresenter.f23059v);
            } else if (i == 1) {
                return new SubheaderViewHolder(NavigationMenuPresenter.this.f23044g, viewGroup);
            } else {
                if (i == 2) {
                    return new SeparatorViewHolder(NavigationMenuPresenter.this.f23044g, viewGroup);
                }
                if (i != 3) {
                    return null;
                }
                return new HeaderViewHolder(NavigationMenuPresenter.this.f23039b);
            }
        }

        /* renamed from: b */
        public void m20542b(boolean z) {
            this.f23062e = z;
        }

        /* renamed from: a */
        public void mo20541d(ViewHolder viewHolder) {
            if (viewHolder instanceof NormalViewHolder) {
                ((NavigationMenuItemView) viewHolder.itemView).m20577d();
            }
        }

        /* renamed from: a */
        public void m20546a(@NonNull MenuItemImpl menuItemImpl) {
            if (this.f23061d != menuItemImpl && menuItemImpl.isCheckable()) {
                MenuItemImpl menuItemImpl2 = this.f23061d;
                if (menuItemImpl2 != null) {
                    menuItemImpl2.setChecked(false);
                }
                this.f23061d = menuItemImpl;
                menuItemImpl.setChecked(true);
            }
        }

        /* renamed from: a */
        public void m20547a(@NonNull Bundle bundle) {
            MenuItemImpl a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            MenuItemImpl a2;
            int i = bundle.getInt("android:menu:checked", 0);
            if (i != 0) {
                this.f23062e = true;
                int size = this.f23060c.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    NavigationMenuItem navigationMenuItem = this.f23060c.get(i2);
                    if ((navigationMenuItem instanceof NavigationMenuTextItem) && (a2 = ((NavigationMenuTextItem) navigationMenuItem).m20532a()) != null && a2.getItemId() == i) {
                        m20546a(a2);
                        break;
                    }
                    i2++;
                }
                this.f23062e = false;
                m20536i();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f23060c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    NavigationMenuItem navigationMenuItem2 = this.f23060c.get(i3);
                    if (!(!(navigationMenuItem2 instanceof NavigationMenuTextItem) || (a = ((NavigationMenuTextItem) navigationMenuItem2).m20532a()) == null || (actionView = a.getActionView()) == null || (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(a.getItemId())) == null)) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20437a(@NonNull Context context, @NonNull MenuBuilder menuBuilder) {
        this.f23044g = LayoutInflater.from(context);
        this.f23041d = menuBuilder;
        this.f23057t = context.getResources().getDimensionPixelOffset(C3162R.dimen.design_navigation_separator_vertical_padding);
    }

    /* renamed from: b */
    public void m20566b(@Nullable ColorStateList colorStateList) {
        this.f23047j = colorStateList;
        mo20431a(false);
    }

    /* renamed from: c */
    public void m20563c(int i) {
        this.f23050m = i;
        mo20431a(false);
    }

    /* renamed from: d */
    public void m20560d(int i) {
        this.f23051n = i;
        mo20431a(false);
    }

    /* renamed from: e */
    public void m20558e(@Dimension int i) {
        if (this.f23052o != i) {
            this.f23052o = i;
            this.f23053p = true;
            mo20431a(false);
        }
    }

    /* renamed from: f */
    public void m20556f(int i) {
        this.f23055r = i;
        mo20431a(false);
    }

    /* renamed from: h */
    public void m20552h(int i) {
        this.f23058u = i;
        NavigationMenuView navigationMenuView = this.f23038a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i);
        }
    }

    /* renamed from: b */
    public void m20565b(boolean z) {
        if (this.f23054q != z) {
            this.f23054q = z;
            m20549k();
        }
    }

    /* renamed from: c */
    public void m20562c(boolean z) {
        NavigationMenuAdapter navigationMenuAdapter = this.f23043f;
        if (navigationMenuAdapter != null) {
            navigationMenuAdapter.m20542b(z);
        }
    }

    /* renamed from: g */
    public int m20555g() {
        return this.f23051n;
    }

    /* renamed from: a */
    public MenuView m20571a(ViewGroup viewGroup) {
        if (this.f23038a == null) {
            this.f23038a = (NavigationMenuView) this.f23044g.inflate(C3162R.C3168layout.design_navigation_menu, viewGroup, false);
            NavigationMenuView navigationMenuView = this.f23038a;
            navigationMenuView.setAccessibilityDelegateCompat(new NavigationMenuViewAccessibilityDelegate(navigationMenuView));
            if (this.f23043f == null) {
                this.f23043f = new NavigationMenuAdapter();
            }
            int i = this.f23058u;
            if (i != -1) {
                this.f23038a.setOverScrollMode(i);
            }
            this.f23039b = (LinearLayout) this.f23044g.inflate(C3162R.C3168layout.design_navigation_item_header, (ViewGroup) this.f23038a, false);
            this.f23038a.setAdapter(this.f23043f);
        }
        return this.f23038a;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20431a(boolean z) {
        NavigationMenuAdapter navigationMenuAdapter = this.f23043f;
        if (navigationMenuAdapter != null) {
            navigationMenuAdapter.m20535j();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20434a(MenuBuilder menuBuilder, boolean z) {
        MenuPresenter.Callback callback = this.f23040c;
        if (callback != null) {
            callback.mo42119a(menuBuilder, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    @NonNull
    /* renamed from: a */
    public Parcelable mo20439a() {
        Bundle bundle = new Bundle();
        if (this.f23038a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f23038a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        NavigationMenuAdapter navigationMenuAdapter = this.f23043f;
        if (navigationMenuAdapter != null) {
            bundle.putBundle("android:menu:adapter", navigationMenuAdapter.m20539f());
        }
        if (this.f23039b != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.f23039b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20436a(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f23038a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f23043f.m20547a(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f23039b.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    /* renamed from: a */
    public void m20570a(@NonNull MenuItemImpl menuItemImpl) {
        this.f23043f.m20546a(menuItemImpl);
    }

    /* renamed from: a */
    public View m20575a(@LayoutRes int i) {
        View inflate = this.f23044g.inflate(i, (ViewGroup) this.f23039b, false);
        m20572a(inflate);
        return inflate;
    }

    /* renamed from: a */
    public void m20572a(@NonNull View view) {
        this.f23039b.addView(view);
        NavigationMenuView navigationMenuView = this.f23038a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    /* renamed from: a */
    public void m20574a(@Nullable ColorStateList colorStateList) {
        this.f23048k = colorStateList;
        mo20431a(false);
    }

    /* renamed from: a */
    public void m20573a(@Nullable Drawable drawable) {
        this.f23049l = drawable;
        mo20431a(false);
    }

    /* renamed from: a */
    public void m20569a(@NonNull WindowInsetsCompat windowInsetsCompat) {
        int j = windowInsetsCompat.m39481j();
        if (this.f23056s != j) {
            this.f23056s = j;
            m20549k();
        }
        NavigationMenuView navigationMenuView = this.f23038a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, windowInsetsCompat.m39484g());
        ViewCompat.m39638a(this.f23039b, windowInsetsCompat);
    }
}
