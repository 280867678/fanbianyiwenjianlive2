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
import com.google.android.material.C3846R;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.g */
/* loaded from: classes.dex */
public class NavigationMenuPresenter implements MenuPresenter {

    /* renamed from: n */
    private static final String f22462n = "android:menu:list";

    /* renamed from: o */
    private static final String f22463o = "android:menu:adapter";

    /* renamed from: p */
    private static final String f22464p = "android:menu:header";

    /* renamed from: a */
    LinearLayout f22465a;

    /* renamed from: b */
    MenuBuilder f22466b;

    /* renamed from: c */
    C3935b f22467c;

    /* renamed from: d */
    LayoutInflater f22468d;

    /* renamed from: e */
    int f22469e;

    /* renamed from: f */
    boolean f22470f;

    /* renamed from: g */
    ColorStateList f22471g;

    /* renamed from: h */
    ColorStateList f22472h;

    /* renamed from: i */
    Drawable f22473i;

    /* renamed from: j */
    int f22474j;

    /* renamed from: k */
    int f22475k;

    /* renamed from: l */
    int f22476l;

    /* renamed from: m */
    final View.OnClickListener f22477m = new View.OnClickListener() { // from class: com.google.android.material.internal.g.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NavigationMenuPresenter.this.m14674b(true);
            MenuItemImpl itemData = ((NavigationMenuItemView) view).getItemData();
            boolean a = NavigationMenuPresenter.this.f22466b.m38300a(itemData, NavigationMenuPresenter.this, 0);
            if (itemData != null && itemData.isCheckable() && a) {
                NavigationMenuPresenter.this.f22467c.m14657a(itemData);
            }
            NavigationMenuPresenter.this.m14674b(false);
            NavigationMenuPresenter.this.mo14680a(false);
        }
    };

    /* renamed from: q */
    private NavigationMenuView f22478q;

    /* renamed from: r */
    private MenuPresenter.AbstractC0159a f22479r;

    /* renamed from: s */
    private int f22480s;

    /* renamed from: t */
    private int f22481t;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC3937d {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14686a(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14682a(SubMenuBuilder rVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14679b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14675b(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14692a(Context context, MenuBuilder fVar) {
        this.f22468d = LayoutInflater.from(context);
        this.f22466b = fVar;
        this.f22476l = context.getResources().getDimensionPixelOffset(C3846R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo14687a(ViewGroup viewGroup) {
        if (this.f22478q == null) {
            this.f22478q = (NavigationMenuView) this.f22468d.inflate(C3846R.C3849layout.design_navigation_menu, viewGroup, false);
            if (this.f22467c == null) {
                this.f22467c = new C3935b();
            }
            this.f22465a = (LinearLayout) this.f22468d.inflate(C3846R.C3849layout.design_navigation_item_header, (ViewGroup) this.f22478q, false);
            this.f22478q.setAdapter(this.f22467c);
        }
        return this.f22478q;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14680a(boolean z) {
        C3935b bVar = this.f22467c;
        if (bVar != null) {
            bVar.m14661a();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14683a(MenuPresenter.AbstractC0159a aVar) {
        this.f22479r = aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14685a(MenuBuilder fVar, boolean z) {
        MenuPresenter.AbstractC0159a aVar = this.f22479r;
        if (aVar != null) {
            aVar.mo38108a(fVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: c */
    public int mo14673c() {
        return this.f22480s;
    }

    /* renamed from: a */
    public void m14693a(int i) {
        this.f22480s = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo14667f() {
        Bundle bundle = new Bundle();
        if (this.f22478q != null) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            this.f22478q.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C3935b bVar = this.f22467c;
        if (bVar != null) {
            bundle.putBundle(f22463o, bVar.m14652c());
        }
        if (this.f22465a != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.f22465a.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray(f22464p, sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14689a(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f22478q.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle(f22463o);
            if (bundle2 != null) {
                this.f22467c.m14659a(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray(f22464p);
            if (sparseParcelableArray2 != null) {
                this.f22465a.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    /* renamed from: a */
    public void m14684a(@NonNull MenuItemImpl iVar) {
        this.f22467c.m14657a(iVar);
    }

    @Nullable
    /* renamed from: a */
    public MenuItemImpl m14694a() {
        return this.f22467c.m14653b();
    }

    /* renamed from: b */
    public View m14678b(@LayoutRes int i) {
        View inflate = this.f22468d.inflate(i, (ViewGroup) this.f22465a, false);
        m14688a(inflate);
        return inflate;
    }

    /* renamed from: a */
    public void m14688a(@NonNull View view) {
        this.f22465a.addView(view);
        NavigationMenuView navigationMenuView = this.f22478q;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    /* renamed from: b */
    public void m14676b(@NonNull View view) {
        this.f22465a.removeView(view);
        if (this.f22465a.getChildCount() == 0) {
            NavigationMenuView navigationMenuView = this.f22478q;
            navigationMenuView.setPadding(0, this.f22481t, 0, navigationMenuView.getPaddingBottom());
        }
    }

    /* renamed from: d */
    public int m14671d() {
        return this.f22465a.getChildCount();
    }

    /* renamed from: c */
    public View m14672c(int i) {
        return this.f22465a.getChildAt(i);
    }

    @Nullable
    /* renamed from: e */
    public ColorStateList m14669e() {
        return this.f22472h;
    }

    /* renamed from: a */
    public void m14691a(@Nullable ColorStateList colorStateList) {
        this.f22472h = colorStateList;
        mo14680a(false);
    }

    @Nullable
    /* renamed from: g */
    public ColorStateList m14665g() {
        return this.f22471g;
    }

    /* renamed from: b */
    public void m14677b(@Nullable ColorStateList colorStateList) {
        this.f22471g = colorStateList;
        mo14680a(false);
    }

    /* renamed from: d */
    public void m14670d(@StyleRes int i) {
        this.f22469e = i;
        this.f22470f = true;
        mo14680a(false);
    }

    @Nullable
    /* renamed from: h */
    public Drawable m14664h() {
        return this.f22473i;
    }

    /* renamed from: a */
    public void m14690a(@Nullable Drawable drawable) {
        this.f22473i = drawable;
        mo14680a(false);
    }

    /* renamed from: i */
    public int m14663i() {
        return this.f22474j;
    }

    /* renamed from: e */
    public void m14668e(int i) {
        this.f22474j = i;
        mo14680a(false);
    }

    /* renamed from: j */
    public int m14662j() {
        return this.f22475k;
    }

    /* renamed from: f */
    public void m14666f(int i) {
        this.f22475k = i;
        mo14680a(false);
    }

    /* renamed from: b */
    public void m14674b(boolean z) {
        C3935b bVar = this.f22467c;
        if (bVar != null) {
            bVar.m14654a(z);
        }
    }

    /* renamed from: a */
    public void m14681a(WindowInsetsCompat amVar) {
        int b = amVar.m34785b();
        if (this.f22481t != b) {
            this.f22481t = b;
            if (this.f22465a.getChildCount() == 0) {
                NavigationMenuView navigationMenuView = this.f22478q;
                navigationMenuView.setPadding(0, this.f22481t, 0, navigationMenuView.getPaddingBottom());
            }
        }
        ViewCompat.m35244b(this.f22465a, amVar);
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$j */
    /* loaded from: classes.dex */
    private static abstract class AbstractC3943j extends RecyclerView.AbstractC0832u {
        public AbstractC3943j(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$g */
    /* loaded from: classes.dex */
    public static class C3940g extends AbstractC3943j {
        public C3940g(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C3846R.C3849layout.design_navigation_item, viewGroup, false));
            this.f6243a.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$i */
    /* loaded from: classes.dex */
    public static class C3942i extends AbstractC3943j {
        public C3942i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C3846R.C3849layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$h */
    /* loaded from: classes.dex */
    public static class C3941h extends AbstractC3943j {
        public C3941h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C3846R.C3849layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$a */
    /* loaded from: classes.dex */
    public static class C3934a extends AbstractC3943j {
        public C3934a(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$b */
    /* loaded from: classes.dex */
    public class C3935b extends RecyclerView.AbstractC0805a<AbstractC3943j> {

        /* renamed from: b */
        private static final String f22483b = "android:menu:checked";

        /* renamed from: c */
        private static final String f22484c = "android:menu:action_views";

        /* renamed from: d */
        private static final int f22485d = 0;

        /* renamed from: e */
        private static final int f22486e = 1;

        /* renamed from: f */
        private static final int f22487f = 2;

        /* renamed from: g */
        private static final int f22488g = 3;

        /* renamed from: h */
        private final ArrayList<AbstractC3937d> f22490h = new ArrayList<>();

        /* renamed from: i */
        private MenuItemImpl f22491i;

        /* renamed from: j */
        private boolean f22492j;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
        public long getItemId(int i) {
            return i;
        }

        C3935b() {
            m14651d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
        public int getItemCount() {
            return this.f22490h.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
        public int getItemViewType(int i) {
            AbstractC3937d dVar = this.f22490h.get(i);
            if (dVar instanceof C3938e) {
                return 2;
            }
            if (dVar instanceof C3936c) {
                return 3;
            }
            if (dVar instanceof C3939f) {
                return ((C3939f) dVar).m14648a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        /* renamed from: a */
        public AbstractC3943j onCreateViewHolder(ViewGroup viewGroup, int i) {
            switch (i) {
                case 0:
                    return new C3940g(NavigationMenuPresenter.this.f22468d, viewGroup, NavigationMenuPresenter.this.f22477m);
                case 1:
                    return new C3942i(NavigationMenuPresenter.this.f22468d, viewGroup);
                case 2:
                    return new C3941h(NavigationMenuPresenter.this.f22468d, viewGroup);
                case 3:
                    return new C3934a(NavigationMenuPresenter.this.f22465a);
                default:
                    return null;
            }
        }

        /* renamed from: a */
        public void onBindViewHolder(AbstractC3943j jVar, int i) {
            switch (getItemViewType(i)) {
                case 0:
                    NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) jVar.f6243a;
                    navigationMenuItemView.setIconTintList(NavigationMenuPresenter.this.f22472h);
                    if (NavigationMenuPresenter.this.f22470f) {
                        navigationMenuItemView.setTextAppearance(NavigationMenuPresenter.this.f22469e);
                    }
                    if (NavigationMenuPresenter.this.f22471g != null) {
                        navigationMenuItemView.setTextColor(NavigationMenuPresenter.this.f22471g);
                    }
                    ViewCompat.m35300a(navigationMenuItemView, NavigationMenuPresenter.this.f22473i != null ? NavigationMenuPresenter.this.f22473i.getConstantState().newDrawable() : null);
                    C3939f fVar = (C3939f) this.f22490h.get(i);
                    navigationMenuItemView.setNeedsEmptyIcon(fVar.f22495a);
                    navigationMenuItemView.setHorizontalPadding(NavigationMenuPresenter.this.f22474j);
                    navigationMenuItemView.setIconPadding(NavigationMenuPresenter.this.f22475k);
                    navigationMenuItemView.mo14768a(fVar.m14648a(), 0);
                    return;
                case 1:
                    ((TextView) jVar.f6243a).setText(((C3939f) this.f22490h.get(i)).m14648a().getTitle());
                    return;
                case 2:
                    C3938e eVar = (C3938e) this.f22490h.get(i);
                    jVar.f6243a.setPadding(0, eVar.m14650a(), 0, eVar.m14649b());
                    return;
                default:
                    return;
            }
        }

        /* renamed from: a */
        public void onViewRecycled(AbstractC3943j jVar) {
            if (jVar instanceof C3940g) {
                ((NavigationMenuItemView) jVar.f6243a).m14766b();
            }
        }

        /* renamed from: a */
        public void m14661a() {
            m14651d();
            notifyDataSetChanged();
        }

        /* renamed from: d */
        private void m14651d() {
            if (!this.f22492j) {
                this.f22492j = true;
                this.f22490h.clear();
                this.f22490h.add(new C3936c());
                int size = NavigationMenuPresenter.this.f22466b.m38267k().size();
                int i = -1;
                boolean z = false;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl iVar = NavigationMenuPresenter.this.f22466b.m38267k().get(i3);
                    if (iVar.isChecked()) {
                        m14657a(iVar);
                    }
                    if (iVar.isCheckable()) {
                        iVar.m38246a(false);
                    }
                    if (iVar.hasSubMenu()) {
                        SubMenu subMenu = iVar.getSubMenu();
                        if (subMenu.hasVisibleItems()) {
                            if (i3 != 0) {
                                this.f22490h.add(new C3938e(NavigationMenuPresenter.this.f22476l, 0));
                            }
                            this.f22490h.add(new C3939f(iVar));
                            int size2 = this.f22490h.size();
                            int size3 = subMenu.size();
                            boolean z2 = false;
                            for (int i4 = 0; i4 < size3; i4++) {
                                MenuItemImpl iVar2 = (MenuItemImpl) subMenu.getItem(i4);
                                if (iVar2.isVisible()) {
                                    if (!z2 && iVar2.getIcon() != null) {
                                        z2 = true;
                                    }
                                    if (iVar2.isCheckable()) {
                                        iVar2.m38246a(false);
                                    }
                                    if (iVar.isChecked()) {
                                        m14657a(iVar);
                                    }
                                    this.f22490h.add(new C3939f(iVar2));
                                }
                            }
                            if (z2) {
                                m14660a(size2, this.f22490h.size());
                            }
                        }
                    } else {
                        int groupId = iVar.getGroupId();
                        if (groupId != i) {
                            i2 = this.f22490h.size();
                            boolean z3 = iVar.getIcon() != null;
                            if (i3 != 0) {
                                i2++;
                                this.f22490h.add(new C3938e(NavigationMenuPresenter.this.f22476l, NavigationMenuPresenter.this.f22476l));
                                z = z3;
                            } else {
                                z = z3;
                            }
                        } else if (!z && iVar.getIcon() != null) {
                            m14660a(i2, this.f22490h.size());
                            z = true;
                        }
                        C3939f fVar = new C3939f(iVar);
                        fVar.f22495a = z;
                        this.f22490h.add(fVar);
                        i = groupId;
                    }
                }
                this.f22492j = false;
            }
        }

        /* renamed from: a */
        private void m14660a(int i, int i2) {
            while (i < i2) {
                ((C3939f) this.f22490h.get(i)).f22495a = true;
                i++;
            }
        }

        /* renamed from: a */
        public void m14657a(MenuItemImpl iVar) {
            if (this.f22491i != iVar && iVar.isCheckable()) {
                MenuItemImpl iVar2 = this.f22491i;
                if (iVar2 != null) {
                    iVar2.setChecked(false);
                }
                this.f22491i = iVar;
                iVar.setChecked(true);
            }
        }

        /* renamed from: b */
        public MenuItemImpl m14653b() {
            return this.f22491i;
        }

        /* renamed from: c */
        public Bundle m14652c() {
            Bundle bundle = new Bundle();
            MenuItemImpl iVar = this.f22491i;
            if (iVar != null) {
                bundle.putInt(f22483b, iVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f22490h.size();
            for (int i = 0; i < size; i++) {
                AbstractC3937d dVar = this.f22490h.get(i);
                if (dVar instanceof C3939f) {
                    MenuItemImpl a = ((C3939f) dVar).m14648a();
                    View actionView = a != null ? a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray(f22484c, sparseArray);
            return bundle;
        }

        /* renamed from: a */
        public void m14659a(Bundle bundle) {
            MenuItemImpl a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            MenuItemImpl a2;
            int i = bundle.getInt(f22483b, 0);
            if (i != 0) {
                this.f22492j = true;
                int size = this.f22490h.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    AbstractC3937d dVar = this.f22490h.get(i2);
                    if ((dVar instanceof C3939f) && (a2 = ((C3939f) dVar).m14648a()) != null && a2.getItemId() == i) {
                        m14657a(a2);
                        break;
                    }
                    i2++;
                }
                this.f22492j = false;
                m14651d();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f22484c);
            if (sparseParcelableArray != null) {
                int size2 = this.f22490h.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC3937d dVar2 = this.f22490h.get(i3);
                    if (!(!(dVar2 instanceof C3939f) || (a = ((C3939f) dVar2).m14648a()) == null || (actionView = a.getActionView()) == null || (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(a.getItemId())) == null)) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m14654a(boolean z) {
            this.f22492j = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$f */
    /* loaded from: classes.dex */
    public static class C3939f implements AbstractC3937d {

        /* renamed from: a */
        boolean f22495a;

        /* renamed from: b */
        private final MenuItemImpl f22496b;

        C3939f(MenuItemImpl iVar) {
            this.f22496b = iVar;
        }

        /* renamed from: a */
        public MenuItemImpl m14648a() {
            return this.f22496b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$e */
    /* loaded from: classes.dex */
    public static class C3938e implements AbstractC3937d {

        /* renamed from: a */
        private final int f22493a;

        /* renamed from: b */
        private final int f22494b;

        public C3938e(int i, int i2) {
            this.f22493a = i;
            this.f22494b = i2;
        }

        /* renamed from: a */
        public int m14650a() {
            return this.f22493a;
        }

        /* renamed from: b */
        public int m14649b() {
            return this.f22494b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: com.google.android.material.internal.g$c */
    /* loaded from: classes.dex */
    public static class C3936c implements AbstractC3937d {
        C3936c() {
        }
    }
}
