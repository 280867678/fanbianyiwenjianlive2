package android.support.design.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0221aq;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.support.p022v7.view.menu.MenuBuilder;
import android.support.p022v7.view.menu.MenuItemImpl;
import android.support.p022v7.view.menu.MenuPresenter;
import android.support.p022v7.view.menu.MenuView;
import android.support.p022v7.view.menu.SubMenuBuilder;
import android.support.p022v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class NavigationMenuPresenter implements MenuPresenter {

    /* renamed from: l */
    private static final String f1020l = "android:menu:list";

    /* renamed from: m */
    private static final String f1021m = "android:menu:adapter";

    /* renamed from: n */
    private static final String f1022n = "android:menu:header";

    /* renamed from: a */
    LinearLayout f1023a;

    /* renamed from: b */
    MenuBuilder f1024b;

    /* renamed from: c */
    C0328b f1025c;

    /* renamed from: d */
    LayoutInflater f1026d;

    /* renamed from: e */
    int f1027e;

    /* renamed from: f */
    boolean f1028f;

    /* renamed from: g */
    ColorStateList f1029g;

    /* renamed from: h */
    ColorStateList f1030h;

    /* renamed from: i */
    Drawable f1031i;

    /* renamed from: j */
    int f1032j;

    /* renamed from: k */
    final View.OnClickListener f1033k = new View.OnClickListener() { // from class: android.support.design.internal.NavigationMenuPresenter.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NavigationMenuPresenter.this.m71658a(true);
            MenuItemImpl itemData = ((NavigationMenuItemView) view).getItemData();
            boolean performItemAction = NavigationMenuPresenter.this.f1024b.performItemAction(itemData, NavigationMenuPresenter.this, 0);
            if (itemData != null && itemData.isCheckable() && performItemAction) {
                NavigationMenuPresenter.this.f1025c.m71644a(itemData);
            }
            NavigationMenuPresenter.this.m71658a(false);
            NavigationMenuPresenter.this.updateMenuView(false);
        }
    };

    /* renamed from: o */
    private NavigationMenuView f1034o;

    /* renamed from: p */
    private MenuPresenter.Callback f1035p;

    /* renamed from: q */
    private int f1036q;

    /* renamed from: r */
    private int f1037r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$d */
    /* loaded from: classes2.dex */
    public interface AbstractC0330d {
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public boolean flagActionItems() {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.f1026d = LayoutInflater.from(context);
        this.f1024b = menuBuilder;
        this.f1032j = context.getResources().getDimensionPixelOffset(C0318R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public MenuView getMenuView(ViewGroup viewGroup) {
        if (this.f1034o == null) {
            this.f1034o = (NavigationMenuView) this.f1026d.inflate(C0318R.C0322layout.design_navigation_menu, viewGroup, false);
            if (this.f1025c == null) {
                this.f1025c = new C0328b();
            }
            this.f1023a = (LinearLayout) this.f1026d.inflate(C0318R.C0322layout.design_navigation_item_header, (ViewGroup) this.f1034o, false);
            this.f1034o.setAdapter(this.f1025c);
        }
        return this.f1034o;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
        C0328b bVar = this.f1025c;
        if (bVar != null) {
            bVar.m71649a();
        }
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void setCallback(MenuPresenter.Callback callback) {
        this.f1035p = callback;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        MenuPresenter.Callback callback = this.f1035p;
        if (callback != null) {
            callback.onCloseMenu(menuBuilder, z);
        }
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public int getId() {
        return this.f1036q;
    }

    /* renamed from: a */
    public void m71664a(int i) {
        this.f1036q = i;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public Parcelable onSaveInstanceState() {
        if (Build.VERSION.SDK_INT < 11) {
            return null;
        }
        Bundle bundle = new Bundle();
        if (this.f1034o != null) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            this.f1034o.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C0328b bVar = this.f1025c;
        if (bVar != null) {
            bundle.putBundle(f1021m, bVar.m71641b());
        }
        if (this.f1023a != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.f1023a.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray(f1022n, sparseArray2);
        }
        return bundle;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f1034o.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle(f1021m);
            if (bundle2 != null) {
                this.f1025c.m71647a(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray(f1022n);
            if (sparseParcelableArray2 != null) {
                this.f1023a.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    /* renamed from: a */
    public void m71660a(MenuItemImpl menuItemImpl) {
        this.f1025c.m71644a(menuItemImpl);
    }

    /* renamed from: b */
    public View m71656b(@AbstractC0203aa int i) {
        View inflate = this.f1026d.inflate(i, (ViewGroup) this.f1023a, false);
        m71659a(inflate);
        return inflate;
    }

    /* renamed from: a */
    public void m71659a(@AbstractC0208af View view) {
        this.f1023a.addView(view);
        NavigationMenuView navigationMenuView = this.f1034o;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    /* renamed from: b */
    public void m71654b(@AbstractC0208af View view) {
        this.f1023a.removeView(view);
        if (this.f1023a.getChildCount() == 0) {
            NavigationMenuView navigationMenuView = this.f1034o;
            navigationMenuView.setPadding(0, this.f1037r, 0, navigationMenuView.getPaddingBottom());
        }
    }

    /* renamed from: a */
    public int m71665a() {
        return this.f1023a.getChildCount();
    }

    /* renamed from: c */
    public View m71652c(int i) {
        return this.f1023a.getChildAt(i);
    }

    @AbstractC0209ag
    /* renamed from: b */
    public ColorStateList m71657b() {
        return this.f1030h;
    }

    /* renamed from: a */
    public void m71663a(@AbstractC0209ag ColorStateList colorStateList) {
        this.f1030h = colorStateList;
        updateMenuView(false);
    }

    @AbstractC0209ag
    /* renamed from: c */
    public ColorStateList m71653c() {
        return this.f1029g;
    }

    /* renamed from: b */
    public void m71655b(@AbstractC0209ag ColorStateList colorStateList) {
        this.f1029g = colorStateList;
        updateMenuView(false);
    }

    /* renamed from: d */
    public void m71650d(@AbstractC0221aq int i) {
        this.f1027e = i;
        this.f1028f = true;
        updateMenuView(false);
    }

    @AbstractC0209ag
    /* renamed from: d */
    public Drawable m71651d() {
        return this.f1031i;
    }

    /* renamed from: a */
    public void m71662a(@AbstractC0209ag Drawable drawable) {
        this.f1031i = drawable;
        updateMenuView(false);
    }

    /* renamed from: a */
    public void m71658a(boolean z) {
        C0328b bVar = this.f1025c;
        if (bVar != null) {
            bVar.m71642a(z);
        }
    }

    /* renamed from: a */
    public void m71661a(WindowInsetsCompat windowInsetsCompat) {
        int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
        if (this.f1037r != systemWindowInsetTop) {
            this.f1037r = systemWindowInsetTop;
            if (this.f1023a.getChildCount() == 0) {
                NavigationMenuView navigationMenuView = this.f1034o;
                navigationMenuView.setPadding(0, this.f1037r, 0, navigationMenuView.getPaddingBottom());
            }
        }
        ViewCompat.dispatchApplyWindowInsets(this.f1023a, windowInsetsCompat);
    }

    /* renamed from: android.support.design.internal.NavigationMenuPresenter$j */
    /* loaded from: classes2.dex */
    private static abstract class AbstractC0336j extends RecyclerView.ViewHolder {
        public AbstractC0336j(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$g */
    /* loaded from: classes2.dex */
    public static class C0333g extends AbstractC0336j {
        public C0333g(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C0318R.C0322layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$i */
    /* loaded from: classes2.dex */
    public static class C0335i extends AbstractC0336j {
        public C0335i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C0318R.C0322layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$h */
    /* loaded from: classes2.dex */
    public static class C0334h extends AbstractC0336j {
        public C0334h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C0318R.C0322layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$a */
    /* loaded from: classes2.dex */
    public static class C0327a extends AbstractC0336j {
        public C0327a(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$b */
    /* loaded from: classes2.dex */
    public class C0328b extends RecyclerView.Adapter<AbstractC0336j> {

        /* renamed from: b */
        private static final String f1039b = "android:menu:checked";

        /* renamed from: c */
        private static final String f1040c = "android:menu:action_views";

        /* renamed from: d */
        private static final int f1041d = 0;

        /* renamed from: e */
        private static final int f1042e = 1;

        /* renamed from: f */
        private static final int f1043f = 2;

        /* renamed from: g */
        private static final int f1044g = 3;

        /* renamed from: h */
        private final ArrayList<AbstractC0330d> f1046h = new ArrayList<>();

        /* renamed from: i */
        private MenuItemImpl f1047i;

        /* renamed from: j */
        private boolean f1048j;

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public long getItemId(int i) {
            return i;
        }

        C0328b() {
            m71640c();
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f1046h.size();
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            AbstractC0330d dVar = this.f1046h.get(i);
            if (dVar instanceof C0331e) {
                return 2;
            }
            if (dVar instanceof C0329c) {
                return 3;
            }
            if (dVar instanceof C0332f) {
                return ((C0332f) dVar).m71637a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        /* renamed from: a */
        public AbstractC0336j onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 0) {
                return new C0333g(NavigationMenuPresenter.this.f1026d, viewGroup, NavigationMenuPresenter.this.f1033k);
            }
            if (i == 1) {
                return new C0335i(NavigationMenuPresenter.this.f1026d, viewGroup);
            }
            if (i == 2) {
                return new C0334h(NavigationMenuPresenter.this.f1026d, viewGroup);
            }
            if (i != 3) {
                return null;
            }
            return new C0327a(NavigationMenuPresenter.this.f1023a);
        }

        /* renamed from: a */
        public void onBindViewHolder(AbstractC0336j jVar, int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType == 0) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) jVar.itemView;
                navigationMenuItemView.setIconTintList(NavigationMenuPresenter.this.f1030h);
                if (NavigationMenuPresenter.this.f1028f) {
                    navigationMenuItemView.setTextAppearance(NavigationMenuPresenter.this.f1027e);
                }
                if (NavigationMenuPresenter.this.f1029g != null) {
                    navigationMenuItemView.setTextColor(NavigationMenuPresenter.this.f1029g);
                }
                ViewCompat.setBackground(navigationMenuItemView, NavigationMenuPresenter.this.f1031i != null ? NavigationMenuPresenter.this.f1031i.getConstantState().newDrawable() : null);
                C0332f fVar = (C0332f) this.f1046h.get(i);
                navigationMenuItemView.setNeedsEmptyIcon(fVar.f1051a);
                navigationMenuItemView.initialize(fVar.m71637a(), 0);
            } else if (itemViewType == 1) {
                ((TextView) jVar.itemView).setText(((C0332f) this.f1046h.get(i)).m71637a().getTitle());
            } else if (itemViewType == 2) {
                C0331e eVar = (C0331e) this.f1046h.get(i);
                jVar.itemView.setPadding(0, eVar.m71639a(), 0, eVar.m71638b());
            }
        }

        /* renamed from: a */
        public void onViewRecycled(AbstractC0336j jVar) {
            if (jVar instanceof C0333g) {
                ((NavigationMenuItemView) jVar.itemView).m71669a();
            }
        }

        /* renamed from: a */
        public void m71649a() {
            m71640c();
            notifyDataSetChanged();
        }

        /* renamed from: c */
        private void m71640c() {
            if (!this.f1048j) {
                this.f1048j = true;
                this.f1046h.clear();
                this.f1046h.add(new C0329c());
                int size = NavigationMenuPresenter.this.f1024b.getVisibleItems().size();
                int i = -1;
                boolean z = false;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl menuItemImpl = NavigationMenuPresenter.this.f1024b.getVisibleItems().get(i3);
                    if (menuItemImpl.isChecked()) {
                        m71644a(menuItemImpl);
                    }
                    if (menuItemImpl.isCheckable()) {
                        menuItemImpl.setExclusiveCheckable(false);
                    }
                    if (menuItemImpl.hasSubMenu()) {
                        SubMenu subMenu = menuItemImpl.getSubMenu();
                        if (subMenu.hasVisibleItems()) {
                            if (i3 != 0) {
                                this.f1046h.add(new C0331e(NavigationMenuPresenter.this.f1032j, 0));
                            }
                            this.f1046h.add(new C0332f(menuItemImpl));
                            int size2 = this.f1046h.size();
                            int size3 = subMenu.size();
                            boolean z2 = false;
                            for (int i4 = 0; i4 < size3; i4++) {
                                MenuItemImpl menuItemImpl2 = (MenuItemImpl) subMenu.getItem(i4);
                                if (menuItemImpl2.isVisible()) {
                                    if (!z2 && menuItemImpl2.getIcon() != null) {
                                        z2 = true;
                                    }
                                    if (menuItemImpl2.isCheckable()) {
                                        menuItemImpl2.setExclusiveCheckable(false);
                                    }
                                    if (menuItemImpl.isChecked()) {
                                        m71644a(menuItemImpl);
                                    }
                                    this.f1046h.add(new C0332f(menuItemImpl2));
                                }
                            }
                            if (z2) {
                                m71648a(size2, this.f1046h.size());
                            }
                        }
                    } else {
                        int groupId = menuItemImpl.getGroupId();
                        if (groupId != i) {
                            i2 = this.f1046h.size();
                            boolean z3 = menuItemImpl.getIcon() != null;
                            if (i3 != 0) {
                                i2++;
                                this.f1046h.add(new C0331e(NavigationMenuPresenter.this.f1032j, NavigationMenuPresenter.this.f1032j));
                            }
                            z = z3;
                        } else if (!z && menuItemImpl.getIcon() != null) {
                            m71648a(i2, this.f1046h.size());
                            z = true;
                        }
                        C0332f fVar = new C0332f(menuItemImpl);
                        fVar.f1051a = z;
                        this.f1046h.add(fVar);
                        i = groupId;
                    }
                }
                this.f1048j = false;
            }
        }

        /* renamed from: a */
        private void m71648a(int i, int i2) {
            while (i < i2) {
                ((C0332f) this.f1046h.get(i)).f1051a = true;
                i++;
            }
        }

        /* renamed from: a */
        public void m71644a(MenuItemImpl menuItemImpl) {
            if (this.f1047i != menuItemImpl && menuItemImpl.isCheckable()) {
                MenuItemImpl menuItemImpl2 = this.f1047i;
                if (menuItemImpl2 != null) {
                    menuItemImpl2.setChecked(false);
                }
                this.f1047i = menuItemImpl;
                menuItemImpl.setChecked(true);
            }
        }

        /* renamed from: b */
        public Bundle m71641b() {
            Bundle bundle = new Bundle();
            MenuItemImpl menuItemImpl = this.f1047i;
            if (menuItemImpl != null) {
                bundle.putInt(f1039b, menuItemImpl.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f1046h.size();
            for (int i = 0; i < size; i++) {
                AbstractC0330d dVar = this.f1046h.get(i);
                if (dVar instanceof C0332f) {
                    MenuItemImpl a = ((C0332f) dVar).m71637a();
                    View actionView = a != null ? a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray(f1040c, sparseArray);
            return bundle;
        }

        /* renamed from: a */
        public void m71647a(Bundle bundle) {
            MenuItemImpl a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            MenuItemImpl a2;
            int i = bundle.getInt(f1039b, 0);
            if (i != 0) {
                this.f1048j = true;
                int size = this.f1046h.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    AbstractC0330d dVar = this.f1046h.get(i2);
                    if ((dVar instanceof C0332f) && (a2 = ((C0332f) dVar).m71637a()) != null && a2.getItemId() == i) {
                        m71644a(a2);
                        break;
                    }
                    i2++;
                }
                this.f1048j = false;
                m71640c();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f1040c);
            if (sparseParcelableArray != null) {
                int size2 = this.f1046h.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC0330d dVar2 = this.f1046h.get(i3);
                    if (!(!(dVar2 instanceof C0332f) || (a = ((C0332f) dVar2).m71637a()) == null || (actionView = a.getActionView()) == null || (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(a.getItemId())) == null)) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m71642a(boolean z) {
            this.f1048j = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$f */
    /* loaded from: classes2.dex */
    public static class C0332f implements AbstractC0330d {

        /* renamed from: a */
        boolean f1051a;

        /* renamed from: b */
        private final MenuItemImpl f1052b;

        C0332f(MenuItemImpl menuItemImpl) {
            this.f1052b = menuItemImpl;
        }

        /* renamed from: a */
        public MenuItemImpl m71637a() {
            return this.f1052b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$e */
    /* loaded from: classes2.dex */
    public static class C0331e implements AbstractC0330d {

        /* renamed from: a */
        private final int f1049a;

        /* renamed from: b */
        private final int f1050b;

        public C0331e(int i, int i2) {
            this.f1049a = i;
            this.f1050b = i2;
        }

        /* renamed from: a */
        public int m71639a() {
            return this.f1049a;
        }

        /* renamed from: b */
        public int m71638b() {
            return this.f1050b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.internal.NavigationMenuPresenter$c */
    /* loaded from: classes2.dex */
    public static class C0329c implements AbstractC0330d {
        C0329c() {
        }
    }
}
